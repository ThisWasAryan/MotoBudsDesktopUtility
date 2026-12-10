import { app, BrowserWindow, ipcMain, Tray, Menu } from 'electron';
import path from 'path';
import fs from 'fs';
import { fileURLToPath } from 'url';
import { spawn, execFile } from 'child_process';
import { promisify } from 'util';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const execFileAsync = promisify(execFile);

process.env.APP_ROOT = path.join(__dirname, '..');

// Finds the paired Moto Buds in the OS, so no MAC needs to be hard-coded.
// MOTO_BUDS_MAC overrides detection for unusual setups.
async function detectBuds(): Promise<{ mac: string; name: string } | null> {
  const override = process.env.MOTO_BUDS_MAC?.trim();
  if (override) return { mac: override, name: 'Moto Buds (MOTO_BUDS_MAC)' };
  if (process.platform !== 'linux') return null;

  try {
    const { stdout } = await execFileAsync('bluetoothctl', ['devices', 'Connected'], { timeout: 5000 });
    for (const line of stdout.split('\n')) {
      const match = line.match(/^Device ([0-9A-F:]{17})\s+(.+)$/i);
      if (match && /moto/i.test(match[2])) return { mac: match[1].toUpperCase(), name: match[2].trim() };
    }
  } catch (e) {
    console.error('bluetoothctl device detection failed', e);
  }
  return null;
}

let mainWindow: BrowserWindow | null = null;
let tray: Tray | null = null;
let minimizeToTray = false;
let isQuitting = false;
let trayData = { battery: { left: null, right: null, case: null, inCaseL: false, inCaseR: false }, ancMode: 0, inEarL: false, inEarR: false };
let pythonDaemon: any = null;

// A second instance would spawn a second daemon and fight over the RFCOMM port.
if (!app.requestSingleInstanceLock()) {
  app.quit();
} else {
  app.on('second-instance', () => {
    mainWindow?.show();
    mainWindow?.focus();
  });
}

function createWindow() {
  mainWindow = new BrowserWindow({
    width: 1250,
    height: 950,
    titleBarStyle: 'hiddenInset',
    backgroundColor: '#0F0F11',
    show: false,
    webPreferences: {
      preload: path.join(__dirname, 'preload.mjs'),
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: false,
    },
  });

  if (process.env.VITE_DEV_SERVER_URL) {
    mainWindow.webContents.on('console-message', (event) => {
      console.log(`[Renderer Console] ${event.message} (line ${event.lineNumber} in ${event.sourceId})`);
    });
  }

  mainWindow.on('ready-to-show', () => {
    mainWindow?.show();
  });

  mainWindow.on('close', (event) => {
    if (minimizeToTray && !isQuitting) {
      event.preventDefault();
      mainWindow?.hide();
    }
  });

  if (process.env.VITE_DEV_SERVER_URL) {
    mainWindow.loadURL(process.env.VITE_DEV_SERVER_URL);
  } else {
    mainWindow.loadFile(path.join(process.env.APP_ROOT, 'dist/index.html'));
  }
}

