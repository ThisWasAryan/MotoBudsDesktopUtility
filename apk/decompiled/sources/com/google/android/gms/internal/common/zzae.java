package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzae extends zzz {
    public final zzag h;

    public zzae(zzag zzagVar, int i) {
        super(zzagVar.size(), i);
        this.h = zzagVar;
    }

    @Override // com.google.android.gms.internal.common.zzz
    public final Object a(int i) {
        return this.h.get(i);
    }
}
