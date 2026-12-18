package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    @Override // com.google.common.collect.ForwardingIterator
    /* JADX INFO: renamed from: X1, reason: merged with bridge method [inline-methods] */
    public abstract ListIterator V1();

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        V1().add(obj);
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return V1().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return V1().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return V1().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return V1().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        V1().set(obj);
    }
}
