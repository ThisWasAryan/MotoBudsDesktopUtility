package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import defpackage.y5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
    public Object f;

    public AbstractSequentialIterator(Object obj) {
        this.f = obj;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f;
        if (obj != null) {
            this.f = a(obj);
            return obj;
        }
        y5.n();
        return null;
    }
}
