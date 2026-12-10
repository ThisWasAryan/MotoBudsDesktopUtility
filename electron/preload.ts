import { contextBridge, ipcRenderer } from 'electron';

contextBridge.exposeInMainWorld('api', {
  // Python backend bridge
  motoCommand: (cmdObj: any) => ipcRenderer.invoke('moto-command', cmdObj),
  startDaemon: () => ipcRenderer.invoke('start-daemon'),
  detectDevice: () => ipcRenderer.invoke('detect-device'),
  onMotoEvent: (callback: (event: any, payload: any) => void) => {
    ipcRenderer.on('moto-event', callback);
  },
  removeMotoEventListener: (callback: (event: any, payload: any) => void) => {
    ipcRenderer.removeListener('moto-event', callback);
  },

  // Tray Integration
  setMinimizeToTray: (enabled: boolean) => ipcRenderer.send('set-minimize-to-tray', enabled),
  updateTrayTooltip: (text: string) => ipcRenderer.send('update-tray-tooltip', text),
  updateTrayMenu: (data: any) => ipcRenderer.send('update-tray-menu', data),
});
