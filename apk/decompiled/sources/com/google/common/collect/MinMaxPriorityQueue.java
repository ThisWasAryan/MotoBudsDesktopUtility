package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import defpackage.e3;
import defpackage.j;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {
    public Object[] f;
    public int g;
    public int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder<B> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class Heap {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class MoveDesc<E> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class QueueIterator implements Iterator<E> {
        public int f = -1;
        public int g = -1;
        public int h;
        public boolean i;

        public QueueIterator() {
            this.h = MinMaxPriorityQueue.this.h;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            MinMaxPriorityQueue minMaxPriorityQueue = MinMaxPriorityQueue.this;
            if (minMaxPriorityQueue.h != this.h) {
                j.b();
                return false;
            }
            int i = this.f + 1;
            if (this.g < i) {
                this.g = i;
            }
            return this.g < minMaxPriorityQueue.g;
        }

        @Override // java.util.Iterator
        public final Object next() {
            MinMaxPriorityQueue minMaxPriorityQueue = MinMaxPriorityQueue.this;
            if (minMaxPriorityQueue.h != this.h) {
                j.b();
                return null;
            }
            int i = this.f + 1;
            if (this.g < i) {
                this.g = i;
            }
            int i2 = this.g;
            if (i2 >= minMaxPriorityQueue.g) {
                j.z("iterator moved past last element in queue.");
                return null;
            }
            this.f = i2;
            this.i = true;
            Object obj = minMaxPriorityQueue.f[i2];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            CollectPreconditions.d(this.i);
            MinMaxPriorityQueue minMaxPriorityQueue = MinMaxPriorityQueue.this;
            int i = minMaxPriorityQueue.h;
            int i2 = this.h;
            if (i != i2) {
                j.b();
                return;
            }
            this.i = false;
            this.h = i2 + 1;
            int i3 = this.f;
            if (i3 >= minMaxPriorityQueue.g) {
                throw null;
            }
            minMaxPriorityQueue.b(i3);
            this.f--;
            this.g--;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        offer(obj);
        throw null;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        Iterator<E> it = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        offer(it.next());
        throw null;
    }

    public final void b(int i) {
        Preconditions.i(i, this.g);
        this.h++;
        int i2 = this.g - 1;
        this.g = i2;
        Object[] objArr = this.f;
        if (i2 == i) {
            objArr[i2] = null;
        } else {
            Objects.requireNonNull(objArr[i2]);
            Preconditions.k("negative index", (~(~(this.g + 1))) > 0);
            throw null;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        for (int i = 0; i < this.g; i++) {
            this.f[i] = null;
        }
        this.g = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new QueueIterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        int i;
        obj.getClass();
        this.h++;
        int i2 = this.g + 1;
        this.g = i2;
        Object[] objArr = this.f;
        if (i2 > objArr.length) {
            int length = objArr.length;
            if (length < 64) {
                i = (length + 1) * 2;
            } else {
                int i3 = length / 2;
                long j = ((long) i3) * 3;
                int i4 = (int) j;
                if (j != i4) {
                    throw new ArithmeticException(e3.j("overflow: checkedMultiply(", i3, ", 3)"));
                }
                i = i4;
            }
            Object[] objArr2 = new Object[Math.min(i - 1, 0) + 1];
            Object[] objArr3 = this.f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f = objArr2;
        }
        Preconditions.k("negative index", (~(~i2)) > 0);
        throw null;
    }

    @Override // java.util.Queue
    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        Object obj = this.f[0];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.Queue
    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        Object obj = this.f[0];
        Objects.requireNonNull(obj);
        b(0);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        int i = this.g;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f, 0, objArr, 0, i);
        return objArr;
    }
}
