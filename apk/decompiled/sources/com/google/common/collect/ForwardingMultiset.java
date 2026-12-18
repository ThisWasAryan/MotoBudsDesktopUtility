package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class StandardElementSet extends Multisets.ElementSet<E> {
        @Override // com.google.common.collect.Multisets.ElementSet
        public final Multiset c() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            throw null;
        }
    }

    @Override // com.google.common.collect.Multiset
    public int N1(Object obj) {
        return V1().N1(obj);
    }

    @Override // com.google.common.collect.Multiset
    public final int Q0(Object obj) {
        return V1().Q0(obj);
    }

    @Override // com.google.common.collect.Multiset
    public int T0(int i, Object obj) {
        return V1().T0(i, obj);
    }

    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: Z1 */
    public abstract Multiset V1();

    @Override // com.google.common.collect.Multiset
    public int add(int i, Object obj) {
        return V1().add(i, obj);
    }

    @Override // com.google.common.collect.Multiset
    public boolean b0(int i, Object obj) {
        return V1().b0(i, obj);
    }

    public Set d() {
        return V1().d();
    }

    public Set entrySet() {
        return V1().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return obj == this || V1().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return V1().hashCode();
    }
}
