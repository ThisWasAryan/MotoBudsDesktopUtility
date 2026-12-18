package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import defpackage.y5;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableRangeSet<C extends Comparable> extends AbstractRangeSet<C> implements Serializable {
    public static final ImmutableRangeSet g;
    public final transient ImmutableList f;

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends ImmutableList<Range<Comparable>> {
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;
        public final /* synthetic */ Range j;

        public AnonymousClass1(int i, int i2, Range range) {
            this.h = i;
            this.i = i2;
            this.j = range;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public final Object get(int i) {
            ImmutableList immutableList = ImmutableRangeSet.this.f;
            int i2 = this.h;
            Preconditions.g(i, i2);
            int i3 = this.i;
            return (i == 0 || i == i2 + (-1)) ? ((Range) immutableList.get(i + i3)).d(this.j) : (Range) immutableList.get(i + i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class AsSet extends ImmutableSortedSet<C> {
        public transient Integer k;

        /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$AsSet$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends AbstractIterator<Comparable> {
            public final UnmodifiableListIterator h;
            public final UnmodifiableIterator i;

            public AnonymousClass1(AsSet asSet) {
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.AbstractIterator
            public final Object a() {
                UnmodifiableIterator unmodifiableIterator = this.i;
                if (unmodifiableIterator.hasNext()) {
                    return (Comparable) unmodifiableIterator.next();
                }
                UnmodifiableListIterator unmodifiableListIterator = this.h;
                if (!unmodifiableListIterator.hasNext()) {
                    this.f = AbstractIterator.State.h;
                    return null;
                }
                Range range = (Range) unmodifiableListIterator.next();
                int i = ContiguousSet.k;
                range.getClass();
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeSet$AsSet$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass2 extends AbstractIterator<Comparable> {
            public final UnmodifiableListIterator h;
            public final UnmodifiableIterator i;

            public AnonymousClass2(AsSet asSet) {
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.AbstractIterator
            public final Object a() {
                UnmodifiableIterator unmodifiableIterator = this.i;
                if (unmodifiableIterator.hasNext()) {
                    return (Comparable) unmodifiableIterator.next();
                }
                UnmodifiableListIterator unmodifiableListIterator = this.h;
                if (!unmodifiableListIterator.hasNext()) {
                    this.f = AbstractIterator.State.h;
                    return null;
                }
                Range range = (Range) unmodifiableListIterator.next();
                int i = ContiguousSet.k;
                range.getClass();
                throw null;
            }
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public final ImmutableSortedSet C(Object obj, boolean z, Object obj2, boolean z2) {
            Comparable comparable = (Comparable) obj;
            Comparable comparable2 = (Comparable) obj2;
            if (!z && !z2) {
                Range range = Range.h;
                if (comparable.compareTo(comparable2) == 0) {
                    return RegularImmutableSortedSet.l;
                }
            }
            H(Range.f(comparable, BoundType.a(z), comparable2, BoundType.a(z2)));
            throw null;
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public final ImmutableSortedSet G(Object obj, boolean z) {
            H(Range.b((Comparable) obj, BoundType.a(z)));
            throw null;
        }

        public final ImmutableSortedSet H(Range range) {
            throw null;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                throw null;
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public final Iterator descendingIterator() {
            return new AnonymousClass2(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public final Iterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean j() {
            throw null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: k */
        public final UnmodifiableIterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            Integer num = this.k;
            num.getClass();
            return num.intValue();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public final ImmutableSortedSet t() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            throw null;
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: u */
        public final UnmodifiableIterator descendingIterator() {
            return new AnonymousClass2(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public final ImmutableSortedSet z(Object obj, boolean z) {
            H(Range.g((Comparable) obj, BoundType.a(z)));
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AsSetSerializedForm<C extends Comparable> implements Serializable {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Builder<C extends Comparable<?>> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class ComplementRanges extends ImmutableList<Range<C>> {
        @Override // java.util.List
        public final Object get(int i) {
            Preconditions.g(i, 0);
            throw null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SerializedForm<C extends Comparable> implements Serializable {
    }

    static {
        UnmodifiableListIterator unmodifiableListIterator = ImmutableList.g;
        g = new ImmutableRangeSet(RegularImmutableList.j);
        ImmutableList.q(Range.h);
    }

    public ImmutableRangeSet(ImmutableList immutableList) {
        this.f = immutableList;
    }

    @Override // com.google.common.collect.RangeSet
    public final Set a() {
        ImmutableList immutableList = this.f;
        if (immutableList.isEmpty()) {
            int i = ImmutableSet.h;
            return RegularImmutableSet.o;
        }
        Range range = Range.h;
        return new RegularImmutableSortedSet(immutableList, Range.RangeLexOrdering.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Range b(Comparable comparable) {
        int iA;
        Range range = Range.h;
        Cut.BelowValue belowValueA = Cut.a(comparable);
        ImmutableList immutableList = this.f;
        boolean z = immutableList instanceof RandomAccess;
        Range.LowerBoundFn lowerBoundFn = Range.LowerBoundFn.f;
        List transformingRandomAccessList = z ? new Lists.TransformingRandomAccessList(immutableList, lowerBoundFn) : new Lists.TransformingSequentialList(immutableList, lowerBoundFn);
        if (!(transformingRandomAccessList instanceof RandomAccess)) {
            transformingRandomAccessList = new ArrayList(transformingRandomAccessList);
        }
        int size = transformingRandomAccessList.size() - 1;
        int i = 0;
        while (true) {
            if (i > size) {
                iA = SortedLists.KeyAbsentBehavior.f.a(i);
                break;
            }
            int i2 = (i + size) >>> 1;
            int iCompare = NaturalOrdering.h.compare(belowValueA, transformingRandomAccessList.get(i2));
            if (iCompare >= 0) {
                if (iCompare <= 0) {
                    int i3 = i2 - i;
                    SortedLists.KeyPresentBehavior.f.a(belowValueA, transformingRandomAccessList.subList(i, size + 1), i3);
                    iA = i + i3;
                    break;
                }
                i = i2 + 1;
            } else {
                size = i2 - 1;
            }
        }
        if (iA == -1) {
            return null;
        }
        Range range2 = (Range) immutableList.get(iA);
        if (range2.a(comparable)) {
            return range2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Range c() {
        ImmutableList immutableList = this.f;
        if (!immutableList.isEmpty()) {
            return new Range(((Range) immutableList.get(0)).f, ((Range) immutableList.get(immutableList.size() - 1)).g);
        }
        y5.n();
        return null;
    }
}
