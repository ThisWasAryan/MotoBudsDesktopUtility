package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    @Override // com.google.common.collect.ForwardingQueue
    /* JADX INFO: renamed from: a2, reason: merged with bridge method [inline-methods] */
    public abstract Deque V1();

    @Override // java.util.Deque
    public final void addFirst(Object obj) {
        V1().addFirst(obj);
    }

    @Override // java.util.Deque
    public final void addLast(Object obj) {
        V1().addLast(obj);
    }

    @Override // java.util.Deque
    public final Iterator descendingIterator() {
        return V1().descendingIterator();
    }

    @Override // java.util.Deque
    public final Object getFirst() {
        return V1().getFirst();
    }

    @Override // java.util.Deque
    public final Object getLast() {
        return V1().getLast();
    }

    @Override // java.util.Deque
    public final boolean offerFirst(Object obj) {
        return V1().offerFirst(obj);
    }

    @Override // java.util.Deque
    public final boolean offerLast(Object obj) {
        return V1().offerLast(obj);
    }

    @Override // java.util.Deque
    public final Object peekFirst() {
        return V1().peekFirst();
    }

    @Override // java.util.Deque
    public final Object peekLast() {
        return V1().peekLast();
    }

    @Override // java.util.Deque
    public final Object pollFirst() {
        return V1().pollFirst();
    }

    @Override // java.util.Deque
    public final Object pollLast() {
        return V1().pollLast();
    }

    @Override // java.util.Deque
    public final Object pop() {
        return V1().pop();
    }

    @Override // java.util.Deque
    public final void push(Object obj) {
        V1().push(obj);
    }

    @Override // java.util.Deque
    public final Object removeFirst() {
        return V1().removeFirst();
    }

    @Override // java.util.Deque
    public final boolean removeFirstOccurrence(Object obj) {
        return V1().removeFirstOccurrence(obj);
    }

    @Override // java.util.Deque
    public final Object removeLast() {
        return V1().removeLast();
    }

    @Override // java.util.Deque
    public final boolean removeLastOccurrence(Object obj) {
        return V1().removeLastOccurrence(obj);
    }
}
