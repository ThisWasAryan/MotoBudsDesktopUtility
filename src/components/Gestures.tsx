import { useDeviceStore } from '../store/useDeviceStore';
import { MousePointerClick, Repeat, Timer, Ear, ChevronLeft } from 'lucide-react';
import { PageTransition } from './PageTransition';
import { SubviewStatusBar } from './SubviewStatusBar';

const gestureOptions = [
  { value: 0, label: 'None' },
  { value: 1, label: 'Play / Pause' },
  { value: 2, label: 'Previous Track' },
  { value: 3, label: 'Next Track' },
  { value: 4, label: 'Voice Assistant' },
  { value: 10, label: 'Noise Control' },
];

export const Gestures = () => {
  const { gestures, supportedGestureTypes, setGestureConfig, goBack } = useDeviceStore();
  const gestureTypes = supportedGestureTypes.length ? supportedGestureTypes : [1, 2, 3];

  const handleGestureChange = (earbud: number, gestureType: number, func: number) => {
    setGestureConfig(earbud, gestureType, func);
  };

  const renderDropdown = (earbud: number, gestureType: number, label: string) => {
    const isLeft = earbud === 0;
    const currentGestures = isLeft ? gestures.left : gestures.right;
    const currentVal = currentGestures[gestureType];

    const hasVoiceAssistant = Object.entries(currentGestures).some(([g, v]) => parseInt(g) !== gestureType && v === 4);
    const hasNoiseControl = Object.entries(currentGestures).some(([g, v]) => parseInt(g) !== gestureType && v === 10);

    const isOptionDisabled = (val: number) => {
      if (val === 10 && hasVoiceAssistant) return true;
      if (val === 4 && hasNoiseControl) return true;
      return false;
    };

    const renderGestureIcon = () => {
      if (gestureType === 1) return <MousePointerClick size={16} className="gesture-icon" />;
      if (gestureType === 2) return <Repeat size={16} className="gesture-icon" />;
      return <Timer size={16} className="gesture-icon" />;
    };

    return (
      <div className="gesture-row" key={`${earbud}-${gestureType}`}>
        <div className="gesture-label-group">
          {renderGestureIcon()}
          <span className="gesture-name">{label}</span>
        </div>
        <select
          className="gesture-select"
          aria-label={`${isLeft ? 'Left' : 'Right'} earbud ${label}`}
          value={currentVal !== undefined ? currentVal : 0}
          onChange={(e) => handleGestureChange(earbud, gestureType, parseInt(e.target.value))}
        >
          {gestureOptions.map((opt) => (
            <option key={opt.value} value={opt.value} disabled={isOptionDisabled(opt.value)}>
              {opt.label} {isOptionDisabled(opt.value) ? '(Conflicts)' : ''}
            </option>
          ))}
        </select>
      </div>
    );
  };

  return (
    <PageTransition className="right-content">
      <div className="page-header">
        <button type="button" className="subview-back-btn" onClick={goBack}>
          <ChevronLeft size={14} />
          <span>Back</span>
        </button>
        <h1 className="page-title">Gestures</h1>
      </div>

      <div className="gestures-content">
        <div className="gesture-card">
          <div className="gesture-card-header">
            <Ear size={15} className="ear-icon" />
            <h2 className="gesture-card-title">Left Earbud</h2>
          </div>
          <div className="gesture-card-body">
            {gestureTypes.map((type) => renderDropdown(0, type, ({ 1: 'Double Tap', 2: 'Triple Tap', 3: 'Press and Hold' } as Record<number, string>)[type] || `Gesture ${type}`))}
          </div>
        </div>

        <div className="gesture-card">
          <div className="gesture-card-header">
            <Ear size={15} className="ear-icon" />
            <h2 className="gesture-card-title">Right Earbud</h2>
          </div>
          <div className="gesture-card-body">
            {gestureTypes.map((type) => renderDropdown(1, type, ({ 1: 'Double Tap', 2: 'Triple Tap', 3: 'Press and Hold' } as Record<number, string>)[type] || `Gesture ${type}`))}
          </div>
        </div>
      </div>

      <SubviewStatusBar />
    </PageTransition>
  );
};
