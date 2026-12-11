import { create } from 'zustand';

export interface BatteryState {
  left: number | null;
  right: number | null;
  case: number | null;
  chargingL: boolean;
  chargingR: boolean;
  chargingCase: boolean;
  inCaseL: boolean;
  inCaseR: boolean;
}

export interface RegisteredDevice {
  mac: string;
  name: string;
}

export interface SetDevicePayload {
  modelId: string | null;
  name: string | null;
  features: number[];
  battery: BatteryState;
}

export interface PduPayload {
  opcode: number;
  payload: number[];
}

type WindowWithDeviceHelpers = Window & {
  sendOpcodeToDevice?: (opcode: number, payload: number[]) => Promise<void> | void;
};

export interface DeviceState {
  connected: boolean;
  modelId: string | null;
  name: string | null;
  features: number[];
  battery: BatteryState;
  ancMode: number;
  ancSubMode: number;
  eqState?: number;
  eqBands: number[];
  eqPreset: string;
  hiRes: boolean;
  gameMode: boolean;
  inEarFeatureEnabled: boolean;
  physicallyInEarL: boolean;
  physicallyInEarR: boolean;
  volBoost: boolean;
  fitTestRunning: boolean;
  fitTestResultL: number | null;
  fitTestResultR: number | null;
  fmdLeft: boolean;
  fmdRight: boolean;
  gestures: {
    left: Record<number, number>;
    right: Record<number, number>;
  };
  currentView: 'main' | 'sound' | 'gestures' | 'more' | 'fit-test' | 'ring-earbuds' | 'equalizer';
  reconnectStatus: 'idle' | 'dropping' | 'reconnecting' | 'success';
  minimizeToTray: boolean;
  autoConnect: boolean;
  registeredDevice: RegisteredDevice | null;
  isRegisteringDevice: boolean;

  // Actions
  setDevice: (data: SetDevicePayload) => void;
  setConnected: (status: boolean) => void;
  disconnect: () => void;
  setRegisteredDevice: (device: RegisteredDevice | null) => void;
  setIsRegisteringDevice: (open: boolean) => void;
  requestReregister: () => void;
  updateStateFromPdu: (pdu: PduPayload) => void;
  setAncMode: (mode: number, subMode: number) => void;
  setEqBands: (bands: number[]) => void;
  setEqPreset: (preset: string) => void;
  setGameMode: (enabled: boolean) => void;
  setHiRes: (enabled: boolean) => void;
  setInEarFeature: (enabled: boolean) => void;
  setVolBoost: (enabled: boolean) => void;
  setFmd: (left: boolean, right: boolean) => void;
  setGestureConfig: (earbud: number, gestureType: number, func: number) => void;
  setCurrentView: (view: 'main' | 'sound' | 'gestures' | 'more' | 'fit-test' | 'ring-earbuds' | 'equalizer') => void;
  setReconnectStatus: (status: 'idle' | 'dropping' | 'reconnecting' | 'success') => void;
  setMinimizeToTray: (enabled: boolean) => void;
  setAutoConnect: (enabled: boolean) => void;
}

