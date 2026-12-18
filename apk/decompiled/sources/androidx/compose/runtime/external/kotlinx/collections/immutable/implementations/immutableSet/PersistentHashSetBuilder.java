package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet$Builder;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PersistentHashSetBuilder<E> extends AbstractMutableSet<E> implements PersistentSet.Builder<E> {
    public PersistentHashSet f;
    public MutabilityOwnership g;
    public TrieNode h;
    public int i;
    public int j;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i = this.j;
        this.h = this.h.j(obj != null ? obj.hashCode() : 0, obj, 0, this);
        return i != this.j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        PersistentHashSet persistentHashSetC = null;
        PersistentHashSet persistentHashSet = collection instanceof PersistentHashSet ? (PersistentHashSet) collection : null;
        if (persistentHashSet == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = collection instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) collection : null;
            if (persistentHashSetBuilder != null) {
                persistentHashSetC = persistentHashSetBuilder.c();
            }
        } else {
            persistentHashSetC = persistentHashSet;
        }
        if (persistentHashSetC == null) {
            return super.addAll(collection);
        }
        DeltaCounter deltaCounter = new DeltaCounter();
        int i = this.j;
        TrieNode trieNodeK = this.h.k(persistentHashSetC.f, 0, deltaCounter, this);
        int size = (collection.size() + i) - deltaCounter.a;
        if (i != size) {
            this.h = trieNodeK;
            e(size);
        }
        return i != this.j;
    }

    @Override // kotlin.collections.AbstractMutableSet
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    public final PersistentHashSet c() {
        TrieNode trieNode = this.h;
        PersistentHashSet persistentHashSet = this.f;
        if (trieNode != persistentHashSet.f) {
            this.g = new MutabilityOwnership();
            persistentHashSet = new PersistentHashSet(this.j, trieNode);
        }
        this.f = persistentHashSet;
        return persistentHashSet;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.h = TrieNode.d;
        e(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.h.c(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof PersistentHashSet) {
            return this.h.d(0, ((PersistentHashSet) collection).f);
        }
        return collection instanceof PersistentHashSetBuilder ? this.h.d(0, ((PersistentHashSetBuilder) collection).h) : super.containsAll(collection);
    }

    public final void e(int i) {
        this.j = i;
        this.i++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new PersistentHashSetMutableIterator(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.j;
        this.h = this.h.l(obj != null ? obj.hashCode() : 0, obj, 0, this);
        return i != this.j;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        PersistentHashSet persistentHashSetC = null;
        PersistentHashSet persistentHashSet = collection instanceof PersistentHashSet ? (PersistentHashSet) collection : null;
        if (persistentHashSet == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = collection instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) collection : null;
            if (persistentHashSetBuilder != null) {
                persistentHashSetC = persistentHashSetBuilder.c();
            }
        } else {
            persistentHashSetC = persistentHashSet;
        }
        if (persistentHashSetC == null) {
            return super.removeAll(collection);
        }
        DeltaCounter deltaCounter = new DeltaCounter();
        int i = this.j;
        Object objM = this.h.m(persistentHashSetC.f, 0, deltaCounter, this);
        int i2 = i - deltaCounter.a;
        if (i2 == 0) {
            clear();
        } else if (i2 != i) {
            objM.getClass();
            this.h = (TrieNode) objM;
            e(i2);
        }
        return i != this.j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        PersistentHashSet persistentHashSetC = null;
        PersistentHashSet persistentHashSet = collection instanceof PersistentHashSet ? (PersistentHashSet) collection : null;
        if (persistentHashSet == null) {
            PersistentHashSetBuilder persistentHashSetBuilder = collection instanceof PersistentHashSetBuilder ? (PersistentHashSetBuilder) collection : null;
            if (persistentHashSetBuilder != null) {
                persistentHashSetC = persistentHashSetBuilder.c();
            }
        } else {
            persistentHashSetC = persistentHashSet;
        }
        if (persistentHashSetC == null) {
            return super.retainAll(collection);
        }
        DeltaCounter deltaCounter = new DeltaCounter();
        int i = this.j;
        Object objN = this.h.n(persistentHashSetC.f, 0, deltaCounter, this);
        int i2 = deltaCounter.a;
        if (i2 == 0) {
            clear();
        } else if (i2 != i) {
            objN.getClass();
            this.h = (TrieNode) objN;
            e(i2);
        }
        return i != this.j;
    }
}
