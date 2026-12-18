package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public abstract Map.Entry V1();

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return V1().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return V1().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return V1().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return V1().hashCode();
    }

    public Object setValue(Object obj) {
        return V1().setValue(obj);
    }
}
