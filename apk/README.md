# Moto Buds Android APKM reference

The supplied APKM is kept unchanged in this folder. JADX 1.5.7 output is in [`decompiled/`](decompiled/), split into searchable `sources/` and decoded `resources/`.

Search it from the repository root:

```powershell
rg -n -i "adaptive_hearing|NoiseConfig|setAncMode" apk/decompiled/sources
```

JADX reported 211 decompilation errors in obfuscated or otherwise difficult classes. Use the APK's decoded resources and original package as references where generated Java is incomplete.
