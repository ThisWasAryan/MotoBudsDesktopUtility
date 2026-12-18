package com.google.android.gms.internal.common;

import defpackage.y5;
import java.util.Iterator;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@NullMarked
abstract class zzj implements Iterator {
    public Object f;
    public int g;

    public abstract String a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.g;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        this.g = 4;
        this.f = a();
        if (this.g == 3) {
            return false;
        }
        this.g = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            y5.n();
            return null;
        }
        this.g = 2;
        Object obj = this.f;
        this.f = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
