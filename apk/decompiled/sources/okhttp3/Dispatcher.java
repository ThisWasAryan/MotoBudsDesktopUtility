package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.be;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/Dispatcher;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Dispatcher {
    public ThreadPoolExecutor b;
    public int a = 5;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();
    public final ArrayDeque e = new ArrayDeque();

    public static void c(Dispatcher dispatcher, RealCall.AsyncCall asyncCall, RealCall realCall, RealCall.AsyncCall asyncCall2, int i) {
        Dispatcher$promoteAndExecute$Effects dispatcher$promoteAndExecute$Effects;
        RealCall.AsyncCall asyncCallB;
        if ((i & 1) != 0) {
            asyncCall = null;
        }
        if ((i & 2) != 0) {
            realCall = null;
        }
        if ((i & 4) != 0) {
            asyncCall2 = null;
        }
        dispatcher.getClass();
        TimeZone timeZone = _UtilJvmKt.a;
        boolean zIsShutdown = ((ThreadPoolExecutor) dispatcher.a()).isShutdown();
        synchronized (dispatcher) {
            if (realCall != null) {
                try {
                    if (!dispatcher.e.remove(realCall)) {
                        throw new IllegalStateException("Call wasn't in-flight!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (asyncCall2 != null) {
                asyncCall2.g.decrementAndGet();
                if (!dispatcher.d.remove(asyncCall2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (asyncCall != null) {
                dispatcher.c.add(asyncCall);
                RealCall realCall2 = RealCall.this;
                if (!realCall2.h && (asyncCallB = dispatcher.b(realCall2.g.a.d)) != null) {
                    asyncCall.g = asyncCallB.g;
                }
            }
            if ((realCall != null || asyncCall2 != null) && (zIsShutdown || dispatcher.d.isEmpty())) {
                dispatcher.e.isEmpty();
            }
            if (zIsShutdown) {
                List listK0 = CollectionsKt.k0(dispatcher.c);
                dispatcher.c.clear();
                dispatcher$promoteAndExecute$Effects = new Dispatcher$promoteAndExecute$Effects(listK0);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = dispatcher.c.iterator();
                it.getClass();
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall3 = (RealCall.AsyncCall) it.next();
                    if (dispatcher.d.size() >= 64) {
                        break;
                    }
                    if (asyncCall3.g.get() < dispatcher.a) {
                        it.remove();
                        asyncCall3.g.incrementAndGet();
                        arrayList.add(asyncCall3);
                        dispatcher.d.add(asyncCall3);
                    }
                }
                dispatcher$promoteAndExecute$Effects = new Dispatcher$promoteAndExecute$Effects(arrayList);
            }
        }
        int size = dispatcher$promoteAndExecute$Effects.a.size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            RealCall.AsyncCall asyncCall4 = (RealCall.AsyncCall) dispatcher$promoteAndExecute$Effects.a.get(i2);
            if (asyncCall4 == asyncCall) {
                z = false;
            } else {
                RealCall realCall3 = RealCall.this;
                realCall3.j.l(realCall3, dispatcher);
            }
            if (zIsShutdown) {
                asyncCall4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                RealCall realCall4 = RealCall.this;
                realCall4.k(interruptedIOException);
                asyncCall4.f.c(realCall4, interruptedIOException);
            } else {
                ExecutorService executorServiceA = dispatcher.a();
                asyncCall4.getClass();
                RealCall realCall5 = RealCall.this;
                realCall5.f.a.getClass();
                try {
                    try {
                        ((ThreadPoolExecutor) executorServiceA).execute(asyncCall4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        RealCall realCall6 = RealCall.this;
                        realCall6.k(interruptedIOException2);
                        asyncCall4.f.c(realCall6, interruptedIOException2);
                        Dispatcher dispatcher2 = realCall5.f.a;
                        dispatcher2.getClass();
                        c(dispatcher2, null, null, asyncCall4, 3);
                    }
                } catch (Throwable th2) {
                    Dispatcher dispatcher3 = realCall5.f.a;
                    dispatcher3.getClass();
                    c(dispatcher3, null, null, asyncCall4, 3);
                    throw th2;
                }
            }
        }
        if (!z || asyncCall == null) {
            return;
        }
        RealCall realCall7 = RealCall.this;
        realCall7.j.m(realCall7, dispatcher);
    }

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.b == null) {
                this.b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new be(_UtilJvmKt.b + " Dispatcher", false));
            }
            threadPoolExecutor = this.b;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public final RealCall.AsyncCall b(String str) {
        Iterator it = this.d.iterator();
        it.getClass();
        while (it.hasNext()) {
            RealCall.AsyncCall asyncCall = (RealCall.AsyncCall) it.next();
            if (Intrinsics.a(RealCall.this.g.a.d, str)) {
                return asyncCall;
            }
        }
        Iterator it2 = this.c.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) it2.next();
            if (Intrinsics.a(RealCall.this.g.a.d, str)) {
                return asyncCall2;
            }
        }
        return null;
    }
}
