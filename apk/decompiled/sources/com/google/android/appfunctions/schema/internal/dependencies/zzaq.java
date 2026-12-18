package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.h9;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzaq implements zzcc {
    public static final zzaq a = new zzaq();

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcc
    public final boolean a(Class cls) {
        return zzax.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcc
    public final zzcb b(Class cls) {
        if (!zzax.class.isAssignableFrom(cls)) {
            j.x("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzcb) zzax.i(cls.asSubclass(zzax.class)).g(zzaw.f);
        } catch (Exception e) {
            h9.o("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
