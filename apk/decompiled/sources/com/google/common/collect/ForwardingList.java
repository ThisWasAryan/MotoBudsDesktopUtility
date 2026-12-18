package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public /* bridge */ /* synthetic */ Object V1() {
        Z1();
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: W1 */
    public /* bridge */ /* synthetic */ Collection V1() {
        Z1();
        return Collections.EMPTY_LIST;
    }

    public abstract List Z1();

    public void add(int i, Object obj) {
        Z1();
        Collections.EMPTY_LIST.add(i, obj);
    }

    public boolean addAll(int i, Collection collection) {
        Z1();
        return Collections.EMPTY_LIST.addAll(i, collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        Z1();
        return Collections.EMPTY_LIST.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Z1();
        return Collections.EMPTY_LIST.get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        Z1();
        return Collections.EMPTY_LIST.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        Z1();
        return Collections.EMPTY_LIST.indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        Z1();
        return Collections.EMPTY_LIST.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        Z1();
        return Collections.EMPTY_LIST.listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i) {
        Z1();
        return Collections.EMPTY_LIST.remove(i);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        Z1();
        return Collections.EMPTY_LIST.set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        Z1();
        return Collections.EMPTY_LIST.subList(i, i2);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        Z1();
        return Collections.EMPTY_LIST.listIterator(i);
    }
}
