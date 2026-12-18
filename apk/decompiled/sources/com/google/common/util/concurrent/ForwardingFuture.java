package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ForwardingObject;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingFuture<V> extends ForwardingObject implements Future<V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class SimpleForwardingFuture<V> extends ForwardingFuture<V> {
        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        public final /* bridge */ /* synthetic */ Object V1() {
            return null;
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture
        /* JADX INFO: renamed from: W1 */
        public final Future V1() {
            return null;
        }
    }

    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public abstract Future V1();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return V1().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return V1().get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return V1().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return V1().isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return V1().get(j, timeUnit);
    }
}
