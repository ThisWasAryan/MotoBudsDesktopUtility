import budsFeatureData from '../assets/buds_features.json';

// The current Moto Buds Android app uses this classic SPP service for its
// command transport. The per-model UUIDs in buds_features.json identify the
// model/color over Bluetooth discovery; they are not RFCOMM service UUIDs.
export const MOTO_BUDS_SPP_SERVICE_UUID = 'fc9d9fe0-4899-11ee-be56-0242ac120002';

export interface BudsModelProfile {
  model_id: string;
  internal_name?: string;
  row_market_name?: string;
  prc_market_name?: string | null;
  uuids?: string[];
  feature_list?: number[];
  gestures?: { types?: number[] };
}

export const budsModelProfiles = (budsFeatureData as { devices: BudsModelProfile[] }).devices;

export const BUDS_FEATURE_LABELS: Record<number, string> = {
  101: 'Moto AI controls',
  102: 'Case recording',
  103: 'Live translation',
  104: 'Active noise cancellation',
  105: 'Adaptive hearing',
  106: 'Spatial audio',
  107: 'Head tracking',
  108: 'Default equalizer',
  109: 'Hi-Res audio',
  110: 'Game mode',
  111: 'Auto volume',
  112: 'Bass enhancement',
  113: 'Volume boost',
  114: 'CrystalTalk',
  115: 'Find My Device',
  116: 'In-ear detection',
  117: 'Ear tip fit test',
  118: 'Danger detection',
  119: 'Audio sharing',
  120: 'Dual connection',
  121: 'Ring earbuds',
  122: 'Firmware logging',
  123: 'Firmware analytics',
  124: 'Leakage compensation',
  125: 'Maximum volume protection',
  126: 'Strong voice boost',
  127: 'Conversation awareness',
  128: 'LE Audio',
  129: 'Ambient sound',
};

function normalizeModelName(name?: string | null) {
  return name?.toLowerCase().replace(/[^a-z0-9]/g, '') || '';
}

export function findBudsModelProfile(modelId: string, firmwareInfo = ''): BudsModelProfile | undefined {
  const matches = budsModelProfiles.filter((profile) => profile.model_id === modelId);
  const firmware = firmwareInfo.toLowerCase();
  return matches.find((profile) => profile.internal_name && firmware.includes(profile.internal_name.toLowerCase()))
    || matches[0];
}

export function findBudsModelProfileByDeviceName(name: string): BudsModelProfile | undefined {
  const normalizedName = normalizeModelName(name);
  if (!normalizedName) return undefined;
  return budsModelProfiles.find((profile) => {
    return [profile.row_market_name, profile.prc_market_name]
      .some((marketName) => normalizeModelName(marketName) === normalizedName);
  });
}

export function getBudsModelDisplayName(profile?: BudsModelProfile, fallback = 'Moto Buds') {
  const marketName = profile?.row_market_name?.trim().toLowerCase();
  const names: Record<string, string> = {
    'moto buds': 'Moto Buds',
    'moto buds +': 'Moto Buds+',
    'moto buds bass': 'Moto Buds Bass',
    'moto buds loop': 'Moto Buds Loop',
    'moto buds 2': 'Moto Buds 2',
    'moto buds 2 plus': 'Moto Buds 2 Plus',
    'moto buds 2 ultra': 'Moto Buds 2 Ultra',
    'moto buds 2 fusion': 'Moto Buds 2 Fusion',
  };
  return (marketName && names[marketName]) || profile?.row_market_name || fallback;
}
