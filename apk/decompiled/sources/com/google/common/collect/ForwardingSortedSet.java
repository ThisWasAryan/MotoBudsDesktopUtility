package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
    @Override // com.google.common.collect.ForwardingSet
    /* JADX INFO: renamed from: a2, reason: merged with bridge method [inline-methods] */
    public abstract SortedSet V1();

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return V1().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return V1().first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        return V1().headSet(obj);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return V1().last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        return V1().subSet(obj, obj2);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        return V1().tailSet(obj);
    }
}
