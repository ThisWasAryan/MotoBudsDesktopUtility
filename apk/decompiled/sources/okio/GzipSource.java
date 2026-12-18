package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/GzipSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GzipSource implements Source {
    public byte f;
    public final RealBufferedSource g;
    public final Inflater h;
    public final InflaterSource i;
    public final CRC32 j;

    public GzipSource(BufferedSource bufferedSource) {
        bufferedSource.getClass();
        RealBufferedSource realBufferedSource = new RealBufferedSource(bufferedSource);
        this.g = realBufferedSource;
        Inflater inflater = new Inflater(true);
        this.h = inflater;
        this.i = new InflaterSource(realBufferedSource, inflater);
        this.j = new CRC32();
    }

    public static void a(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbR = l.r(str, ": actual 0x");
        sbR.append(StringsKt.F(8, SegmentedByteString.e(i2)));
        sbR.append(" != expected 0x");
        sbR.append(StringsKt.F(8, SegmentedByteString.e(i)));
        throw new IOException(sbR.toString());
    }

    public final void c(Buffer buffer, long j, long j2) {
        Segment segment = buffer.f;
        segment.getClass();
        while (true) {
            int i = segment.c;
            int i2 = segment.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            segment = segment.f;
            segment.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) segment.b) + j);
            int iMin = (int) Math.min(segment.c - i3, j2);
            this.j.update(segment.a, i3, iMin);
            j2 -= (long) iMin;
            segment = segment.f;
            segment.getClass();
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) throws IOException {
        GzipSource gzipSource = this;
        buffer.getClass();
        if (j < 0) {
            j.v(e3.f(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = gzipSource.f;
        CRC32 crc32 = gzipSource.j;
        RealBufferedSource realBufferedSource = gzipSource.g;
        if (b == 0) {
            realBufferedSource.z(10L);
            Buffer buffer2 = realBufferedSource.g;
            byte bF = buffer2.f(3L);
            boolean z = ((bF >> 1) & 1) == 1;
            if (z) {
                gzipSource.c(buffer2, 0L, 10L);
            }
            a("ID1ID2", 8075, realBufferedSource.readShort());
            realBufferedSource.skip(8L);
            if (((bF >> 2) & 1) == 1) {
                realBufferedSource.z(2L);
                if (z) {
                    c(buffer2, 0L, 2L);
                }
                long jM = buffer2.M() & 65535;
                realBufferedSource.z(jM);
                if (z) {
                    c(buffer2, 0L, jM);
                }
                realBufferedSource.skip(jM);
            }
            if (((bF >> 3) & 1) == 1) {
                long jO0 = realBufferedSource.o0((byte) 0, 0L, Long.MAX_VALUE);
                if (jO0 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    c(buffer2, 0L, jO0 + 1);
                }
                realBufferedSource.skip(jO0 + 1);
            }
            if (((bF >> 4) & 1) == 1) {
                long jO1 = realBufferedSource.o0((byte) 0, 0L, Long.MAX_VALUE);
                if (jO1 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    gzipSource = this;
                    gzipSource.c(buffer2, 0L, jO1 + 1);
                } else {
                    gzipSource = this;
                }
                realBufferedSource.skip(jO1 + 1);
            } else {
                gzipSource = this;
            }
            if (z) {
                a("FHCRC", realBufferedSource.e(), (short) crc32.getValue());
                crc32.reset();
            }
            gzipSource.f = (byte) 1;
        }
        if (gzipSource.f == 1) {
            long j2 = buffer.g;
            long jP1 = gzipSource.i.p1(buffer, j);
            if (jP1 != -1) {
                gzipSource.c(buffer, j2, jP1);
                return jP1;
            }
            gzipSource.f = (byte) 2;
        }
        if (gzipSource.f == 2) {
            a("CRC", realBufferedSource.c(), (int) crc32.getValue());
            a("ISIZE", realBufferedSource.c(), (int) gzipSource.h.getBytesWritten());
            gzipSource.f = (byte) 3;
            if (!realBufferedSource.o()) {
                y5.j("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return this.g.f.getG();
    }
}
