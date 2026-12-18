import { create } from 'zustand';
import { findBudsModelProfile, getBudsModelDisplayName } from '../deviceModels';

export function formatRelativeAge(updatedAt: number, now: number): string {
  const diffMin = Math.max(0, Math.floor((now - updatedAt) / 60000));
  if (diffMin < 1) return 'just now';
  if (diffMin < 60) return `${diffMin}m ago`;
  const diffHours = Math.floor(diffMin / 60);
  if (diffHours < 24) return `${diffHours}h ago`;
  return `${Math.floor(diffHours / 24)}d ago`;
}

export function getBatteryClass(level: number | null): string {
  if (level === null) return '';
  if (level < 10) return 'danger-extreme';
  if (level < 20) return 'danger';
  if (level < 80) return 'warning';
  return 'healthy';
}

export const EQ_PRESETS: Record<string, number[]> = {
  'Flat': [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
  'Bass Boost': [3.0, 2.5, 1.5, 0.5, 0, 0, 0, 0, 0, 0],
  'Brilliant Treble': [0, 0, 0, 0, 0, 0, 0.5, 1.5, 2.5, 3.0],
  'Classical': [1.5, 1.0, 0.5, 0, -0.5, 0, 0.5, 1.0, 1.5, 2.0],
  'Electronic': [2.5, 2.0, 1.0, 0, -1.0, 0, 1.0, 2.0, 2.5, 3.0],
  'Acoustic': [1.0, 1.5, 0.5, 0, 0, 0.5, 1.0, 1.5, 1.0, 0.5],
  'Vocal': [-1.0, -0.5, 0, 1.0, 2.0, 2.5, 2.0, 1.0, 0, -1.0],
};

export const GESTURE_ACTION_LABELS: Record<number, string> = {
  0: 'None',
  1: 'Play / Pause',
  2: 'Previous Track',
  3: 'Next Track',
  4: 'Voice Assistant',
  10: 'Noise Control',
};

export interface LastCaseBattery {
  level: number;
  charging: boolean;
  updatedAt: number;
}

const LAST_CASE_BATTERY_KEY = 'lastCaseBattery';

function loadLastCaseBattery(): LastCaseBattery | null {
  try {
    const raw = localStorage.getItem(LAST_CASE_BATTERY_KEY);
    if (!raw) return null;
    const parsed = JSON.parse(raw) as Partial<LastCaseBattery>;
    if (
      typeof parsed.level === 'number'
      && parsed.level >= 0
      && parsed.level <= 100
      && typeof parsed.updatedAt === 'number'
      && Number.isFinite(parsed.updatedAt)
    ) {
      return {
        level: Math.round(parsed.level),
        charging: Boolean(parsed.charging),
        updatedAt: parsed.updatedAt,
      };
    }
  } catch {
    // Ignore corrupt localStorage data.
  }
  return null;
}

function saveLastCaseBattery(entry: LastCaseBattery): void {
  try {
    localStorage.setItem(LAST_CASE_BATTERY_KEY, JSON.stringify(entry));
  } catch {
    // Ignore storage quota errors.
  }
}

function matchEqPresetName(bands: number[]): string {
  for (const [name, presetBands] of Object.entries(EQ_PRESETS)) {
    const matches = presetBands.every((val, idx) => Math.abs((bands[idx] ?? 0) - val) <= 0.15);
    if (matches) return name;
  }
  return 'Custom EQ';
}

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
  serviceUuid?: string;
}

export interface SetDevicePayload {
  modelId: string | null;
  name: string | null;
  features: number[];
  supportedGestureTypes: number[];
  battery: BatteryState;
}

export interface PduPayload {
  opcode: number;
  payload: number[];
}

type WindowWithDeviceHelpers = Window & {
  sendOpcodeToDevice?: (opcode: number, payload: number[]) => Promise<void> | void;
};

export type AppView = 'main' | 'sound' | 'gestures' | 'more' | 'fit-test' | 'ring-earbuds' | 'equalizer' | 'device-info';

export interface DevLogEntry {
  id: number;
  time: string;
  text: string;
}

