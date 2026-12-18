package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/InflaterSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InflaterSource implements Source {
    public final RealBufferedSource f;
    public final Inflater g;
    public int h;
    public boolean i;

    public InflaterSource(RealBufferedSource realBufferedSource, Inflater inflater) {
        this.f = realBufferedSource;
        this.g = inflater;
    }

    public final long a(Buffer buffer, long j) throws IOException {
        Inflater inflater = this.g;
        buffer.getClass();
        if (j < 0) {
            j.v(e3.f(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.i) {
            j.m("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                Segment segmentB0 = buffer.b0(1);
                int iMin = (int) Math.min(j, 8192 - segmentB0.c);
                boolean zNeedsInput = inflater.needsInput();
                RealBufferedSource realBufferedSource = this.f;
                if (zNeedsInput && !realBufferedSource.o()) {
                    Segment segment = realBufferedSource.g.f;
                    segment.getClass();
                    int i = segment.c;
                    int i2 = segment.b;
                    int i3 = i - i2;
                    this.h = i3;
                    inflater.setInput(segment.a, i2, i3);
                }
                int iInflate = inflater.inflate(segmentB0.a, segmentB0.c, iMin);
                int i4 = this.h;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.h -= remaining;
                    realBufferedSource.skip(remaining);
                }
                if (iInflate > 0) {
                    segmentB0.c += iInflate;
                    long j2 = iInflate;
                    buffer.g += j2;
                    return j2;
                }
                if (segmentB0.b == segmentB0.c) {
                    buffer.f = segmentB0.a();
                    SegmentPool.a(segmentB0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i) {
            return;
        }
        this.g.end();
        this.i = true;
        this.f.close();
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        do {
            long jA = a(buffer, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.g;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f.o());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.f.f.getG();
    }
}
