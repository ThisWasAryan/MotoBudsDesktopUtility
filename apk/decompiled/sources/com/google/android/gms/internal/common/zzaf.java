package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzaf extends zzag {
    public final transient int h;
    public final transient int i;
    public final /* synthetic */ zzag j;

    public zzaf(zzag zzagVar, int i, int i2) {
        this.j = zzagVar;
        this.h = i;
        this.i = i2;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int c() {
        return this.j.e() + this.h + this.i;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int e() {
        return this.j.e() + this.h;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzs.a(i, this.i);
        return this.j.get(i + this.h);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] k() {
        return this.j.k();
    }

    @Override // com.google.android.gms.internal.common.zzag, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final zzag subList(int i, int i2) {
        zzs.c(i, i2, this.i);
        int i3 = this.h;
        return this.j.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.i;
    }
}
