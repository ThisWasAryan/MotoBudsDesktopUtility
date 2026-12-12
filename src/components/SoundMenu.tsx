import { useState } from 'react';
import { createPortal } from 'react-dom';
import { useDeviceStore } from '../store/useDeviceStore';
import { Gamepad2, Volume2, Activity, Radio, AlertTriangle, Sliders, ChevronRight, ChevronLeft } from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';
import { PageTransition } from './PageTransition';
import { SubviewStatusBar } from './SubviewStatusBar';

export const SoundMenu = () => {
  const { name, gameMode, setGameMode, volBoost, setVolBoost, hiRes, setHiRes, setCurrentView, goBack } = useDeviceStore();
  const [conflictDialog, setConflictDialog] = useState<'game' | 'hires' | null>(null);

  const handleToggleHiRes = () => {
    if (!hiRes && gameMode) {
      setConflictDialog('hires');
    } else {
      setHiRes(!hiRes);
    }
  };

  const handleToggleGameMode = () => {
    if (!gameMode && hiRes) {
      setConflictDialog('game');
    } else {
      setGameMode(!gameMode);
    }
  };

  const confirmConflict = () => {
    if (conflictDialog === 'hires') {
      setGameMode(false);
      setTimeout(() => setHiRes(true), 300);
    } else if (conflictDialog === 'game') {
      setHiRes(false);
      setTimeout(() => setGameMode(true), 300);
    }
    setConflictDialog(null);
  };

  return (
    <PageTransition className="right-content">
        <div className="page-header">
          <button type="button" className="subview-back-btn" onClick={goBack}>
            <ChevronLeft size={14} />
            <span>Back</span>
          </button>
          <h1 className="page-title">Sound</h1>
        </div>

        <div className="settings-group">
          {name === 'Moto Buds+' && (
            <div className="setting-row">
              <div className="setting-info">
                <div className="setting-icon">
                  <Radio size={17} />
                </div>
                <div className="setting-text">
                  <span className="setting-title">Spatial Audio</span>
                  <span className="setting-desc">Immersive three-dimensional soundstage</span>
                </div>
              </div>
            </div>
          )}

          <div className="setting-row interactive" onClick={handleToggleHiRes}>
            <div className="setting-info">
              <div className={`setting-icon ${hiRes ? 'accent' : ''}`}>
                <Activity size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Hi-Res Audio</span>
                <span className="setting-desc">High-bitrate LDAC codec (earbuds briefly reconnect)</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Hi-Res Audio"
              className={`toggle ${hiRes ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                handleToggleHiRes();
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          <div className="setting-row interactive" onClick={handleToggleGameMode}>
            <div className="setting-info">
              <div className={`setting-icon ${gameMode ? 'accent' : ''}`}>
                <Gamepad2 size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Game Mode</span>
                <span className="setting-desc">Minimize audio latency for gaming and video</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Game Mode"
              className={`toggle ${gameMode ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                handleToggleGameMode();
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          <div className="setting-row interactive" onClick={() => setVolBoost(!volBoost)}>
            <div className="setting-info">
              <div className={`setting-icon ${volBoost ? 'accent' : ''}`}>
                <Volume2 size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Volume Boost</span>
                <span className="setting-desc">Increase maximum earbud volume output</span>
              </div>
            </div>
            <button
              type="button"
              aria-label="Toggle Volume Boost"
              className={`toggle ${volBoost ? 'on' : 'off'}`}
              onClick={(e) => {
                e.stopPropagation();
                setVolBoost(!volBoost);
              }}
            >
              <div className="toggle-thumb" />
            </button>
          </div>

          <div className="setting-row interactive" onClick={() => setCurrentView('equalizer')}>
            <div className="setting-info">
              <div className="setting-icon">
                <Sliders size={17} />
              </div>
              <div className="setting-text">
                <span className="setting-title">Equalizer</span>
                <span className="setting-desc">Custom 10-band sound tuning and presets</span>
              </div>
            </div>
            <ChevronRight size={17} color="var(--text-3)" />
          </div>
        </div>

        <SubviewStatusBar />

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
                  <button type="button" className="dialog-btn dialog-btn-primary" onClick={confirmConflict}>
                    Switch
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
