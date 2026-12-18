package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @DoNotMock
    public static final class Builder<R, C, V> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SerializedForm implements Serializable {
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public final Set M() {
        return (ImmutableSet) super.M();
    }

    @Override // com.google.common.collect.AbstractTable
    public final Iterator a() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractTable
    public final void b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable
    public final boolean c(Object obj) {
        Collection collectionE = this.g;
        if (collectionE == null) {
            collectionE = e();
            this.g = collectionE;
        }
        return ((ImmutableCollection) collectionE).contains(obj);
    }

    @Override // com.google.common.collect.AbstractTable
    public final Iterator f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableSet d();

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableCollection e();

    public Object i(Object obj, Object obj2) {
        Map map = (Map) Maps.f(obj, k());
        if (map == null) {
            return null;
        }
        try {
            return map.get(obj2);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableMap k();
}
