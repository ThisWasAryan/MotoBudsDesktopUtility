import { useEffect, useState } from 'react';
import { createPortal } from 'react-dom';
import { motion, AnimatePresence } from 'framer-motion';
import { PageTransition } from './PageTransition';
import {
  Activity,
  AlertTriangle,
  Battery,
  BellRing,
  CheckCircle2,
  ChevronRight,
  Ear,
  EarOff,
  Gamepad2,
  Headphones,
  Loader2,
  MousePointerClick,
  Settings,
  Sliders,
  Sun,
  Target,
  Volume2,
  VolumeX,
  X,
  Zap,
} from 'lucide-react';
import {
  useDeviceStore,
  EQ_PRESETS,
  formatRelativeAge,
  getBatteryClass,
} from '../store/useDeviceStore';
import budsInCase from '../assets/buds_in_case.png';

const QUICK_PRESETS = ['Flat', 'Bass Boost', 'Vocal', 'Electronic', 'Brilliant Treble'] as const;

const ANC_MODES = [
  { mode: 0, subMode: 0, shortLabel: 'Off', label: 'Off', icon: EarOff, ariaLabel: 'Noise control off' },
  { mode: 2, subMode: 0, shortLabel: 'Transparency', label: 'Transparency', icon: Sun, ariaLabel: 'Transparency' },
  { mode: 1, subMode: 1, shortLabel: 'ANC', label: 'Noise Cancellation', icon: Target, ariaLabel: 'Noise cancellation' },
] as const;

