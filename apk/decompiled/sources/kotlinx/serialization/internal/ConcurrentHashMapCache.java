package kotlinx.serialization.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/serialization/internal/ConcurrentHashMapCache;", "T", "Lkotlinx/serialization/internal/SerializerCache;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class ConcurrentHashMapCache<T> implements SerializerCache<T> {
    public final Function1 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public ConcurrentHashMapCache(Function1 function1) {
        this.a = function1;
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    public final KSerializer a(KClass kClass) {
        Object objPutIfAbsent;
        Class clsA = JvmClassMappingKt.a(kClass);
        ConcurrentHashMap concurrentHashMap = this.b;
        Object cacheEntry = concurrentHashMap.get(clsA);
        if (cacheEntry == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsA, (cacheEntry = new CacheEntry((KSerializer) this.a.i(kClass))))) != null) {
            cacheEntry = objPutIfAbsent;
        }
        return ((CacheEntry) cacheEntry).a;
    }
}
