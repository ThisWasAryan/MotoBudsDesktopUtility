# Contributing

Thanks for helping improve Moto Buds Desktop Utility. This project spans a React/Electron UI, a Python RFCOMM daemon, and protocol research. Keep changes focused and document which layers and hardware models they affect.

## Before changing code

1. Read [Architecture](docs/ARCHITECTURE.md), [Interface conventions](INTERFACE.md), and [Protocol reference](PROTOCOL.md) for the area you are changing.
2. Check `assets/buds_features.json` before adding a model-gated control.
3. Distinguish APK/source evidence from behavior observed on physical hardware.
4. Do not publish Bluetooth MAC addresses, serial numbers, or user-provided device logs without redaction.

## Development setup

```powershell
npm install
npm run dev
```

See [Getting started](docs/GETTING_STARTED.md) for pairing, launch, packaging, and Electron dependency troubleshooting.

## Code and documentation expectations

- Keep Bluetooth and protocol work in the backend/transport layer; keep React components bound to the device store where possible.
- Preserve every protocol payload byte. Add a protocol note when changing a command, parser, state transition, or feature mapping.
- Gate model-specific controls from the model catalog. Do not substitute another device's profile when a model ID is unknown.
- Prefer accessible controls with labels, keyboard behavior, and visible focus states.
- Update `README.md`, relevant files in `docs/`, `PROTOCOL.md`, `INTERFACE.md`, and `CHANGELOG.md` when behavior or setup changes.
- Do not claim a feature is hardware verified unless it was exercised on a named model and firmware.
- Do not commit generated installers, `dist/`, or personal Bluetooth/device data unless the change explicitly requires them.
- Do not repackage the supplied APKM or extracted Motorola assets without confirming redistribution rights.

## Validation

Run the checks relevant to your change:

```powershell
npm run build
npm run lint
npm test
```

`npm test` runs `tests/test_daemon.cjs` and `backend/test_integration.py`; the Python command may need adjustment on Windows if `python3` is not on `PATH`. Hardware testing is separate from these local checks. Report skipped checks and the hardware model/firmware tested.

## Pull requests

1. Branch from the appropriate upstream branch; keep the patch scoped.
2. Explain the user-visible change and any protocol or capability assumptions.
3. Include build/lint/test results and hardware verification details, if available.
4. Update the changelog under `Unreleased`; release maintainers can move the entry into a versioned section.
