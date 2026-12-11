import { app, BrowserWindow, ipcMain, Tray, Menu } from 'electron';
import path from 'path';
import fs from 'fs';
import { fileURLToPath } from 'url';
import { spawn, execFile, ChildProcessWithoutNullStreams } from 'child_process';
import { promisify } from 'util';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const execFileAsync = promisify(execFile);

process.env.APP_ROOT = path.join(__dirname, '..');

interface RegisteredDevice {
  mac: string;
  name: string;
}

interface BluetoothDeviceInfo {
  mac: string;
  name: string;
  connected: boolean;
}

interface TrayData {
  connected?: boolean;
  deviceName?: string;
  battery: {
    left: number | null;
    right: number | null;
    case: number | null;
    inCaseL: boolean;
    inCaseR: boolean;
  };
  ancMode: number;
  inEarL: boolean;
  inEarR: boolean;
}

let mainWindow: BrowserWindow | null = null;
let tray: Tray | null = null;
let trayTooltip = 'Moto Buds';
let lastTrayShapeKey = '';
let trayRecreateTimer: ReturnType<typeof setTimeout> | null = null;
let refreshTrayMenu: (() => void) | null = null;
let minimizeToTray = false;
let isQuitting = false;
let trayData: TrayData = {
  connected: false,
  deviceName: 'Moto Buds',
  battery: { left: null, right: null, case: null, inCaseL: false, inCaseR: false },
  ancMode: 0,
  inEarL: false,
  inEarR: false,
};
let pythonDaemon: ChildProcessWithoutNullStreams | null = null;
let daemonConnected = false;
let intentionalStop = false;
let inFlightStartPromise: Promise<{ status: 'success' | 'error'; message?: string; needsRegistration?: boolean }> | null = null;

function getConfigPath(): string {
  return path.join(app.getPath('userData'), 'registered-device.json');
}

function loadRegisteredDevice(): RegisteredDevice | null {
  try {
    const configPath = getConfigPath();
    if (!fs.existsSync(configPath)) return null;
    const raw = JSON.parse(fs.readFileSync(configPath, 'utf8')) as Partial<RegisteredDevice>;
    if (typeof raw.mac === 'string' && raw.mac.trim().length > 0) {
      return {
        mac: raw.mac.trim().toUpperCase(),
        name: typeof raw.name === 'string' && raw.name.trim() ? raw.name.trim() : 'Moto Buds',
      };
    }
  } catch (err) {
    console.error('Failed to read registered device config:', err);
  }
  return null;
}

function saveRegisteredDevice(device: RegisteredDevice | null): RegisteredDevice | null {
  const configPath = getConfigPath();
  if (!device) {
    try {
      if (fs.existsSync(configPath)) fs.unlinkSync(configPath);
    } catch (err) {
      console.error('Failed to clear registered device config:', err);
    }
    return null;
  }

  const normalized: RegisteredDevice = {
    mac: device.mac.trim().toUpperCase(),
    name: device.name.trim() || 'Moto Buds',
  };
  fs.mkdirSync(path.dirname(configPath), { recursive: true });
  fs.writeFileSync(configPath, JSON.stringify(normalized, null, 2), 'utf8');
  return normalized;
}

function getEffectiveRegisteredDevice(): RegisteredDevice | null {
  const override = process.env.MOTO_BUDS_MAC?.trim();
  if (override) {
    return { mac: override.toUpperCase(), name: 'Moto Buds (MOTO_BUDS_MAC)' };
  }
  return loadRegisteredDevice();
}

function parseBluetoothctlDevices(stdout: string): Array<{ mac: string; name: string }> {
  const devices: Array<{ mac: string; name: string }> = [];
  for (const line of stdout.split('\n')) {
    const match = line.match(/^Device\s+([0-9A-F:]{17})\s+(.+)$/i);
    if (match) {
      devices.push({
        mac: match[1].toUpperCase(),
        name: match[2].trim(),
      });
    }
  }
  return devices;
}

