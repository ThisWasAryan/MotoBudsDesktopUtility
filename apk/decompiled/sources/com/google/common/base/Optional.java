package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.FluentIterable;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Optional<T> implements Serializable {

    /* JADX INFO: renamed from: com.google.common.base.Optional$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Iterable<Object> {

        /* JADX INFO: renamed from: com.google.common.base.Optional$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class C00681 extends AbstractIterator<Object> {
            @Override // com.google.common.base.AbstractIterator
            public final Object a() {
                throw null;
            }
        }

        @Override // java.lang.Iterable
        public final Iterator<Object> iterator() {
            throw null;
        }
    }

    public static Optional a() {
        return Absent.f;
    }

    public static Optional b(Object obj) {
        obj.getClass();
        return new Present(obj);
    }

    public abstract Object c(FluentIterable fluentIterable);

    public abstract Object d();
}
