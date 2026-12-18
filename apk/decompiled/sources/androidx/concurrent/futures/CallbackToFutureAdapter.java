package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class CallbackToFutureAdapter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Completer<T> {
        public Object a;
        public SafeFuture b;
        public ResolvableFuture c;
        public boolean d;

        public final void a(Object obj) {
            this.d = true;
            SafeFuture safeFuture = this.b;
            if (safeFuture == null || !safeFuture.g.k(obj)) {
                return;
            }
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public final void b() {
            this.d = true;
            SafeFuture safeFuture = this.b;
            if (safeFuture == null || !safeFuture.g.cancel(true)) {
                return;
            }
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public final void c(Throwable th) {
            this.d = true;
            SafeFuture safeFuture = this.b;
            if (safeFuture == null || !safeFuture.g.l(th)) {
                return;
            }
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public final void finalize() {
            ResolvableFuture resolvableFuture;
            SafeFuture safeFuture = this.b;
            if (safeFuture != null) {
                AbstractResolvableFuture abstractResolvableFuture = safeFuture.g;
                if (!abstractResolvableFuture.isDone()) {
                    abstractResolvableFuture.l(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
                }
            }
            if (this.d || (resolvableFuture = this.c) == null) {
                return;
            }
            resolvableFuture.k(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class FutureGarbageCollectedException extends Throwable {
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Resolver<T> {
        Object b(Completer completer);
    }

    public static ListenableFuture a(Resolver resolver) {
        Completer completer = new Completer();
        completer.c = new ResolvableFuture();
        SafeFuture safeFuture = new SafeFuture(completer);
        completer.b = safeFuture;
        completer.a = resolver.getClass();
        try {
            Object objB = resolver.b(completer);
            if (objB == null) {
                return safeFuture;
            }
            completer.a = objB;
            return safeFuture;
        } catch (Exception e) {
            safeFuture.g.l(e);
            return safeFuture;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SafeFuture<T> implements ListenableFuture<T> {
        public final WeakReference f;
        public final AbstractResolvableFuture g = new AbstractResolvableFuture<T>() { // from class: androidx.concurrent.futures.CallbackToFutureAdapter.SafeFuture.1
            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            public final String i() {
                Completer completer = (Completer) SafeFuture.this.f.get();
                if (completer == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + completer.a + "]";
            }
        };

        public SafeFuture(Completer completer) {
            this.f = new WeakReference(completer);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            Completer completer = (Completer) this.f.get();
            boolean zCancel = this.g.cancel(z);
            if (zCancel && completer != null) {
                completer.a = null;
                completer.b = null;
                completer.c.k(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final Object get() {
            return this.g.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.g.f instanceof AbstractResolvableFuture.Cancellation;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.g.isDone();
        }

        public final String toString() {
            return this.g.toString();
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public final void x0(Runnable runnable, Executor executor) {
            this.g.x0(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public final Object get(long j, TimeUnit timeUnit) {
            return this.g.get(j, timeUnit);
        }
    }
}
