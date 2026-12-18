package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/GzipSink;", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GzipSink implements Sink {
    public final RealBufferedSink f;
    public final Deflater g;
    public final DeflaterSink h;
    public boolean i;
    public final CRC32 j;

    public GzipSink(BufferedSink bufferedSink) {
        RealBufferedSink realBufferedSink = new RealBufferedSink(bufferedSink);
        this.f = realBufferedSink;
        Deflater deflater = new Deflater(-1, true);
        this.g = deflater;
        this.h = new DeflaterSink(realBufferedSink, deflater);
        this.j = new CRC32();
        Buffer buffer = realBufferedSink.g;
        buffer.x0(8075);
        buffer.l0(8);
        buffer.l0(0);
        buffer.m3writeInt(0);
        buffer.l0(0);
        buffer.l0(0);
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (j < 0) {
            j.v(e3.f(j, "byteCount < 0: "));
            return;
        }
        if (j == 0) {
            return;
        }
        Segment segment = buffer.f;
        segment.getClass();
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, segment.c - segment.b);
            this.j.update(segment.a, segment.b, iMin);
            j2 -= (long) iMin;
            segment = segment.f;
            segment.getClass();
        }
        this.h.X0(buffer, j);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.g;
        RealBufferedSink realBufferedSink = this.f;
        if (this.i) {
            return;
        }
        try {
            DeflaterSink deflaterSink = this.h;
            deflaterSink.g.finish();
            deflaterSink.a(false);
            int value = (int) this.j.getValue();
            boolean z = realBufferedSink.h;
            Buffer buffer = realBufferedSink.g;
            if (z) {
                throw new IllegalStateException("closed");
            }
            buffer.m3writeInt(SegmentedByteString.c(value));
            realBufferedSink.a();
            int bytesRead = (int) deflater.getBytesRead();
            if (realBufferedSink.h) {
                throw new IllegalStateException("closed");
            }
            buffer.m3writeInt(SegmentedByteString.c(bytesRead));
            realBufferedSink.a();
            th = null;
            try {
                deflater.end();
            } catch (Throwable th) {
                if (th == null) {
                    th = th;
                }
            }
            try {
                realBufferedSink.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.i = true;
            if (th != null) {
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.h.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.f.getG();
    }
}
