package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzbw {
    public static final zzbu b = new zzbu();
    public final zzbv a;

    public zzbw() {
        zzcc zzccVar;
        Class cls = zzf.a;
        try {
            zzccVar = (zzcc) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzccVar = b;
        }
        zzbv zzbvVar = new zzbv(zzaq.a, zzccVar);
        byte[] bArr = zzbi.a;
        this.a = zzbvVar;
    }
}
