package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: Z1, reason: merged with bridge method [inline-methods] */
    public abstract Queue V1();

    @Override // java.util.Queue
    public final Object element() {
        return V1().element();
    }

    public boolean offer(Object obj) {
        return V1().offer(obj);
    }

    @Override // java.util.Queue
    public final Object peek() {
        return V1().peek();
    }

    @Override // java.util.Queue
    public final Object poll() {
        return V1().poll();
    }

    @Override // java.util.Queue
    public final Object remove() {
        return V1().remove();
    }
}
