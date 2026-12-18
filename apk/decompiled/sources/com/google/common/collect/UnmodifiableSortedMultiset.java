package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements SortedMultiset<E> {
    public transient UnmodifiableSortedMultiset i;

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset K0(Object obj, BoundType boundType) {
        SortedMultiset sortedMultisetK0 = ((SortedMultiset) this.f).K0(obj, boundType);
        sortedMultisetK0.getClass();
        return new UnmodifiableSortedMultiset(sortedMultisetK0);
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset L1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        SortedMultiset sortedMultisetL1 = ((SortedMultiset) this.f).L1(obj, boundType, obj2, boundType2);
        sortedMultisetL1.getClass();
        return new UnmodifiableSortedMultiset(sortedMultisetL1);
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public final Object V1() {
        return (SortedMultiset) this.f;
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: W1 */
    public final Collection V1() {
        return (SortedMultiset) this.f;
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset
    /* JADX INFO: renamed from: Z1 */
    public final Multiset V1() {
        return (SortedMultiset) this.f;
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset a0() {
        UnmodifiableSortedMultiset unmodifiableSortedMultiset = this.i;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset(((SortedMultiset) this.f).a0());
        unmodifiableSortedMultiset2.i = this;
        this.i = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    public final Set a2() {
        return Sets.h(((SortedMultiset) this.f).d());
    }

    @Override // com.google.common.collect.SortedMultiset
    public final SortedMultiset b1(Object obj, BoundType boundType) {
        SortedMultiset sortedMultisetB1 = ((SortedMultiset) this.f).b1(obj, boundType);
        sortedMultisetB1.getClass();
        return new UnmodifiableSortedMultiset(sortedMultisetB1);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final Comparator comparator() {
        return ((SortedMultiset) this.f).comparator();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    public final NavigableSet d() {
        return (NavigableSet) super.d();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry firstEntry() {
        return ((SortedMultiset) this.f).firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry lastEntry() {
        return ((SortedMultiset) this.f).lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }
}
