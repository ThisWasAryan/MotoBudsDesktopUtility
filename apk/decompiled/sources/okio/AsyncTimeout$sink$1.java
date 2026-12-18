package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okio/AsyncTimeout$sink$1", "Lokio/Sink;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AsyncTimeout$sink$1 implements Sink {
    @Override // okio.Sink
    public final void X0(Buffer buffer, long j) {
        buffer.getClass();
        SegmentedByteString.b(buffer.g, 0L, j);
        long j2 = 0;
        if (j > 0) {
            Segment segment = buffer.f;
            segment.getClass();
            while (j2 < 65536) {
                j2 += (long) (segment.c - segment.b);
                if (j2 >= j) {
                    break;
                }
                segment = segment.f;
                segment.getClass();
            }
            throw null;
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        throw null;
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: q */
    public final /* bridge */ /* synthetic */ Timeout getG() {
        return null;
    }

    public final String toString() {
        return "AsyncTimeout.sink(null)";
    }
}
