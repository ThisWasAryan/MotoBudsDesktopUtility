package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzbv implements zzcc {
    public final zzcc[] a;

    public zzbv(zzcc... zzccVarArr) {
        this.a = zzccVarArr;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcc
    public final boolean a(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcc
    public final zzcb b(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzcc zzccVar = this.a[i];
            if (zzccVar.a(cls)) {
                return zzccVar.b(cls);
            }
        }
        y5.s("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
