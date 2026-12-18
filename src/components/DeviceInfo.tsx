import { useState } from 'react';
import { BadgeCheck, Battery, Bluetooth, Check, ChevronLeft, Clipboard, Cpu, Headphones } from 'lucide-react';
import { useDeviceStore } from '../store/useDeviceStore';
import { BUDS_FEATURE_LABELS, findBudsModelProfile } from '../deviceModels';
import { PageTransition } from './PageTransition';
import { SubviewStatusBar } from './SubviewStatusBar';
import './DeviceInfo.css';

const GESTURE_LABELS: Record<number, string> = {
  0: 'Single tap / press',
  1: 'Double tap / press',
  2: 'Triple tap / press',
  3: 'Long press',
  4: 'Nod',
  5: 'Head shake',
  6: 'Long press both buds',
};

const formatPercent = (value: number | null) => value === null ? '—' : `${value}%`;

export const DeviceInfo = () => {
  const {
    name,
    modelId,
    firmwareInfo,
    hardwareInfoRaw,
    features,
    supportedGestureTypes,
    battery,
    registeredDevice,
    connected,
    goBack,
  } = useDeviceStore();
  const [copied, setCopied] = useState(false);

  const profile = modelId ? findBudsModelProfile(modelId, firmwareInfo) : undefined;
  const cleanedFirmware = firmwareInfo.replace(/[^\x20-\x7e]/g, ' ').replace(/\s+/g, ' ').trim();

  const copyDiagnostics = async () => {
    const report = {
      device: name,
      modelId,
      firmwareInfo: cleanedFirmware || null,
      bluetoothMac: registeredDevice?.mac ?? null,
      serviceUuid: registeredDevice?.serviceUuid ?? null,
      connected,
      battery,
      supportedFeatures: features.map((id) => ({ id, name: BUDS_FEATURE_LABELS[id] ?? `Feature ${id}` })),
      gestureTypes: supportedGestureTypes,
      hardwareInfoRaw: hardwareInfoRaw || null,
    };
    try {
      await navigator.clipboard.writeText(JSON.stringify(report, null, 2));
      setCopied(true);
      window.setTimeout(() => setCopied(false), 1800);
    } catch (error) {
      console.error('Could not copy device diagnostics:', error);
    }
  };

  return (
    <PageTransition className="right-content">
      <div className="page-header">
        <button type="button" className="subview-back-btn" onClick={goBack}>
          <ChevronLeft size={14} />
          <span>Back</span>
        </button>
        <h1 className="page-title">Device &amp; Capabilities</h1>
      </div>

      <div className="device-info-page">
        <section className="device-info-hero">
          <div className="device-info-hero-icon"><Headphones size={25} /></div>
          <div className="device-info-hero-copy">
            <span className="device-info-eyebrow">CONNECTED DEVICE</span>
            <h2>{name || registeredDevice?.name || 'Moto Buds'}</h2>
            <p>{profile?.internal_name ? `Platform ${profile.internal_name}` : 'Model details from the connected earbuds'}</p>
          </div>
          <span className={`device-info-status ${connected ? 'online' : ''}`}>
            <span className="device-info-status-dot" />
            {connected ? 'Connected' : 'Offline'}
          </span>
        </section>

        <div className="device-info-grid">
          <section className="settings-group device-info-card">
            <div className="device-info-card-heading"><Bluetooth size={15} /><span>Identity</span></div>
            <div className="device-info-data-row"><span>Model</span><strong>{name || 'Unknown Moto Buds'}</strong></div>
            <div className="device-info-data-row"><span>Model ID</span><code>{modelId || 'Waiting for firmware info'}</code></div>
            <div className="device-info-data-row"><span>Bluetooth address</span><code>{registeredDevice?.mac || 'Not registered'}</code></div>
            <div className="device-info-data-row"><span>Transport</span><code>Windows RFCOMM · SPP</code></div>
          </section>

          <section className="settings-group device-info-card">
            <div className="device-info-card-heading"><Battery size={15} /><span>Battery</span></div>
            <div className="device-info-data-row"><span>Left earbud</span><strong>{formatPercent(battery.left)}</strong></div>
            <div className="device-info-data-row"><span>Right earbud</span><strong>{formatPercent(battery.right)}</strong></div>
            <div className="device-info-data-row"><span>Charging case</span><strong>{formatPercent(battery.case)}</strong></div>
            <div className="device-info-data-row"><span>Firmware data</span><strong>{cleanedFirmware ? 'Available' : 'Waiting'}</strong></div>
          </section>
        </div>

        <section className="settings-group device-info-card">
          <div className="device-info-card-heading"><BadgeCheck size={15} /><span>Features advertised by this model</span><span className="device-info-count">{features.length}</span></div>
          {features.length ? (
            <div className="device-capability-grid">
              {features.map((featureId) => (
                <div className="device-capability" key={featureId}>
                  <span className="device-capability-dot" />
                  <span>{BUDS_FEATURE_LABELS[featureId] ?? `Feature ${featureId}`}</span>
                  <code>{featureId}</code>
                </div>
              ))}
            </div>
          ) : (
            <p className="device-info-empty">Connect the earbuds and wait for model identification to load the supported feature list.</p>
          )}
        </section>

        <div className="device-info-grid">
          <section className="settings-group device-info-card">
            <div className="device-info-card-heading"><Cpu size={15} /><span>Firmware report</span></div>
            <p className="device-info-firmware">{cleanedFirmware || 'Firmware string has not arrived yet.'}</p>
            {hardwareInfoRaw && (
              <div className="device-info-raw"><span>Hardware response</span><code>{hardwareInfoRaw}</code></div>
            )}
          </section>

          <section className="settings-group device-info-card">
            <div className="device-info-card-heading"><Headphones size={15} /><span>Touch controls</span><span className="device-info-count">{supportedGestureTypes.length}</span></div>
            {supportedGestureTypes.length ? (
              <div className="device-gesture-chips">
                {supportedGestureTypes.map((gestureType) => (
                  <span className="device-gesture-chip" key={gestureType}>
                    {GESTURE_LABELS[gestureType] ?? `Gesture ${gestureType}`}
                  </span>
                ))}
              </div>
            ) : (
              <p className="device-info-empty">No gesture types reported for this model.</p>
            )}
          </section>
        </div>

        <div className="device-info-footer">
          <span>Capabilities come from the supplied Moto Buds Android app profile.</span>
          <button type="button" className="picker-secondary-btn" onClick={() => void copyDiagnostics()}>
            {copied ? <Check size={14} /> : <Clipboard size={14} />}
            {copied ? 'Copied' : 'Copy diagnostics'}
          </button>
        </div>
      </div>
      <SubviewStatusBar />
    </PageTransition>
  );
};
