package okhttp3.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.RealBufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/UnreadableResponseBody;", "Lokhttp3/ResponseBody;", "Lokio/Source;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UnreadableResponseBody extends ResponseBody implements Source {
    public final MediaType g;
    public final long h;

    public UnreadableResponseBody(MediaType mediaType, long j) {
        this.g = mediaType;
        this.h = j;
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource I1() {
        return new RealBufferedSource(this);
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getH() {
        return this.h;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MediaType getG() {
        return this.g;
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) {
        buffer.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        return Timeout.d;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
