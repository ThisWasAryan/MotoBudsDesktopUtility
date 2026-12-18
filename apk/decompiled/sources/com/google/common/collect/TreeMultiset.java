package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class TreeMultiset<E> extends AbstractSortedMultiset<E> implements Serializable {
    public static final /* synthetic */ int k = 0;
    public final transient GeneralRange j;

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends Multisets.AbstractEntry<Object> {
        public final /* synthetic */ AvlNode f;

        public AnonymousClass1(TreeMultiset treeMultiset, AvlNode avlNode) {
            this.f = avlNode;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final Object a() {
            this.f.getClass();
            return null;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            this.f.getClass();
            try {
                throw null;
            } catch (NullPointerException unused) {
                return 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements Iterator<Multiset.Entry<Object>> {
        public AvlNode f;
        public Multiset.Entry g;

        public AnonymousClass2() {
            throw null;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f == null) {
                return false;
            }
            if (!TreeMultiset.this.j.c(null)) {
                return true;
            }
            this.f = null;
            return false;
        }

        @Override // java.util.Iterator
        public final Multiset.Entry<Object> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AvlNode avlNode = this.f;
            Objects.requireNonNull(avlNode);
            int i = TreeMultiset.k;
            this.g = new AnonymousClass1(TreeMultiset.this, avlNode);
            this.f.getClass();
            Objects.requireNonNull(null);
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Preconditions.k("no calls to next() since the last call to remove()", this.g != null);
            ((AnonymousClass1) this.g).f.getClass();
            TreeMultiset.this.N1(null);
            this.g = null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Iterator<Multiset.Entry<Object>> {
        public AvlNode f;
        public Multiset.Entry g;

        public AnonymousClass3() {
            throw null;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f == null) {
                return false;
            }
            if (!TreeMultiset.this.j.d(null)) {
                return true;
            }
            this.f = null;
            return false;
        }

        @Override // java.util.Iterator
        public final Multiset.Entry<Object> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f);
            AvlNode avlNode = this.f;
            int i = TreeMultiset.k;
            this.g = new AnonymousClass1(TreeMultiset.this, avlNode);
            avlNode.getClass();
            Objects.requireNonNull(null);
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Preconditions.k("no calls to next() since the last call to remove()", this.g != null);
            ((AnonymousClass1) this.g).f.getClass();
            TreeMultiset.this.N1(null);
            this.g = null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public enum Aggregate {
        /* JADX INFO: Fake field, exist only in values array */
        EF2 { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
        },
        /* JADX INFO: Fake field, exist only in values array */
        EF7 { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AvlNode<E> {
        public final String toString() {
            return new Multisets.ImmutableEntry(0, null).toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Reference<T> {
    }

    public TreeMultiset(GeneralRange generalRange) {
        super(generalRange.f);
        this.j = generalRange;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset K0(Object obj, BoundType boundType) {
        return new TreeMultiset(this.j.b(new GeneralRange(this.h, false, null, BoundType.f, true, obj, boundType)));
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public final SortedMultiset L1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return ((TreeMultiset) b1(obj, boundType)).K0(obj2, boundType2);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int N1(Object obj) {
        CollectPreconditions.b(0, "count");
        if (this.j.a(obj)) {
            throw null;
        }
        return 0;
    }

    @Override // com.google.common.collect.Multiset
    public final int Q0(Object obj) {
        try {
            throw null;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int T0(int i, Object obj) {
        CollectPreconditions.b(i, "occurrences");
        if (i != 0) {
            throw null;
        }
        try {
            throw null;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int add(int i, Object obj) {
        CollectPreconditions.b(i, "occurrences");
        if (i == 0) {
            try {
                throw null;
            } catch (NullPointerException unused) {
                return 0;
            }
        }
        Preconditions.d(this.j.a(obj));
        throw null;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final boolean b0(int i, Object obj) {
        CollectPreconditions.b(0, "newCount");
        CollectPreconditions.b(i, "oldCount");
        Preconditions.d(this.j.a(obj));
        throw null;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset b1(Object obj, BoundType boundType) {
        return new TreeMultiset(this.j.b(new GeneralRange(this.h, true, obj, boundType, false, null, BoundType.f)));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        GeneralRange generalRange = this.j;
        if (!generalRange.g && !generalRange.j) {
            throw null;
        }
        new AnonymousClass2();
        throw null;
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final Comparator comparator() {
        return this.h;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final int e() {
        throw null;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator g() {
        new AnonymousClass2();
        throw null;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator h() {
        new AnonymousClass2();
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return Multisets.b(this);
    }

    @Override // com.google.common.collect.AbstractSortedMultiset
    public final Iterator j() {
        new AnonymousClass3();
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        throw null;
    }
}
