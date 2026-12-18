package androidx.arch.core.internal;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleObserver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {
    public final HashMap j = new HashMap();

    @Override // androidx.arch.core.internal.SafeIterableMap
    public final SafeIterableMap.Entry b(Object obj) {
        return (SafeIterableMap.Entry) this.j.get(obj);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public final Object c(Object obj, Object obj2) {
        SafeIterableMap.Entry entryB = b(obj);
        if (entryB != null) {
            return entryB.g;
        }
        SafeIterableMap.Entry entry = new SafeIterableMap.Entry(obj, obj2);
        this.i++;
        SafeIterableMap.Entry entry2 = this.g;
        if (entry2 == null) {
            this.f = entry;
            this.g = entry;
        } else {
            entry2.h = entry;
            entry.i = entry2;
            this.g = entry;
        }
        this.j.put(obj, entry);
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public final Object e(Object obj) {
        Object objE = super.e(obj);
        this.j.remove(obj);
        return objE;
    }

    public final Map.Entry g(LifecycleObserver lifecycleObserver) {
        HashMap map = this.j;
        if (map.containsKey(lifecycleObserver)) {
            return ((SafeIterableMap.Entry) map.get(lifecycleObserver)).i;
        }
        return null;
    }
}