export const useDeviceStore = create<DeviceState>((set, get) => ({
  connected: false,
  modelId: null,
  name: null,
  features: [],
  battery: { left: null, right: null, case: null, chargingL: false, chargingR: false, chargingCase: false, inCaseL: false, inCaseR: false },
  ancMode: 0,
  ancSubMode: 0,
  eqBands: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
  eqPreset: 'Custom EQ',
  hiRes: false,
  gameMode: false,
  inEarFeatureEnabled: false,
  physicallyInEarL: true,
  physicallyInEarR: true,
  volBoost: false,
  fitTestRunning: false,
  fitTestResultL: null,
  fitTestResultR: null,
  fmdLeft: false,
  fmdRight: false,
  gestures: { left: {}, right: {} },
  currentView: 'sound',
  reconnectStatus: 'idle',
  minimizeToTray: localStorage.getItem('minimizeToTray') === 'true',
  autoConnect: localStorage.getItem('autoConnect') === 'true',
  registeredDevice: null,
  isRegisteringDevice: false,

  setCurrentView: (view) => set({ currentView: view }),
  setReconnectStatus: (status) => set({ reconnectStatus: status }),
  setRegisteredDevice: (device) => set({ registeredDevice: device }),
  setIsRegisteringDevice: (open) => set({ isRegisteringDevice: open }),
  requestReregister: () => set({
    connected: false,
    modelId: null,
    name: null,
    features: [],
    currentView: 'sound',
    isRegisteringDevice: true,
  }),

  setDevice: (data) => set({
    modelId: data.modelId,
    name: data.name,
    features: data.features,
    battery: data.battery,
  }),

  setConnected: (status) => set({ connected: status }),

  disconnect: () => set({
    connected: false,
    modelId: null,
    name: null,
    features: [],
  }),

  updateStateFromPdu: (pdu) => set(() => {
    switch (pdu.opcode) {
      case 0: // Profile Version / Firmware Info
        try {
          const str = new TextDecoder().decode(new Uint8Array(pdu.payload));
          const match = str.match(/(XT\d{4}-\d)/);

          let nameStr = 'Moto Buds';
          if (str.toLowerCase().includes('moto buds bass')) nameStr = 'Moto Buds Bass';
          else if (str.toLowerCase().includes('moto buds+')) nameStr = 'Moto Buds+';

          if (match) {
            return { modelId: match[1], name: nameStr };
          } else if (nameStr !== 'Moto Buds') {
            return { name: nameStr };
          }
        } catch (err) {
          console.error('Failed to decode firmware info PDU:', err);
        }
        break;
      case 5: // Battery
      case 9: // Battery notification
      case 11: // Async Battery Notification
        if (pdu.payload.length >= 3) {
          const rawLeft = pdu.payload[0];
          const rawRight = pdu.payload[1];
          const rawCase = pdu.payload[2];

          const currentBattery = get().battery;
          return {
            battery: {
              ...currentBattery,
              left: (rawLeft & 0x7F) > 100 ? null : (rawLeft & 0x7F),
              right: (rawRight & 0x7F) > 100 ? null : (rawRight & 0x7F),
              case: (rawCase & 0x7F) > 100 ? null : (rawCase & 0x7F),
              chargingL: (rawLeft & 0x80) > 0,
              chargingR: (rawRight & 0x80) > 0,
              chargingCase: (rawCase & 0x80) > 0,
              inCaseL: (rawLeft & 0x80) > 0 ? true : currentBattery.inCaseL,
              inCaseR: (rawRight & 0x80) > 0 ? true : currentBattery.inCaseR,
            },
          };
        }
        break;
      case 512: // Read ANC mode
      case 516: // ANC changed notification
        if (pdu.payload.length >= 2) {
          return { ancMode: pdu.payload[0], ancSubMode: pdu.payload[1] };
        }
        break;
      case 768: // Read EQ
      case 770: // EQ changed
        if (pdu.payload.length >= 1) return { eqState: pdu.payload[0] };
        break;
      case 780:
      case 781: // Hi-Res
      case 785:
        if (pdu.payload.length >= 2) return { hiRes: pdu.payload[1] === 1 };
        else if (pdu.payload.length === 1) return { hiRes: pdu.payload[0] === 1 };
        break;
      case 782:
      case 786: // Game Mode
        if (pdu.payload.length >= 1) return { gameMode: pdu.payload[0] === 1 || pdu.payload[0] === 0x19 };
        break;
      case 787:
      case 789: // Volume Booster
        if (pdu.payload.length >= 1) return { volBoost: pdu.payload[0] === 1 || pdu.payload[0] === 0x1D };
        break;
      case 1026:
      case 1027: // Write response
        if (pdu.payload.length >= 1) return { inEarFeatureEnabled: pdu.payload[0] === 1 };
        break;
      case 1028:
        if (pdu.payload.length >= 2) {
          return {
            physicallyInEarL: pdu.payload[0] === 1,
            physicallyInEarR: pdu.payload[1] === 1,
          };
        }
        break;
      case 1036: // In-Case Status Notification
        if (pdu.payload.length >= 2) {
          const currentBattery = get().battery;
          return {
            battery: {
              ...currentBattery,
              inCaseL: pdu.payload[0] === 1,
              inCaseR: pdu.payload[1] === 1,
            },
          };
        }
        break;
      case 1024: // Fit Test Start/Stop
        if (pdu.payload.length >= 1) return { fitTestRunning: pdu.payload[0] === 1, fitTestResultL: null, fitTestResultR: null };
        break;
      case 1025: // Fit Test Result
        if (pdu.payload.length >= 2) return { fitTestResultL: pdu.payload[0], fitTestResultR: pdu.payload[1], fitTestRunning: false };
        break;
      case 1038: // FMD State Notification
        if (pdu.payload.length >= 2) return { fmdLeft: pdu.payload[0] === 1, fmdRight: pdu.payload[1] === 1 };
        break;
      case 256: // Get Toggle Configs
      case 261: // Toggle Configs Status Changed
        if (pdu.payload.length >= 16) {
          const newGestures = { left: {} as Record<number, number>, right: {} as Record<number, number> };
          for (let i = 0; i < 8; i += 2) {
            if (pdu.payload[i] !== 0) newGestures.left[pdu.payload[i]] = pdu.payload[i + 1];
          }
          for (let i = 8; i < 16; i += 2) {
            if (pdu.payload[i] !== 0) newGestures.right[pdu.payload[i]] = pdu.payload[i + 1];
          }
          return { gestures: newGestures };
        } else if (pdu.payload.length === 3) {
          const currentGestures = get().gestures;
          const earbud = pdu.payload[0];
          const gesture = pdu.payload[1];
          const func = pdu.payload[2];
          if (earbud === 0) {
            return { gestures: { ...currentGestures, left: { ...currentGestures.left, [gesture]: func } } };
          } else {
            return { gestures: { ...currentGestures, right: { ...currentGestures.right, [gesture]: func } } };
          }
        }
        break;
    }
    return {};
  }),

  setAncMode: (mode, subMode) => {
    const win = window as WindowWithDeviceHelpers;
    if (win.sendOpcodeToDevice) {
      void win.sendOpcodeToDevice(513, [mode, subMode]);
    }
  },

  setEqBands: (bands) => {
    set({ eqBands: bands });
    if (window.api?.motoCommand) {
      void window.api.motoCommand({ op: 'eq', bands });
    }
  },

  setEqPreset: (preset) => set({ eqPreset: preset }),

  setGameMode: (enabled) => {
    const win = window as WindowWithDeviceHelpers;
    if (win.sendOpcodeToDevice) {
      void win.sendOpcodeToDevice(783, [enabled ? 1 : 0]);
    }
  },

  setHiRes: (enabled) => {
    const win = window as WindowWithDeviceHelpers;
    if (win.sendOpcodeToDevice) {
      void win.sendOpcodeToDevice(781, [enabled ? 1 : 0]);
    }
  },

  setInEarFeature: (enabled) => {
    set({ inEarFeatureEnabled: enabled });
    const win = window as WindowWithDeviceHelpers;
    if (win.sendOpcodeToDevice) {
      void win.sendOpcodeToDevice(1027, [enabled ? 1 : 0]);
    }
  },

  setVolBoost: (enabled) => {
    const win = window as WindowWithDeviceHelpers;
    if (win.sendOpcodeToDevice) {
      void win.sendOpcodeToDevice(788, [enabled ? 1 : 0]);
    }
  },

  setFmd: (left, right) => {
    set({ fmdLeft: left, fmdRight: right });
    if (window.api?.motoCommand) {
      void window.api.motoCommand({ op: 'fmd', left: left ? 1 : 0, right: right ? 1 : 0 });
    }
  },

  setGestureConfig: (earbud, gestureType, func) => {
    if (window.api?.motoCommand) {
      void window.api.motoCommand({ op: 'gesture', earbud, gesture: gestureType, func });
    }
  },

  setMinimizeToTray: (enabled) => {
    localStorage.setItem('minimizeToTray', enabled ? 'true' : 'false');
    set({ minimizeToTray: enabled });
    if (window.api?.setMinimizeToTray) {
      window.api.setMinimizeToTray(enabled);
    }
  },

  setAutoConnect: (enabled) => {
    localStorage.setItem('autoConnect', enabled ? 'true' : 'false');
    set({ autoConnect: enabled });
  },
}));

