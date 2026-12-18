package androidx.databinding;

import androidx.collection.ArrayMap;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ObservableArrayMap<K, V> extends ArrayMap<K, V> implements ObservableMap<K, V> {
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final void clear() {
        if (isEmpty()) {
            return;
        }
        super.clear();
        throw null;
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object g(int i) {
        f(i);
        Object objG = super.g(i);
        if (objG == null) {
            return objG;
        }
        throw null;
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object h(int i, Object obj) {
        f(i);
        super.h(i, obj);
        throw null;
    }

    @Override // androidx.collection.ArrayMap
    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            int iD = d(it.next());
            if (iD >= 0) {
                g(iD);
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.collection.ArrayMap
    public final boolean l(Collection collection) {
        boolean z = false;
        for (int i = this.h - 1; i >= 0; i--) {
            if (!collection.contains(f(i))) {
                g(i);
                z = true;
            }
        }
        return z;
    }

    @Override // androidx.databinding.ObservableMap
    public final void n1(ObservableMap.OnMapChangedCallback onMapChangedCallback) {
        throw null;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        super.put(obj, obj2);
        throw null;
    }

    @Override // androidx.databinding.ObservableMap
    public final void t1(ObservableMap.OnMapChangedCallback onMapChangedCallback) {
        throw null;
    }
}
