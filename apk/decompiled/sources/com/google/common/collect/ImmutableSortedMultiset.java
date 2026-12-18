package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements SortedMultiset<E> {
    public transient ImmutableSortedMultiset i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Builder<E> extends ImmutableMultiset.Builder<E> {
        public Object[] c;
        public int[] d;
        public int e;
        public boolean f;

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public final ImmutableMultiset.Builder b(Object obj) {
            d(1, obj);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public final /* bridge */ /* synthetic */ ImmutableMultiset.Builder c(int i, Object obj) {
            d(i, obj);
            return this;
        }

        public final void d(int i, Object obj) {
            obj.getClass();
            CollectPreconditions.b(i, "occurrences");
            if (i == 0) {
                return;
            }
            int i2 = this.e;
            Object[] objArr = this.c;
            if (i2 == objArr.length) {
                if (i2 != 0) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
                    Arrays.sort(objArrCopyOf, null);
                    if (1 < objArrCopyOf.length) {
                        Object obj2 = objArrCopyOf[0];
                        Object obj3 = objArrCopyOf[1];
                        throw null;
                    }
                    Arrays.fill(objArrCopyOf, 1, this.e, (Object) null);
                    int i3 = this.e;
                    if (4 > i3 * 3) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Ints.c(((long) i3) + ((long) ((i3 / 2) + 1))));
                    }
                    int[] iArr = new int[objArrCopyOf.length];
                    for (int i4 = 0; i4 < this.e; i4++) {
                        int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, 1, this.c[i4], null);
                        int i5 = this.d[i4];
                        if (i5 >= 0) {
                            iArr[iBinarySearch] = iArr[iBinarySearch] + i5;
                        } else {
                            iArr[iBinarySearch] = ~i5;
                        }
                    }
                    this.c = objArrCopyOf;
                    this.d = iArr;
                    this.e = 1;
                }
            } else if (this.f) {
                this.c = Arrays.copyOf(objArr, objArr.length);
            }
            this.f = false;
            Object[] objArr2 = this.c;
            int i6 = this.e;
            objArr2[i6] = obj;
            this.d[i6] = i;
            this.e = i6 + 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @J2ktIncompatible
    public static final class SerializedForm<E> implements Serializable {
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset L1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        Preconditions.f(d().i.compare(obj, obj2) <= 0, "Expected lowerBound <= upperBound but %s > %s", obj, obj2);
        return b1(obj, boundType).K0(obj2, boundType2);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final Comparator comparator() {
        return d().i;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMultiset a0() {
        ImmutableSortedMultiset descendingImmutableSortedMultiset;
        ImmutableSortedMultiset immutableSortedMultiset = this.i;
        if (immutableSortedMultiset != null) {
            return immutableSortedMultiset;
        }
        if (isEmpty()) {
            Ordering orderingE = Ordering.a(d().i).e();
            descendingImmutableSortedMultiset = NaturalOrdering.h != orderingE ? new RegularImmutableSortedMultiset(orderingE) : RegularImmutableSortedMultiset.o;
        } else {
            descendingImmutableSortedMultiset = new DescendingImmutableSortedMultiset(this);
        }
        this.i = descendingImmutableSortedMultiset;
        return descendingImmutableSortedMultiset;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: q */
    public abstract ImmutableSortedSet d();

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public abstract ImmutableSortedMultiset K0(Object obj, BoundType boundType);

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s */
    public abstract ImmutableSortedMultiset b1(Object obj, BoundType boundType);
}