export const OverviewPanel = () => {
  const {
    name,
    reconnectStatus,
    battery,
    lastCaseBattery,
    ancMode,
    setAncMode,
    physicallyInEarL,
    physicallyInEarR,
    eqBands,
    eqPreset,
    setEqBands,
    setEqPreset,
    hiRes,
    setHiRes,
    gameMode,
    setGameMode,
    volBoost,
    setVolBoost,
    inEarFeatureEnabled,
    setInEarFeature,
    minimizeToTray,
    setMinimizeToTray,
    autoConnect,
    setAutoConnect,
    fitTestRunning,
    fitTestResultL,
    fitTestResultR,
    fmdLeft,
    fmdRight,
    setFmd,
    setCurrentView,
  } = useDeviceStore();

  const [conflictDialog, setConflictDialog] = useState<'game' | 'hires' | null>(null);
  const [fmdWarningTarget, setFmdWarningTarget] = useState<'left' | 'right' | 'both' | null>(null);
  const [now, setNow] = useState(() => Date.now());

  useEffect(() => {
    const timer = setInterval(() => setNow(Date.now()), 60000);
    return () => clearInterval(timer);
  }, []);

  const bothInEar = physicallyInEarL && physicallyInEarR;
  const bothRinging = fmdLeft && fmdRight;
  const isCaseVisible = battery.case !== null && (battery.inCaseL || battery.inCaseR || battery.case >= 0);
  const showLastKnownCase = !isCaseVisible && lastCaseBattery !== null;

  const stageToneClass =
    ancMode === 1 ? 'stage-anc' : ancMode === 2 ? 'stage-transparency' : 'stage-off';

  const renderConnectionStatus = () => {
    switch (reconnectStatus) {
      case 'dropping':
        return (
          <span title="Connection dropping" className="status-icon-wrap">
            <X size={15} color="var(--danger)" />
          </span>
        );
      case 'reconnecting':
        return (
          <span title="Reconnecting" className="status-icon-wrap">
            <Loader2 size={15} color="var(--warning)" className="spinner" />
          </span>
        );
      case 'success':
        return (
          <span title="Reconnected" className="status-icon-wrap blink-green">
            <CheckCircle2 size={15} color="var(--success)" />
          </span>
        );
      default:
        return null;
    }
  };

  const handleSelectPreset = (e: React.MouseEvent, presetName: string) => {
    e.stopPropagation();
    const bands = EQ_PRESETS[presetName];
    if (!bands) return;
    setEqPreset(presetName);
    setEqBands(bands);
  };

  const handleToggleHiRes = (e: React.MouseEvent) => {
    e.stopPropagation();
    if (!hiRes && gameMode) {
      setConflictDialog('hires');
    } else {
      setHiRes(!hiRes);
    }
  };

  const handleToggleGameMode = (e: React.MouseEvent) => {
    e.stopPropagation();
    if (!gameMode && hiRes) {
      setConflictDialog('game');
    } else {
      setGameMode(!gameMode);
    }
  };

  const confirmAudioConflict = () => {
    if (conflictDialog === 'hires') {
      setGameMode(false);
      setTimeout(() => setHiRes(true), 300);
    } else if (conflictDialog === 'game') {
      setHiRes(false);
      setTimeout(() => setGameMode(true), 300);
    }
    setConflictDialog(null);
  };

  const handleRingLeft = (e: React.MouseEvent) => {
    e.stopPropagation();
    if (fmdLeft) {
      setFmd(false, fmdRight);
      return;
    }
    if (physicallyInEarL) {
      setFmdWarningTarget('left');
      return;
    }
    setFmd(true, fmdRight);
  };

  const handleRingRight = (e: React.MouseEvent) => {
    e.stopPropagation();
    if (fmdRight) {
      setFmd(fmdLeft, false);
      return;
    }
    if (physicallyInEarR) {
      setFmdWarningTarget('right');
      return;
    }
    setFmd(fmdLeft, true);
  };

  const handleRingBoth = (e: React.MouseEvent) => {
    e.stopPropagation();
    if (bothRinging) {
      setFmd(false, false);
      return;
    }
    if (physicallyInEarL || physicallyInEarR) {
      setFmdWarningTarget('both');
      return;
    }
    setFmd(true, true);
  };

  const confirmFmdRing = () => {
    if (fmdWarningTarget === 'left') setFmd(true, fmdRight);
    else if (fmdWarningTarget === 'right') setFmd(fmdLeft, true);
    else if (fmdWarningTarget === 'both') setFmd(true, true);
    setFmdWarningTarget(null);
  };

  const renderFitBadge = () => {
    if (fitTestRunning) return <span className="overview-badge active">Testing</span>;
    if (fitTestResultL !== null && fitTestResultR !== null) {
      const good = fitTestResultL === 1 && fitTestResultR === 1;
      return (
        <span className={`overview-badge ${good ? 'good' : 'warn'}`}>
          {good ? 'Good Fit' : 'Adjust Fit'}
        </span>
      );
    }
    return <span className="overview-badge">Ready</span>;
  };

  const gridStagger = {
    center: {
      transition: {
        staggerChildren: 0.025,
      },
    },
  };

  const cardItemVariant = {
    enter: { opacity: 0, y: 8 },
    center: {
      opacity: 1,
      y: 0,
      transition: { duration: 0.2, ease: [0.16, 1, 0.3, 1] as const },
    },
    exit: { opacity: 0 },
  };

  return (
    <PageTransition className="welcome-panel">
        {/* ─── Unified Hero Stage: Buds + Device Name + Battery Telemetry + Single Noise Control ─── */}
        <section className={`welcome-hero-stage ${stageToneClass}`}>
          <div className="overview-hero-media">
            <div className="welcome-stage-glow" aria-hidden="true" />
            <img src={budsInCase} alt={name || 'Moto Buds'} className="welcome-image" />
            <div className="overview-device-identity">
              <h1 className="overview-device-name">{name || 'Moto Buds'}</h1>
              {renderConnectionStatus()}
            </div>
          </div>

          <div className="overview-hero-telemetry">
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
                    style={{ transform: `scaleX(${(battery.left ?? 0) / 100})` }}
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
                    style={{ transform: `scaleX(${(battery.right ?? 0) / 100})` }}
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
                      style={{ transform: `scaleX(${(battery.case ?? 0) / 100})` }}
                    />
                  </div>
                </div>
              )}
            </div>

            {showLastKnownCase && lastCaseBattery && (
              <div
                className="case-last-seen"
                data-testid="case-last-seen"
                title="Live case battery refreshes when an earbud is placed inside the case"
              >
                <Battery size={11} />
                <span>
                  Case last seen {lastCaseBattery.level}% · {formatRelativeAge(lastCaseBattery.updatedAt, now)}
                </span>
              </div>
            )}

            <div className="overview-anc-block">
              <div className="anc-header-row">
                <span className="type-heading">Noise Control</span>
              </div>
              <div className="anc-rocker-wrap">
                {!bothInEar && (
                  <div className="anc-disabled-overlay">
                    <span className="anc-disabled-text">Insert both earbuds</span>
                  </div>
                )}

                <div className="anc-pill-container">
                  {ANC_MODES.map((item) => {
                    const Icon = item.icon;
                    const isActive = ancMode === item.mode;
                    return (
                      <button
                        key={item.mode}
                        type="button"
                        className={`anc-pill-btn ${isActive ? 'active' : ''}`}
                        onClick={() => setAncMode(item.mode, item.subMode)}
                        aria-label={item.ariaLabel}
                      >
                        {isActive && (
                          <motion.span
                            layoutId="ancActivePill"
                            className="anc-pill-indicator"
                            transition={{ type: 'spring', stiffness: 460, damping: 34 }}
                          />
                        )}
                        <Icon size={15} className="anc-btn-icon" />
                        <span className="anc-btn-label">{item.shortLabel}</span>
                      </button>
                    );
                  })}
                </div>
              </div>
            </div>
          </div>
        </section>

        {/* ─── Unified Interactive Controls & Modules Grid ─── */}
        <motion.div className="welcome-quick-grid" variants={gridStagger}>
          <motion.div
            role="button"
            tabIndex={0}
            variants={cardItemVariant}
            className="welcome-quick-card welcome-eq-card"
            onClick={() => setCurrentView('equalizer')}
            onKeyDown={(e) => {
              if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                setCurrentView('equalizer');
              }
            }}
          >
            <div className="overview-card-top">
              <div className="overview-card-heading">
                <div className="setting-icon"><Sliders size={16} /></div>
                <div className="setting-text">
                  <span className="setting-title">10-Band EQ</span>
                  <span className="setting-desc">{eqPreset}</span>
                </div>
              </div>
              <div className="overview-card-meta">
                <span className="overview-open-hint">Studio Faders</span>
                <ChevronRight size={15} />
              </div>
            </div>

            <div className="eq-mini-spectrum" aria-label="Active 10-band EQ curve">
              {eqBands.map((gain, idx) => {
                const normalized = Math.max(0, Math.min(1, (gain + 3) / 6));
                const scale = +(0.2 + normalized * 0.76).toFixed(3);
                const isBoosted = gain > 0.25;
                const isCut = gain < -0.25;
                return (
                  <div key={idx} className="eq-mini-col">
                    <div className="eq-mini-track">
                      <div
                        className={`eq-mini-bar ${isBoosted ? 'boost' : isCut ? 'cut' : ''}`}
                        style={{
                          transform: `scaleY(${scale})`,
                          transitionDelay: `${idx * 14}ms`,
                        }}
                      />
                    </div>
                  </div>
                );
              })}
            </div>

            <div className="overview-chip-row" onClick={(e) => e.stopPropagation()}>
              {QUICK_PRESETS.map((preset) => (
                <button
                  key={preset}
                  type="button"
                  className={`overview-chip ${eqPreset === preset ? 'active' : ''}`}
                  onClick={(e) => handleSelectPreset(e, preset)}
                >
                  {preset}
                </button>
              ))}
            </div>
          </motion.div>

          <motion.div
            role="button"
            tabIndex={0}
            variants={cardItemVariant}
            className="welcome-quick-card overview-control-card"
            onClick={() => setCurrentView('sound')}
            onKeyDown={(e) => {
              if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                setCurrentView('sound');
              }
            }}
          >
            <div className="overview-card-top">
              <div className="overview-card-heading">
                <div className="setting-icon"><Activity size={16} /></div>
                <div className="setting-text">
                  <span className="setting-title">Sound &amp; LDAC</span>
                  <span className="setting-desc">
                    {hiRes ? 'LDAC Hi-Res' : gameMode ? 'Low Latency' : 'Standard Audio'}
                  </span>
                </div>
              </div>
              <ChevronRight size={15} className="overview-chevron" />
            </div>

            <div className="overview-chip-row" onClick={(e) => e.stopPropagation()}>
              <button
                type="button"
                className={`overview-chip ${hiRes ? 'active' : ''}`}
                onClick={handleToggleHiRes}
              >
                <Activity size={12} />
                <span>Hi-Res</span>
              </button>
              <button
                type="button"
                className={`overview-chip ${gameMode ? 'active' : ''}`}
                onClick={handleToggleGameMode}
              >
                <Gamepad2 size={12} />
                <span>Game Mode</span>
              </button>
              <button
                type="button"
                className={`overview-chip ${volBoost ? 'active' : ''}`}
                onClick={(e) => {
                  e.stopPropagation();
                  setVolBoost(!volBoost);
                }}
              >
                <Volume2 size={12} />
                <span>Volume Boost</span>
              </button>
            </div>
          </motion.div>

          <motion.div
            role="button"
            tabIndex={0}
            variants={cardItemVariant}
            className="welcome-quick-card overview-control-card"
            onClick={() => setCurrentView('more')}
            onKeyDown={(e) => {
              if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                setCurrentView('more');
              }
            }}
          >
            <div className="overview-card-top">
              <div className="overview-card-heading">
                <div className="setting-icon"><Settings size={16} /></div>
                <div className="setting-text">
                  <span className="setting-title">Preferences</span>
                  <span className="setting-desc">Detection, tray &amp; more settings</span>
                </div>
              </div>
              <ChevronRight size={15} className="overview-chevron" />
            </div>

            <div className="overview-chip-row" onClick={(e) => e.stopPropagation()}>
              <button
                type="button"
                className={`overview-chip ${inEarFeatureEnabled ? 'active' : ''}`}
                onClick={(e) => {
                  e.stopPropagation();
                  setInEarFeature(!inEarFeatureEnabled);
                }}
              >
                <span>In-Ear</span>
              </button>
              <button
                type="button"
                className={`overview-chip ${minimizeToTray ? 'active' : ''}`}
                onClick={(e) => {
                  e.stopPropagation();
                  setMinimizeToTray(!minimizeToTray);
                }}
              >
                <span>Tray</span>
              </button>
              <button
                type="button"
                className={`overview-chip ${autoConnect ? 'active' : ''}`}
                onClick={(e) => {
                  e.stopPropagation();
                  setAutoConnect(!autoConnect);
                }}
              >
                <span>Auto-Connect</span>
              </button>
            </div>
          </motion.div>

          <motion.button
            type="button"
            variants={cardItemVariant}
            whileTap={{ scale: 0.988 }}
            className="welcome-quick-card"
            onClick={() => setCurrentView('gestures')}
          >
            <div className="setting-icon"><MousePointerClick size={16} /></div>
            <div className="setting-text">
              <span className="setting-title">Touch Gestures</span>
              <span className="setting-desc">Configure tap, triple-tap &amp; hold actions</span>
            </div>
            <ChevronRight size={15} className="overview-chevron" />
          </motion.button>

          <motion.button
            type="button"
            variants={cardItemVariant}
            whileTap={{ scale: 0.988 }}
            className="welcome-quick-card"
            onClick={() => setCurrentView('fit-test')}
          >
            <div className="setting-icon"><Headphones size={16} /></div>
            <div className="setting-text">
              <span className="setting-title">Ear Tip Fit Test</span>
              <span className="setting-desc">Acoustic seal check</span>
            </div>
            {renderFitBadge()}
            <ChevronRight size={15} className="overview-chevron" />
          </motion.button>

          <motion.div
            role="button"
            tabIndex={0}
            variants={cardItemVariant}
            className="welcome-quick-card welcome-fmd-card"
            onClick={() => setCurrentView('ring-earbuds')}
            onKeyDown={(e) => {
              if (e.key === 'Enter' || e.key === ' ') {
                e.preventDefault();
                setCurrentView('ring-earbuds');
              }
            }}
          >
            <div className="overview-card-heading">
              <div className="setting-icon"><BellRing size={16} /></div>
              <div className="setting-text">
                <span className="setting-title">Find My Device</span>
                <span className="setting-desc">Ring individual or both earbuds</span>
              </div>
            </div>

            <div className="overview-fmd-actions" onClick={(e) => e.stopPropagation()}>
              <button
                type="button"
                className={`overview-chip ${fmdLeft ? 'danger' : ''}`}
                disabled={battery.inCaseL}
                title={battery.inCaseL ? 'Left earbud is inside the case' : undefined}
                onClick={handleRingLeft}
              >
                {fmdLeft ? <VolumeX size={12} /> : <Volume2 size={12} />}
                <span>{fmdLeft ? 'Stop Left' : 'Ring Left'}</span>
              </button>

              <button
                type="button"
                className={`overview-chip ${fmdRight ? 'danger' : ''}`}
                disabled={battery.inCaseR}
                title={battery.inCaseR ? 'Right earbud is inside the case' : undefined}
                onClick={handleRingRight}
              >
                {fmdRight ? <VolumeX size={12} /> : <Volume2 size={12} />}
                <span>{fmdRight ? 'Stop Right' : 'Ring Right'}</span>
              </button>

              <button
                type="button"
                className={`overview-chip ${bothRinging ? 'danger' : ''}`}
                disabled={battery.inCaseL && battery.inCaseR}
                title={battery.inCaseL && battery.inCaseR ? 'Both earbuds are inside the case' : undefined}
                onClick={handleRingBoth}
              >
                {bothRinging ? <VolumeX size={12} /> : <BellRing size={12} />}
                <span>{bothRinging ? 'Stop Both' : 'Ring Both'}</span>
              </button>

              <ChevronRight size={15} className="overview-chevron" onClick={() => setCurrentView('ring-earbuds')} />
            </div>
          </motion.div>
        </motion.div>

      {createPortal(
        <AnimatePresence>
          {conflictDialog && (
            <motion.div
              className="dialog-overlay"
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              exit={{ opacity: 0 }}
            >
              <motion.div
                className="dialog-card"
                initial={{ scale: 0.96, opacity: 0 }}
                animate={{ scale: 1, opacity: 1 }}
                exit={{ scale: 0.96, opacity: 0 }}
                transition={{ duration: 0.18 }}
              >
                <div className="dialog-header">
                  <div className="dialog-icon">
                    <AlertTriangle size={18} />
                  </div>
                  <span className="dialog-title">Switch Audio Mode?</span>
                </div>
                <p className="dialog-body">
                  Enabling {conflictDialog === 'hires' ? 'Hi-Res Audio' : 'Game Mode'} will turn off{' '}
                  {conflictDialog === 'hires' ? 'Game Mode' : 'Hi-Res Audio'}.
                </p>
                <div className="dialog-actions">
                  <button type="button" className="dialog-btn dialog-btn-secondary" onClick={() => setConflictDialog(null)}>
                    Cancel
                  </button>
                  <button type="button" className="dialog-btn dialog-btn-primary" onClick={confirmAudioConflict}>
                    Switch
                  </button>
                </div>
              </motion.div>
            </motion.div>
          )}
        </AnimatePresence>,
        document.body
      )}

      {createPortal(
        <AnimatePresence>
          {fmdWarningTarget && (
            <motion.div
              className="dialog-overlay"
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              exit={{ opacity: 0 }}
            >
              <motion.div
                className="dialog-card"
                initial={{ scale: 0.95, opacity: 0 }}
                animate={{ scale: 1, opacity: 1 }}
                exit={{ scale: 0.95, opacity: 0 }}
                transition={{ duration: 0.2 }}
              >
                <div className="dialog-header">
                  <div className="dialog-icon danger">
                    <AlertTriangle size={18} />
                  </div>
                  <span className="dialog-title">Earbud In-Ear Warning</span>
                </div>
                <p className="dialog-body">
                  {fmdWarningTarget === 'both'
                    ? 'At least one earbud is detected inside your ear. Ringing now may be uncomfortably loud. Ring anyway?'
                    : `The ${fmdWarningTarget} earbud is detected inside your ear. Ringing it now may be uncomfortably loud. Ring anyway?`}
                </p>
                <div className="dialog-actions">
                  <button type="button" className="dialog-btn dialog-btn-secondary" onClick={() => setFmdWarningTarget(null)}>
                    Cancel
                  </button>
                  <button
                    type="button"
                    className="dialog-btn dialog-btn-danger"
                    onClick={confirmFmdRing}
                  >
                    Ring Anyway
                  </button>
                </div>
              </motion.div>
            </motion.div>
          )}
        </AnimatePresence>,
        document.body
      )}
    </PageTransition>
  );
};
