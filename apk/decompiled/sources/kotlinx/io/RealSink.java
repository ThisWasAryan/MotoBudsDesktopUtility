package kotlinx.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/RealSink;", "Lkotlinx/io/Sink;", "kotlinx-io-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealSink implements Sink {
    public final RawSink f;
    public boolean g;
    public final Buffer h = new Buffer();

    public RealSink(RawSink rawSink) {
        this.f = rawSink;
    }

    @Override // kotlinx.io.Sink
    public final long J0(RawSource rawSource) throws IOException {
        rawSource.getClass();
        long j = 0;
        if (this.g) {
            j.m("Sink is closed.");
            return 0L;
        }
        while (true) {
            long jW0 = rawSource.w0(this.h, 8192L);
            if (jW0 == -1) {
                return j;
            }
            j += jW0;
            e1();
        }
    }

    @Override // kotlinx.io.Sink
    public final void P(short s) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
        } else {
            this.h.P(s);
            e1();
        }
    }

    @Override // kotlinx.io.RawSink
    public final void Y(Buffer buffer, long j) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
        } else if (j < 0) {
            j.v(e3.f(j, "byteCount: "));
        } else {
            this.h.Y(buffer, j);
            e1();
        }
    }

    @Override // kotlinx.io.RawSink, java.lang.AutoCloseable
    public final void close() throws Throwable {
        RawSink rawSink = this.f;
        if (this.g) {
            return;
        }
        Buffer buffer = this.h;
        long j = buffer.h;
        if (j > 0) {
            ((OutputStreamSink) rawSink).Y(buffer, j);
        }
        th = null;
        try {
            ((OutputStreamSink) rawSink).close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.g = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // kotlinx.io.Sink
    public final void e1() throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
            return;
        }
        Buffer buffer = this.h;
        long j = buffer.h;
        if (j == 0) {
            j = 0;
        } else {
            Segment segment = buffer.g;
            segment.getClass();
            int i = segment.c;
            if (i < 8192 && segment.e) {
                j -= (long) (i - segment.b);
            }
        }
        if (j > 0) {
            ((OutputStreamSink) this.f).Y(buffer, j);
        }
    }

    @Override // kotlinx.io.RawSink, java.io.Flushable
    public final void flush() throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
            return;
        }
        Buffer buffer = this.h;
        long j = buffer.h;
        RawSink rawSink = this.f;
        if (j > 0) {
            ((OutputStreamSink) rawSink).Y(buffer, j);
        }
        ((OutputStreamSink) rawSink).flush();
    }

    @Override // kotlinx.io.Sink
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Buffer getH() {
        return this.h;
    }

    @Override // kotlinx.io.Sink
    public final void i0(byte b) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
        } else {
            this.h.i0(b);
            e1();
        }
    }

    @Override // kotlinx.io.Sink
    public final void j0(Source source, long j) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
            return;
        }
        if (j < 0) {
            j.v(e3.f(j, "byteCount: "));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long jW0 = source.w0(this.h, j2);
            if (jW0 == -1) {
                throw new EOFException(l.i(j - j2, ").", wa.i(j, "Source exhausted before reading ", " bytes from it (number of bytes read: ")));
            }
            j2 -= jW0;
            e1();
        }
    }

    public final String toString() {
        return "buffered(" + this.f + ')';
    }

    @Override // kotlinx.io.Sink
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (this.g) {
            j.m("Sink is closed.");
            return;
        }
        _UtilKt.a(bArr.length, i, i2);
        this.h.write(bArr, i, i2);
        e1();
    }

    @Override // kotlinx.io.Sink
    public final void writeInt(int i) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
        } else {
            this.h.writeInt(i);
            e1();
        }
    }

    @Override // kotlinx.io.Sink
    public final void writeLong(long j) throws IOException {
        if (this.g) {
            j.m("Sink is closed.");
        } else {
            this.h.writeLong(j);
            e1();
        }
    }
}
