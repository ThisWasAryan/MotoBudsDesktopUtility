package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashSet<E> extends CompactHashSet<E> {
    public transient int[] k;
    public transient int[] l;
    public transient int m;
    public transient int n;

    @Override // com.google.common.collect.CompactHashSet
    public final int b(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final int c() {
        int iC = super.c();
        this.k = new int[iC];
        this.l = new int[iC];
        return iC;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (n()) {
            return;
        }
        this.m = -2;
        this.n = -2;
        int[] iArr = this.k;
        if (iArr != null && this.l != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.l, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    public final LinkedHashSet e() {
        LinkedHashSet linkedHashSetE = super.e();
        this.k = null;
        this.l = null;
        return linkedHashSetE;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final int h() {
        return this.m;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final int j(int i) {
        int[] iArr = this.l;
        Objects.requireNonNull(iArr);
        return iArr[i] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final void k(int i) {
        super.k(i);
        this.m = -2;
        this.n = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final void l(Object obj, int i, int i2, int i3) {
        super.l(obj, i, i2, i3);
        s(this.n, i);
        s(i, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    public final void m(int i, int i2) {
        int size = size() - 1;
        super.m(i, i2);
        int[] iArr = this.k;
        Objects.requireNonNull(iArr);
        s(iArr[i] - 1, j(i));
        if (i < size) {
            int[] iArr2 = this.k;
            Objects.requireNonNull(iArr2);
            s(iArr2[size] - 1, i);
            s(i, j(size));
        }
        int[] iArr3 = this.k;
        Objects.requireNonNull(iArr3);
        iArr3[size] = 0;
        int[] iArr4 = this.l;
        Objects.requireNonNull(iArr4);
        iArr4[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    public final void q(int i) {
        super.q(i);
        int[] iArr = this.k;
        Objects.requireNonNull(iArr);
        this.k = Arrays.copyOf(iArr, i);
        int[] iArr2 = this.l;
        Objects.requireNonNull(iArr2);
        this.l = Arrays.copyOf(iArr2, i);
    }

    public final void s(int i, int i2) {
        if (i == -2) {
            this.m = i2;
        } else {
            int[] iArr = this.l;
            Objects.requireNonNull(iArr);
            iArr[i] = i2 + 1;
        }
        if (i2 == -2) {
            this.n = i;
            return;
        }
        int[] iArr2 = this.k;
        Objects.requireNonNull(iArr2);
        iArr2[i2] = i + 1;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = new Object[size()];
        ObjectArrays.b(this, objArr);
        return objArr;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return ObjectArrays.c(this, objArr);
    }
}
