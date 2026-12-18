# Moto Buds Desktop Utility

A Windows desktop companion for Motorola Moto Buds. It connects to paired earbuds over Bluetooth RFCOMM and provides a single dashboard for battery, noise control, equalizer, audio settings, gestures, fit testing, and Find My Device.

> **Project status:** Windows RFCOMM connection and startup handshake have been confirmed with Moto Buds 2 (India, `XT2643-1`). The feature catalog covers more models than have been tested. Treat commands that lack hardware validation as experimental.

## Start here

- [Installation and first connection](docs/GETTING_STARTED.md)
- [Feature guide and model support](docs/FEATURES.md)
- [Troubleshooting](docs/TROUBLESHOOTING.md)
- [Architecture and data flow](docs/ARCHITECTURE.md)
- [Bluetooth protocol reference](PROTOCOL.md)
- [UI and state conventions](INTERFACE.md)
- [APK research workspace](docs/APK_RESEARCH.md)
- [Contributing](CONTRIBUTING.md)
- [Changelog](CHANGELOG.md)

## What it includes

- Interactive one-page dashboard with ANC, EQ faders and presets, common audio toggles, gesture quick setup, fit test, and earbud ringing.
- Deeper views for equalizer, sound, gesture, diagnostics, and device information.
- Model profiles and feature visibility sourced from the supplied Moto Buds Android app catalog.
- Windows device picker and RFCOMM service discovery.
- Bundled Android APKM reference and JADX sources/resources under `apk/`.

The current Windows installers published as `v2.1.0` predate this source work. Build from this checkout for the device picker and newer profiles.

## Development commands

```powershell
npm install
npm run dev
```

Create a Windows distribution with:

```powershell
npm run dist:win
```

See [Getting started](docs/GETTING_STARTED.md) for prerequisites, Bluetooth pairing, build output, and launch steps. See [Troubleshooting](docs/TROUBLESHOOTING.md) for Electron installation failures and connection issues.

## Hardware and protocol status

The Android profile catalog describes advertised features; it does not prove every desktop command works on every firmware. Firmware updates, broad cross-model verification, and some advanced commands remain incomplete. The [protocol reference](PROTOCOL.md) labels evidence and open questions. Please include the model ID and firmware when reporting hardware results, and redact Bluetooth addresses from public logs.

## License

See [LICENSE](LICENSE). The APK/APKM and Motorola application resources are provided as local analysis references; consult the notices in `apk/decompiled/resources/` and applicable rights before redistributing them.
