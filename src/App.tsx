import { useState, useEffect, useCallback, useRef } from 'react';
import { useDeviceStore } from './store/useDeviceStore';
import { Loader2, Check, RefreshCw, Bluetooth, X, Trash2 } from 'lucide-react';
import { AnimatePresence, MotionConfig } from 'framer-motion';

import { MainDashboard } from './components/MainDashboard';
import { SoundMenu } from './components/SoundMenu';
import { MoreMenu } from './components/MoreMenu';
import { FitTest } from './components/FitTest';
import { Equalizer } from './components/Equalizer';
import { FindMyDevice } from './components/FindMyDevice';
import { Gestures } from './components/Gestures';
import { OverviewPanel } from './components/OverviewPanel';

import budsWithCase from './assets/buds_with_case.png';

export interface RegisteredDeviceInfo {
  mac: string;
  name: string;
}

export interface BluetoothDeviceInfo {
  mac: string;
  name: string;
  connected: boolean;
}

declare global {
  interface Window {
    api: {
      motoCommand: (args: Record<string, unknown>) => Promise<{ status: string; message?: string; data?: unknown; raw?: string }>;
      startDaemon: () => Promise<{ status: string; message?: string; needsRegistration?: boolean }>;
      stopDaemon: () => Promise<{ status: string }>;
      getRegisteredDevice: () => Promise<RegisteredDeviceInfo | null>;
      registerDevice: (device: RegisteredDeviceInfo | null) => Promise<{ status: string; device: RegisteredDeviceInfo | null }>;
      listBluetoothDevices: () => Promise<{ devices: BluetoothDeviceInfo[]; error?: string }>;
      connectBluetoothDevice: (mac: string) => Promise<{ status: string; message?: string }>;
      onMotoEvent: (callback: (event: unknown, payload: Record<string, unknown>) => void) => void;
      removeMotoEventListener: (callback: (event: unknown, payload: Record<string, unknown>) => void) => void;
      setMinimizeToTray?: (enabled: boolean) => void;
      updateTrayTooltip?: (text: string) => void;
      updateTrayMenu?: (data: Record<string, unknown>) => void;
      onTrayAction?: (callback: (event: unknown, action: 'connect' | 'disconnect') => void) => void;
      removeTrayActionListener?: (callback: (event: unknown, action: 'connect' | 'disconnect') => void) => void;
    };
  }
}

