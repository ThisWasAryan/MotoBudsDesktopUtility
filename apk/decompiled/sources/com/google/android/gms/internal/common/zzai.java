package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@NullMarked
final class zzai extends zzag {
    public static final zzag j = new zzai(0, new Object[0]);
    public final transient Object[] h;
    public final transient int i;

    public zzai(int i, Object[] objArr) {
        this.h = objArr;
        this.i = i;
    }

    @Override // com.google.android.gms.internal.common.zzag, com.google.android.gms.internal.common.zzac
    public final void b(Object[] objArr) {
        System.arraycopy(this.h, 0, objArr, 0, this.i);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int c() {
        return this.i;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzs.a(i, this.i);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] k() {
        return this.h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.i;
    }
}