async function listBluetoothDevices(): Promise<{ devices: BluetoothDeviceInfo[]; error?: string }> {
  const result = new Map<string, BluetoothDeviceInfo>();
  const override = process.env.MOTO_BUDS_MAC?.trim();
  if (override) {
    const mac = override.toUpperCase();
    result.set(mac, { mac, name: 'Moto Buds (MOTO_BUDS_MAC)', connected: true });
  }

  if (process.platform !== 'linux') {
    return { devices: Array.from(result.values()) };
  }

  try {
    const [{ stdout: allOut }, { stdout: connectedOut }] = await Promise.all([
      execFileAsync('bluetoothctl', ['devices'], { timeout: 5000 }),
      execFileAsync('bluetoothctl', ['devices', 'Connected'], { timeout: 5000 }),
    ]);

    const connectedSet = new Set(parseBluetoothctlDevices(connectedOut).map((d) => d.mac));
    for (const dev of parseBluetoothctlDevices(allOut)) {
      result.set(dev.mac, {
        mac: dev.mac,
        name: dev.name,
        connected: connectedSet.has(dev.mac),
      });
    }
    for (const dev of parseBluetoothctlDevices(connectedOut)) {
      if (!result.has(dev.mac)) {
        result.set(dev.mac, { mac: dev.mac, name: dev.name, connected: true });
      }
    }

    const sorted = Array.from(result.values()).sort((a, b) => {
      if (a.connected !== b.connected) return a.connected ? -1 : 1;
      const aMoto = /moto/i.test(a.name);
      const bMoto = /moto/i.test(b.name);
      if (aMoto !== bMoto) return aMoto ? -1 : 1;
      return a.name.localeCompare(b.name);
    });

    return { devices: sorted };
  } catch (err) {
    console.error('bluetoothctl device listing failed:', err);
    return {
      devices: Array.from(result.values()),
      error: 'Could not list Bluetooth devices via bluetoothctl. Make sure Bluetooth is enabled.',
    };
  }
}

async function killStrayDaemons(): Promise<void> {
  if (process.platform === 'linux') {
    await execFileAsync('pkill', ['-f', 'moto_control.py.*--daemon'], { timeout: 2000 }).catch(() => undefined);
  }
}

async function killDaemon(): Promise<void> {
  const proc = pythonDaemon;
  pythonDaemon = null;
  daemonConnected = false;
  if (!proc) return;

  intentionalStop = true;
  if (proc.exitCode !== null || proc.signalCode !== null) return;

  await new Promise<void>((resolve) => {
    const forceTimer = setTimeout(() => {
      try {
        if (proc.exitCode === null && proc.signalCode === null) {
          proc.kill('SIGKILL');
        }
      } catch {
        // Process already exited.
      }
      resolve();
    }, 500);

    proc.once('close', () => {
      clearTimeout(forceTimer);
      resolve();
    });

    try {
      proc.kill('SIGTERM');
    } catch {
      clearTimeout(forceTimer);
      resolve();
    }
  });
}

function createWindow() {
  mainWindow = new BrowserWindow({
    width: 1020,
    height: 720,
    minWidth: 860,
    minHeight: 620,
    autoHideMenuBar: true,
    backgroundColor: '#0f1014',
    show: false,
    webPreferences: {
      preload: path.join(__dirname, 'preload.mjs'),
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: false,
    },
  });
  mainWindow.setMenuBarVisibility(false);

  if (process.env.VITE_DEV_SERVER_URL) {
    mainWindow.webContents.on('console-message', (event) => {
      console.log(`[Renderer Console] ${event.message} (line ${event.lineNumber} in ${event.sourceId})`);
    });
  }

  mainWindow.on('ready-to-show', () => {
    mainWindow?.show();
    refreshTrayMenu?.();
  });

  mainWindow.on('show', () => {
    refreshTrayMenu?.();
  });

  mainWindow.on('hide', () => {
    refreshTrayMenu?.();
  });

  mainWindow.on('minimize', () => {
    refreshTrayMenu?.();
  });

  mainWindow.on('restore', () => {
    refreshTrayMenu?.();
  });

  mainWindow.on('close', (event) => {
    if (minimizeToTray && !isQuitting) {
      event.preventDefault();
      mainWindow?.hide();
    }
  });

  mainWindow.on('closed', () => {
    mainWindow = null;
    refreshTrayMenu?.();
  });

  if (process.env.VITE_DEV_SERVER_URL) {
    mainWindow.loadURL(process.env.VITE_DEV_SERVER_URL);
  } else {
    mainWindow.loadFile(path.join(process.env.APP_ROOT!, 'dist/index.html'));
  }
}

function focusMainWindow() {
  if (!mainWindow || mainWindow.isDestroyed()) {
    if (app.isReady()) createWindow();
    return;
  }
  if (mainWindow.isMinimized()) mainWindow.restore();
  if (!mainWindow.isVisible()) mainWindow.show();
  mainWindow.moveTop();
  mainWindow.focus();
}

