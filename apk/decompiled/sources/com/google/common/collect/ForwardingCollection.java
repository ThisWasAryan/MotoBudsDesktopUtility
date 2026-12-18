package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public abstract Collection V1();

    public final Object[] X1() {
        return toArray(new Object[size()]);
    }

    public final String Y1() {
        int size = size();
        CollectPreconditions.b(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('[');
        boolean z = true;
        for (E e : this) {
            if (!z) {
                sb.append(", ");
            }
            if (e == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(e);
            }
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public boolean add(Object obj) {
        return V1().add(obj);
    }

    public boolean addAll(Collection collection) {
        return V1().addAll(collection);
    }

    public void clear() {
        V1().clear();
    }

    public boolean contains(Object obj) {
        return V1().contains(obj);
    }

    public boolean containsAll(Collection collection) {
        return V1().containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return V1().isEmpty();
    }

    public Iterator iterator() {
        return V1().iterator();
    }

    public boolean remove(Object obj) {
        return V1().remove(obj);
    }

    public boolean removeAll(Collection collection) {
        return V1().removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return V1().retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return V1().size();
    }

    public Object[] toArray() {
        return V1().toArray();
    }

    public Object[] toArray(Object[] objArr) {
        return V1().toArray(objArr);
    }
}
