import { useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { useDeviceStore } from '../store/useDeviceStore';
import { Volume2, VolumeX, BellRing, AlertTriangle } from 'lucide-react';
import leftBud from '../assets/left_bud.png';
import rightBud from '../assets/right_bud.png';

export const FindMyDevice = () => {
  const {
    fmdLeft, fmdRight, setFmd, battery,
    physicallyInEarL, physicallyInEarR,
  } = useDeviceStore();

  const [showWarning, setShowWarning] = useState<'left' | 'right' | null>(null);

  const handleRingLeft = () => {
    if (fmdLeft) {
      setFmd(false, fmdRight);
    } else if (physicallyInEarL) {
      setShowWarning('left');
    } else {
      setFmd(true, fmdRight);
    }
  };

  const handleRingRight = () => {
    if (fmdRight) {
      setFmd(fmdLeft, false);
    } else if (physicallyInEarR) {
      setShowWarning('right');
    } else {
      setFmd(fmdLeft, true);
    }
  };

  const confirmRing = () => {
    if (showWarning === 'left') {
      setFmd(true, fmdRight);
    } else if (showWarning === 'right') {
      setFmd(fmdLeft, true);
    }
    setShowWarning(null);
  };

  const handleStopAll = () => {
    setFmd(false, false);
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
        <h1 className="page-title">Find My Device</h1>
      </div>

      <div className="fmd-content">
        <div className="fmd-warning-banner">
          <span className="fmd-warning-title">Remove from ears before ringing</span>
        </div>

        <div className="fmd-grid">
          <div className="fmd-bud-card">
            {fmdLeft && (
              <motion.div
                className="fmd-ring-pulse"
                animate={{ scale: [1, 1.03, 1], opacity: [0.55, 0.15, 0.55] }}
                transition={{ duration: 1.5, repeat: Infinity }}
              />
            )}
            <div className="fmd-bud-image-wrap">
              <img src={leftBud} alt="Left Earbud" className="fmd-bud-image" />
            </div>
            <h2 className="fmd-bud-title">Left Earbud</h2>
            <span className="type-battery-label">
              {battery.inCaseL ? 'In Case' : 'Out of Case'}
            </span>
            <button
              type="button"
              className={`fmd-ring-btn ${fmdLeft ? 'ringing' : ''}`}
              onClick={handleRingLeft}
              disabled={battery.inCaseL}
            >
              {fmdLeft ? <VolumeX size={16} /> : <Volume2 size={16} />}
              <span>{fmdLeft ? 'Stop Ringing' : 'Ring Left'}</span>
            </button>
          </div>

          <div className="fmd-bud-card">
            {fmdRight && (
              <motion.div
                className="fmd-ring-pulse"
                animate={{ scale: [1, 1.03, 1], opacity: [0.55, 0.15, 0.55] }}
                transition={{ duration: 1.5, repeat: Infinity }}
              />
            )}
            <div className="fmd-bud-image-wrap">
              <img src={rightBud} alt="Right Earbud" className="fmd-bud-image" />
            </div>
            <h2 className="fmd-bud-title">Right Earbud</h2>
            <span className="type-battery-label">
              {battery.inCaseR ? 'In Case' : 'Out of Case'}
            </span>
            <button
              type="button"
              className={`fmd-ring-btn ${fmdRight ? 'ringing' : ''}`}
              onClick={handleRingRight}
              disabled={battery.inCaseR}
            >
              {fmdRight ? <VolumeX size={16} /> : <Volume2 size={16} />}
              <span>{fmdRight ? 'Stop Ringing' : 'Ring Right'}</span>
            </button>
          </div>
        </div>

        {(fmdLeft || fmdRight) && (
          <button type="button" className="fmd-stop-all-btn" onClick={handleStopAll}>
            <BellRing size={16} />
            <span>Stop All Ringing</span>
          </button>
        )}
      </div>

      <AnimatePresence>
        {showWarning && (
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
                The {showWarning} earbud is detected inside your ear. Ringing it now may be uncomfortably loud. Ring anyway?
              </p>
              <div className="dialog-actions">
                <button type="button" className="dialog-btn dialog-btn-secondary" onClick={() => setShowWarning(null)}>
                  Cancel
                </button>
                <button type="button" className="dialog-btn dialog-btn-danger" onClick={confirmRing}>
                  Ring Anyway
                </button>
              </div>
            </motion.div>
          </motion.div>
        )}
      </AnimatePresence>
    </motion.div>
  );
};
