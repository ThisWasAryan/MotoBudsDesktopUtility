# Android APK research workspace

The user-supplied APKM is preserved in `apk/`. JADX 1.5.7 source and decoded resources are stored under `apk/decompiled/`; see [apk/README.md](../apk/README.md) before mining the files.

## Research method

1. Search decoded feature catalogs and resource strings first.
2. Trace a UI action into the app's ViewModel and SDK config type.
3. Trace the SDK config to its request opcode, payload layout, parser, and notification.
4. Compare the discovered mapping with the desktop implementation in `backend/moto_control.py`, `src/store/useDeviceStore.ts`, and `PROTOCOL.md`.
5. Record source file paths, byte ordering, model gate, confidence, and any hardware verification in the protocol reference and changelog.

Example searches from the repository root:

```powershell
rg -n -i "adaptive_hearing|NoiseConfig|setAncMode" apk/decompiled/sources
rg -n "XT2643-1|feature_list" apk/decompiled/resources/base.apk/assets/buds_features.json
```

## Findings currently used by the desktop app

- The Android app's SPP service UUID is `fc9d9fe0-4899-11ee-be56-0242ac120002`.
- The model catalog lives in the Android package's `assets/buds_features.json`; model UUIDs there are profile/discovery identifiers, not the RFCOMM service UUID.
- The SDK maps ANC `[1,1]` to Adaptive and `[1,3]` to standard Noise Cancellation.
- Adaptive Hearing status uses opcodes 514, 515, and 517 and is a separate config from ANC mode selection.
- The SDK defines model-gated feature configs for spatial audio, LE Audio, multipoint, auto volume, case recording, bass enhancement, danger detection, volume protection, voice boost, conversation awareness, and leakage compensation. See the table in `PROTOCOL.md`.

## Evidence and limits

JADX reported 211 decompilation errors. Decompiled Java may contain incomplete control flow or misleading names, especially around obfuscated Kotlin/Compose code. Treat it as a search aid and validate critical mappings against raw resources, bytecode, independent protocol evidence, and a physical device where possible. Distinguish:

- **Catalog evidence:** a model or feature is listed by the APK.
- **Source evidence:** a request, parser, or state mapping is visible in the SDK/app code.
- **Transport evidence:** the desktop completes a connection and exchanges valid frames.
- **Hardware evidence:** a specific command was observed to change the named behavior on a specific model/firmware.

Do not redistribute the supplied APKM or extracted proprietary assets without confirming applicable rights. Preserve the original APKM unchanged.
