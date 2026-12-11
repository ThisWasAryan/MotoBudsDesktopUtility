import { contextBridge, ipcRenderer } from 'electron';

export interface RegisteredDevice {
  mac: string;
  name: string;
}

export interface BluetoothDeviceInfo {
  mac: string;
  name: string;
  connected: boolean;
}

contextBridge.exposeInMainWorld('api', {
  // Python backend bridge
  motoCommand: (cmdObj: Record<string, unknown>) => ipcRenderer.invoke('moto-command', cmdObj),
  startDaemon: () => ipcRenderer.invoke('start-daemon'),
  stopDaemon: () => ipcRenderer.invoke('stop-daemon'),
  getRegisteredDevice: () => ipcRenderer.invoke('get-registered-device'),
  registerDevice: (device: RegisteredDevice | null) => ipcRenderer.invoke('register-device', device),
  listBluetoothDevices: () => ipcRenderer.invoke('list-bluetooth-devices'),
  connectBluetoothDevice: (mac: string) => ipcRenderer.invoke('connect-bluetooth-device', mac),
  onMotoEvent: (callback: (event: Electron.IpcRendererEvent, payload: Record<string, unknown>) => void) => {
    ipcRenderer.on('moto-event', callback);
  },
  removeMotoEventListener: (callback: (event: Electron.IpcRendererEvent, payload: Record<string, unknown>) => void) => {
    ipcRenderer.removeListener('moto-event', callback);
  },

  // Tray Integration
  setMinimizeToTray: (enabled: boolean) => ipcRenderer.send('set-minimize-to-tray', enabled),
  updateTrayTooltip: (text: string) => ipcRenderer.send('update-tray-tooltip', text),
  updateTrayMenu: (data: Record<string, unknown>) => ipcRenderer.send('update-tray-menu', data),
  onTrayAction: (callback: (event: Electron.IpcRendererEvent, action: 'connect' | 'disconnect') => void) => {
    ipcRenderer.on('tray-action', callback);
  },
  removeTrayActionListener: (callback: (event: Electron.IpcRendererEvent, action: 'connect' | 'disconnect') => void) => {
    ipcRenderer.removeListener('tray-action', callback);
  },
});
