import { useDeviceStore } from '../store/useDeviceStore';
import { Ear, Headphones, BellRing, ChevronRight, Bluetooth, Zap } from 'lucide-react';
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
      initial={{ opacity: 0, y: 12 }}
      animate={{ opacity: 1, y: 0 }}
      exit={{ opacity: 0, y: -12 }}
      transition={{ duration: 0.25 }}
    >
      <div className="page-header">
        <h1 className="page-title">More</h1>
        <p className="page-subtitle">Device preferences and diagnostics</p>
      </div>

      <div className="settings-group">
        {/* In-Ear Detection */}
        <div className="setting-row">
          <div className="setting-info">
            <div className={`setting-icon ${inEarFeatureEnabled ? 'accent' : ''}`}>
              <Ear size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">In-Ear Detection</span>
              <span className="setting-desc">Auto-pause when earbuds are removed</span>
            </div>
          </div>
          <button className={`toggle ${inEarFeatureEnabled ? 'on' : 'off'}`} onClick={() => setInEarFeature(!inEarFeatureEnabled)}>
            <div className="toggle-thumb" />
          </button>
        </div>

        {/* Minimize to Tray */}
        <div className="setting-row">
          <div className="setting-info">
            <div className={`setting-icon ${minimizeToTray ? 'accent' : ''}`}>
              <Ear size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">Minimize to System Tray</span>
              <span className="setting-desc">Keep running in background when closed</span>
            </div>
          </div>
          <button className={`toggle ${minimizeToTray ? 'on' : 'off'}`} onClick={() => setMinimizeToTray(!minimizeToTray)}>
            <div className="toggle-thumb" />
          </button>
        </div>

        {/* Auto-Connect on Launch */}
        <div className="setting-row">
          <div className="setting-info">
            <div className={`setting-icon ${autoConnect ? 'accent' : ''}`}>
              <Zap size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">Auto-Connect on Launch</span>
              <span className="setting-desc">Connect automatically when registered buds are connected</span>
            </div>
          </div>
          <button
            data-testid="auto-connect-toggle"
            className={`toggle ${autoConnect ? 'on' : 'off'}`}
            onClick={() => setAutoConnect(!autoConnect)}
          >
            <div className="toggle-thumb" />
          </button>
        </div>

        {/* Fit Test */}
        <div className="setting-row" onClick={() => setCurrentView('fit-test')} style={{ cursor: 'pointer' }}>
          <div className="setting-info">
            <div className="setting-icon">
              <Headphones size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">Fit Test</span>
              <span className="setting-desc">Test the earbud seal for optimal audio</span>
            </div>
          </div>
          <ChevronRight size={20} color="var(--text-3)" />
        </div>

        {/* Find My Device */}
        <div className="setting-row" onClick={() => setCurrentView('ring-earbuds')} style={{ cursor: 'pointer' }}>
          <div className="setting-info">
            <div className="setting-icon">
              <BellRing size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">Find My Device</span>
              <span className="setting-desc">Ring lost earbuds</span>
            </div>
          </div>
          <ChevronRight size={20} color="var(--text-3)" />
        </div>

        {/* Re-register MAC ID */}
        <div
          className="setting-row"
          data-testid="reregister-mac-row"
          onClick={handleReregisterMac}
          style={{ cursor: 'pointer' }}
        >
          <div className="setting-info">
            <div className="setting-icon">
              <Bluetooth size={18} />
            </div>
            <div className="setting-text">
              <span className="setting-title">Re-register MAC ID</span>
              <span className="setting-desc">
                {registeredDevice
                  ? `Current: ${registeredDevice.name} (${registeredDevice.mac})`
                  : 'Pick and register a different Bluetooth device'}
              </span>
            </div>
          </div>
          <ChevronRight size={20} color="var(--text-3)" />
        </div>

        {/* Spatial Audio — only for Moto Buds+ */}
        {modelId === 'XT2441-1' && (
          <div className="setting-row">
            <div className="setting-info">
              <div className="setting-icon">
                <Headphones size={18} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Spatial Audio</span>
                <span className="setting-desc">Available on Moto Buds+ only</span>
              </div>
            </div>
          </div>
        )}
      </div>

      <div style={{ marginTop: 'auto', paddingTop: '24px', textAlign: 'center', fontSize: '13px', color: 'var(--text-3)' }}>
        <p style={{ margin: '0 0 6px 0' }}>Made with ❤️ by <a href="https://github.com/ThisWasAryan" target="_blank" rel="noreferrer" style={{ color: 'var(--accent)', textDecoration: 'none', fontWeight: 600 }}>ThisWasAryan</a></p>
        <a href="https://github.com/ThisWasAryan/MotoBudsDesktopUtility" target="_blank" rel="noreferrer" style={{ color: 'var(--text-3)', textDecoration: 'underline' }}>View Repository</a>
      </div>
    </motion.div>
  );
};