function App() {
  const {
    connected,
    setConnected,
    setDevice,
    updateStateFromPdu,
    disconnect,
    currentView,
    navDirection,
    registeredDevice,
    setRegisteredDevice,
    isRegisteringDevice,
    setIsRegisteringDevice,
    developerMode,
    devLogs,
    addDevLog,
    clearDevLogs,
    setDeveloperMode,
  } = useDeviceStore();

  const [isInitializing, setIsInitializing] = useState(false);
  const [connectionSuccess, setConnectionSuccess] = useState(false);
  const [logs, setLogs] = useState<string[]>([]);
  const [statusMsg, setStatusMsg] = useState('Checking registered device...');

  const [bluetoothDevices, setBluetoothDevices] = useState<BluetoothDeviceInfo[]>([]);
  const [selectedMac, setSelectedMac] = useState<string | null>(null);
  const [isRefreshingDevices, setIsRefreshingDevices] = useState(false);
  const [connectingBtMac, setConnectingBtMac] = useState<string | null>(null);
  const [pickerError, setPickerError] = useState<string | null>(null);
  const [showManualMac, setShowManualMac] = useState(false);
  const [manualMacInput, setManualMacInput] = useState('');
  const connectingRef = useRef(false);
  const autoConnectRanRef = useRef(false);

  const loadBluetoothDevices = useCallback(async () => {
    if (!window.api?.listBluetoothDevices) return;
    setIsRefreshingDevices(true);
    setPickerError(null);
    try {
      const res = await window.api.listBluetoothDevices();
      const list = res.devices || [];
      setBluetoothDevices(list);
      if (res.error) setPickerError(res.error);

      setSelectedMac((prev) => {
        if (prev && list.some((d) => d.mac === prev)) return prev;
        const currentReg = useDeviceStore.getState().registeredDevice;
        if (currentReg && list.some((d) => d.mac === currentReg.mac)) return currentReg.mac;
        const preferred = list.find((d) => d.connected && /moto/i.test(d.name))
          || list.find((d) => /moto/i.test(d.name))
          || list.find((d) => d.connected)
          || list[0];
        return preferred ? preferred.mac : null;
      });
    } catch (err) {
      const message = err instanceof Error ? err.message : String(err);
      setPickerError(`Failed to load Bluetooth devices: ${message}`);
    } finally {
      setIsRefreshingDevices(false);
    }
  }, []);

  const parseAndInjectPDU = useCallback((hexStr: string) => {
    try {
      if (!hexStr || hexStr.length < 16) return;
      const matches = hexStr.match(/.{1,2}/g);
      if (!matches) return;
      const bytes = new Uint8Array(matches.map((byte) => parseInt(byte, 16)));

      let offset = 0;
      while (offset + 22 <= bytes.length) {
        if (bytes[offset] !== 0x48 || bytes[offset + 1] !== 0x45 || bytes[offset + 2] !== 0x41 || bytes[offset + 3] !== 0x44) {
          offset++;
          continue;
        }
        const opcode = (bytes[offset + 6] << 8) | bytes[offset + 7];
        const actualPayloadLen = bytes[offset + 10] | (bytes[offset + 11] << 8);
        if (offset + 22 + actualPayloadLen > bytes.length) break;
        const payload = Array.from(bytes.slice(offset + 14, offset + 14 + actualPayloadLen));
        updateStateFromPdu({ opcode, payload });
        offset += 22 + actualPayloadLen;
      }
    } catch (e) {
      console.error('Failed to parse PDU:', e);
    }
  }, [updateStateFromPdu]);

  const connectDevice = useCallback(async () => {
    if (!window.api?.startDaemon) {
      setStatusMsg('Electron API missing. Please restart the app.');
      return;
    }
    if (connectingRef.current || useDeviceStore.getState().connected) {
      return;
    }
    connectingRef.current = true;
    setConnectionSuccess(false);
    setIsInitializing(true);
    setStatusMsg('Connecting...');

    try {
      const daemonRes = await window.api.startDaemon();
      if (daemonRes.status === 'success') {
        setConnectionSuccess(true);
        setStatusMsg('Syncing device state...');

        const reg = useDeviceStore.getState().registeredDevice;
        setDevice({
          name: reg?.name || 'Moto Buds',
          modelId: 'XT-SPP',
          features: [104, 109, 110, 113, 116],
          battery: { left: null, right: null, case: null, chargingL: false, chargingR: false, chargingCase: false, inCaseL: false, inCaseR: false },
        });

        await window.api.motoCommand({ op: 'info' });
        await window.api.motoCommand({ op: 'sync' });
        await window.api.motoCommand({ op: 'battery' });

        setTimeout(() => {
          connectingRef.current = false;
          setIsInitializing(false);
          setConnectionSuccess(false);
          setConnected(true);
        }, 1200);
      } else if (daemonRes.needsRegistration) {
        connectingRef.current = false;
        setIsInitializing(false);
        setConnectionSuccess(false);
        setIsRegisteringDevice(true);
        disconnect();
      } else {
        connectingRef.current = false;
        setStatusMsg(daemonRes.message || 'Connection failed. You might be connected to two devices at once — please disconnect from your other device and try again.');
        setIsInitializing(false);
        setConnectionSuccess(false);
        disconnect();
      }
    } catch (err) {
      connectingRef.current = false;
      const message = err instanceof Error ? err.message : String(err);
      setStatusMsg(`Connection error: ${message}`);
      setIsInitializing(false);
      setConnectionSuccess(false);
      disconnect();
    }
  }, [disconnect, setConnected, setDevice, setIsRegisteringDevice]);

  useEffect(() => {
    if (!isRegisteringDevice || connected) return;
    let active = true;
    queueMicrotask(() => {
      if (active) void loadBluetoothDevices();
    });
    return () => {
      active = false;
    };
  }, [isRegisteringDevice, connected, loadBluetoothDevices]);

  useEffect(() => {
    let cancelled = false;
    if (window.api?.setMinimizeToTray) {
      window.api.setMinimizeToTray(useDeviceStore.getState().minimizeToTray);
    }

    if (window.api?.getRegisteredDevice) {
      window.api.getRegisteredDevice().then(async (device) => {
        if (cancelled) return;
        if (device) {
          setRegisteredDevice(device);
          setIsRegisteringDevice(false);
          setStatusMsg(`${device.name} (${device.mac}) ready. Click Connect to start.`);

          if (useDeviceStore.getState().autoConnect && !autoConnectRanRef.current) {
            autoConnectRanRef.current = true;
            try {
              const res = window.api.listBluetoothDevices
                ? await window.api.listBluetoothDevices()
                : { devices: [] };
              if (cancelled) return;
              const listed = res.devices?.find((d) => d.mac === device.mac);
              if (!listed || listed.connected) {
                await connectDevice();
              } else {
                setStatusMsg(`Auto-connect waiting: ${device.name} (${device.mac}) is not connected over Bluetooth yet.`);
              }
            } catch {
              if (!cancelled) await connectDevice();
            }
          }
        } else {
          setRegisteredDevice(null);
          setIsRegisteringDevice(true);
          setStatusMsg('Select a Bluetooth device to register its MAC address.');
        }
      }).catch(() => {
        if (!cancelled) setIsRegisteringDevice(true);
      });
    }

    const handleMotoEvent = (_event: unknown, payload: Record<string, unknown>) => {
      if (!payload) return;

      try {
        if (payload.type === 'log' && typeof payload.message === 'string') {
          setLogs((prev) => [...prev.slice(-4), payload.message as string]);
          addDevLog(payload.message);
        } else if (payload.type === 'event' || payload.type === 'battery' || payload.type === 'info') {
          if (typeof payload.data === 'string') {
            parseAndInjectPDU(payload.data);
            addDevLog(`[${payload.type}] ${payload.data.slice(0, 48)}${payload.data.length > 48 ? '…' : ''}`);
          }
        } else if (payload.type === 'sync' && payload.data && typeof payload.data === 'object') {
          const data = payload.data as Record<string, string | undefined>;
          if (data.anc_raw) parseAndInjectPDU(data.anc_raw);
          if (data.hires_raw) parseAndInjectPDU(data.hires_raw);
          if (data.game_raw) parseAndInjectPDU(data.game_raw);
          if (data.inear_raw) parseAndInjectPDU(data.inear_raw);
          if (data.gestures_raw) parseAndInjectPDU(data.gestures_raw);
          if (data.eq_raw) parseAndInjectPDU(data.eq_raw);
          addDevLog('[sync] Synchronized device state');
        } else if (payload.type === 'status') {
          addDevLog(`[status] ${String(payload.status ?? '')}`);
          if (payload.status === 'connected' && useDeviceStore.getState().reconnectStatus !== 'idle') {
            useDeviceStore.getState().setReconnectStatus('success');
            setTimeout(() => useDeviceStore.getState().setReconnectStatus('idle'), 2000);
            void window.api.motoCommand({ op: 'sync' });
          }
        } else if (payload.type === 'error') {
          const msg = typeof payload.message === 'string' ? payload.message : 'Unknown error';
          console.error('Daemon error:', msg);
          addDevLog(`[error] ${msg}`);
          if (msg.includes('Connection dropped')) {
            useDeviceStore.getState().setReconnectStatus('dropping');
            setTimeout(() => {
              if (useDeviceStore.getState().reconnectStatus !== 'success') {
                useDeviceStore.getState().setReconnectStatus('reconnecting');
              }
            }, 500);
            console.warn('Daemon reported a connection drop. Waiting for background reconnect...');
            setStatusMsg('Device rebooting to switch codecs. Please wait...');
          } else {
            connectingRef.current = false;
            setStatusMsg(`Connection error: ${msg}`);
            setIsInitializing(false);
            setConnectionSuccess(false);
            disconnect();
          }
        }
      } catch (e) {
        console.error('Failed to parse incoming event:', e);
      }
    };

    const handleTrayAction = (_event: unknown, action: 'connect' | 'disconnect') => {
      if (action === 'connect') {
        if (!useDeviceStore.getState().connected && useDeviceStore.getState().registeredDevice) {
          setIsRegisteringDevice(false);
          void connectDevice();
        }
      } else if (action === 'disconnect') {
        const reg = useDeviceStore.getState().registeredDevice;
        setIsInitializing(false);
        setConnectionSuccess(false);
        disconnect();
        setStatusMsg(reg ? `${reg.name} (${reg.mac}) disconnected.` : 'Disconnected.');
      }
    };

    if (window.api?.onMotoEvent) {
      window.api.onMotoEvent(handleMotoEvent);
    }
    if (window.api?.onTrayAction) {
      window.api.onTrayAction(handleTrayAction);
    }

    (window as unknown as { sendOpcodeToDevice?: (opcode: number, payload: number[]) => Promise<void> }).sendOpcodeToDevice = async (opcode: number, payload: number[]) => {
      if (opcode === 513) await window.api.motoCommand({ op: 'anc', mode: payload[0] });
      else if (opcode === 783) await window.api.motoCommand({ op: 'game', enabled: payload[0] });
      else if (opcode === 1027) await window.api.motoCommand({ op: 'inear', enabled: payload[0] });
      else if (opcode === 788) await window.api.motoCommand({ op: 'volboost', enabled: payload[0] });
      else if (opcode === 781) await window.api.motoCommand({ op: 'hires', enabled: payload[0] });
      else if (opcode === 771) await window.api.motoCommand({ op: 'eq', preset: payload[0] });
    };

    return () => {
      cancelled = true;
      if (window.api?.removeMotoEventListener) {
        window.api.removeMotoEventListener(handleMotoEvent);
      }
      if (window.api?.removeTrayActionListener) {
        window.api.removeTrayActionListener(handleTrayAction);
      }
    };
  }, [addDevLog, connectDevice, disconnect, parseAndInjectPDU, setIsRegisteringDevice, setRegisteredDevice]);

  const handleConnectBluetooth = async (mac: string) => {
    if (!window.api?.connectBluetoothDevice) return;
    setConnectingBtMac(mac);
    setPickerError(null);
    try {
      const res = await window.api.connectBluetoothDevice(mac);
      if (res.status !== 'success') {
        setPickerError(res.message || 'Could not connect to device over Bluetooth.');
      }
      await loadBluetoothDevices();
      setSelectedMac(mac);
    } catch (err) {
      const message = err instanceof Error ? err.message : String(err);
      setPickerError(`Bluetooth connect failed: ${message}`);
    } finally {
      setConnectingBtMac(null);
    }
  };

  const handleRegisterSelected = async (connectAfter: boolean) => {
    const selected = bluetoothDevices.find((d) => d.mac === selectedMac);
    if (!selected || !window.api?.registerDevice) return;

    setPickerError(null);

    if (connectAfter && !selected.connected) {
      setConnectingBtMac(selected.mac);
      const btRes = await window.api.connectBluetoothDevice(selected.mac);
      setConnectingBtMac(null);
      if (btRes.status !== 'success') {
        setPickerError(btRes.message || 'Please connect your device to the computer first.');
        await loadBluetoothDevices();
        return;
      }
    }

    const saved = await window.api.registerDevice({ mac: selected.mac, name: selected.name });
    const reg = saved.device || { mac: selected.mac, name: selected.name };
    setRegisteredDevice(reg);
    setIsRegisteringDevice(false);
    setStatusMsg(`${reg.name} (${reg.mac}) registered. Click Connect to start.`);

    if (connectAfter) {
      await connectDevice();
    }
  };

  const handleSaveManualMac = async () => {
    const trimmed = manualMacInput.trim().toUpperCase();
    if (!/^([0-9A-F]{2}:){5}[0-9A-F]{2}$/.test(trimmed)) {
      setPickerError('Enter a valid Bluetooth MAC address (e.g. AA:BB:CC:DD:EE:FF).');
      return;
    }
    if (!window.api?.registerDevice) return;
    setPickerError(null);
    const saved = await window.api.registerDevice({ mac: trimmed, name: 'Moto Buds' });
    const reg = saved.device || { mac: trimmed, name: 'Moto Buds' };
    setRegisteredDevice(reg);
    setShowManualMac(false);
    setManualMacInput('');
    setIsRegisteringDevice(false);
    setStatusMsg(`${reg.name} (${reg.mac}) registered. Click Connect to start.`);
  };

  /* ─── First-Connect / Re-register Device Picker ─── */
  if (!connected && isRegisteringDevice) {
    const selectedDevice = bluetoothDevices.find((d) => d.mac === selectedMac) || null;

    return (
      <MotionConfig reducedMotion="user">
        <div className="connect-screen">
          <div className="device-picker-card">
            <div className="device-picker-header">
              <img src={budsWithCase} alt="Moto Buds" className="device-picker-thumb" />
              <div>
                <h1 className="device-picker-title">Select Device</h1>
                <p className="device-picker-subtitle">
                  Register your earbuds Bluetooth MAC
                </p>
              </div>
              <button
                className="picker-refresh-btn"
                onClick={() => void loadBluetoothDevices()}
                disabled={isRefreshingDevices}
                aria-label="Refresh Bluetooth devices"
              >
                <RefreshCw size={15} className={isRefreshingDevices ? 'spinner' : ''} />
                <span>Refresh</span>
              </button>
            </div>

            <div className="device-picker-list" role="listbox" aria-label="Bluetooth devices">
              {bluetoothDevices.length === 0 ? (
                <div className="device-picker-empty">
                  {isRefreshingDevices
                    ? 'Scanning paired Bluetooth devices...'
                    : 'No Bluetooth devices found.'}
                </div>
              ) : (
                bluetoothDevices.map((dev) => {
                  const isSelected = dev.mac === selectedMac;
                  const isConnectingThis = connectingBtMac === dev.mac;
                  return (
                    <div
                      key={dev.mac}
                      role="option"
                      aria-selected={isSelected}
                      className={`device-picker-item ${isSelected ? 'selected' : ''}`}
                      onClick={() => setSelectedMac(dev.mac)}
                    >
                      <div className="device-picker-item-left">
                        <div className={`setting-icon ${dev.connected ? 'accent' : ''}`}>
                          <Bluetooth size={17} />
                        </div>
                        <div className="device-picker-item-text">
                          <span className="device-picker-name">{dev.name}</span>
                          <span className="type-mono">{dev.mac}</span>
                        </div>
                      </div>

                      <div className="device-picker-item-right">
                        <span className={`device-status-pill ${dev.connected ? 'connected' : 'disconnected'}`}>
                          {dev.connected ? 'Connected' : 'Not connected'}
                        </span>
                        {!dev.connected && (
                          <button
                            className="picker-bt-connect-btn"
                            onClick={(e) => {
                              e.stopPropagation();
                              void handleConnectBluetooth(dev.mac);
                            }}
                            disabled={isConnectingThis || connectingBtMac !== null}
                          >
                            {isConnectingThis ? 'Connecting...' : 'Connect Bluetooth'}
                          </button>
                        )}
                      </div>
                    </div>
                  );
                })
              )}
            </div>

            <p className="device-picker-hint">
              If you don&apos;t see your device in the list, please connect your device to the computer first, then click Refresh.
            </p>

            <div className="manual-mac-section">
              <button
                type="button"
                className="manual-mac-toggle"
                onClick={() => {
                  setShowManualMac((prev) => !prev);
                  setPickerError(null);
                }}
              >
                {showManualMac ? 'Hide manual MAC entry' : 'Or enter MAC address manually'}
              </button>
              {showManualMac && (
                <div className="manual-mac-row">
                  <input
                    type="text"
                    className="manual-mac-input"
                    placeholder="AA:BB:CC:DD:EE:FF"
                    value={manualMacInput}
                    onChange={(e) => setManualMacInput(e.target.value)}
                    onKeyDown={(e) => {
                      if (e.key === 'Enter') void handleSaveManualMac();
                    }}
                    aria-label="Bluetooth MAC address"
                  />
                  <button
                    type="button"
                    className="picker-secondary-btn"
                    onClick={() => void handleSaveManualMac()}
                  >
                    Save MAC
                  </button>
                </div>
              )}
            </div>

            {pickerError && <div className="device-picker-error">{pickerError}</div>}

            <div className="device-picker-actions">
              {registeredDevice && (
                <button
                  className="picker-secondary-btn"
                  onClick={() => {
                    setIsRegisteringDevice(false);
                    setStatusMsg(`${registeredDevice.name} (${registeredDevice.mac}) ready. Click Connect to start.`);
                  }}
                >
                  Cancel
                </button>
              )}
              {selectedDevice && !selectedDevice.connected && (
                <button
                  className="picker-secondary-btn"
                  onClick={() => void handleRegisterSelected(false)}
                  disabled={connectingBtMac !== null}
                >
                  Register MAC Only
                </button>
              )}
              <button
                className="connect-btn"
                onClick={() => void handleRegisterSelected(true)}
                disabled={!selectedDevice || connectingBtMac !== null}
              >
                {connectingBtMac ? <Loader2 size={16} className="spinner" /> : null}
                <span>
                  {selectedDevice && !selectedDevice.connected ? 'Connect & Register' : 'Register & Connect'}
                </span>
              </button>
            </div>
          </div>
        </div>
      </MotionConfig>
    );
  }

  /* ─── Connection Screen ─── */
  if (!connected) {
    return (
      <MotionConfig reducedMotion="user">
        <div className="connect-screen">
          <img src={budsWithCase} alt="Moto Buds" className="connect-hero-image" />
          <h1 className="connect-title">Moto Buds</h1>
          <p className="connect-subtitle">
            {statusMsg === 'Syncing device state...' && registeredDevice
              ? `${registeredDevice.name} (${registeredDevice.mac}) ready. Click Connect to start.`
              : statusMsg}
          </p>

          <button
            className={`connect-btn ${connectionSuccess ? 'success' : ''}`}
            onClick={() => void connectDevice()}
            disabled={isInitializing || connectionSuccess}
          >
            {isInitializing && !connectionSuccess ? <Loader2 size={16} className="spinner" /> : null}
            {connectionSuccess ? <Check size={16} /> : null}
            <span>{connectionSuccess ? 'Connected' : isInitializing ? 'Connecting' : 'Connect'}</span>
          </button>

          <button
            className="change-device-link"
            onClick={() => {
              setIsInitializing(false);
              setConnectionSuccess(false);
              setIsRegisteringDevice(true);
            }}
            disabled={isInitializing}
          >
            Re-register / Change Device
          </button>

          {logs.length > 0 && (
            <div className="terminal-logs">
              {logs.map((log, i) => (
                <div key={i}>{log}</div>
              ))}
            </div>
          )}
        </div>
      </MotionConfig>
    );
  }

  /* ─── Connected: Two-Column Layout ─── */
  const rightPanelContent = () => {
    switch (currentView) {
      case 'sound': return <SoundMenu key="sound" />;
      case 'equalizer': return <Equalizer key="equalizer" />;
      case 'fit-test': return <FitTest key="fit-test" />;
      case 'ring-earbuds': return <FindMyDevice key="ring-earbuds" />;
      case 'gestures': return <Gestures key="gestures" />;
      case 'more': return <MoreMenu key="more" />;
      case 'main':
      default:
        return <OverviewPanel key="welcome" />;
    }
  };

  return (
    <MotionConfig reducedMotion="user">
      <div className="app-shell">
        <MainDashboard />
        <main className="main-canvas">
          <AnimatePresence custom={navDirection} initial={false}>
            {rightPanelContent()}
          </AnimatePresence>
        </main>

        {developerMode && (
          <div className="dev-logs-overlay" data-testid="dev-logs-overlay" aria-label="Developer log trace">
            <div className="dev-logs-header">
              <span className="dev-logs-title">Log Trace</span>
              <div className="dev-logs-actions">
                <button type="button" className="dev-logs-btn" onClick={clearDevLogs} title="Clear logs" aria-label="Clear logs">
                  <Trash2 size={12} />
                </button>
                <button type="button" className="dev-logs-btn" onClick={() => setDeveloperMode(false)} title="Close log trace" aria-label="Close log trace">
                  <X size={12} />
                </button>
              </div>
            </div>
            <div className="dev-logs-list">
              {devLogs.length === 0 ? (
                <div className="dev-log-line muted">Waiting for daemon log messages...</div>
              ) : (
                devLogs.slice(-8).map((entry) => (
                  <div key={entry.id} className="dev-log-line">
                    <span className="dev-log-time">{entry.time}</span>
                    <span className="dev-log-msg">{entry.text}</span>
                  </div>
                ))
              )}
            </div>
          </div>
        )}
      </div>
    </MotionConfig>
  );
}

export default App;
