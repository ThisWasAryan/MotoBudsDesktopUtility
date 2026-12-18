# Features and support

## Dashboard

The connected home is a scrollable dashboard. It surfaces frequent actions without requiring a page change:

- Battery and in-ear/case status.
- Noise control: Off, Transparency, Adaptive, and Noise Cancellation when the profile advertises ANC.
- Ten-band EQ faders and presets. Release a fader to send the edited curve; use the detailed Equalizer view for macros and the full controls.
- Model-gated sound and preference toggles.
- Expandable quick gesture assignments for each earbud.
- One-click fit test and individual or paired Find My Device ringing.

Focused Sound, Equalizer, Gestures, Fit Test, Find My Device, Preferences, and Device Info views remain available for detailed workflows.

## Device profiles

`assets/buds_features.json` is the UI's model catalog. Profiles include model identifiers, marketing names, feature IDs, discovery UUIDs, and gesture metadata. The application reads the model ID from the device information response and selects the corresponding profile; firmware text disambiguates duplicate IDs when possible.

Profiles currently include Moto Buds, Moto Buds Bass, Moto Buds+, Moto Buds Loop, Moto Buds 2, Moto Buds 2 Plus, Moto Buds 2 Ultra, and Moto Buds 2 Fusion. A listed profile means the Android catalog contains that model; it does not mean desktop controls have been physically verified on it.

### Reported hardware verification

| Device | Evidence | Limits |
| --- | --- | --- |
| Moto Buds 2, India (`XT2643-1`) | Windows RFCOMM connection and startup handshake completed. | Individually testing every control and firmware variant remains outstanding. |
| Other catalog models | Identified in the supplied Android feature catalog. | No broad physical verification is recorded. |

## Audio and device controls

Controls appear only when the selected profile includes the corresponding feature ID, except where the application has a deliberate device-specific override. Advanced settings and their config-type/opcode mappings are summarized in [PROTOCOL.md](../PROTOCOL.md).

### Adaptive noise control

The supplied APK's widget and SDK map ANC payload `[1,1]` to Adaptive and `[1,3]` to standard Noise Cancellation. Transparency is `[2,0]`; Off is `[0,0]`. The desktop preserves both payload bytes through the UI, tray, and backend. The Android feature catalog does not advertise Adaptive Hearing (feature 105) for the Moto Buds 2 profile, so the presence and effect of these modes must be confirmed on the user's actual firmware. Do not conflate ANC mode selection with the separate Adaptive Hearing calibration/status configuration.

### Equalizer

The app displays ten gains from -3.0 to +3.0 dB. Presets set the full band array. The desktop uses the APK-derived 173-byte custom EQ payload described in [PROTOCOL.md](../PROTOCOL.md). A successful build does not confirm that a particular device accepted a curve.

### Gestures and fit test

Gesture types and supported actions vary by model. The app gates visible gesture rows from the profile and sends each assignment through the backend. The Fit Test uses feature 117 and returns left/right results asynchronously; keep both earbuds seated and remain quiet during the test.

### Find My Device

Ringing can be started independently for the left bud, right bud, or both. The UI warns before ringing a bud reported as in-ear and prevents requests for earbuds reported inside the case. Actual audible behavior depends on firmware and device state.

## Feature IDs

The `BUDS_FEATURE_LABELS` table in `src/deviceModels.ts` is the readable mapping for feature IDs. The bundled `buds_features.json` is authoritative for the profile lists used by the UI. Update labels and profile data together when importing a newer Android catalog, and record the source/version in the changelog.
