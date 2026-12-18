package okhttp3.internal.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.internal._UtilJvmKt;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"okhttp3/internal/cache/CacheInterceptor$cacheWritingResponse$cacheWritingSource$1", "Lokio/Source;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CacheInterceptor$cacheWritingResponse$cacheWritingSource$1 implements Source {
    public boolean f;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zG;
        if (this.f) {
            throw null;
        }
        TimeZone timeZone = _UtilJvmKt.a;
        TimeUnit.MILLISECONDS.getClass();
        try {
            zG = _UtilJvmKt.g(this, 100);
        } catch (IOException unused) {
            zG = false;
        }
        if (zG) {
            throw null;
        }
        this.f = true;
        throw null;
    }

    @Override // okio.Source
    public final long p1(Buffer buffer, long j) {
        buffer.getClass();
        throw null;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: q */
    public final Timeout getG() {
        throw null;
    }
}