app.whenReady().then(() => {
  createWindow();

  ipcMain.on('set-minimize-to-tray', (event, enabled) => {
    minimizeToTray = enabled;
  });

  ipcMain.on('update-tray-tooltip', (event, text) => {
    if (tray) tray.setToolTip(text);
  });

  ipcMain.on('update-tray-menu', (event, data) => {
    trayData = data;
    buildTrayMenu();
  });

  function buildTrayMenu() {
    if (!tray) return;

    const b = trayData.battery;
    const parts = [
      `L: ${b.left ?? '--'}%`,
      `R: ${b.right ?? '--'}%`
    ];
    if ((b.inCaseL || b.inCaseR) && b.case !== null) {
      parts.push(`Case: ${b.case}%`);
    }
    let batteryText = parts.join(' | ');

    const ancMode = trayData.ancMode;
    const contextMenu = Menu.buildFromTemplate([
      { label: batteryText, enabled: false },
      { type: 'separator' },
      { label: 'Noise Cancellation', type: 'radio', checked: ancMode === 1, click: () => sendMotoCommand({ op: 'anc', mode: 1 }) },
      { label: 'Transparency', type: 'radio', checked: ancMode === 2, click: () => sendMotoCommand({ op: 'anc', mode: 2 }) },
      { label: 'Off', type: 'radio', checked: ancMode === 0, click: () => sendMotoCommand({ op: 'anc', mode: 0 }) },
      { type: 'separator' },
      { label: 'Open Moto Buds Utility', click: () => mainWindow?.show() },
      { label: 'Quit', click: () => { isQuitting = true; app.quit(); } }
    ]);
    tray.setContextMenu(contextMenu);
  }

  const iconPath = app.isPackaged ? path.join(process.resourcesPath, 'build/icon.png') : path.join(process.env.APP_ROOT!, 'build/icon.png');
  tray = new Tray(iconPath);
  tray.setToolTip('Moto Buds');
  buildTrayMenu();

  tray.on('click', () => {
    if (mainWindow?.isVisible()) {
      mainWindow.hide();
    } else {
      mainWindow?.show();
    }
  });

  function sendMotoCommand(cmdObj: any) {
    if (pythonDaemon) {
       try {
          pythonDaemon.stdin.write(JSON.stringify(cmdObj) + '\n');
       } catch (e) {}
    }
  }

  ipcMain.handle('detect-device', () => detectBuds());

  ipcMain.handle('start-daemon', async () => {
    if (pythonDaemon) return { status: 'success', message: 'Daemon already running' };

    const buds = await detectBuds();
    if (!buds) {
      return {
        status: 'error',
        message: 'No paired Moto Buds found. Pair them in your Bluetooth settings and make sure they are connected, then try again.'
      };
    }

    // Trusting the device keeps BlueZ from dropping the SPP link on resume.
    if (process.platform === 'linux' && buds.mac !== '127.0.0.1') {
      spawn('bluetoothctl', ['trust', buds.mac], { stdio: 'ignore' });
    }

    const venvPython = path.join(process.env.APP_ROOT!, '.venv/bin/python');
    const pythonPath = app.isPackaged || !fs.existsSync(venvPython) ? 'python3' : venvPython;
    const scriptPath = app.isPackaged ? path.join(process.resourcesPath, 'backend/moto_control.py') : path.join(process.env.APP_ROOT!, 'backend/moto_control.py');
    const cwdPath = app.isPackaged ? process.resourcesPath : process.env.APP_ROOT;

    return new Promise((resolve) => {
      let settled = false;
      const finish = (result: any) => {
        if (settled) return;
        settled = true;
        clearTimeout(timeout);
        resolve(result);
      };

      // Without this the Connect button spins forever when the daemon cannot start.
      const timeout = setTimeout(() => {
        finish({ status: 'error', message: `Timed out connecting to ${buds.name} (${buds.mac}).` });
        pythonDaemon?.kill();
      }, 30000);

      pythonDaemon = spawn(pythonPath, [scriptPath, '--daemon', '--json', '--mac', buds.mac], { cwd: cwdPath });

      pythonDaemon.on('error', (err: Error) => {
        finish({ status: 'error', message: `Failed to start Python backend: ${err.message}` });
        pythonDaemon = null;
      });

      pythonDaemon.stdout.on('data', (data: Buffer) => {
         const str = data.toString();
         const lines = str.split('\n').filter(l => l.trim().length > 0);
         for (const line of lines) {
            try {
               const payload = JSON.parse(line);
               if (payload.type === 'status' && payload.status === 'connected') {
                  finish({ status: 'success' });
               } else if (payload.type === 'error') {
                  console.error('Python daemon error:', payload.message);
                  finish({ status: 'error', message: payload.message });
               }
               
               // Route all events to frontend (including status and errors for reconnect logic)
               if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
                  mainWindow.webContents.send('moto-event', payload);
               }
            } catch (e) {
               console.error("Failed to parse daemon output:", line);
            }
         }
      });
      
      pythonDaemon.stderr.on('data', (data: Buffer) => {
         console.error('Daemon stderr:', data.toString());
      });
      
      pythonDaemon.on('close', (code: number) => {
         console.log(`Python daemon exited with code ${code}`);
         pythonDaemon = null;
         finish({ status: 'error', message: 'Python backend exited before connecting.' });
         if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
            mainWindow.webContents.send('moto-event', { type: 'error', message: 'Connection lost. Device disconnected.' });
         }
      });
    });
  });

  // IPC Handler for Moto Commands (now just routing to the daemon stdin)
  ipcMain.handle('moto-command', async (event, cmdObj: any) => {
    return new Promise((resolve) => {
      if (!pythonDaemon) {
         resolve({ status: 'error', message: 'Daemon is not running' });
         return;
      }
      
      try {
         // Write the command to the Python daemon's stdin
         pythonDaemon.stdin.write(JSON.stringify(cmdObj) + '\n');
         // We resolve immediately. The UI updates asynchronously when the daemon emits a moto-event
         resolve({ status: 'success' });
      } catch (e: any) {
         resolve({ status: 'error', message: e.message });
      }
    });
  });

  app.on('activate', () => {
    if (BrowserWindow.getAllWindows().length === 0) {
      createWindow();
    }
  });
});

app.on('before-quit', () => {
  isQuitting = true;
  pythonDaemon?.kill();
  pythonDaemon = null;
});

app.on('window-all-closed', () => {
  if (process.platform !== 'darwin') {
    app.quit();
  }
});
