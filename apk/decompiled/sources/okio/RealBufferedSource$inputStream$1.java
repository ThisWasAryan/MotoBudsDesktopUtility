package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okio/RealBufferedSource$inputStream$1", "Ljava/io/InputStream;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealBufferedSource$inputStream$1 extends InputStream {
    public final /* synthetic */ RealBufferedSource f;

    public RealBufferedSource$inputStream$1(RealBufferedSource realBufferedSource) {
        this.f = realBufferedSource;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        RealBufferedSource realBufferedSource = this.f;
        if (!realBufferedSource.h) {
            return (int) Math.min(realBufferedSource.g.g, 2147483647L);
        }
        y5.j("closed");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        RealBufferedSource realBufferedSource = this.f;
        Buffer buffer = realBufferedSource.g;
        if (realBufferedSource.h) {
            y5.j("closed");
            return 0;
        }
        SegmentedByteString.b(bArr.length, i, i2);
        if (buffer.g == 0 && realBufferedSource.f.p1(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.read(bArr, i, i2);
    }

    public final String toString() {
        return this.f + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        outputStream.getClass();
        RealBufferedSource realBufferedSource = this.f;
        Buffer buffer = realBufferedSource.g;
        if (realBufferedSource.h) {
            y5.j("closed");
            return 0L;
        }
        long j = 0;
        while (true) {
            if (buffer.g == 0 && realBufferedSource.f.p1(buffer, 8192L) == -1) {
                return j;
            }
            long j2 = buffer.g;
            j += j2;
            SegmentedByteString.b(j2, 0L, j2);
            Segment segment = buffer.f;
            while (j2 > 0) {
                segment.getClass();
                int iMin = (int) Math.min(j2, segment.c - segment.b);
                outputStream.write(segment.a, segment.b, iMin);
                int i = segment.b + iMin;
                segment.b = i;
                long j3 = iMin;
                buffer.g -= j3;
                j2 -= j3;
                if (i == segment.c) {
                    Segment segmentA = segment.a();
                    buffer.f = segmentA;
                    SegmentPool.a(segment);
                    segment = segmentA;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        RealBufferedSource realBufferedSource = this.f;
        Buffer buffer = realBufferedSource.g;
        if (realBufferedSource.h) {
            y5.j("closed");
            return 0;
        }
        if (buffer.g == 0 && realBufferedSource.f.p1(buffer, 8192L) == -1) {
            return -1;
        }
        return buffer.readByte() & 255;
    }
}
