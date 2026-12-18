package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class StandardEntrySet extends Maps.EntrySet<K, V> {
        @Override // com.google.common.collect.Maps.EntrySet
        public final Map c() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StandardKeySet extends Maps.KeySet<K, V> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StandardValues extends Maps.Values<K, V> {
    }

    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public abstract Map V1();

    public void clear() {
        V1().clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return V1().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return V1().containsValue(obj);
    }

    public Set entrySet() {
        return V1().entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj == this || V1().equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return V1().get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return V1().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return V1().isEmpty();
    }

    public Set keySet() {
        return V1().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return V1().put(obj, obj2);
    }

    public void putAll(Map map) {
        V1().putAll(map);
    }

    public Object remove(Object obj) {
        return V1().remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return V1().size();
    }

    public Collection values() {
        return V1().values();
    }
}