useDeviceStore.subscribe((state, prevState) => {
  if (
    state.connected !== prevState.connected
    || state.registeredDevice !== prevState.registeredDevice
    || state.battery !== prevState.battery
    || state.ancMode !== prevState.ancMode
    || state.physicallyInEarL !== prevState.physicallyInEarL
    || state.physicallyInEarR !== prevState.physicallyInEarR
    || state.name !== prevState.name
  ) {
    const deviceLabel = state.name || state.registeredDevice?.name || 'Moto Buds';
    if (window.api?.updateTrayTooltip) {
      if (!state.connected) {
        window.api.updateTrayTooltip(`${deviceLabel} — Disconnected`);
      } else {
        let tooltip = deviceLabel;
        const b = state.battery;
        const parts = [
          `L: ${b.left ?? '--'}%`,
          `R: ${b.right ?? '--'}%`,
        ];
        if ((b.inCaseL || b.inCaseR) && b.case !== null) {
          parts.push(`Case: ${b.case}%`);
        }
        tooltip += '\n' + parts.join(' | ');
        window.api.updateTrayTooltip(tooltip);
      }
    }

    if (window.api?.updateTrayMenu) {
      window.api.updateTrayMenu({
        connected: state.connected,
        deviceName: deviceLabel,
        battery: state.battery,
        ancMode: state.ancMode,
        inEarL: state.physicallyInEarL,
        inEarR: state.physicallyInEarR,
      });
    }
  }
});
