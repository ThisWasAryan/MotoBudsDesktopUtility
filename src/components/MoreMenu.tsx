import { useDeviceStore } from '../store/useDeviceStore';
import { Ear, Headphones, BellRing, ChevronRight, Bluetooth, Zap, AppWindow } from 'lucide-react';
import { motion } from 'framer-motion';

export const MoreMenu = () => {
  const {
    modelId,
    inEarFeatureEnabled,
    setInEarFeature,
    setCurrentView,
    minimizeToTray,
    setMinimizeToTray,
    autoConnect,
    setAutoConnect,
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
    <motion.div
      className="right-content"
      initial={{ opacity: 0, y: 6 }}
      animate={{ opacity: 1, y: 0 }}
      exit={{ opacity: 0, y: -6 }}
      transition={{ duration: 0.18, ease: [0.16, 1, 0.3, 1] }}
    >
      <div className="page-header">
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
        </div>

        <div className="settings-group">
          <div className="setting-row interactive" onClick={() => setCurrentView('fit-test')}>
            <div className="setting-info">
              <div className="setting-icon">
                <Headphones size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Fit Test</span>
                <span className="setting-desc">Ear tip seal check</span>
              </div>
            </div>
            <ChevronRight size={17} color="var(--text-3)" />
          </div>

          <div className="setting-row interactive" onClick={() => setCurrentView('ring-earbuds')}>
            <div className="setting-info">
              <div className="setting-icon">
                <BellRing size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Find My Device</span>
                <span className="setting-desc">Ring earbuds</span>
              </div>
            </div>
            <ChevronRight size={17} color="var(--text-3)" />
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
      </div>

      <div className="more-footer">
        <a href="https://github.com/ThisWasAryan/MotoBudsDesktopUtility" target="_blank" rel="noreferrer">
          ThisWasAryan / MotoBudsDesktopUtility
        </a>
      </div>
    </motion.div>
  );
};
