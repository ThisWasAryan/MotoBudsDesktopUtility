package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzak extends zzaj {
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzaj
    public final boolean a(zzce zzceVar) {
        return zzceVar instanceof zzat;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzaj
    public final zzan b(Object obj) {
        return ((zzat) obj).zza;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzaj
    public final void c(Object obj) {
        ((zzat) obj).zza.a();
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzaj
    public final void d(Map.Entry entry) {
        ((zzau) entry.getKey()).getClass();
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzaj
    public final void e(Map.Entry entry) {
        ((zzau) entry.getKey()).getClass();
        zzdr zzdrVar = zzdr.f;
        throw null;
    }
}
