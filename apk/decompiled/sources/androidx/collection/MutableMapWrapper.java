package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/collection/MutableMapWrapper;", "K", "V", "Landroidx/collection/MapWrapper;", "", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class MutableMapWrapper<K, V> extends MapWrapper<K, V> implements Map<K, V>, KMutableMap {
    @Override // androidx.collection.MapWrapper
    public final Set a() {
        throw null;
    }

    @Override // androidx.collection.MapWrapper
    public final Set b() {
        throw null;
    }

    @Override // androidx.collection.MapWrapper
    public final Collection c() {
        throw null;
    }

    @Override // androidx.collection.MapWrapper, java.util.Map
    public final void clear() {
        throw null;
    }

    @Override // androidx.collection.MapWrapper, java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw null;
    }

    @Override // androidx.collection.MapWrapper, java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            next.getKey();
            next.getValue();
            throw null;
        }
    }

    @Override // androidx.collection.MapWrapper, java.util.Map
    public final Object remove(Object obj) {
        throw null;
    }
}
