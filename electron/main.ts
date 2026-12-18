import { app, BrowserWindow, ipcMain, Tray, Menu, shell } from 'electron';
import path from 'path';
import fs from 'fs';
import { fileURLToPath } from 'url';
import { execFile, spawn } from 'child_process';
import { promisify } from 'util';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const execFileAsync = promisify(execFile);

interface BluetoothDeviceInfo {
  mac: string;
  name: string;
  paired: boolean;
}

interface RegisteredBluetoothDevice {
  mac: string;
  name: string;
  serviceUuid?: string;
}

function getRegisteredDevicePath() {
  return path.join(app.getPath('userData'), 'registered-device.json');
}

function getRegisteredDevice(): RegisteredBluetoothDevice | null {
  try {
    const configPath = getRegisteredDevicePath();
    if (!fs.existsSync(configPath)) return null;
    const parsed = JSON.parse(fs.readFileSync(configPath, 'utf8')) as Partial<RegisteredBluetoothDevice>;
    if (typeof parsed.mac === 'string' && /^([0-9A-F]{2}:){5}[0-9A-F]{2}$/i.test(parsed.mac)) {
      return {
        mac: parsed.mac.toUpperCase(),
        name: typeof parsed.name === 'string' && parsed.name.trim() ? parsed.name.trim() : 'Moto Buds',
        serviceUuid: typeof parsed.serviceUuid === 'string' && /^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/i.test(parsed.serviceUuid)
          ? parsed.serviceUuid.toLowerCase()
          : undefined,
      };
    }
  } catch (error) {
    console.error('Failed to load registered Bluetooth device:', error);
  }
  return null;
}

function saveRegisteredDevice(device: RegisteredBluetoothDevice): RegisteredBluetoothDevice {
  const normalized: RegisteredBluetoothDevice = {
    mac: device.mac.toUpperCase(),
    name: device.name.trim() || 'Moto Buds',
    ...(device.serviceUuid ? { serviceUuid: device.serviceUuid.toLowerCase() } : {}),
  };
  const configPath = getRegisteredDevicePath();
  fs.mkdirSync(path.dirname(configPath), { recursive: true });
  fs.writeFileSync(configPath, JSON.stringify(normalized, null, 2), 'utf8');
  return normalized;
}

async function listBluetoothDevices(): Promise<BluetoothDeviceInfo[]> {
  if (process.platform !== 'win32') return [];

  const script = String.raw`
$ErrorActionPreference = 'SilentlyContinue'
$items = @(Get-PnpDevice -Class Bluetooth | Where-Object { $_.FriendlyName -and $_.InstanceId -match '(?i)^BTHENUM\\' })
$results = foreach ($device in $items) {
  if ($device.FriendlyName -notmatch '(?i)moto|motorola|buds') { continue }
  $address = $null
  if ($device.InstanceId -match '(?i)BLUETOOTHDEVICE_([0-9A-F]{12})$') {
    $address = $Matches[1].ToUpperInvariant()
  } elseif ($device.InstanceId -match '(?i)DEV_([0-9A-F]{12})') {
    $address = $Matches[1].ToUpperInvariant()
  }
  if (-not $address) {
    $property = Get-PnpDeviceProperty -InstanceId $device.InstanceId -KeyName 'DEVPKEY_Bluetooth_DeviceAddress' -ErrorAction SilentlyContinue
    $rawAddress = [string]$property.Data
    if ($rawAddress -match '^[0-9A-F]{12}$') { $address = $rawAddress.ToUpperInvariant() }
  }
  if ($address) {
    $mac = @($address.Substring(0,2), $address.Substring(2,2), $address.Substring(4,2), $address.Substring(6,2), $address.Substring(8,2), $address.Substring(10,2)) -join ':'
    [PSCustomObject]@{ mac = $mac; name = $device.FriendlyName.Trim(); paired = $true }
  }
}
ConvertTo-Json -InputObject @($results) -Compress
`;

  const { stdout } = await execFileAsync('powershell.exe', [
    '-NoLogo', '-NoProfile', '-NonInteractive', '-Command', script,
  ], { timeout: 12000, maxBuffer: 1024 * 1024, windowsHide: true });
  const parsed = JSON.parse(stdout.trim() || '[]') as BluetoothDeviceInfo | BluetoothDeviceInfo[];
  const devices = Array.isArray(parsed) ? parsed : [parsed];
  const uniqueDevices = new Map<string, BluetoothDeviceInfo>();
  for (const device of devices) {
    if (/^([0-9A-F]{2}:){5}[0-9A-F]{2}$/i.test(device.mac) && device.name) {
      uniqueDevices.set(device.mac.toUpperCase(), {
        mac: device.mac.toUpperCase(),
        name: device.name,
        paired: Boolean(device.paired),
      });
    }
  }
  return [...uniqueDevices.values()].sort((left, right) => left.name.localeCompare(right.name));
}

