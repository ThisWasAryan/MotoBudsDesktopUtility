import { useDeviceStore } from '../store/useDeviceStore';
import { Power } from 'lucide-react';

export const MainDashboard = () => {
  const { disconnect } = useDeviceStore();

  const handleDisconnect = async () => {
    if (window.api?.stopDaemon) {
      await window.api.stopDaemon().catch(() => undefined);
    }
    disconnect();
  };

  return (
    <button
      type="button"
      className="disconnect-icon-btn floating-disconnect-btn"
      onClick={() => void handleDisconnect()}
      title="Disconnect earbuds"
      aria-label="Disconnect earbuds"
    >
      <Power size={15} />
    </button>
  );
};
