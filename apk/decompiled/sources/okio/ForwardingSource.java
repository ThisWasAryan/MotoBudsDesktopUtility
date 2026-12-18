package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/ForwardingSource;", "Lokio/Source;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public abstract class ForwardingSource implements Source {
    public final Source f;

    public ForwardingSource(Source source) {
        source.getClass();
        this.f = source;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f.close();
    }

    @Override // okio.Source
    public long p1(Buffer buffer, long j) {
        buffer.getClass();
        return this.f.p1(buffer, j);
    }

    @Override // okio.Source
    public final Timeout q() {
        return this.f.q();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f + ')';
    }
}
