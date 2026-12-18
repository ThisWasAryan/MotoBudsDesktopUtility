package coil3.memory;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.Image;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/memory/RealMemoryCache;", "Lcoil3/memory/MemoryCache;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealMemoryCache implements MemoryCache {
    public final StrongMemoryCache a;
    public final RealWeakMemoryCache b;
    public final Object c = new Object();

    public RealMemoryCache(StrongMemoryCache strongMemoryCache, RealWeakMemoryCache realWeakMemoryCache) {
        this.a = strongMemoryCache;
        this.b = realWeakMemoryCache;
    }

    @Override // coil3.memory.MemoryCache
    public final long a() {
        long jA;
        synchronized (this.c) {
            jA = this.a.a();
        }
        return jA;
    }

    @Override // coil3.memory.MemoryCache
    public final MemoryCache.Value b(MemoryCache.Key key) {
        MemoryCache.Value valueB;
        synchronized (this.c) {
            try {
                valueB = this.a.b(key);
                if (valueB == null) {
                    RealWeakMemoryCache realWeakMemoryCache = this.b;
                    ArrayList arrayList = (ArrayList) realWeakMemoryCache.a.get(key);
                    MemoryCache.Value value = null;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i = 0; i < size; i++) {
                            RealWeakMemoryCache.InternalValue internalValue = (RealWeakMemoryCache.InternalValue) arrayList.get(i);
                            Image image = (Image) internalValue.a.get();
                            MemoryCache.Value value2 = image != null ? new MemoryCache.Value(image, internalValue.b) : null;
                            if (value2 != null) {
                                value = value2;
                                break;
                            }
                        }
                        realWeakMemoryCache.a();
                    }
                    valueB = value;
                }
                if (valueB != null && !valueB.a.d()) {
                    synchronized (this.c) {
                        this.a.d(key);
                        if (this.b.a.remove(key) != null) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueB;
    }

    @Override // coil3.memory.MemoryCache
    public final void c(long j) {
        synchronized (this.c) {
            this.a.c(j);
        }
    }

    @Override // coil3.memory.MemoryCache
    public final void clear() {
        synchronized (this.c) {
            this.a.clear();
            RealWeakMemoryCache realWeakMemoryCache = this.b;
            realWeakMemoryCache.b = 0;
            realWeakMemoryCache.a.clear();
        }
    }

    @Override // coil3.memory.MemoryCache
    public final void d(MemoryCache.Key key, MemoryCache.Value value) {
        synchronized (this.c) {
            long jA = value.a.a();
            if (jA < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jA).toString());
            }
            this.a.e(key, value.a, value.b, jA);
        }
    }
}
