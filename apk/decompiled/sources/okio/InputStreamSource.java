package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.internal._JavaIoKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/InputStreamSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
class InputStreamSource implements Source {
    public final InputStream f;
    public final Timeout g;

    public InputStreamSource(InputStream inputStream, Timeout timeout) {
        inputStream.getClass();
        this.f = inputStream;
        this.g = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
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
        try {
            this.g.f();
            Segment segmentB0 = buffer.b0(1);
            int i = this.f.read(segmentB0.a, segmentB0.c, (int) Math.min(j, 8192 - segmentB0.c));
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
        } catch (AssertionError e) {
            if (_JavaIoKt.a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q, reason: from getter */
    public final Timeout getG() {
        return this.g;
    }

    public final String toString() {
        return "source(" + this.f + ')';
    }
}
