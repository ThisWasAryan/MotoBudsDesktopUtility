package okhttp3.internal.connection;

import android.util.CloseGuard;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;
import okio.AsyncTimeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/connection/RealCall;", "Lokhttp3/Call;", "", "Lokhttp3/internal/concurrent/Lockable;", "AsyncCall", "CallReference", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealCall implements Call, Cloneable, Lockable {
    public final OkHttpClient f;
    public final Request g;
    public final boolean h;
    public final RealConnectionPool i;
    public final EventListener j;
    public final RealCall$timeout$1 k;
    public final AtomicBoolean l;
    public CloseGuard m;
    public ExchangeFinder n;
    public RealConnection o;
    public boolean p;
    public Exchange q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public volatile boolean w;
    public volatile Exchange x;
    public final CopyOnWriteArrayList y;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/RealCall$AsyncCall;", "Ljava/lang/Runnable;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class AsyncCall implements Runnable {
        public final Callback f;
        public volatile AtomicInteger g = new AtomicInteger(0);

        public AsyncCall(Callback callback) {
            this.f = callback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Dispatcher dispatcher;
            String strConcat = "OkHttp ".concat(RealCall.this.g.a.f());
            RealCall realCall = RealCall.this;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strConcat);
            try {
                realCall.k.i();
                boolean z = false;
                try {
                    try {
                        try {
                            this.f.b(realCall, realCall.i());
                            dispatcher = realCall.f.a;
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            if (z) {
                                Android10Platform android10Platform = Platform.a;
                                Android10Platform android10Platform2 = Platform.a;
                                String strConcat2 = "Callback failure for ".concat(RealCall.a(realCall));
                                android10Platform2.getClass();
                                Log.i("OkHttp", strConcat2, e);
                            } else {
                                this.f.c(realCall, e);
                            }
                            dispatcher = realCall.f.a;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            realCall.cancel();
                            if (!z) {
                                IOException iOException = new IOException("canceled due to " + th);
                                iOException.initCause(th);
                                this.f.c(realCall, iOException);
                            }
                            if (!(th instanceof InterruptedException)) {
                                throw th;
                            }
                            Thread.currentThread().interrupt();
                            dispatcher = realCall.f.a;
                        }
                    } catch (Throwable th2) {
                        Dispatcher dispatcher2 = realCall.f.a;
                        dispatcher2.getClass();
                        Dispatcher.c(dispatcher2, null, null, this, 3);
                        throw th2;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th3) {
                    th = th3;
                }
                dispatcher.getClass();
                Dispatcher.c(dispatcher, null, null, this, 3);
                threadCurrentThread.setName(name);
            } catch (Throwable th4) {
                threadCurrentThread.setName(name);
                throw th4;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/connection/RealCall$CallReference;", "Ljava/lang/ref/WeakReference;", "Lokhttp3/internal/connection/RealCall;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class CallReference extends WeakReference<RealCall> {
        public final Object a;

        public CallReference(RealCall realCall, CloseGuard closeGuard) {
            super(realCall);
            this.a = closeGuard;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [okhttp3.internal.connection.RealCall$timeout$1, okio.Timeout] */
    public RealCall(OkHttpClient okHttpClient, Request request, boolean z) {
        okHttpClient.getClass();
        request.getClass();
        this.f = okHttpClient;
        this.g = request;
        this.h = z;
        this.i = okHttpClient.C.a;
        okHttpClient.d.getClass();
        TimeZone timeZone = _UtilJvmKt.a;
        this.j = EventListener.a;
        ?? r3 = new AsyncTimeout() { // from class: okhttp3.internal.connection.RealCall$timeout$1
            @Override // okio.AsyncTimeout
            public final void l() {
                this.n.cancel();
            }
        };
        r3.g(0L, TimeUnit.MILLISECONDS);
        this.k = r3;
        this.l = new AtomicBoolean();
        this.v = true;
        this.y = new CopyOnWriteArrayList();
        new AtomicReference(request.e);
    }

    public static final String a(RealCall realCall) {
        StringBuilder sb = new StringBuilder();
        sb.append(realCall.w ? "canceled " : "");
        sb.append(realCall.h ? "web socket" : "call");
        sb.append(" to ");
        sb.append(realCall.g.a.f());
        return sb.toString();
    }

    public final void b(RealConnection realConnection) {
        realConnection.getClass();
        TimeZone timeZone = _UtilJvmKt.a;
        if (this.o != null) {
            j.m("Check failed.");
        } else {
            this.o = realConnection;
            realConnection.u.add(new CallReference(this, this.m));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketL;
        TimeZone timeZone = _UtilJvmKt.a;
        RealConnection realConnection = this.o;
        if (realConnection != null) {
            synchronized (realConnection) {
                socketL = l();
            }
            if (this.o == null) {
                if (socketL != null) {
                    _UtilJvmKt.c(socketL);
                }
                this.j.k(this, realConnection);
            } else if (socketL != null) {
                j.m("Check failed.");
                return null;
            }
        }
        if (!this.p && j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        EventListener eventListener = this.j;
        if (iOException == null) {
            eventListener.c(this);
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        eventListener.d(this, interruptedIOException);
        return interruptedIOException;
    }

    @Override // okhttp3.Call
    public final void cancel() {
        if (this.w) {
            return;
        }
        this.w = true;
        Exchange exchange = this.x;
        if (exchange != null) {
            exchange.d.cancel();
        }
        Iterator it = this.y.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((RoutePlanner.Plan) it.next()).cancel();
        }
        this.j.f(this);
    }

    public final Object clone() {
        return new RealCall(this.f, this.g, this.h);
    }

    public final void d(Callback callback) {
        if (!this.l.compareAndSet(false, true)) {
            j.m("Already Executed");
            return;
        }
        Android10Platform android10Platform = Platform.a;
        Platform.a.getClass();
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        this.m = closeGuard;
        this.j.e(this);
        Dispatcher dispatcher = this.f.a;
        AsyncCall asyncCall = new AsyncCall(callback);
        dispatcher.getClass();
        Dispatcher.c(dispatcher, asyncCall, null, null, 6);
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Request getG() {
        return this.g;
    }

    public final Response f() {
        if (!this.l.compareAndSet(false, true)) {
            j.m("Already Executed");
            return null;
        }
        i();
        Android10Platform android10Platform = Platform.a;
        Platform.a.getClass();
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        this.m = closeGuard;
        this.j.e(this);
        try {
            Dispatcher dispatcher = this.f.a;
            synchronized (dispatcher) {
                dispatcher.e.add(this);
            }
            Response responseI = i();
            Dispatcher dispatcher2 = this.f.a;
            dispatcher2.getClass();
            Dispatcher.c(dispatcher2, null, this, null, 5);
            return responseI;
        } catch (Throwable th) {
            Dispatcher dispatcher3 = this.f.a;
            dispatcher3.getClass();
            Dispatcher.c(dispatcher3, null, this, null, 5);
            throw th;
        }
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    public final void h(boolean z) {
        Exchange exchange;
        synchronized (this) {
            if (!this.v) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (exchange = this.x) != null) {
            exchange.d.cancel();
            exchange.a.j(exchange, true, true, true, true, null);
        }
        this.q = null;
    }

    public final Response i() {
        ArrayList arrayList = new ArrayList();
        CollectionsKt.i(arrayList, this.f.b);
        arrayList.add(new RetryAndFollowUpInterceptor(this.f));
        arrayList.add(new BridgeInterceptor(this.f.j));
        this.f.getClass();
        arrayList.add(new CacheInterceptor());
        arrayList.add(ConnectInterceptor.a);
        if (!this.h) {
            CollectionsKt.i(arrayList, this.f.c);
        }
        arrayList.add(CallServerInterceptor.a);
        Request request = this.g;
        OkHttpClient okHttpClient = this.f;
        try {
            try {
                Response responseB = new RealInterceptorChain(this, arrayList, 0, null, request, okHttpClient.v, okHttpClient.w, okHttpClient.x).b(this.g);
                if (this.w) {
                    _UtilCommonKt.b(responseB);
                    throw new IOException("Canceled");
                }
                k(null);
                return responseB;
            } catch (IOException e) {
                IOException iOExceptionK = k(e);
                iOExceptionK.getClass();
                throw iOExceptionK;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                k(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x002d A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0035 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0039 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x004d  */
    public final IOException j(Exchange exchange, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        exchange.getClass();
        if (exchange.equals(this.x)) {
            synchronized (this) {
                z5 = false;
                if (z) {
                    try {
                        if (this.r) {
                            if (z) {
                                this.r = false;
                            }
                            if (z2) {
                                this.s = false;
                            }
                            if (z4) {
                                this.t = false;
                            }
                            if (z3) {
                                this.u = false;
                            }
                            if (this.r) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z5 = true;
                            }
                            boolean z8 = z5;
                            z5 = z7;
                            z6 = z8;
                        } else if ((!z2 && this.s) || ((z4 && this.t) || (z3 && this.u))) {
                            if (z) {
                                this.r = false;
                            }
                            if (z2) {
                                this.s = false;
                            }
                            if (z4) {
                                this.t = false;
                            }
                            if (z3) {
                                this.u = false;
                            }
                            if (this.r || this.s || this.t || this.u) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7 && !this.v) {
                                z5 = true;
                            }
                            boolean z9 = z5;
                            z5 = z7;
                            z6 = z9;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z6 = !z2 ? false : false;
                }
            }
            if (z5) {
                this.x = null;
                RealConnection realConnection = this.o;
                if (realConnection != null) {
                    synchronized (realConnection) {
                        realConnection.r++;
                    }
                }
            }
            if (z6) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException k(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.v) {
                this.v = false;
                if (!this.r && !this.s && !this.t && !this.u) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket l() {
        RealConnection realConnection = this.o;
        realConnection.getClass();
        TimeZone timeZone = _UtilJvmKt.a;
        ArrayList arrayList = realConnection.u;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (Intrinsics.a(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            j.m("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.o = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        realConnection.v = System.nanoTime();
        RealConnectionPool realConnectionPool = this.i;
        ConcurrentLinkedQueue concurrentLinkedQueue = realConnectionPool.e;
        TaskQueue taskQueue = realConnectionPool.c;
        TimeZone timeZone2 = _UtilJvmKt.a;
        if (!realConnection.o && realConnectionPool.a != 0) {
            taskQueue.d(realConnectionPool.d, 0L);
            return null;
        }
        realConnection.o = true;
        concurrentLinkedQueue.remove(realConnection);
        if (concurrentLinkedQueue.isEmpty()) {
            taskQueue.a();
        }
        return realConnection.j;
    }
}
