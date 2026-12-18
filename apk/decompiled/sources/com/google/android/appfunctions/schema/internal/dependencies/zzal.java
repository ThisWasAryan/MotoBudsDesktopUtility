package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzal {
    public static final zzak a = new zzak();
    public static final zzaj b;

    static {
        Class cls = zzf.a;
        zzaj zzajVar = null;
        try {
            zzajVar = (zzaj) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = zzajVar;
    }
}