process.env.APP_ROOT = path.join(__dirname, '..');
process.env.VITE_PUBLIC = process.env.VITE_DEV_SERVER_URL 
  ? path.join(process.env.APP_ROOT, 'public') 
  : path.join(process.env.APP_ROOT, 'dist');

let mainWindow: BrowserWindow | null = null;
let tray: Tray | null = null;
let minimizeToTray = false;
let isQuitting = false;
let trayData = { battery: { left: null, right: null, case: null, inCaseL: false, inCaseR: false }, ancMode: 0, ancSubMode: 0, inEarL: false, inEarR: false };
let pythonDaemon: any = null;


app.commandLine.appendSwitch('enable-web-bluetooth', 'true');
app.commandLine.appendSwitch('enable-experimental-web-platform-features', 'true');

function createWindow() {
  mainWindow = new BrowserWindow({
    width: 1250,
    height: 950,
    useContentSize: true,
    titleBarStyle: 'hiddenInset',
    backgroundColor: '#0F0F11',
    show: false,
    webPreferences: {
      preload: path.join(__dirname, 'preload.mjs'),
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: false,
      experimentalFeatures: true,
    },
  });

  mainWindow.webContents.on('console-message', (event, level, message, line, sourceId) => {
    console.log(`[Renderer Console] ${message} (line ${line} in ${sourceId})`);
  });

  mainWindow.on('ready-to-show', () => {
    if (process.platform === 'win32') {
       mainWindow?.webContents.setZoomLevel(-1);
    }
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
  if (process.platform === 'win32') {
    app.setAppUserModelId('com.thiswasaryan.motobuds');
  }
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
    const ancSubMode = trayData.ancSubMode;
    const contextMenu = Menu.buildFromTemplate([
      { label: batteryText, enabled: false },
      { type: 'separator' },
      { label: 'Adaptive', type: 'radio', checked: ancMode === 1 && ancSubMode === 1, click: () => sendMotoCommand({ op: 'anc', mode: 1, subMode: 1 }) },
      { label: 'Noise Cancellation', type: 'radio', checked: ancMode === 1 && ancSubMode === 3, click: () => sendMotoCommand({ op: 'anc', mode: 1, subMode: 3 }) },
      { label: 'Transparency', type: 'radio', checked: ancMode === 2, click: () => sendMotoCommand({ op: 'anc', mode: 2, subMode: 0 }) },
      { label: 'Off', type: 'radio', checked: ancMode === 0, click: () => sendMotoCommand({ op: 'anc', mode: 0, subMode: 0 }) },
      { type: 'separator' },
      { label: 'Open MotoBudsController', click: () => mainWindow?.show() },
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


  ipcMain.handle('get-registered-device', () => getRegisteredDevice());

  ipcMain.handle('register-device', (_event, device: RegisteredBluetoothDevice) => {
    if (!device || typeof device.mac !== 'string' || !/^([0-9A-F]{2}:){5}[0-9A-F]{2}$/i.test(device.mac)) {
      return { status: 'error', message: 'Enter a valid Bluetooth MAC address.' };
    }
    if (device.serviceUuid && !/^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/i.test(device.serviceUuid)) {
      return { status: 'error', message: 'Invalid Bluetooth service UUID.' };
    }
    return { status: 'success', device: saveRegisteredDevice(device) };
  });

  ipcMain.handle('list-bluetooth-devices', async () => {
    try {
      return { status: 'success', devices: await listBluetoothDevices() };
    } catch (error) {
      const message = error instanceof Error ? error.message : String(error);
      console.error('Failed to list paired Moto Buds:', message);
      return { status: 'error', message: 'Could not read paired Bluetooth devices. Pair your earbuds in Windows Bluetooth settings, then refresh.' };
    }
  });

  ipcMain.handle('open-bluetooth-settings', async () => {
    if (process.platform !== 'win32') return { status: 'error', message: 'Bluetooth settings shortcut is only available on Windows.' };
    await shell.openExternal('ms-settings:bluetooth');
    return { status: 'success' };
  });

  ipcMain.handle('start-daemon', async (_event, requestedDevice?: RegisteredBluetoothDevice) => {
    return new Promise((resolve) => {
      if (pythonDaemon) {
        resolve({ status: 'success', message: 'Daemon already running' });
        return;
      }

      const storedDevice = getRegisteredDevice();
      const requestedMac = typeof requestedDevice?.mac === 'string' ? requestedDevice.mac.trim().toUpperCase() : '';
      const selectedDevice = requestedMac
        ? {
          mac: requestedMac,
          name: requestedDevice?.name || 'Moto Buds',
          serviceUuid: requestedDevice?.serviceUuid || (storedDevice?.mac === requestedMac ? storedDevice.serviceUuid : undefined),
        }
        : storedDevice;
      if (!selectedDevice || !/^([0-9A-F]{2}:){5}[0-9A-F]{2}$/i.test(selectedDevice.mac)) {
        resolve({ status: 'error', message: 'Select your paired Moto Buds device before connecting.' });
        return;
      }
      if (selectedDevice.serviceUuid && !/^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/i.test(selectedDevice.serviceUuid)) {
        resolve({ status: 'error', message: 'Invalid Bluetooth service UUID for this device.' });
        return;
      }
      const registeredDevice = saveRegisteredDevice(selectedDevice);
      
      const isWin = process.platform === 'win32';
      const bundledPythonDir = app.isPackaged 
        ? path.join(process.resourcesPath, 'backend', 'win-python') 
        : path.join(process.env.APP_ROOT!, 'backend', 'win-python');
      const developmentPython = path.join(process.env.APP_ROOT!, isWin ? 'backend\\win-python\\python.exe' : '.venv/bin/python');
      
      const pythonPath = app.isPackaged 
        ? (isWin ? path.join(bundledPythonDir, 'python.exe') : 'python3')
        : (isWin
          ? (fs.existsSync(developmentPython) ? developmentPython : 'python')
          : (fs.existsSync(developmentPython) ? developmentPython : 'python3'));
      
      const scriptPath = app.isPackaged ? path.join(process.resourcesPath, 'backend/moto_control.py') : path.join(process.env.APP_ROOT!, 'backend/moto_control.py');
      const cwdPath = app.isPackaged ? process.resourcesPath : process.env.APP_ROOT;
      
      const args = [scriptPath, '--daemon', '--json', '--mac', registeredDevice.mac];
      if (registeredDevice.serviceUuid) args.push('--service-uuid', registeredDevice.serviceUuid);

      if (process.platform === 'linux') {
        void execFileAsync('bluetoothctl', ['trust', registeredDevice.mac], { timeout: 5000 }).catch((error) => {
          console.warn('Could not trust the selected Bluetooth device:', error);
        });
      }

      pythonDaemon = spawn(pythonPath, args, { cwd: cwdPath });
      let settled = false;
      const resolveOnce = (result: { status: string; message?: string }) => {
        if (settled) return;
        settled = true;
        resolve(result);
      };
      
      pythonDaemon.stdout.on('data', (data: Buffer) => {
         const str = data.toString();
         const lines = str.split('\n').filter(l => l.trim().length > 0);
         for (const line of lines) {
            try {
               const payload = JSON.parse(line);
               // If it's the initial connection status, resolve the promise
               if (payload.type === 'status' && payload.status === 'connected') {
                  resolveOnce({ status: 'success' });
               } else if (payload.type === 'error') {
                  console.error('Python daemon error:', payload.message);
                  resolveOnce({ status: 'error', message: payload.message });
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

      pythonDaemon.on('error', (error: Error) => {
         console.error('Failed to start Python daemon:', error);
         pythonDaemon = null;
         resolveOnce({ status: 'error', message: error.message });
      });
      
      pythonDaemon.on('close', (code: number) => {
         console.log(`Python daemon exited with code ${code}`);
         pythonDaemon = null;
         resolveOnce({ status: 'error', message: `Bluetooth connection ended before startup completed (exit ${code}).` });
         if (mainWindow && !mainWindow.isDestroyed() && mainWindow.webContents) {
            mainWindow.webContents.send('moto-event', { type: 'error', message: 'Connection lost. Device disconnected.' });
         }
      });
    });
  });

  ipcMain.handle('stop-daemon', async () => {
    const daemon = pythonDaemon;
    if (!daemon) return { status: 'success' };
    pythonDaemon = null;
    await new Promise<void>((resolve) => {
      const timeout = setTimeout(resolve, 1500);
      daemon.once('close', () => {
        clearTimeout(timeout);
        resolve();
      });
      daemon.kill();
    });
    return { status: 'success' };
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
});

app.on('window-all-closed', () => {
  // Kill daemon if running
  try {
     if (pythonDaemon) {
         pythonDaemon.kill();
     }
  } catch(e) {}
  
  if (process.platform !== 'darwin') {
    app.quit();
  }
});
