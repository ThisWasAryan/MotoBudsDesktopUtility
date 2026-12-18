package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.y5;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzcp extends zze implements RandomAccess {
    public static final Object[] h;
    public static final zzcp i;
    public Object[] f;
    public int g;

    static {
        Object[] objArr = new Object[0];
        h = objArr;
        zzcp zzcpVar = new zzcp();
        zzcpVar.f = objArr;
        zzcpVar.g = 0;
        i = zzcpVar;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zze, java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        b();
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        if (i2 < 0 || i2 >= this.g) {
            y5.q(zzg.a(this.g, i2, (byte) 13, "Index:", ", Size:"));
        }
        return this.f[i2];
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zze, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        throw null;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zze, java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        b();
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.g;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zze, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        throw null;
    }
}
