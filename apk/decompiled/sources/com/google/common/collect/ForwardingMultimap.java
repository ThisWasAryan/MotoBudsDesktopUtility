package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: W1 */
    public abstract Multimap V1();

    public Collection c(Object obj) {
        return V1().c(obj);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        V1().clear();
    }

    @Override // com.google.common.collect.Multimap
    public final boolean containsKey(Object obj) {
        return V1().containsKey(obj);
    }

    @Override // com.google.common.collect.Multimap
    public Collection e() {
        return V1().e();
    }

    @Override // com.google.common.collect.Multimap
    public final boolean equals(Object obj) {
        return obj == this || V1().equals(obj);
    }

    public Collection get(Object obj) {
        return V1().get(obj);
    }

    @Override // com.google.common.collect.Multimap
    public final int hashCode() {
        return V1().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    public final boolean isEmpty() {
        return V1().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        return V1().keySet();
    }

    @Override // com.google.common.collect.Multimap
    public Map l1() {
        return V1().l1();
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        return V1().remove(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public final int size() {
        return V1().size();
    }

    @Override // com.google.common.collect.Multimap
    public final boolean x1(Object obj, Object obj2) {
        return V1().x1(obj, obj2);
    }
}
