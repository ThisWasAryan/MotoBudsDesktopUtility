import { useDeviceStore } from '../store/useDeviceStore';
import { Ear, Headphones, ChevronRight, ChevronLeft, Bluetooth, Zap, AppWindow, Terminal, Info, Link2, ShieldCheck, Mic2, MessageCircle, Radio, Mic } from 'lucide-react';
import { PageTransition } from './PageTransition';
import { FeatureToggleRow } from './FeatureToggleRow';

export const MoreMenu = () => {
  const {
    features,
    inEarFeatureEnabled,
    setInEarFeature,
    goBack,
    minimizeToTray,
    setMinimizeToTray,
    autoConnect,
    setAutoConnect,
    developerMode,
    setDeveloperMode,
    dualConnection,
    caseRecording,
    dangerDetection,
    maxVolumeProtection,
    voiceBoost,
    conversationAwareness,
    leAudio,
    setFeatureConfig,
    setCurrentView,
    registeredDevice,
    requestReregister,
  } = useDeviceStore();

  const handleReregisterMac = async () => {
    if (window.api?.stopDaemon) {
      await window.api.stopDaemon().catch(() => {});
    }
    requestReregister();
  };

  return (
    <PageTransition className="right-content">
      <div className="page-header">
        <button type="button" className="subview-back-btn" onClick={goBack}>
          <ChevronLeft size={14} />
          <span>Back</span>
        </button>
        <h1 className="page-title">More</h1>
      </div>

      <div className="settings-stack">
        <div className="settings-group">
          {features.includes(116) && <div className="setting-row interactive" onClick={() => setInEarFeature(!inEarFeatureEnabled)}>
            <div className="setting-info">
              <div className={`setting-icon ${inEarFeatureEnabled ? 'accent' : ''}`}>
                <Ear size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">In-Ear Detection</span>
                <span className="setting-desc">Auto-pause on removal</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle In-Ear Detection"
              className={`toggle ${inEarFeatureEnabled ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                setInEarFeature(!inEarFeatureEnabled);
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>}

          <div className="setting-row interactive" onClick={() => setMinimizeToTray(!minimizeToTray)}>
            <div className="setting-info">
              <div className={`setting-icon ${minimizeToTray ? 'accent' : ''}`}>
                <AppWindow size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Minimize to System Tray</span>
                <span className="setting-desc">Keep running in background</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Minimize to System Tray"
              className={`toggle ${minimizeToTray ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                setMinimizeToTray(!minimizeToTray);
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          <div className="setting-row interactive" onClick={() => setAutoConnect(!autoConnect)}>
            <div className="setting-info">
              <div className={`setting-icon ${autoConnect ? 'accent' : ''}`}>
                <Zap size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Auto-Connect on Launch</span>
                <span className="setting-desc">Connect when buds are active</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Auto-Connect on Launch"
              data-testid="auto-connect-toggle"
              className={`toggle ${autoConnect ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                setAutoConnect(!autoConnect);
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          {features.includes(106) && (
            <div className="setting-row">
              <div className="setting-info">
                <div className="setting-icon">
                  <Headphones size={17} />
                </div>
                <div className="setting-text">
                  <span className="setting-title">Spatial Audio</span>
                  <span className="setting-desc">Available on compatible Moto Buds</span>
                </div>
              </div>
            </div>
          )}
        </div>

        {(features.includes(102) || features.includes(120) || features.includes(118) || features.includes(125)
          || features.includes(126) || features.includes(127) || features.includes(128)) && (
          <div className="settings-group">
            <div className="settings-section-label">Advanced device controls</div>
            {features.includes(102) && (
              <FeatureToggleRow
                Icon={Mic}
                title="Case Recording"
                description="Enable the case recording control for supported models"
                enabled={caseRecording}
                onToggle={() => setFeatureConfig(27, caseRecording ? 0 : 1)}
              />
            )}
            {features.includes(120) && (
              <FeatureToggleRow
                Icon={Link2}
                title="Dual Connection"
                description="Keep your earbuds connected to two devices"
                enabled={dualConnection}
                onToggle={() => setFeatureConfig(13, dualConnection ? 0 : 1)}
              />
            )}
            {features.includes(118) && (
              <FeatureToggleRow
                Icon={ShieldCheck}
                title="Danger Detection"
                description="Enable the earbuds’ supported safety detection"
                enabled={dangerDetection}
                onToggle={() => setFeatureConfig(37, dangerDetection ? 0 : 1)}
              />
            )}
            {features.includes(125) && (
              <FeatureToggleRow
                Icon={ShieldCheck}
                title="Maximum Volume Protection"
                description="Limit prolonged exposure to high volume"
                enabled={maxVolumeProtection}
                onToggle={() => setFeatureConfig(39, maxVolumeProtection ? 0 : 1)}
              />
            )}
            {features.includes(126) && (
              <FeatureToggleRow
                Icon={Mic2}
                title="Strong Voice Boost"
                description="Enhance voice clarity for supported calls"
                enabled={voiceBoost}
                onToggle={() => setFeatureConfig(40, voiceBoost ? 0 : 1)}
              />
            )}
            {features.includes(127) && (
              <FeatureToggleRow
                Icon={MessageCircle}
                title="Conversation Awareness"
                description="Pause or adjust audio when you speak"
                enabled={conversationAwareness}
                onToggle={() => setFeatureConfig(41, conversationAwareness ? 0 : 1)}
              />
            )}
            {features.includes(128) && (
              <FeatureToggleRow
                Icon={Radio}
                title="LE Audio"
                description="Switch the earbuds’ Bluetooth audio mode"
                enabled={leAudio}
                onToggle={() => setFeatureConfig(9, leAudio ? 0 : 1)}
              />
            )}
          </div>
        )}

        <div className="settings-group">
          <div className="setting-row interactive" onClick={() => setDeveloperMode(!developerMode)}>
            <div className="setting-info">
              <div className={`setting-icon ${developerMode ? 'accent' : ''}`}>
                <Terminal size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Developer Mode</span>
                <span className="setting-desc">Show live daemon log trace</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Developer Mode"
              data-testid="developer-mode-toggle"
              className={`toggle ${developerMode ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                setDeveloperMode(!developerMode);
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          <div
            className="setting-row interactive"
            data-testid="reregister-mac-row"
            onClick={handleReregisterMac}
          >
            <div className="setting-info">
              <div className="setting-icon">
                <Bluetooth size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Re-register MAC ID</span>
                <span className="setting-desc">
                  {registeredDevice
                    ? `${registeredDevice.name} (${registeredDevice.mac})`
                    : 'Select Bluetooth device'}
                </span>
              </div>
            </div>
            <ChevronRight size={17} color="var(--text-3)" />
          </div>

          <div
            role="button"
            tabIndex={0}
            className="setting-row interactive"
            onClick={() => setCurrentView('device-info')}
            onKeyDown={(event) => {
              if (event.key === 'Enter' || event.key === ' ') {
                event.preventDefault();
                setCurrentView('device-info');
              }
            }}
          >
            <div className="setting-info">
              <div className="setting-icon accent"><Info size={17} /></div>
              <div className="setting-text">
                <span className="setting-title">Device &amp; Capabilities</span>
                <span className="setting-desc">Model, firmware and supported features</span>
              </div>
            </div>
            <ChevronRight size={17} color="var(--text-3)" />
          </div>
        </div>
      </div>

      <div className="more-footer">
        <a href="https://github.com/ThisWasAryan/MotoBudsDesktopUtility" target="_blank" rel="noreferrer">
          ThisWasAryan / MotoBudsDesktopUtility
        </a>
        {' · '}
        <a href="https://thiswasaryan.in" target="_blank" rel="noreferrer">
          Aryan Raj
        </a>
        {' · v3.0.0'}
      </div>
    </PageTransition>
  );
};
