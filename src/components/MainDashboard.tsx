import { useDeviceStore } from '../store/useDeviceStore';
import { useState } from 'react';
import { motion } from 'framer-motion';
import { Zap, Settings, Activity, Ear, MousePointerClick, CheckCircle2, EarOff, Sun, Target, X, Loader2, Power } from 'lucide-react';
import budsInCase from '../assets/buds_in_case.png';

const ANC_MODES = [
  { mode: 0, subMode: 0, label: 'Off', icon: EarOff, ariaLabel: 'Noise control off' },
  { mode: 2, subMode: 0, label: 'Transparency', icon: Sun, ariaLabel: 'Transparency' },
  { mode: 1, subMode: 1, label: 'Noise Cancellation', icon: Target, ariaLabel: 'Noise cancellation' },
] as const;

const NAV_ITEMS = [
  { id: 'sound', label: 'Sound', icon: Activity },
  { id: 'gestures', label: 'Gestures', icon: MousePointerClick },
  { id: 'more', label: 'More', icon: Settings },
] as const;

export const MainDashboard = () => {
  const {
    name, battery, ancMode, setAncMode,
    physicallyInEarL, physicallyInEarR,
    currentView, setCurrentView,
    hiRes, gameMode, volBoost, reconnectStatus,
    disconnect,
  } = useDeviceStore();

  const [hoveredMode, setHoveredMode] = useState<number | null>(null);

  const handleDisconnect = async () => {
    if (window.api?.stopDaemon) {
      await window.api.stopDaemon().catch(() => undefined);
    }
    disconnect();
  };

  const getBatteryClass = (level: number | null) => {
    if (level === null) return '';
    if (level < 10) return 'danger-extreme';
    if (level < 20) return 'danger';
    if (level < 80) return 'warning';
    return 'healthy';
  };

  const renderConnectionStatus = () => {
    switch (reconnectStatus) {
      case 'dropping':
        return (
          <span title="Connection dropping" className="status-icon-wrap">
            <X size={16} color="var(--danger)" />
          </span>
        );
      case 'reconnecting':
        return (
          <span title="Reconnecting" className="status-icon-wrap">
            <Loader2 size={16} color="var(--warning)" className="spinner" />
          </span>
        );
      case 'success':
        return (
          <span title="Reconnected" className="status-icon-wrap blink-green">
            <CheckCircle2 size={16} color="var(--success)" />
          </span>
        );
      default:
        return null;
    }
  };

  const isCaseVisible = battery.inCaseL || battery.inCaseR;
  const activeModeObj = ANC_MODES.find((m) => m.mode === (hoveredMode ?? ancMode)) ?? ANC_MODES[0];

  return (
    <>
      <div className="device-header">
        <div className="device-info">
          <span className="hardware-led" aria-hidden="true" />
          <span className="device-name">{name || 'Moto Buds'}</span>
          {renderConnectionStatus()}
        </div>
        <button
          type="button"
          className="disconnect-icon-btn"
          onClick={() => void handleDisconnect()}
          title="Disconnect"
          aria-label="Disconnect earbuds"
        >
          <Power size={14} />
        </button>
      </div>

      {/* ─── Hero Product Image ─── */}
      <div className="hero-image-container">
        <img src={budsInCase} alt="Moto Buds" className="hero-product-image" />
      </div>

      {/* ─── Battery Telemetry ─── */}
      <div className="battery-section">
        <div className="battery-grid">
          <div className="battery-card">
            <div className="battery-card-header">
              <span className="type-battery-label">Left</span>
              {battery.inCaseL
                ? <Zap size={13} className="charging-icon" />
                : (physicallyInEarL && <Ear size={13} style={{ opacity: 0.55 }} />)}
            </div>
            <div className="battery-value">
              <span className="type-battery">{battery.left !== null ? battery.left : '--'}</span>
              <span className="battery-percent-sign">%</span>
            </div>
            <div className="battery-bar-track">
              <div
                className={`battery-bar-fill ${getBatteryClass(battery.left)}`}
                style={{ width: `${battery.left || 0}%` }}
              />
            </div>
          </div>

          <div className="battery-card">
            <div className="battery-card-header">
              <span className="type-battery-label">Right</span>
              {battery.inCaseR
                ? <Zap size={13} className="charging-icon" />
                : (physicallyInEarR && <Ear size={13} style={{ opacity: 0.55 }} />)}
            </div>
            <div className="battery-value">
              <span className="type-battery">{battery.right !== null ? battery.right : '--'}</span>
              <span className="battery-percent-sign">%</span>
            </div>
            <div className="battery-bar-track">
              <div
                className={`battery-bar-fill ${getBatteryClass(battery.right)}`}
                style={{ width: `${battery.right || 0}%` }}
              />
            </div>
          </div>

          {isCaseVisible && (
            <div className="battery-card">
              <div className="battery-card-header">
                <span className="type-battery-label">Case</span>
                {battery.chargingCase && <Zap size={13} className="charging-icon" />}
              </div>
              <div className="battery-value">
                <span className="type-battery">{battery.case !== null ? battery.case : '--'}</span>
                <span className="battery-percent-sign">%</span>
              </div>
              <div className="battery-bar-track">
                <div
                  className={`battery-bar-fill ${getBatteryClass(battery.case)}`}
                  style={{ width: `${battery.case || 0}%` }}
                />
              </div>
            </div>
          )}
        </div>
      </div>

      {/* ─── ANC Rocker ─── */}
      <div className="anc-section">
        <div className="anc-header-row">
          <span className="type-heading">Noise Control</span>
          <span className="anc-mode-inline">
            {(!physicallyInEarL || !physicallyInEarR) ? 'Insert both buds' : activeModeObj.label}
          </span>
        </div>
        <div className="anc-rocker-wrap">
          {(!physicallyInEarL || !physicallyInEarR) && (
            <div className="anc-disabled-overlay">
              <span className="anc-disabled-text">Insert both earbuds</span>
            </div>
          )}

          <div className="anc-pill-container" onMouseLeave={() => setHoveredMode(null)}>
            {ANC_MODES.map((item) => {
              const Icon = item.icon;
              const isActive = ancMode === item.mode;
              return (
                <button
                  key={item.mode}
                  type="button"
                  className={`anc-pill-btn ${isActive ? 'active' : ''}`}
                  onClick={() => setAncMode(item.mode, item.subMode)}
                  onMouseEnter={() => setHoveredMode(item.mode)}
                  aria-label={item.ariaLabel}
                  aria-pressed={isActive}
                >
                  {isActive && (
                    <motion.div
                      layoutId="anc-shuttle"
                      className="anc-pill-indicator"
                      transition={{ type: 'spring', stiffness: 460, damping: 34 }}
                    />
                  )}
                  <Icon size={18} className="anc-btn-icon" />
                </button>
              );
            })}
          </div>
        </div>
      </div>

      {/* ─── Active Feature LEDs ─── */}
      {(hiRes || gameMode || volBoost) && (
        <div className="status-badges">
          {hiRes && <div className="status-badge"><span className="badge-dot" />LDAC</div>}
          {gameMode && <div className="status-badge"><span className="badge-dot" />Low Latency</div>}
          {volBoost && <div className="status-badge"><span className="badge-dot" />Vol Boost</div>}
        </div>
      )}

      {/* ─── Navigation ─── */}
      <div className="nav-section">
        <div className="nav-list">
          {NAV_ITEMS.map((item) => {
            const Icon = item.icon;
            const isActive = currentView === item.id || (item.id === 'sound' && currentView === 'equalizer') || (item.id === 'more' && (currentView === 'fit-test' || currentView === 'ring-earbuds'));
            return (
              <button
                key={item.id}
                type="button"
                className={`nav-item ${isActive ? 'active' : ''}`}
                onClick={() => setCurrentView(item.id)}
              >
                {isActive && (
                  <motion.div
                    layoutId="nav-active-pill"
                    className="nav-active-pill"
                    transition={{ type: 'spring', stiffness: 440, damping: 34 }}
                  />
                )}
                <Icon size={17} className="nav-item-icon" />
                <span className="nav-item-label">{item.label}</span>
              </button>
            );
          })}
        </div>
      </div>
    </>
  );
};
