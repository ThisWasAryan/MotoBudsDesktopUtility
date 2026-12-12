import { useDeviceStore } from '../store/useDeviceStore';
import { Ear, Headphones, ChevronRight, ChevronLeft, Bluetooth, Zap, AppWindow, Terminal } from 'lucide-react';
import { PageTransition } from './PageTransition';

export const MoreMenu = () => {
  const {
    modelId,
    inEarFeatureEnabled,
    setInEarFeature,
    goBack,
    minimizeToTray,
    setMinimizeToTray,
    autoConnect,
    setAutoConnect,
    developerMode,
    setDeveloperMode,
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
          <div className="setting-row interactive" onClick={() => setInEarFeature(!inEarFeatureEnabled)}>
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
          </div>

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

          {modelId === 'XT2441-1' && (
            <div className="setting-row">
              <div className="setting-info">
                <div className="setting-icon">
                  <Headphones size={17} />
                </div>
                <div className="setting-text">
                  <span className="setting-title">Spatial Audio</span>
                  <span className="setting-desc">Moto Buds+</span>
                </div>
              </div>
            </div>
          )}
        </div>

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
