# Changelog

Notable project changes are recorded here. Entries describe source behavior and evidence; they do not imply that every control has been physically validated.

## Unreleased

### Added
- Single-scroll dashboard quick controls: ten-band EQ faders, model-gated sound/preferences toggles, expandable per-ear gesture assignments, a direct fit-test action, and direct Find My Device actions.
- Searchable JADX source/resource reference for the supplied Android APKM under `apk/decompiled/`, with the original APKM preserved.
- Getting started, feature, architecture, troubleshooting, and APK research documentation.
- A maintained changelog and contribution/interface guides describing evidence levels and hardware-verification limits.

### Changed
- ANC mode now preserves the submode byte end to end. The Android APK mapping is `[1,1]` Adaptive and `[1,3]` Noise Cancellation.
- Tray menu exposes Adaptive and standard Noise Cancellation as separate commands and reflects the submode reported by the device.
- CLI accepts `--anc-submode` with `--anc 1`.
- Documentation distinguishes catalog/source/transport evidence from per-model hardware validation.

## 3.0.0 - 2026-12-18

### Added
- Current upstream Overview interface and a model-profile-driven dashboard for supported Moto Buds families.
- Paired-device registration, Windows RFCOMM service discovery, device information view, advanced feature controls, and protocol notes derived from the supplied Android app.

### Changed
- Electron dependency/setup and Windows connection flow for the `dev-windows` source branch.

### Verified
- A Moto Buds 2 (India, `XT2643-1`) completed a Windows RFCOMM connection and startup handshake.
- Model-specific control behavior remains to be checked across devices and firmware.

## 2.1.0

- Previous published Windows release. Its installers predate the device picker and the current source-branch work; see [Getting started](docs/GETTING_STARTED.md) to run/build this checkout.
