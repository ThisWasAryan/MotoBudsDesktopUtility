package okhttp3.internal.http2;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.o;
import defpackage.y5;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http2/Http2Stream;", "Lokhttp3/internal/concurrent/Lockable;", "Lokio/Socket;", "FramingSource", "FramingSink", "Companion", "StreamTimeout", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Http2Stream implements Lockable, Socket {
    public final int f;
    public final Http2Connection g;
    public final WindowCounter h;
    public long i;
    public long j;
    public final ArrayDeque k;
    public boolean l;
    public final FramingSource m;
    public final FramingSink n;
    public final StreamTimeout o;
    public final StreamTimeout p;
    public ErrorCode q;
    public IOException r;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$Companion;", "", "", "EMIT_BUFFER_SIZE", "J", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSink;", "Lokio/Sink;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class FramingSink implements Sink {
        public final boolean f;
        public final Buffer g = new Buffer();
        public boolean h;

        public FramingSink(boolean z) {
            this.f = z;
        }

        @Override // okio.Sink
        public final void X0(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            TimeZone timeZone = _UtilJvmKt.a;
            Buffer buffer2 = this.g;
            buffer2.X0(buffer, j);
            while (buffer2.g >= 16384) {
                a(false);
            }
        }

        public final void a(boolean z) throws IOException {
            long jMin;
            boolean z2;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                http2Stream.p.i();
                while (http2Stream.i >= http2Stream.j && !this.f && !this.h && http2Stream.h() == null) {
                    try {
                        try {
                            http2Stream.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        http2Stream.p.m();
                        throw th;
                    }
                }
                http2Stream.p.m();
                http2Stream.d();
                jMin = Math.min(http2Stream.j - http2Stream.i, this.g.g);
                http2Stream.i += jMin;
                z2 = z && jMin == this.g.g;
            }
            Http2Stream.this.p.i();
            try {
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.g.g(http2Stream2.f, z2, this.g, jMin);
            } finally {
                Http2Stream.this.p.m();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            Http2Stream http2Stream = Http2Stream.this;
            TimeZone timeZone = _UtilJvmKt.a;
            synchronized (http2Stream) {
                if (this.h) {
                    return;
                }
                boolean z = http2Stream.h() == null;
                Http2Stream http2Stream2 = Http2Stream.this;
                if (!http2Stream2.n.f) {
                    if (this.g.g > 0) {
                        while (this.g.g > 0) {
                            a(true);
                        }
                    } else if (z) {
                        http2Stream2.g.g(http2Stream2.f, true, null, 0L);
                    }
                }
                Http2Stream http2Stream3 = Http2Stream.this;
                synchronized (http2Stream3) {
                    this.h = true;
                    http2Stream3.notifyAll();
                }
                Http2Stream.this.g.flush();
                Http2Stream.this.c();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            Http2Stream http2Stream = Http2Stream.this;
            TimeZone timeZone = _UtilJvmKt.a;
            synchronized (http2Stream) {
                http2Stream.d();
            }
            while (this.g.g > 0) {
                a(false);
                Http2Stream.this.g.flush();
            }
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return Http2Stream.this.p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$FramingSource;", "Lokio/Source;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class FramingSource implements Source {
        public final long f;
        public boolean g;
        public final Buffer h = new Buffer();
        public final Buffer i = new Buffer();
        public boolean j;

        public FramingSource(long j, boolean z) {
            this.f = j;
            this.g = z;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                this.j = true;
                Buffer buffer = this.i;
                j = buffer.g;
                buffer.a();
                http2Stream.notifyAll();
            }
            if (j > 0) {
                Http2Stream http2Stream2 = Http2Stream.this;
                TimeZone timeZone = _UtilJvmKt.a;
                http2Stream2.g.f(j);
            }
            Http2Stream.this.c();
        }

        @Override // okio.Source
        public final long p1(Buffer buffer, long j) throws Throwable {
            boolean z;
            Throwable streamResetException;
            long j2;
            long jP1;
            buffer.getClass();
            long j3 = 0;
            if (j < 0) {
                j.v(e3.f(j, "byteCount < 0: "));
                return 0L;
            }
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                synchronized (http2Stream) {
                    http2Stream.g.getClass();
                    FramingSink framingSink = http2Stream.n;
                    z = true;
                    boolean z2 = framingSink.h || framingSink.f;
                    if (z2) {
                        http2Stream.o.i();
                    }
                    try {
                        if (http2Stream.h() == null || this.g) {
                            streamResetException = null;
                        } else {
                            streamResetException = http2Stream.r;
                            if (streamResetException == null) {
                                ErrorCode errorCodeH = http2Stream.h();
                                errorCodeH.getClass();
                                streamResetException = new StreamResetException(errorCodeH);
                            }
                        }
                        if (this.j) {
                            throw new IOException("stream closed");
                        }
                        Buffer buffer2 = this.i;
                        long j4 = buffer2.g;
                        if (j4 > j3) {
                            jP1 = buffer2.p1(buffer, Math.min(j, j4));
                            WindowCounter.b(http2Stream.h, jP1, 0L, 2);
                            long jA = http2Stream.h.a();
                            if (streamResetException == null) {
                                j2 = j3;
                                if (jA >= http2Stream.g.v.a() / 2) {
                                    http2Stream.g.k(jA, http2Stream.f);
                                    WindowCounter.b(http2Stream.h, 0L, jA, 1);
                                }
                            } else {
                                j2 = j3;
                            }
                            z = false;
                        } else {
                            j2 = j3;
                            if (this.g || streamResetException != null) {
                                z = false;
                            } else {
                                try {
                                    http2Stream.wait();
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    throw new InterruptedIOException();
                                }
                            }
                            jP1 = -1;
                        }
                        if (z2) {
                            http2Stream.o.m();
                        }
                    } catch (Throwable th) {
                        if (z2) {
                            http2Stream.o.m();
                        }
                        throw th;
                    }
                }
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.g.u.a(http2Stream2.h);
                if (!z) {
                    if (jP1 != -1) {
                        return jP1;
                    }
                    if (streamResetException == null) {
                        return -1L;
                    }
                    throw streamResetException;
                }
                j3 = j2;
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return Http2Stream.this.o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http2/Http2Stream$StreamTimeout;", "Lokio/AsyncTimeout;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class StreamTimeout extends AsyncTimeout {
        public StreamTimeout() {
        }

        @Override // okio.AsyncTimeout
        public final IOException k(IOException iOException) {
            return new SocketTimeoutException("timeout");
        }

        @Override // okio.AsyncTimeout
        public final void l() {
            Http2Stream.this.g(ErrorCode.CANCEL);
            Http2Connection http2Connection = Http2Stream.this.g;
            synchronized (http2Connection) {
                long j = http2Connection.s;
                long j2 = http2Connection.r;
                if (j < j2) {
                    return;
                }
                http2Connection.r = j2 + 1;
                http2Connection.t = System.nanoTime() + 1000000000;
                TaskQueue.c(http2Connection.m, l.p(new StringBuilder(), http2Connection.h, " ping"), 0L, new o(17, http2Connection), 6);
            }
        }

        public final void m() throws IOException {
            if (j()) {
                throw k(null);
            }
        }
    }

    public Http2Stream(int i, Http2Connection http2Connection, boolean z, boolean z2, Headers headers) {
        http2Connection.getClass();
        this.f = i;
        this.g = http2Connection;
        this.h = new WindowCounter(i);
        this.j = http2Connection.w.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.k = arrayDeque;
        this.m = new FramingSource(http2Connection.v.a(), z2);
        this.n = new FramingSink(z);
        this.o = new StreamTimeout();
        this.p = new StreamTimeout();
        if (headers == null) {
            if (i()) {
                return;
            }
            j.m("remotely-initiated streams should have headers");
            throw null;
        }
        if (i()) {
            j.m("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(headers);
    }

    @Override // okio.Socket
    public final Sink a() {
        return this.n;
    }

    @Override // okio.Socket
    public final Source b() {
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void c() {
        boolean z;
        boolean zJ;
        TimeZone timeZone = _UtilJvmKt.a;
        synchronized (this) {
            try {
                FramingSource framingSource = this.m;
                if (framingSource.g || !framingSource.j) {
                    z = false;
                } else {
                    FramingSink framingSink = this.n;
                    if (framingSink.f || framingSink.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zJ = j();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            e(ErrorCode.CANCEL, null);
        } else {
            if (zJ) {
                return;
            }
            this.g.d(this.f);
        }
    }

    @Override // okio.Socket
    public final void cancel() {
        g(ErrorCode.CANCEL);
    }

    public final void d() throws IOException {
        FramingSink framingSink = this.n;
        if (framingSink.h) {
            y5.j("stream closed");
            return;
        }
        if (framingSink.f) {
            y5.j("stream finished");
            return;
        }
        if (h() != null) {
            IOException iOException = this.r;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCodeH = h();
            errorCodeH.getClass();
            throw new StreamResetException(errorCodeH);
        }
    }

    public final void e(ErrorCode errorCode, IOException iOException) {
        if (f(errorCode, iOException)) {
            Http2Connection http2Connection = this.g;
            http2Connection.getClass();
            http2Connection.B.i(this.f, errorCode);
        }
    }

    public final boolean f(ErrorCode errorCode, IOException iOException) {
        TimeZone timeZone = _UtilJvmKt.a;
        synchronized (this) {
            if (h() != null) {
                return false;
            }
            this.q = errorCode;
            this.r = iOException;
            notifyAll();
            if (this.m.g && this.n.f) {
                return false;
            }
            this.g.d(this.f);
            return true;
        }
    }

    public final void g(ErrorCode errorCode) {
        if (f(errorCode, null)) {
            this.g.i(this.f, errorCode);
        }
    }

    public final ErrorCode h() {
        ErrorCode errorCode;
        synchronized (this) {
            errorCode = this.q;
        }
        return errorCode;
    }

    public final boolean i() {
        boolean z = (this.f & 1) == 1;
        this.g.getClass();
        return true == z;
    }

    public final boolean j() {
        synchronized (this) {
            try {
                if (h() != null) {
                    return false;
                }
                FramingSource framingSource = this.m;
                if (framingSource.g || framingSource.j) {
                    FramingSink framingSink = this.n;
                    if ((framingSink.f || framingSink.h) && this.l) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(Headers headers, boolean z) {
        boolean zJ;
        headers.getClass();
        TimeZone timeZone = _UtilJvmKt.a;
        synchronized (this) {
            try {
                if (this.l && headers.b(":status") == null && headers.b(":method") == null) {
                    this.m.getClass();
                } else {
                    this.l = true;
                    this.k.add(headers);
                }
                if (z) {
                    this.m.g = true;
                }
                zJ = j();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zJ) {
            return;
        }
        this.g.d(this.f);
    }
}