export interface DeviceState {
  connected: boolean;
  modelId: string | null;
  name: string | null;
  firmwareInfo: string;
  hardwareInfoRaw: string;
  features: number[];
  supportedGestureTypes: number[];
  battery: BatteryState;
  lastCaseBattery: LastCaseBattery | null;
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
  bassEnhancement: boolean;
  caseRecording: boolean;
  autoVolume: boolean;
  dangerDetection: boolean;
  dualConnection: boolean;
  leAudio: boolean;
  leakageCompensation: boolean;
  maxVolumeProtection: boolean;
  voiceBoost: boolean;
  conversationAwareness: boolean;
  spatialAudioMode: number;
  fitTestRunning: boolean;
  fitTestResultL: number | null;
  fitTestResultR: number | null;
  fmdLeft: boolean;
  fmdRight: boolean;
  gestures: {
    left: Record<number, number>;
    right: Record<number, number>;
  };
  currentView: AppView;
  viewHistory: AppView[];
  navDirection: 1 | -1;
  reconnectStatus: 'idle' | 'dropping' | 'reconnecting' | 'success';
  minimizeToTray: boolean;
  autoConnect: boolean;
  developerMode: boolean;
  devLogs: DevLogEntry[];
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
  setFeatureConfig: (configType: number, value: number) => void;
  setCurrentView: (view: AppView) => void;
  goBack: () => void;
  setReconnectStatus: (status: 'idle' | 'dropping' | 'reconnecting' | 'success') => void;
  setMinimizeToTray: (enabled: boolean) => void;
  setAutoConnect: (enabled: boolean) => void;
  setDeveloperMode: (enabled: boolean) => void;
  addDevLog: (text: string) => void;
  clearDevLogs: () => void;
}

