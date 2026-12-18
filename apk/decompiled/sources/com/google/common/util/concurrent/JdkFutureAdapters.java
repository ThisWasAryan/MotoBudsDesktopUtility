package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class JdkFutureAdapters {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {
        public static final ExecutorService f;

        static {
            ThreadFactoryBuilder threadFactoryBuilder = new ThreadFactoryBuilder();
            threadFactoryBuilder.a = Boolean.TRUE;
            Locale locale = Locale.ROOT;
            f = Executors.newCachedThreadPool(new ThreadFactory() { // from class: com.google.common.util.concurrent.ThreadFactoryBuilder.1
                public final /* synthetic */ ThreadFactory a;
                public final /* synthetic */ AtomicLong b;
                public final /* synthetic */ Boolean c;

                public AnonymousClass1() {
                    threadFactory = threadFactory;
                    atomicLong = atomicLong;
                    bool = bool;
                }

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread threadNewThread = threadFactory.newThread(runnable);
                    Objects.requireNonNull(threadNewThread);
                    AtomicLong atomicLong = atomicLong;
                    Objects.requireNonNull(atomicLong);
                    long andIncrement = atomicLong.getAndIncrement();
                    Locale locale2 = Locale.ROOT;
                    threadNewThread.setName("ListenableFutureAdapter-thread-" + andIncrement);
                    Boolean bool = bool;
                    if (bool != null) {
                        threadNewThread.setDaemon(bool.booleanValue());
                    }
                    return threadNewThread;
                }
            });
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        public final /* bridge */ /* synthetic */ Object V1() {
            return null;
        }

        @Override // com.google.common.util.concurrent.ForwardingFuture
        /* JADX INFO: renamed from: W1 */
        public final Future V1() {
            return null;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public final void x0(Runnable runnable, Executor executor) {
            throw null;
        }
    }
}
