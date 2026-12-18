package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okio/AsyncTimeout$source$1", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AsyncTimeout$source$1 implements Source {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) {
        buffer.getClass();
        throw null;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final /* bridge */ /* synthetic */ Timeout getG() {
        return null;
    }

    public final String toString() {
        return "AsyncTimeout.source(null)";
    }
}
