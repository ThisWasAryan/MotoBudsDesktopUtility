package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lokio/internal/DefaultSocket;", "Lokio/Socket;", "SocketSink", "SocketSource", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class DefaultSocket implements Socket {
    public final java.net.Socket f;
    public final AtomicInteger g = new AtomicInteger();
    public final SocketSource h = new SocketSource();
    public final SocketSink i = new SocketSink();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/internal/DefaultSocket$SocketSink;", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class SocketSink implements Sink {
        public final OutputStream f;
        public final SocketAsyncTimeout g;

        public SocketSink() {
            java.net.Socket socket = DefaultSocket.this.f;
            this.f = socket.getOutputStream();
            this.g = new SocketAsyncTimeout(socket);
        }

        @Override // okio.Sink
        public final void X0(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            SegmentedByteString.b(buffer.g, 0L, j);
            while (j > 0) {
                SocketAsyncTimeout socketAsyncTimeout = this.g;
                socketAsyncTimeout.f();
                Segment segment = buffer.f;
                segment.getClass();
                int iMin = (int) Math.min(j, segment.c - segment.b);
                socketAsyncTimeout.i();
                try {
                    try {
                        this.f.write(segment.a, segment.b, iMin);
                        if (socketAsyncTimeout.j()) {
                            throw socketAsyncTimeout.k(null);
                        }
                        int i = segment.b + iMin;
                        segment.b = i;
                        long j2 = iMin;
                        j -= j2;
                        buffer.g -= j2;
                        if (i == segment.c) {
                            buffer.f = segment.a();
                            SegmentPool.a(segment);
                        }
                    } catch (IOException e) {
                        if (!socketAsyncTimeout.j()) {
                            throw e;
                        }
                        throw socketAsyncTimeout.k(e);
                    }
                } catch (Throwable th) {
                    socketAsyncTimeout.j();
                    throw th;
                }
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            int i;
            OutputStream outputStream = this.f;
            DefaultSocket defaultSocket = DefaultSocket.this;
            SocketAsyncTimeout socketAsyncTimeout = this.g;
            socketAsyncTimeout.i();
            try {
                try {
                    AtomicInteger atomicInteger = defaultSocket.g;
                    java.net.Socket socket = defaultSocket.f;
                    atomicInteger.getClass();
                    while (true) {
                        int i2 = atomicInteger.get();
                        if ((i2 & 1) != 0) {
                            i = 0;
                            break;
                        }
                        int i3 = i2 | 1;
                        if (atomicInteger.compareAndSet(i2, i3)) {
                            i = i3;
                            break;
                        }
                    }
                    if (i == 0) {
                        socketAsyncTimeout.j();
                        return;
                    }
                    if (i != 3) {
                        if (!socket.isClosed() && !socket.isOutputShutdown()) {
                            outputStream.flush();
                            try {
                                socket.shutdownOutput();
                            } catch (UnsupportedOperationException unused) {
                                outputStream.close();
                            }
                        }
                        socketAsyncTimeout.j();
                        return;
                    }
                    socket.close();
                    if (socketAsyncTimeout.j()) {
                        throw socketAsyncTimeout.k(null);
                    }
                } catch (IOException e) {
                    if (!socketAsyncTimeout.j()) {
                        throw e;
                    }
                    throw socketAsyncTimeout.k(e);
                }
            } catch (Throwable th) {
                socketAsyncTimeout.j();
                throw th;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            SocketAsyncTimeout socketAsyncTimeout = this.g;
            socketAsyncTimeout.i();
            try {
                try {
                    this.f.flush();
                    if (socketAsyncTimeout.j()) {
                        throw socketAsyncTimeout.k(null);
                    }
                } catch (IOException e) {
                    if (!socketAsyncTimeout.j()) {
                        throw e;
                    }
                    throw socketAsyncTimeout.k(e);
                }
            } catch (Throwable th) {
                socketAsyncTimeout.j();
                throw th;
            }
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.g;
        }

        public final String toString() {
            return "sink(" + DefaultSocket.this.f + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/internal/DefaultSocket$SocketSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class SocketSource implements Source {
        public final InputStream f;
        public final SocketAsyncTimeout g;

        public SocketSource() {
            java.net.Socket socket = DefaultSocket.this.f;
            this.f = socket.getInputStream();
            this.g = new SocketAsyncTimeout(socket);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            int i;
            DefaultSocket defaultSocket = DefaultSocket.this;
            SocketAsyncTimeout socketAsyncTimeout = this.g;
            socketAsyncTimeout.i();
            try {
                try {
                    AtomicInteger atomicInteger = defaultSocket.g;
                    java.net.Socket socket = defaultSocket.f;
                    atomicInteger.getClass();
                    while (true) {
                        int i2 = atomicInteger.get();
                        if ((i2 & 2) != 0) {
                            i = 0;
                            break;
                        }
                        int i3 = i2 | 2;
                        if (atomicInteger.compareAndSet(i2, i3)) {
                            i = i3;
                            break;
                        }
                    }
                    if (i == 0) {
                        socketAsyncTimeout.j();
                        return;
                    }
                    if (i == 3) {
                        socket.close();
                    } else if (socket.isClosed() || socket.isInputShutdown()) {
                        socketAsyncTimeout.j();
                        return;
                    } else {
                        try {
                            socket.shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.f.close();
                        }
                    }
                    if (socketAsyncTimeout.j()) {
                        throw socketAsyncTimeout.k(null);
                    }
                } catch (IOException e) {
                    if (!socketAsyncTimeout.j()) {
                        throw e;
                    }
                    throw socketAsyncTimeout.k(e);
                }
            } catch (Throwable th) {
                socketAsyncTimeout.j();
                throw th;
            }
        }

        @Override // okio.Source
        public final long p1(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            if (j == 0) {
                return 0L;
            }
            if (j < 0) {
                j.v(e3.f(j, "byteCount < 0: "));
                return 0L;
            }
            SocketAsyncTimeout socketAsyncTimeout = this.g;
            socketAsyncTimeout.f();
            Segment segmentB0 = buffer.b0(1);
            int iMin = (int) Math.min(j, 8192 - segmentB0.c);
            try {
                socketAsyncTimeout.i();
                try {
                    try {
                        int i = this.f.read(segmentB0.a, segmentB0.c, iMin);
                        if (socketAsyncTimeout.j()) {
                            throw socketAsyncTimeout.k(null);
                        }
                        if (i != -1) {
                            segmentB0.c += i;
                            long j2 = i;
                            buffer.g += j2;
                            return j2;
                        }
                        if (segmentB0.b != segmentB0.c) {
                            return -1L;
                        }
                        buffer.f = segmentB0.a();
                        SegmentPool.a(segmentB0);
                        return -1L;
                    } catch (IOException e) {
                        if (socketAsyncTimeout.j()) {
                            throw socketAsyncTimeout.k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    socketAsyncTimeout.j();
                    throw th;
                }
            } catch (AssertionError e2) {
                if (_JavaIoKt.a(e2)) {
                    throw new IOException(e2);
                }
                throw e2;
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.g;
        }

        public final String toString() {
            return "source(" + DefaultSocket.this.f + ')';
        }
    }

    public DefaultSocket(java.net.Socket socket) {
        this.f = socket;
    }

    @Override // okio.Socket
    public final Sink a() {
        return this.i;
    }

    @Override // okio.Socket
    public final Source b() {
        return this.h;
    }

    @Override // okio.Socket
    public final void cancel() throws IOException {
        this.f.close();
    }

    public final String toString() {
        String string = this.f.toString();
        string.getClass();
        return string;
    }
}
