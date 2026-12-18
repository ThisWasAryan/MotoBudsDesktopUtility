package coil3.memory;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/memory/EmptyStrongMemoryCache;", "Lcoil3/memory/StrongMemoryCache;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class EmptyStrongMemoryCache implements StrongMemoryCache {
    public final RealWeakMemoryCache a;

    public EmptyStrongMemoryCache(RealWeakMemoryCache realWeakMemoryCache) {
        this.a = realWeakMemoryCache;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final long a() {
        return 0L;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final MemoryCache.Value b(MemoryCache.Key key) {
        return null;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final boolean d(MemoryCache.Key key) {
        return false;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void e(MemoryCache.Key key, Image image, Map map, long j) {
        this.a.b(key, image, map, j);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void clear() {
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void c(long j) {
    }
}
