package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class zzd implements zzcm {
    static {
        zzai zzaiVar = zzai.b;
        Class cls = zzf.a;
        if (zzai.b == null) {
            synchronized (zzai.class) {
                if (zzai.b == null) {
                    Class cls2 = zzag.a;
                    zzai zzaiVar2 = null;
                    if (cls2 != null) {
                        try {
                            zzaiVar2 = (zzai) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (zzaiVar2 == null) {
                        zzaiVar2 = zzai.c;
                    }
                    zzai.b = zzaiVar2;
                }
            }
        }
    }
}