export const useDeviceStore = create<DeviceState>((set, get) => ({
  connected: false,
  modelId: null,
  name: null,
  firmwareInfo: '',
  hardwareInfoRaw: '',
  features: [],
  supportedGestureTypes: [],
  battery: { left: null, right: null, case: null, chargingL: false, chargingR: false, chargingCase: false, inCaseL: false, inCaseR: false },
  lastCaseBattery: loadLastCaseBattery(),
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
  bassEnhancement: false,
  caseRecording: false,
  autoVolume: false,
  dangerDetection: false,
  dualConnection: false,
  leAudio: false,
  leakageCompensation: false,
  maxVolumeProtection: false,
  voiceBoost: false,
  conversationAwareness: false,
  spatialAudioMode: 0,
  fitTestRunning: false,
  fitTestResultL: null,
  fitTestResultR: null,
  fmdLeft: false,
  fmdRight: false,
  gestures: { left: {}, right: {} },
  currentView: 'main',
  viewHistory: [],
  navDirection: 1,
  reconnectStatus: 'idle',
  minimizeToTray: localStorage.getItem('minimizeToTray') === 'true',
  autoConnect: localStorage.getItem('autoConnect') === 'true',
  developerMode: localStorage.getItem('developerMode') === 'true',
  devLogs: [],
  registeredDevice: null,
  isRegisteringDevice: false,

  setCurrentView: (view) => set((state) => {
    if (view === state.currentView) return state;
    if (view === 'main') return { currentView: 'main', viewHistory: [], navDirection: -1 };
    const isTopLevelTab = view === 'sound' || view === 'gestures' || view === 'more';
    if (isTopLevelTab) {
      return { currentView: view, viewHistory: ['main'], navDirection: 1 };
    }
    return {
      currentView: view,
      viewHistory: [...state.viewHistory, state.currentView],
      navDirection: 1,
    };
  }),
  goBack: () => set((state) => {
    if (state.viewHistory.length === 0) return { currentView: 'main', viewHistory: [], navDirection: -1 };
    const nextHistory = state.viewHistory.slice(0, -1);
    const previous = state.viewHistory[state.viewHistory.length - 1] ?? 'main';
    return { currentView: previous, viewHistory: nextHistory, navDirection: -1 };
  }),
  setReconnectStatus: (status) => set({ reconnectStatus: status }),
  setRegisteredDevice: (device) => set({ registeredDevice: device }),
  setIsRegisteringDevice: (open) => set({ isRegisteringDevice: open }),
  requestReregister: () => set({
    connected: false,
    modelId: null,
    name: null,
    firmwareInfo: '',
    hardwareInfoRaw: '',
    features: [],
    supportedGestureTypes: [],
    bassEnhancement: false,
    caseRecording: false,
    autoVolume: false,
    dangerDetection: false,
    dualConnection: false,
    leAudio: false,
    leakageCompensation: false,
    maxVolumeProtection: false,
    voiceBoost: false,
    conversationAwareness: false,
    spatialAudioMode: 0,
    currentView: 'main',
    viewHistory: [],
    navDirection: -1,
    isRegisteringDevice: true,
  }),

  setDevice: (data) => set({
    modelId: data.modelId,
    name: data.name,
    firmwareInfo: '',
    hardwareInfoRaw: '',
    features: data.features,
    supportedGestureTypes: data.supportedGestureTypes || [],
    bassEnhancement: false,
    caseRecording: false,
    autoVolume: false,
    dangerDetection: false,
    dualConnection: false,
    leAudio: false,
    leakageCompensation: false,
    maxVolumeProtection: false,
    voiceBoost: false,
    conversationAwareness: false,
    spatialAudioMode: 0,
    battery: data.battery,
  }),

  setConnected: (status) => set({ connected: status }),

  disconnect: () => set({
    connected: false,
    modelId: null,
    name: null,
    firmwareInfo: '',
    hardwareInfoRaw: '',
    features: [],
    supportedGestureTypes: [],
    bassEnhancement: false,
    caseRecording: false,
    autoVolume: false,
    dangerDetection: false,
    dualConnection: false,
    leAudio: false,
    leakageCompensation: false,
    maxVolumeProtection: false,
    voiceBoost: false,
    conversationAwareness: false,
    spatialAudioMode: 0,
  }),

  updateStateFromPdu: (pdu) => set(() => {
    switch (pdu.opcode) {
      case 0: // Profile Version / Firmware Info
        try {
          const str = new TextDecoder().decode(new Uint8Array(pdu.payload));
          const match = str.match(/(XT\d{4}-\d)/);

          if (match) {
            const profile = findBudsModelProfile(match[1], str);
            return {
              modelId: match[1],
              name: getBudsModelDisplayName(profile, `Moto Buds (${match[1]})`),
              firmwareInfo: str.trim(),
              features: profile?.feature_list || [],
              supportedGestureTypes: profile?.gestures?.types || [],
            };
          }
          return { firmwareInfo: str.trim() };
        } catch (err) {
          console.error('Failed to decode firmware info PDU:', err);
        }
        break;
      case 4: // Hardware information response
        return { hardwareInfoRaw: pdu.payload.map((byte) => byte.toString(16).padStart(2, '0')).join('') };
      case 5: // Battery
      case 9: // Battery notification
      case 11: // Async Battery Notification
        if (pdu.payload.length >= 3) {
          const rawLeft = pdu.payload[0];
          const rawRight = pdu.payload[1];
          const rawCase = pdu.payload[2];
          const parsedLeft = (rawLeft & 0x7F) > 100 ? null : (rawLeft & 0x7F);
          const parsedRight = (rawRight & 0x7F) > 100 ? null : (rawRight & 0x7F);
          const parsedCase = (rawCase & 0x7F) > 100 ? null : (rawCase & 0x7F);
          const chargingCase = parsedCase !== null && (rawCase & 0x80) > 0;

          let nextLastCase = get().lastCaseBattery;
          if (parsedCase !== null) {
            nextLastCase = {
              level: parsedCase,
              charging: chargingCase,
              updatedAt: Date.now(),
            };
            saveLastCaseBattery(nextLastCase);
          }

          const currentBattery = get().battery;
          return {
            battery: {
              ...currentBattery,
              left: parsedLeft,
              right: parsedRight,
              case: parsedCase,
              chargingL: parsedLeft !== null && (rawLeft & 0x80) > 0,
              chargingR: parsedRight !== null && (rawRight & 0x80) > 0,
              chargingCase,
              inCaseL: (rawLeft & 0x80) > 0 ? true : currentBattery.inCaseL,
              inCaseR: (rawRight & 0x80) > 0 ? true : currentBattery.inCaseR,
            },
            lastCaseBattery: nextLastCase,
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
      case 773: // Read Custom EQ (173 bytes)
      case 777: // Custom EQ Notification (173 bytes)
        if (pdu.payload.length >= 173 && pdu.payload[0] === 0x3F) {
          const raw = new Uint8Array(pdu.payload);
          const view = new DataView(raw.buffer);
          const parsedBands: number[] = [];
          for (let i = 0; i < 10; i++) {
            const gain = view.getFloat32(13 + i * 16 + 4, true);
            const clamped = Number.isFinite(gain) ? Math.max(-3, Math.min(3, gain)) : 0;
            parsedBands.push(Math.round(clamped * 10) / 10);
          }
          return {
            eqBands: parsedBands,
            eqPreset: matchEqPresetName(parsedBands),
          };
        }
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
      case 790: // Read Auto Volume
      case 794: // Auto Volume state notification
        if (pdu.payload.length >= 1) return { autoVolume: pdu.payload[0] === 1 };
        break;
      case 796: // Read Bass Enhancement
      case 798: // Bass Enhancement state notification
        if (pdu.payload.length >= 1) return { bassEnhancement: pdu.payload[0] === 1 };
        break;
      case 792: // Read Case Recording
      case 795: // Case Recording state notification
        if (pdu.payload.length >= 1) return { caseRecording: pdu.payload[0] === 1 };
        break;
      case 520: // Read Danger Detection
      case 522: // Danger Detection state notification
        if (pdu.payload.length >= 1) return { dangerDetection: pdu.payload[0] === 1 };
        break;
      case 523: // Read Maximum Volume Protection
      case 525: // Maximum Volume Protection state notification
        if (pdu.payload.length >= 1) return { maxVolumeProtection: pdu.payload[0] === 1 };
        break;
      case 526: // Read Strong Voice Boost
      case 528: // Strong Voice Boost state notification
        if (pdu.payload.length >= 1) return { voiceBoost: pdu.payload[0] === 1 };
        break;
      case 529: // Read Conversation Awareness
      case 531: // Conversation Awareness state notification
        if (pdu.payload.length >= 1) return { conversationAwareness: pdu.payload[0] === 1 };
        break;
      case 778: // Read Spatial Audio mode
      case 784: // Spatial Audio state notification
        if (pdu.payload.length >= 2) {
          return { spatialAudioMode: pdu.payload[0] === 1 ? (pdu.payload[1] === 1 ? 2 : 1) : 0 };
        }
        break;
      case 799: // Read Leakage Compensation
      case 801: // Leakage Compensation state notification
        if (pdu.payload.length >= 1) return { leakageCompensation: pdu.payload[0] === 1 };
        break;
      case 1030: // Read Dual Connection
      case 1039: // Dual Connection state notification
        if (pdu.payload.length >= 2) return { dualConnection: pdu.payload[1] === 1 };
        break;
      case 1034: // Read LE Audio
      case 1040: // LE Audio state notification
        if (pdu.payload.length >= 2) return { leAudio: pdu.payload[1] === 1 };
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

  setFeatureConfig: (configType, value) => {
    if (window.api?.motoCommand) {
      void window.api.motoCommand({ op: 'feature-config', configType, value });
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

  setDeveloperMode: (enabled) => {
    localStorage.setItem('developerMode', enabled ? 'true' : 'false');
    set({ developerMode: enabled });
  },

  addDevLog: (text) => set((state) => {
    const now = new Date();
    const time = now.toTimeString().slice(0, 8);
    const nextId = (state.devLogs[state.devLogs.length - 1]?.id ?? 0) + 1;
    return {
      devLogs: [...state.devLogs.slice(-39), { id: nextId, time, text }],
    };
  }),

  clearDevLogs: () => set({ devLogs: [] }),
}));

useDeviceStore.subscribe((state, prevState) => {
  if (
    state.connected !== prevState.connected
    || state.registeredDevice !== prevState.registeredDevice
    || state.battery !== prevState.battery
    || state.ancMode !== prevState.ancMode
    || state.ancSubMode !== prevState.ancSubMode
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
        ancSubMode: state.ancSubMode,
        inEarL: state.physicallyInEarL,
        inEarR: state.physicallyInEarR,
      });
    }
  }
});
