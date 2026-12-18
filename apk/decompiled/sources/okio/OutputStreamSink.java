package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/OutputStreamSink;", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class OutputStreamSink implements Sink {
    public final FileOutputStream f;
    public final Timeout g;

    public OutputStreamSink(FileOutputStream fileOutputStream, Timeout timeout) {
        this.f = fileOutputStream;
        this.g = timeout;
    }

    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        SegmentedByteString.b(buffer.g, 0L, j);
        while (j > 0) {
            this.g.f();
            Segment segment = buffer.f;
            segment.getClass();
            int iMin = (int) Math.min(j, segment.c - segment.b);
            this.f.write(segment.a, segment.b, iMin);
            int i = segment.b + iMin;
            segment.b = i;
            long j2 = iMin;
            j -= j2;
            buffer.g -= j2;
            if (i == segment.c) {
                buffer.f = segment.a();
                SegmentPool.a(segment);
            }
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.f.flush();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q, reason: from getter */
    public final Timeout getG() {
        return this.g;
    }

    public final String toString() {
        return "sink(" + this.f + ')';
    }
}
