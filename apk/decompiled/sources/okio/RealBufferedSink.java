package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/RealBufferedSink;", "Lokio/BufferedSink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealBufferedSink implements BufferedSink {
    public final Sink f;
    public final Buffer g;
    public boolean h;

    public RealBufferedSink(Sink sink) {
        sink.getClass();
        this.f = sink;
        this.g = new Buffer();
    }

    @Override // okio.BufferedSink
    public final BufferedSink I0(int i, byte[] bArr) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.write(bArr, 0, i);
        a();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink M0(String str) {
        str.getClass();
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.E0(str);
        a();
        return this;
    }

    @Override // okio.BufferedSink
    public final OutputStream P1() {
        return new OutputStream() { // from class: okio.RealBufferedSink$outputStream$1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws Throwable {
                this.f.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
                RealBufferedSink realBufferedSink = this.f;
                if (realBufferedSink.h) {
                    return;
                }
                realBufferedSink.flush();
            }

            public final String toString() {
                return this.f + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                bArr.getClass();
                RealBufferedSink realBufferedSink = this.f;
                if (realBufferedSink.h) {
                    y5.j("closed");
                } else {
                    realBufferedSink.g.write(bArr, i, i2);
                    realBufferedSink.a();
                }
            }

            @Override // java.io.OutputStream
            public final void write(int i) throws IOException {
                RealBufferedSink realBufferedSink = this.f;
                if (!realBufferedSink.h) {
                    realBufferedSink.g.l0((byte) i);
                    realBufferedSink.a();
                } else {
                    y5.j("closed");
                }
            }
        };
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) {
        buffer.getClass();
        if (this.h) {
            j.m("closed");
        } else {
            this.g.X0(buffer, j);
            a();
        }
    }

    @Override // okio.BufferedSink
    public final long Y0(Source source) {
        source.getClass();
        long j = 0;
        while (true) {
            long jP1 = source.p1(this.g, 8192L);
            if (jP1 == -1) {
                return j;
            }
            j += jP1;
            a();
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink Z0(long j) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.r0(j);
        a();
        return this;
    }

    public final BufferedSink a() {
        if (this.h) {
            j.m("closed");
            return null;
        }
        Buffer buffer = this.g;
        long jC = buffer.c();
        if (jC > 0) {
            this.f.X0(buffer, jC);
        }
        return this;
    }

    public final BufferedSink c(long j) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.n0(j);
        a();
        return this;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Sink sink = this.f;
        if (this.h) {
            return;
        }
        Buffer buffer = this.g;
        long j = buffer.g;
        if (j > 0) {
            sink.X0(buffer, j);
        }
        th = null;
        try {
            sink.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
        if (this.h) {
            j.m("closed");
            return;
        }
        Buffer buffer = this.g;
        long j = buffer.g;
        Sink sink = this.f;
        if (j > 0) {
            sink.X0(buffer, j);
        }
        sink.flush();
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Buffer getG() {
        return this.g;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // okio.BufferedSink
    public final BufferedSink m1(ByteString byteString) {
        byteString.getClass();
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.g0(byteString);
        a();
        return this;
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.getG();
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // okio.BufferedSink
    public final BufferedSink write(byte[] bArr) {
        bArr.getClass();
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.write(bArr, 0, bArr.length);
        a();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeByte(int i) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.l0(i);
        a();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeInt(int i) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.m3writeInt(i);
        a();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeShort(int i) {
        if (this.h) {
            j.m("closed");
            return null;
        }
        this.g.x0(i);
        a();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.h) {
            int iWrite = this.g.write(byteBuffer);
            a();
            return iWrite;
        }
        j.m("closed");
        return 0;
    }
}
