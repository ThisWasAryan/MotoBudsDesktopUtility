package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StandardDescendingSet extends Sets.DescendingSet<E> {
    }

    @Override // com.google.common.collect.ForwardingSortedSet
    /* JADX INFO: renamed from: b2, reason: merged with bridge method [inline-methods] */
    public abstract NavigableSet V1();

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return V1().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return V1().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return V1().descendingSet();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return V1().floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object obj, boolean z) {
        return V1().headSet(obj, z);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return V1().higher(obj);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return V1().lower(obj);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return V1().pollFirst();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return V1().pollLast();
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return V1().subSet(obj, z, obj2, z2);
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object obj, boolean z) {
        return V1().tailSet(obj, z);
    }
}
