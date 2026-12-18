package okhttp3.internal.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import kotlin.Metadata;
import okio.ForwardingSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okhttp3/internal/cache/DiskLruCache$Entry$newSource$1", "Lokio/ForwardingSource;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class DiskLruCache$Entry$newSource$1 extends ForwardingSource {
    public boolean g;

    @Override // okio.ForwardingSource, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.g) {
            return;
        }
        this.g = true;
        throw null;
    }
}
