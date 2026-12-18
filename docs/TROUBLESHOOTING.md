# Troubleshooting

## Electron binary is missing

Symptoms include an error mentioning `node_modules/electron/path.txt` or that Electron cannot be resolved.

1. Run `npm install` in the repository root.
2. Retry `npm run dev`.
3. If the install is incomplete, remove this repository's `node_modules` folder and run `npm install` again. Do not remove the lockfile.

The app uses its project-local Electron dependency; a global Electron install does not repair this package installation.

## No earbuds appear in the picker

- Pair the earbuds in Windows Bluetooth settings first.
- Confirm Bluetooth is enabled and the earbuds are connected/available.
- In the app, refresh the paired-device list.
- Use manual MAC registration only if Windows enumeration does not show the paired earbuds. Avoid publishing the MAC in bug reports or logs.

## Connect times out or the handshake fails

- Disconnect the earbuds from another host or phone temporarily; some firmware allows only one control connection.
- Confirm the selected device is the buds, not a phone-side audio entry.
- Re-register the paired device and retry.
- Check the developer log trace and terminal output for whether SDP resolution, RFCOMM connection, or the first protocol request failed.
- Windows discovers the RFCOMM channel by the Motorola service UUID; do not force port 16 unless diagnosing a platform fallback.

## Connected, but values remain blank

- Keep the earbuds out of the case and reconnect so the buds can report live values.
- Wait for initial sync to finish. Battery case state may only refresh when a bud is placed in the case.
- Verify the model ID and feature list on Device Info. Unknown model IDs intentionally do not receive a guessed capability profile.
- Capture a diagnostic log and include the model ID and firmware version in a report.

## A control is missing

The interface gates most controls using `assets/buds_features.json`. Check that the connected model ID matches a catalog entry and that its feature list includes the required ID. Adaptive ANC modes are documented separately from feature 105's Adaptive Hearing calibration flag; these concepts are not interchangeable.

## A command appears to do nothing

- State changes usually come from an asynchronous device response. Check for a state-change PDU in logs.
- Confirm the profile advertises the feature and the device is in a state that permits it (for example, both buds seated for noise control or fit testing).
- Some commands are only source-verified from the Android APK and remain physically unverified on the target model.
- For ANC, ensure both `[mode, submode]` bytes are preserved. `[1,1]` is Adaptive and `[1,3]` is standard Noise Cancellation according to the supplied APK mapping.

## Hi-Res causes a reconnect

The protocol intentionally changes audio codec state and may drop Bluetooth during renegotiation. Wait for the app's reconnect status before attempting another command. This workflow is more strongly verified on the original hardware than on every newer catalog model.

## Build or packaging fails

- Check `node --version` and `npm --version` against project requirements.
- Run `npm install`, then `npm run build` to separate TypeScript/Vite errors from Electron packaging errors.
- Inspect the exact `scripts` in `package.json`; distribution output paths can differ by builder configuration.
- Include the first error and the command used when reporting a failure.
