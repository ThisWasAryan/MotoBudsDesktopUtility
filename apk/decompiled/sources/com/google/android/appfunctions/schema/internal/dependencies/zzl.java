package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzl implements zzp {
    @Override // java.util.Iterator
    public final Object next() {
        zzk zzkVar = (zzk) this;
        int i = zzkVar.f;
        if (i < zzkVar.g) {
            zzkVar.f = i + 1;
            return Byte.valueOf(zzkVar.h.b(i));
        }
        y5.n();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