// A second instance would spawn a competing window/daemon; exit immediately before registering lifecycle hooks.
const gotTheLock = app.requestSingleInstanceLock();
if (!gotTheLock) {
  app.exit(0);
} else {
  app.on('second-instance', () => {
    focusMainWindow();
  });

  app.whenReady().then(() => {
    Menu.setApplicationMenu(null);
    createWindow();

    ipcMain.on('set-minimize-to-tray', (_event, enabled: boolean) => {
      minimizeToTray = enabled;
    });

    ipcMain.on('update-tray-tooltip', (_event, text: string) => {
      trayTooltip = text;
      if (tray && !tray.isDestroyed()) tray.setToolTip(text);
    });

    ipcMain.on('update-tray-menu', (_event, data: TrayData) => {
      trayData = { ...trayData, ...data };
      buildTrayMenu();
    });

    const iconPath = app.isPackaged
      ? path.join(process.resourcesPath, 'build/icon.png')
      : path.join(process.env.APP_ROOT!, 'build/icon.png');

    function createTrayInstance(): Tray {
      const instance = new Tray(iconPath);
      instance.setToolTip(trayTooltip);
      instance.on('click', () => {
        if (mainWindow?.isVisible()) {
          mainWindow.hide();
        } else {
          focusMainWindow();
        }
      });
      return instance;
    }

    function buildTrayMenu() {
      if (isQuitting) return;

      const reg = getEffectiveRegisteredDevice();
      const deviceLabel = trayData.deviceName || reg?.name || 'Moto Buds';
      const isConnected = Boolean(trayData.connected && daemonConnected);
      const isMinimizedInTray = !mainWindow || mainWindow.isDestroyed() || !mainWindow.isVisible() || mainWindow.isMinimized();
      const bothInEar = Boolean(trayData.inEarL && trayData.inEarR);
      const shapeKey = `${isConnected}|${bothInEar}|${isMinimizedInTray}|${Boolean(reg)}`;

      // On Linux StatusNotifierItem/dbusmenu, changing menu item count directly on an existing
      // Menu can leave Cinnamon's popup height cached and introduce scrollbars. Clearing to null
      // for a tick before applying the new Menu forces Dbusmenu to rebuild its layout cleanly
      // without destroying the Tray DBus object.
      if (process.platform === 'linux' && tray && !tray.isDestroyed() && lastTrayShapeKey && lastTrayShapeKey !== shapeKey) {
        tray.setContextMenu(null);
        lastTrayShapeKey = '';
        if (trayRecreateTimer) clearTimeout(trayRecreateTimer);
        trayRecreateTimer = setTimeout(() => {
          trayRecreateTimer = null;
          buildTrayMenu();
        }, 60);
        return;
      }

      if (trayRecreateTimer) {
        clearTimeout(trayRecreateTimer);
        trayRecreateTimer = null;
      }

      if (!tray || tray.isDestroyed()) {
        tray = createTrayInstance();
      }
      lastTrayShapeKey = shapeKey;

      const openAppItem: Electron.MenuItemConstructorOptions[] = isMinimizedInTray
        ? [{ label: 'Open Moto Buds Utility', click: () => focusMainWindow() }]
        : [];

      if (!isConnected) {
        const statusLabel = reg ? `${deviceLabel} — Disconnected` : 'No device registered';
        const contextMenu = Menu.buildFromTemplate([
          { label: statusLabel, enabled: false },
          { type: 'separator' },
          {
            label: 'Connect',
            enabled: Boolean(reg),
            click: () => {
              focusMainWindow();
              if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
                mainWindow.webContents.send('tray-action', 'connect');
              }
            },
          },
          { type: 'separator' },
          ...openAppItem,
          { label: 'Quit', click: () => { isQuitting = true; app.quit(); } },
        ]);
        tray.setContextMenu(contextMenu);
        return;
      }

      const b = trayData.battery;
      const parts = [
        `L: ${b.left ?? '--'}%`,
        `R: ${b.right ?? '--'}%`,
      ];
      if ((b.inCaseL || b.inCaseR) && b.case !== null) {
        parts.push(`Case: ${b.case}%`);
      }
      const batteryText = `${deviceLabel} — ${parts.join(' | ')}`;

      const ancMenuItems: Electron.MenuItemConstructorOptions[] = bothInEar
        ? [
            { label: 'Noise Cancellation', type: 'radio', checked: trayData.ancMode === 1, click: () => sendMotoCommand({ op: 'anc', mode: 1 }) },
            { label: 'Transparency', type: 'radio', checked: trayData.ancMode === 2, click: () => sendMotoCommand({ op: 'anc', mode: 2 }) },
            { label: 'Off', type: 'radio', checked: trayData.ancMode === 0, click: () => sendMotoCommand({ op: 'anc', mode: 0 }) },
          ]
        : [
            { label: 'Noise Control: Insert both earbuds', enabled: false },
          ];

      const contextMenu = Menu.buildFromTemplate([
        { label: batteryText, enabled: false },
        { type: 'separator' },
        ...ancMenuItems,
        { type: 'separator' },
        {
          label: 'Disconnect',
          click: () => {
            void killDaemon().then(() => {
              trayData = { ...trayData, connected: false };
              buildTrayMenu();
              if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
                mainWindow.webContents.send('tray-action', 'disconnect');
              }
            });
          },
        },
        ...openAppItem,
        { label: 'Quit', click: () => { isQuitting = true; app.quit(); } },
      ]);
      tray.setContextMenu(contextMenu);
    }
    refreshTrayMenu = buildTrayMenu;
    setTimeout(() => {
      if (!tray && !isQuitting) buildTrayMenu();
    }, 500);

    function sendMotoCommand(cmdObj: Record<string, unknown>) {
      if (pythonDaemon && !pythonDaemon.killed) {
        try {
          pythonDaemon.stdin.write(JSON.stringify(cmdObj) + '\n');
        } catch (err) {
          console.error('Failed to write command to daemon:', err);
        }
      }
    }

    ipcMain.handle('get-registered-device', () => getEffectiveRegisteredDevice());

    ipcMain.handle('register-device', (_event, device: RegisteredDevice | null) => {
      const saved = saveRegisteredDevice(device);
      buildTrayMenu();
      return { status: 'success', device: saved };
    });

    ipcMain.handle('list-bluetooth-devices', () => listBluetoothDevices());

    ipcMain.handle('connect-bluetooth-device', async (_event, mac: string) => {
      if (process.platform !== 'linux') {
        return { status: 'error', message: 'Bluetooth connection helper is only supported on Linux.' };
      }
      if (!/^([0-9A-F]{2}:){5}[0-9A-F]{2}$/i.test(mac)) {
        return { status: 'error', message: 'Invalid Bluetooth MAC address.' };
      }
      const normalizedMac = mac.toUpperCase();
      try {
        await execFileAsync('bluetoothctl', ['trust', normalizedMac], { timeout: 5000 }).catch(() => undefined);
        await execFileAsync('bluetoothctl', ['connect', normalizedMac], { timeout: 15000 });
        return { status: 'success' };
      } catch (err) {
        const msg = err instanceof Error ? err.message : String(err);
        console.error(`bluetoothctl connect ${normalizedMac} failed:`, msg);
        return {
          status: 'error',
          message: 'Could not connect over Bluetooth. Make sure your earbuds are powered on and out of the case, or connect them in OS Bluetooth settings first.',
        };
      }
    });

    ipcMain.handle('stop-daemon', async () => {
      await killDaemon();
      await killStrayDaemons();
      trayData = { ...trayData, connected: false };
      buildTrayMenu();
      return { status: 'success' };
    });

    ipcMain.handle('start-daemon', async () => {
      if (pythonDaemon && daemonConnected) {
        return { status: 'success', message: 'Daemon already running' };
      }
      if (inFlightStartPromise) {
        return inFlightStartPromise;
      }

      const buds = getEffectiveRegisteredDevice();
      if (!buds) {
        return {
          status: 'error',
          needsRegistration: true,
          message: 'No registered Moto Buds device found. Please pick a Bluetooth device to register its MAC address.',
        };
      }

      inFlightStartPromise = (async () => {
        // Kill any stale/failed daemon from a previous attempt before starting fresh.
        await killDaemon();
        await killStrayDaemons();

        if (process.platform === 'linux' && buds.mac !== '127.0.0.1') {
          await execFileAsync('bluetoothctl', ['trust', buds.mac], { timeout: 3000 }).catch(() => undefined);
        }

        const venvPython = path.join(process.env.APP_ROOT!, '.venv/bin/python');
        const pythonPath = app.isPackaged || !fs.existsSync(venvPython) ? 'python3' : venvPython;
        const scriptPath = app.isPackaged
          ? path.join(process.resourcesPath, 'backend/moto_control.py')
          : path.join(process.env.APP_ROOT!, 'backend/moto_control.py');
        const cwdPath = app.isPackaged ? process.resourcesPath : process.env.APP_ROOT!;

        return new Promise<{ status: 'success' | 'error'; message?: string }>((resolve) => {
          let settled = false;
          let hasConnected = false;
          intentionalStop = false;

          const twoDeviceFailureMessage =
            'Connection failed. You might be connected to two devices at once — please disconnect from your other device and try again.';

          const proc = spawn(pythonPath, [scriptPath, '--daemon', '--json', '--mac', buds.mac], { cwd: cwdPath });
          pythonDaemon = proc;

          const finish = (result: { status: 'success' | 'error'; message?: string }) => {
            if (settled) return;
            settled = true;
            clearTimeout(timeout);
            resolve(result);
          };

          const abortFailedStart = async (detail: string) => {
            console.error('Daemon startup failure:', detail);
            if (pythonDaemon === proc) {
              await killDaemon();
            }
            await killStrayDaemons();
            finish({ status: 'error', message: twoDeviceFailureMessage });
          };

          // Without this the Connect button could wait forever if the RFCOMM handshake hangs.
          const timeout = setTimeout(() => {
            void abortFailedStart(`Timed out connecting to ${buds.name} (${buds.mac}).`);
          }, 30000);

          proc.on('error', (err: Error) => {
            void abortFailedStart(`Failed to start Python backend: ${err.message}`);
          });

          let stdoutBuffer = '';
          proc.stdout.on('data', (data: Buffer) => {
            stdoutBuffer += data.toString();
            const lines = stdoutBuffer.split('\n');
            stdoutBuffer = lines.pop() ?? '';

            for (const rawLine of lines) {
              const line = rawLine.trim();
              if (!line) continue;
              try {
                const payload = JSON.parse(line) as { type?: string; status?: string; message?: string };
                if (payload.type === 'status' && payload.status === 'connected') {
                  hasConnected = true;
                  if (pythonDaemon === proc) daemonConnected = true;
                  trayData = { ...trayData, connected: true, deviceName: buds.name };
                  buildTrayMenu();
                  finish({ status: 'success' });
                } else if (payload.type === 'error' && !hasConnected) {
                  void abortFailedStart(payload.message ?? 'Unknown daemon startup error');
                  continue;
                }

                if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
                  mainWindow.webContents.send('moto-event', payload);
                }
              } catch {
                console.error('Failed to parse daemon output:', line);
              }
            }
          });

          proc.stderr.on('data', (data: Buffer) => {
            console.error('Daemon stderr:', data.toString());
          });

          proc.on('close', (code: number | null) => {
            console.log(`Python daemon exited with code ${code}`);
            if (pythonDaemon === proc) {
              pythonDaemon = null;
              daemonConnected = false;
              trayData = { ...trayData, connected: false };
              buildTrayMenu();
            }

            if (!hasConnected) {
              void abortFailedStart(`Python backend exited with code ${code} before connecting.`);
              return;
            }

            if (!intentionalStop && mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
              mainWindow.webContents.send('moto-event', { type: 'error', message: 'Connection lost. Device disconnected.' });
            }
          });
        });
      })();

      try {
        return await inFlightStartPromise;
      } finally {
        inFlightStartPromise = null;
      }
    });

    ipcMain.handle('moto-command', async (_event, cmdObj: Record<string, unknown>) => {
      if (!pythonDaemon || !daemonConnected) {
        return { status: 'error', message: 'Daemon is not running' };
      }

      try {
        pythonDaemon.stdin.write(JSON.stringify(cmdObj) + '\n');
        return { status: 'success' };
      } catch (err) {
        const message = err instanceof Error ? err.message : String(err);
        return { status: 'error', message };
      }
    });

    app.on('activate', () => {
      if (BrowserWindow.getAllWindows().length === 0) {
        createWindow();
      }
    });
  });

  app.on('before-quit', () => {
    isQuitting = true;
    intentionalStop = true;
    if (trayRecreateTimer) {
      clearTimeout(trayRecreateTimer);
      trayRecreateTimer = null;
    }
    if (pythonDaemon && !pythonDaemon.killed) {
      pythonDaemon.kill('SIGTERM');
    }
    pythonDaemon = null;
    daemonConnected = false;
  });

  app.on('window-all-closed', () => {
    if (process.platform !== 'darwin') {
      app.quit();
    }
  });
}
