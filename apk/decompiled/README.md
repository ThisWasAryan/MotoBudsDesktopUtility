# Moto Buds Android app decompilation

This folder contains JADX output from the APKM supplied in the parent `apk/` folder. The original APKM is preserved unchanged.

- Decompiled Java sources: `sources/`
- Decoded Android resources and assets: `resources/`
- Decompiler: JADX 1.5.7
- Input APKM: `../com.motorola.motobuds_2.001.01.28-Release-20010128_4arch_6748448352a57f5f255375aa0da691d8_apkmirror.com.apkm`

JADX reported some decompilation errors because parts of the Android app are obfuscated or use Kotlin/Compose bytecode. Treat this as a searchable reference; the APK resources and bytecode remain the source of truth when JADX output is incomplete. Search from the repository root, for example:

```powershell
rg -n -i "adaptive_hearing|NoiseConfig|setAncMode" apk/decompiled/sources
```
