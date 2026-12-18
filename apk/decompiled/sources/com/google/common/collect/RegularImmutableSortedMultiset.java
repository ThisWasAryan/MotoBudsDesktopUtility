package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    public static final long[] n = {0};
    public static final ImmutableSortedMultiset o = new RegularImmutableSortedMultiset(NaturalOrdering.h);
    public final transient RegularImmutableSortedSet j;
    public final transient long[] k;
    public final transient int l;
    public final transient int m;

    public RegularImmutableSortedMultiset(Comparator comparator) {
        this.j = ImmutableSortedSet.w(comparator);
        this.k = n;
        this.l = 0;
        this.m = 0;
    }

    @Override // com.google.common.collect.Multiset
    public final int Q0(Object obj) {
        RegularImmutableSortedSet regularImmutableSortedSet = this.j;
        regularImmutableSortedSet.getClass();
        int i = -1;
        if (obj != null) {
            try {
                int iBinarySearch = Collections.binarySearch(regularImmutableSortedSet.k, obj, regularImmutableSortedSet.i);
                if (iBinarySearch >= 0) {
                    i = iBinarySearch;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (i < 0) {
            return 0;
        }
        int i2 = this.l + i;
        long[] jArr = this.k;
        return (int) (jArr[i2 + 1] - jArr[i2]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    public final NavigableSet d() {
        return this.j;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return o(0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final boolean j() {
        if (this.l <= 0) {
            if (this.m >= this.k.length - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return o(this.m - 1);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: m */
    public final ImmutableSet d() {
        return this.j;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public final Multiset.Entry o(int i) {
        E e = this.j.k.get(i);
        int i2 = this.l + i;
        long[] jArr = this.k;
        return new Multisets.ImmutableEntry((int) (jArr[i2 + 1] - jArr[i2]), e);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset
    /* JADX INFO: renamed from: q */
    public final ImmutableSortedSet d() {
        return this.j;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public final ImmutableSortedMultiset K0(Object obj, BoundType boundType) {
        return t(0, this.j.I(obj, boundType == BoundType.g));
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s */
    public final ImmutableSortedMultiset b1(Object obj, BoundType boundType) {
        return t(this.j.J(obj, boundType == BoundType.g), this.m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = this.m;
        int i2 = this.l;
        long[] jArr = this.k;
        return Ints.c(jArr[i + i2] - jArr[i2]);
    }

    public final ImmutableSortedMultiset t(int i, int i2) {
        int i3 = this.m;
        Preconditions.j(i, i2, i3);
        RegularImmutableSortedSet regularImmutableSortedSet = this.j;
        if (i == i2) {
            Comparator comparator = regularImmutableSortedSet.i;
            return NaturalOrdering.h != comparator ? new RegularImmutableSortedMultiset(comparator) : o;
        }
        if (i == 0 && i2 == i3) {
            return this;
        }
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet.H(i, i2), this.k, this.l + i, i2 - i);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    public final Set d() {
        return this.j;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    public final SortedSet d() {
        return this.j;
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet regularImmutableSortedSet, long[] jArr, int i, int i2) {
        this.j = regularImmutableSortedSet;
        this.k = jArr;
        this.l = i;
        this.m = i2;
    }
}
