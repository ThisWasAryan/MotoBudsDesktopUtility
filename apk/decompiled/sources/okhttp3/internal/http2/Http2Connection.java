package okhttp3.internal.http2;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.u0;
import defpackage.u5;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.BufferedSocket;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http2/Http2Connection;", "Ljava/io/Closeable;", "Lokhttp3/internal/concurrent/Lockable;", "Builder", "ReaderRunnable", "Listener", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Http2Connection implements Closeable, Lockable {
    public static final Settings E;
    public final BufferedSocket A;
    public final Http2Writer B;
    public final ReaderRunnable C;
    public final LinkedHashSet D;
    public final Listener f;
    public final LinkedHashMap g = new LinkedHashMap();
    public final String h;
    public int i;
    public int j;
    public boolean k;
    public final TaskRunner l;
    public final TaskQueue m;
    public final TaskQueue n;
    public final TaskQueue o;
    public final PushObserver p;
    public long q;
    public long r;
    public long s;
    public long t;
    public final FlowControlListener u;
    public final Settings v;
    public Settings w;
    public final WindowCounter x;
    public long y;
    public long z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Builder;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Builder {
        public final TaskRunner a;
        public BufferedSocket b;
        public String c;
        public Listener d;
        public final PushObserver e;
        public FlowControlListener f;

        public Builder(TaskRunner taskRunner) {
            taskRunner.getClass();
            this.a = taskRunner;
            this.d = Listener.f;
            this.e = PushObserver.a;
            this.f = FlowControlListener.None.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Companion;", "", "", "OKHTTP_CLIENT_WINDOW_SIZE", "I", "INTERVAL_PING", "DEGRADED_PING", "AWAIT_PING", "DEGRADED_PONG_TIMEOUT_NS", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener;", "", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static abstract class Listener {
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 f = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener$Companion;", "", "Lokhttp3/internal/http2/Http2Connection$Listener;", "REFUSE_INCOMING_STREAMS", "Lokhttp3/internal/http2/Http2Connection$Listener;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public void a(Http2Connection http2Connection, Settings settings) {
            settings.getClass();
        }

        public abstract void c(Http2Stream http2Stream);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "Lokhttp3/internal/http2/Http2Reader$Handler;", "Lkotlin/Function0;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit> {
        public final Http2Reader f;

        public ReaderRunnable(Http2Reader http2Reader) {
            this.f = http2Reader;
        }

        public final void b(final boolean z, final int i, BufferedSource bufferedSource, final int i2) throws EOFException {
            boolean z2;
            boolean z3;
            bufferedSource.getClass();
            final Http2Connection http2Connection = Http2Connection.this;
            Settings settings = Http2Connection.E;
            if (i != 0 && (i & 1) == 0) {
                final Buffer buffer = new Buffer();
                long j = i2;
                bufferedSource.z(j);
                bufferedSource.p1(buffer, j);
                TaskQueue.c(http2Connection.n, http2Connection.h + '[' + i + "] onData", 0L, new Function0(i, buffer, i2, z) { // from class: okhttp3.internal.http2.a
                    public final /* synthetic */ int g;
                    public final /* synthetic */ Buffer h;
                    public final /* synthetic */ int i;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Http2Connection http2Connection2 = this.f;
                        int i3 = this.g;
                        Buffer buffer2 = this.h;
                        int i4 = this.i;
                        Settings settings2 = Http2Connection.E;
                        try {
                            ((PushObserver.Companion.PushObserverCancel) http2Connection2.p).getClass();
                            buffer2.skip(i4);
                            http2Connection2.B.i(i3, ErrorCode.CANCEL);
                            synchronized (http2Connection2) {
                                http2Connection2.D.remove(Integer.valueOf(i3));
                            }
                        } catch (IOException unused) {
                        }
                        return Unit.a;
                    }
                }, 6);
                return;
            }
            Http2Stream http2StreamC = http2Connection.c(i);
            if (http2StreamC == null) {
                Http2Connection.this.i(i, ErrorCode.PROTOCOL_ERROR);
                long j2 = i2;
                Http2Connection.this.f(j2);
                bufferedSource.skip(j2);
                return;
            }
            TimeZone timeZone = _UtilJvmKt.a;
            Http2Stream.FramingSource framingSource = http2StreamC.m;
            long j3 = i2;
            framingSource.getClass();
            long j4 = j3;
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                if (j4 <= 0) {
                    TimeZone timeZone2 = _UtilJvmKt.a;
                    http2Stream.g.f(j3);
                    Http2Stream http2Stream2 = Http2Stream.this;
                    http2Stream2.g.u.a(http2Stream2.h);
                    break;
                }
                synchronized (http2Stream) {
                    z2 = framingSource.g;
                    z3 = framingSource.i.g + j4 > framingSource.f;
                }
                if (z3) {
                    bufferedSource.skip(j4);
                    Http2Stream.this.g(ErrorCode.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z2) {
                    bufferedSource.skip(j4);
                    break;
                }
                long jP1 = bufferedSource.p1(framingSource.h, j4);
                if (jP1 == -1) {
                    throw new EOFException();
                }
                j4 -= jP1;
                Http2Stream http2Stream3 = Http2Stream.this;
                synchronized (http2Stream3) {
                    try {
                        if (framingSource.j) {
                            framingSource.h.a();
                        } else {
                            Buffer buffer2 = framingSource.i;
                            boolean z4 = buffer2.g == 0;
                            buffer2.Y0(framingSource.h);
                            if (z4) {
                                http2Stream3.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                http2StreamC.k(Headers.g, true);
            }
        }

        public final void c(int i, List list, boolean z) {
            Http2Connection http2Connection = Http2Connection.this;
            Settings settings = Http2Connection.E;
            if (i != 0 && (i & 1) == 0) {
                TaskQueue.c(http2Connection.n, http2Connection.h + '[' + i + "] onHeaders", 0L, new b(http2Connection, i, list, z), 6);
                return;
            }
            synchronized (http2Connection) {
                Http2Stream http2StreamC = http2Connection.c(i);
                if (http2StreamC != null) {
                    http2StreamC.k(_UtilJvmKt.h(list), z);
                    return;
                }
                if (http2Connection.k) {
                    return;
                }
                if (i <= http2Connection.i) {
                    return;
                }
                if (i % 2 == http2Connection.j % 2) {
                    return;
                }
                Http2Stream http2Stream = new Http2Stream(i, http2Connection, false, z, _UtilJvmKt.h(list));
                http2Connection.i = i;
                http2Connection.g.put(Integer.valueOf(i), http2Stream);
                TaskQueue.c(http2Connection.l.d(), http2Connection.h + '[' + i + "] onStream", 0L, new u0(http2Connection, 8, http2Stream), 6);
            }
        }

        public final void f(final int i, final int i2, boolean z) {
            Http2Connection http2Connection = Http2Connection.this;
            if (!z) {
                TaskQueue taskQueue = http2Connection.m;
                String strP = l.p(new StringBuilder(), Http2Connection.this.h, " ping");
                final Http2Connection http2Connection2 = Http2Connection.this;
                TaskQueue.c(taskQueue, strP, 0L, new Function0() { // from class: a8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Http2Connection http2Connection3 = http2Connection2;
                        try {
                            http2Connection3.B.g(i, i2, true);
                        } catch (IOException e) {
                            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                            http2Connection3.a(errorCode, errorCode, e);
                        }
                        return Unit.a;
                    }
                }, 6);
                return;
            }
            synchronized (http2Connection) {
                try {
                    if (i == 1) {
                        http2Connection.q++;
                    } else if (i == 2) {
                        http2Connection.s++;
                    } else if (i == 3) {
                        http2Connection.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void h(int i, List list) {
            Http2Connection http2Connection = Http2Connection.this;
            synchronized (http2Connection) {
                if (http2Connection.D.contains(Integer.valueOf(i))) {
                    http2Connection.i(i, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                http2Connection.D.add(Integer.valueOf(i));
                TaskQueue.c(http2Connection.n, http2Connection.h + '[' + i + "] onRequest", 0L, new b(http2Connection, i, list), 6);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws Throwable {
            Throwable th;
            Http2Connection http2Connection = Http2Connection.this;
            Http2Reader http2Reader = this.f;
            ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
            IOException iOException = null;
            try {
                try {
                    try {
                        if (!http2Reader.a(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } while (http2Reader.a(false, this));
                        ErrorCode errorCode2 = ErrorCode.NO_ERROR;
                        try {
                            errorCode = ErrorCode.CANCEL;
                            http2Connection.a(errorCode2, errorCode, null);
                            this = errorCode2;
                        } catch (IOException e) {
                            iOException = e;
                            ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                            http2Connection.a(errorCode3, errorCode3, iOException);
                            this = errorCode3;
                        }
                        _UtilCommonKt.b(http2Reader);
                        return Unit.a;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e2) {
                    iOException = e2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            this = errorCode;
            http2Connection.a(this, errorCode, iOException);
            _UtilCommonKt.b(http2Reader);
            throw th;
        }

        public final void j(final int i, final ErrorCode errorCode) {
            final Http2Connection http2Connection = Http2Connection.this;
            Settings settings = Http2Connection.E;
            if (i == 0 || (i & 1) != 0) {
                Http2Stream http2StreamD = http2Connection.d(i);
                if (http2StreamD != null) {
                    synchronized (http2StreamD) {
                        if (http2StreamD.h() == null) {
                            http2StreamD.q = errorCode;
                            http2StreamD.notifyAll();
                        }
                    }
                    return;
                }
                return;
            }
            TaskQueue.c(http2Connection.n, http2Connection.h + '[' + i + "] onReset", 0L, new Function0(i, errorCode) { // from class: okhttp3.internal.http2.c
                public final /* synthetic */ int g;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Http2Connection http2Connection2 = this.f;
                    int i2 = this.g;
                    ((PushObserver.Companion.PushObserverCancel) http2Connection2.p).getClass();
                    synchronized (http2Connection2) {
                        http2Connection2.D.remove(Integer.valueOf(i2));
                    }
                    return Unit.a;
                }
            }, 6);
        }
    }

    static {
        Settings settings = new Settings();
        settings.b(4, 65535);
        settings.b(5, 16384);
        E = settings;
    }

    public Http2Connection(Builder builder) {
        this.f = builder.d;
        String str = builder.c;
        if (str == null) {
            Intrinsics.f("connectionName");
            throw null;
        }
        this.h = str;
        this.j = 3;
        TaskRunner taskRunner = builder.a;
        this.l = taskRunner;
        this.m = taskRunner.d();
        this.n = taskRunner.d();
        this.o = taskRunner.d();
        this.p = PushObserver.a;
        this.u = builder.f;
        Settings settings = new Settings();
        settings.b(4, 16777216);
        this.v = settings;
        Settings settings2 = E;
        this.w = settings2;
        this.x = new WindowCounter(0);
        this.z = settings2.a();
        BufferedSocket bufferedSocket = builder.b;
        if (bufferedSocket == null) {
            Intrinsics.f("socket");
            throw null;
        }
        this.A = bufferedSocket;
        this.B = new Http2Writer(bufferedSocket.a());
        this.C = new ReaderRunnable(new Http2Reader(bufferedSocket.b()));
        this.D = new LinkedHashSet();
    }

    public final void a(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = _UtilJvmKt.a;
        try {
            e(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.g.isEmpty()) {
                array = null;
            } else {
                array = this.g.values().toArray(new Http2Stream[0]);
                this.g.clear();
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) array;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.e(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.B.close();
        } catch (IOException unused3) {
        }
        try {
            this.A.cancel();
        } catch (IOException unused4) {
        }
        this.m.f();
        this.n.f();
        this.o.f();
    }

    public final Http2Stream c(int i) {
        Http2Stream http2Stream;
        synchronized (this) {
            http2Stream = (Http2Stream) this.g.get(Integer.valueOf(i));
        }
        return http2Stream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final Http2Stream d(int i) {
        Http2Stream http2Stream;
        synchronized (this) {
            http2Stream = (Http2Stream) this.g.remove(Integer.valueOf(i));
            notifyAll();
        }
        return http2Stream;
    }

    public final void e(ErrorCode errorCode) {
        synchronized (this.B) {
            synchronized (this) {
                if (this.k) {
                    return;
                }
                this.k = true;
                this.B.e(this.i, errorCode, _UtilCommonKt.a);
            }
        }
    }

    public final void f(long j) {
        synchronized (this) {
            try {
                WindowCounter.b(this.x, j, 0L, 2);
                long jA = this.x.a();
                if (jA >= this.v.a() / 2) {
                    k(jA, 0);
                    WindowCounter.b(this.x, 0L, jA, 1);
                }
                this.u.b(this.x);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void flush() {
        this.B.flush();
    }

    public final void g(int i, boolean z, Buffer buffer, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.B.c(z, i, buffer, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.y;
                            j3 = this.z;
                            if (j2 >= j3) {
                                if (!this.g.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.B.h);
                j4 = iMin;
                this.y += j4;
            }
            j -= j4;
            this.B.c(z && j == 0, i, buffer, iMin);
        }
    }

    public final void i(int i, ErrorCode errorCode) {
        TaskQueue.c(this.m, this.h + '[' + i + "] writeSynReset", 0L, new u5(this, i, errorCode), 6);
    }

    public final void k(final long j, final int i) {
        TaskQueue.c(this.m, this.h + '[' + i + "] windowUpdate", 0L, new Function0() { // from class: z7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Http2Connection http2Connection = this.f;
                int i2 = i;
                long j2 = j;
                Settings settings = Http2Connection.E;
                try {
                    http2Connection.B.k(j2, i2);
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.a(errorCode, errorCode, e);
                }
                return Unit.a;
            }
        }, 6);
    }
}
