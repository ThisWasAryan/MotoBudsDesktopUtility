package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzdh extends zzdj {
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzdj
    public final void a(Object obj, long j, byte b) {
        if (zzdk.g) {
            zzdk.g(obj, j, b);
        } else {
            zzdk.h(obj, j, b);
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzdj
    public final boolean b(long j, Object obj) {
        if (zzdk.g) {
            return zzdk.e(j, obj) != 0;
        }
        return zzdk.f(j, obj) != 0;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzdj
    public final float c(long j, Object obj) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzdj
    public final double d(long j, Object obj) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
