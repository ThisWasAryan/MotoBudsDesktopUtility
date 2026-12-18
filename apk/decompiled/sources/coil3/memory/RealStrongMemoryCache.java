package coil3.memory;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/memory/RealStrongMemoryCache;", "Lcoil3/memory/StrongMemoryCache;", "InternalValue", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealStrongMemoryCache implements StrongMemoryCache {
    public final RealWeakMemoryCache a;
    public final RealStrongMemoryCache$cache$1 b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/memory/RealStrongMemoryCache$InternalValue;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class InternalValue {
        public final Image a;
        public final Map b;
        public final long c;

        public InternalValue(Image image, Map map, long j) {
            this.a = image;
            this.b = map;
            this.c = j;
        }
    }

    public RealStrongMemoryCache(long j, RealWeakMemoryCache realWeakMemoryCache) {
        this.a = realWeakMemoryCache;
        this.b = new RealStrongMemoryCache$cache$1(j, this);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final long a() {
        return this.b.b();
    }

    @Override // coil3.memory.StrongMemoryCache
    public final MemoryCache.Value b(MemoryCache.Key key) {
        InternalValue internalValue = (InternalValue) this.b.b.get(key);
        if (internalValue != null) {
            return new MemoryCache.Value(internalValue.a, internalValue.b);
        }
        return null;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void c(long j) {
        this.b.e(j);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void clear() {
        this.b.e(-1L);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final boolean d(MemoryCache.Key key) {
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = this.b;
        Object objRemove = realStrongMemoryCache$cache$1.b.remove(key);
        if (objRemove != null) {
            realStrongMemoryCache$cache$1.c = realStrongMemoryCache$cache$1.b() - realStrongMemoryCache$cache$1.c(key, objRemove);
            realStrongMemoryCache$cache$1.a(key, objRemove, null);
        }
        return objRemove != null;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void e(MemoryCache.Key key, Image image, Map map, long j) {
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = this.b;
        long j2 = realStrongMemoryCache$cache$1.a;
        LinkedHashMap linkedHashMap = realStrongMemoryCache$cache$1.b;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(key);
            if (objRemove != null) {
                realStrongMemoryCache$cache$1.c = realStrongMemoryCache$cache$1.b() - realStrongMemoryCache$cache$1.c(key, objRemove);
                realStrongMemoryCache$cache$1.a(key, objRemove, null);
            }
            this.a.b(key, image, map, j);
            return;
        }
        InternalValue internalValue = new InternalValue(image, map, j);
        Object objPut = linkedHashMap.put(key, internalValue);
        realStrongMemoryCache$cache$1.c = realStrongMemoryCache$cache$1.c(key, internalValue) + realStrongMemoryCache$cache$1.b();
        if (objPut != null) {
            realStrongMemoryCache$cache$1.c = realStrongMemoryCache$cache$1.b() - realStrongMemoryCache$cache$1.c(key, objPut);
            realStrongMemoryCache$cache$1.a(key, objPut, internalValue);
        }
        realStrongMemoryCache$cache$1.e(realStrongMemoryCache$cache$1.a);
    }
}
