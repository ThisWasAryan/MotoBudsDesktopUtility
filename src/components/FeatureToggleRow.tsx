import type { KeyboardEvent } from 'react';
import type { LucideIcon } from 'lucide-react';

interface FeatureToggleRowProps {
  Icon: LucideIcon;
  title: string;
  description: string;
  enabled: boolean;
  onToggle: () => void;
}

export const FeatureToggleRow = ({ Icon, title, description, enabled, onToggle }: FeatureToggleRowProps) => {
  const handleKeyDown = (event: KeyboardEvent<HTMLDivElement>) => {
    if (event.key === 'Enter' || event.key === ' ') {
      event.preventDefault();
      onToggle();
    }
  };

  return (
    <div
      role="switch"
      aria-checked={enabled}
      aria-label={title}
      tabIndex={0}
      className="setting-row interactive"
      onClick={onToggle}
      onKeyDown={handleKeyDown}
    >
      <div className="setting-info">
        <div className={`setting-icon ${enabled ? 'accent' : ''}`}>
          <Icon size={17} />
        </div>
        <div className="setting-text">
          <span className="setting-title">{title}</span>
          <span className="setting-desc">{description}</span>
        </div>
      </div>
      <div className={`toggle ${enabled ? 'on' : 'off'}`} aria-hidden="true">
        <div className="toggle-thumb" />
      </div>
    </div>
  );
};
