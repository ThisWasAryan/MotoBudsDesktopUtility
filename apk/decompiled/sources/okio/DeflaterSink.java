package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal._ZlibJvmKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/DeflaterSink;", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DeflaterSink implements Sink {
    public final RealBufferedSink f;
    public final Deflater g;
    public boolean h;

    public DeflaterSink(RealBufferedSink realBufferedSink, Deflater deflater) {
        this.f = realBufferedSink;
        this.g = deflater;
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        SegmentedByteString.b(buffer.g, 0L, j);
        while (true) {
            Deflater deflater = this.g;
            if (j <= 0) {
                deflater.setInput(_ZlibJvmKt.a, 0, 0);
                return;
            }
            Segment segment = buffer.f;
            segment.getClass();
            int iMin = (int) Math.min(j, segment.c - segment.b);
            deflater.setInput(segment.a, segment.b, iMin);
            a(false);
            long j2 = iMin;
            buffer.g -= j2;
            int i = segment.b + iMin;
            segment.b = i;
            if (i == segment.c) {
                buffer.f = segment.a();
                SegmentPool.a(segment);
            }
            j -= j2;
        }
    }

    public final void a(boolean z) throws IOException {
        Segment segmentB0;
        int iDeflate;
        RealBufferedSink realBufferedSink = this.f;
        Buffer buffer = realBufferedSink.g;
        while (true) {
            segmentB0 = buffer.b0(1);
            byte[] bArr = segmentB0.a;
            int i = segmentB0.c;
            Deflater deflater = this.g;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (IllegalStateException e) {
                    throw new IOException("Deflater already closed", e);
                } catch (NullPointerException e2) {
                    throw new IOException("Deflater already closed", e2);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (iDeflate > 0) {
                segmentB0.c += iDeflate;
                buffer.g += (long) iDeflate;
                realBufferedSink.a();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (segmentB0.b == segmentB0.c) {
            buffer.f = segmentB0.a();
            SegmentPool.a(segmentB0);
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.g;
        if (this.h) {
            return;
        }
        deflater.finish();
        a(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        a(true);
        this.f.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.f.getG();
    }

    public final String toString() {
        return "DeflaterSink(" + this.f + ')';
    }
}
