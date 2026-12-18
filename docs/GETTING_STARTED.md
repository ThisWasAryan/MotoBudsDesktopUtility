# Getting started

## Requirements

- Windows 10 or 11 with Bluetooth enabled.
- Node.js and npm compatible with the versions declared in `package.json` and `package-lock.json`.
- A Moto Buds device paired in Windows Bluetooth settings.
- Python available on `PATH` for development if the repository's bundled backend interpreter is absent. The packaged app has a separate backend packaging configuration.

Use the repository's lockfile: install dependencies with `npm install` (or `npm ci` for a clean, lockfile-exact install). Avoid installing Electron globally.

## Pair and connect

1. Pair the earbuds using **Windows Settings → Bluetooth & devices**. Connect them for audio if Windows requires it.
2. Start the app with `npm run dev`.
3. On first launch, refresh the paired-device list, select the earbuds, and choose **Register & Connect**.
4. Wait for the connection and startup sync to complete. The dashboard should show the model, battery readings, and supported controls.

The app uses the Motorola RFCOMM service UUID `fc9d9fe0-4899-11ee-be56-0242ac120002` and asks Windows to resolve the RFCOMM channel through SDP. The channel is not fixed to port 16 on Windows. Manual MAC entry is available in the picker if Windows does not return the device in the paired list.

If the device has already been registered, open the app and choose **Connect**. Use **Re-register / Change Device** to select another paired set or update its address.

## Run and package

```powershell
npm run dev
npm run build
npm run dist:win
```

`npm run build` type-checks and creates the production renderer and Electron bundles. Windows distribution output is configured by the project build scripts; inspect the script and builder configuration before assuming a particular artifact directory. Existing release installers may not include current source changes.

If Electron reports that its binary is missing (for example, `node_modules/electron/path.txt` is absent), repair the local dependency installation:

```powershell
npm install
npm run dev
```

If the error persists, remove only the repository's `node_modules` directory and reinstall with `npm install`. Keep `package-lock.json` so the project dependency versions remain reproducible.

## Disconnect and background behavior

Use the power icon to disconnect from the earbuds. The tray option can keep the app available in the background. ANC modes are also exposed in the tray menu. The app's tray and close behavior are controlled by Preferences.

## Linux notes

Linux support is not the primary verified target for this branch. The backend includes Linux Bluetooth paths; they may require BlueZ tools, RFCOMM support, and trusting the earbuds with `bluetoothctl trust <MAC>`. Verify the current code and [troubleshooting guide](TROUBLESHOOTING.md) before relying on Linux-only behavior.
