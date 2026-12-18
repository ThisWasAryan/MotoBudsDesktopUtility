package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ForwardingListenableFuture<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class SimpleForwardingListenableFuture<V> extends ForwardingListenableFuture<V> {
        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        public final Object V1() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture, com.google.common.util.concurrent.ForwardingFuture
        /* JADX INFO: renamed from: W1 */
        public final Future V1() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.ForwardingListenableFuture
        /* JADX INFO: renamed from: X1 */
        public final ListenableFuture V1() {
            throw null;
        }
    }

    @Override // com.google.common.util.concurrent.ForwardingFuture
    /* JADX INFO: renamed from: X1, reason: merged with bridge method [inline-methods] */
    public abstract ListenableFuture V1();

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void x0(Runnable runnable, Executor executor) {
        V1().x0(runnable, executor);
    }
}
