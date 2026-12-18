package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    public transient long[] p;
    public transient int q;
    public transient int r;

    @Override // com.google.common.collect.CompactHashMap
    public final int a(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int b() {
        int iB = super.b();
        this.p = new long[iB];
        return iB;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final Map c() {
        Map mapC = super.c();
        this.p = null;
        return mapC;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m()) {
            return;
        }
        this.q = -2;
        this.r = -2;
        long[] jArr = this.p;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    public final LinkedHashMap e(int i) {
        return new LinkedHashMap(i, 1.0f, false);
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int g() {
        return this.q;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final int h(int i) {
        return ((int) t()[i]) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void k(int i, Object obj, Object obj2, int i2, int i3) {
        super.k(i, obj, obj2, i2, i3);
        u(this.r, i);
        u(i, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void l(int i, int i2) {
        int size = size() - 1;
        super.l(i, i2);
        u(((int) (t()[i] >>> 32)) - 1, h(i));
        if (i < size) {
            u(((int) (t()[size] >>> 32)) - 1, i);
            u(i, h(size));
        }
        t()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashMap
    public final void r(int i) {
        super.r(i);
        this.p = Arrays.copyOf(t(), i);
    }

    public final long[] t() {
        long[] jArr = this.p;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void u(int i, int i2) {
        if (i == -2) {
            this.q = i2;
        } else {
            t()[i] = (t()[i] & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L);
        }
        if (i2 == -2) {
            this.r = i;
        } else {
            t()[i2] = (4294967295L & t()[i2]) | (((long) (i + 1)) << 32);
        }
    }
}
