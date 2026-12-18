import { useEffect, useState } from 'react';
import { Battery, Ear, EarOff, Sun, Target, Waves, Zap } from 'lucide-react';
import { useDeviceStore, formatRelativeAge, getBatteryClass } from '../store/useDeviceStore';

const ANC_CYCLE = [
  { mode: 0, subMode: 0, label: 'Off', icon: EarOff },
  { mode: 2, subMode: 0, label: 'Transparency', icon: Sun },
  { mode: 1, subMode: 1, label: 'Adaptive', icon: Waves },
  { mode: 1, subMode: 3, label: 'Noise Cancellation', icon: Target },
] as const;

export const SubviewStatusBar = () => {
  const {
    battery,
    lastCaseBattery,
    ancMode,
    ancSubMode,
    setAncMode,
    physicallyInEarL,
    physicallyInEarR,
  } = useDeviceStore();

  const [now, setNow] = useState(() => Date.now());

  useEffect(() => {
    const timer = setInterval(() => setNow(Date.now()), 60000);
    return () => clearInterval(timer);
  }, []);

  const bothInEar = physicallyInEarL && physicallyInEarR;
  const isCaseVisible = battery.case !== null && (battery.inCaseL || battery.inCaseR || battery.case >= 0);
  const currentIdx = ANC_CYCLE.findIndex((m) => m.mode === ancMode && m.subMode === ancSubMode);
  const currentAnc = ANC_CYCLE[currentIdx >= 0 ? currentIdx : 0];
  const nextAnc = ANC_CYCLE[((currentIdx >= 0 ? currentIdx : 0) + 1) % ANC_CYCLE.length];
  const AncIcon = currentAnc.icon;

  return (
    <footer className="subview-status-bar" data-testid="subview-status-bar" aria-label="Device status">
      <div className="subview-status-batteries">
        <div className="subview-batt-pill">
          <div className="subview-batt-top">
            <span className="subview-batt-label">L</span>
            {battery.inCaseL
              ? <Zap size={11} className="charging-icon" />
              : (physicallyInEarL && <Ear size={11} className="subview-ear-icon" />)}
            <span className="subview-batt-val">{battery.left !== null ? `${battery.left}%` : '--%'}</span>
          </div>
          <div className="subview-batt-track">
            <div className={`battery-bar-fill ${getBatteryClass(battery.left)}`} style={{ transform: `scaleX(${(battery.left ?? 0) / 100})` }} />
          </div>
        </div>

        <div className="subview-batt-pill">
          <div className="subview-batt-top">
            <span className="subview-batt-label">R</span>
            {battery.inCaseR
              ? <Zap size={11} className="charging-icon" />
              : (physicallyInEarR && <Ear size={11} className="subview-ear-icon" />)}
            <span className="subview-batt-val">{battery.right !== null ? `${battery.right}%` : '--%'}</span>
          </div>
          <div className="subview-batt-track">
            <div className={`battery-bar-fill ${getBatteryClass(battery.right)}`} style={{ transform: `scaleX(${(battery.right ?? 0) / 100})` }} />
          </div>
        </div>

        {isCaseVisible ? (
          <div className="subview-batt-pill">
            <div className="subview-batt-top">
              <span className="subview-batt-label">Case</span>
              {battery.chargingCase && <Zap size={11} className="charging-icon" />}
              <span className="subview-batt-val">{battery.case !== null ? `${battery.case}%` : '--%'}</span>
            </div>
            <div className="subview-batt-track">
              <div className={`battery-bar-fill ${getBatteryClass(battery.case)}`} style={{ transform: `scaleX(${(battery.case ?? 0) / 100})` }} />
            </div>
          </div>
        ) : (
          lastCaseBattery && (
            <div
              className="subview-case-muted"
              title="Case battery refreshes when an earbud is placed inside the case"
            >
              <Battery size={12} />
              <span>Case {lastCaseBattery.level}% · {formatRelativeAge(lastCaseBattery.updatedAt, now)}</span>
            </div>
          )
        )}
      </div>

      <button
        type="button"
        className={`subview-anc-cycle-btn ${ancMode !== 0 ? 'active' : ''}`}
        data-testid="subview-anc-cycle"
        disabled={!bothInEar}
        onClick={() => setAncMode(nextAnc.mode, nextAnc.subMode)}
        title={bothInEar ? `Switch to ${nextAnc.label}` : 'Insert both earbuds to switch Noise Control'}
      >
        <AncIcon size={14} />
        <span>{bothInEar ? currentAnc.label : 'Insert both buds'}</span>
      </button>
    </footer>
  );
};
