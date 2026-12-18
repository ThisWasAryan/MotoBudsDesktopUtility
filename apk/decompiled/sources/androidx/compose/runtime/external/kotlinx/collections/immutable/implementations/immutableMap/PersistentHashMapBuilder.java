package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap$Builder;", "Lkotlin/collections/AbstractMutableMap;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public class PersistentHashMapBuilder<K, V> extends AbstractMutableMap<K, V> implements PersistentMap.Builder<K, V> {
    public PersistentHashMap f;
    public MutabilityOwnership g = new MutabilityOwnership();
    public TrieNode h;
    public Object i;
    public int j;
    public int k;

    public PersistentHashMapBuilder(PersistentHashMap persistentHashMap) {
        this.f = persistentHashMap;
        this.h = persistentHashMap.h;
        this.k = persistentHashMap.i;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set a() {
        return new PersistentHashMapBuilderEntries(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Set b() {
        return new PersistentHashMapBuilderKeys(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getK() {
        return this.k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.h = TrieNode.e;
        f(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.h.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public final Collection d() {
        return new PersistentHashMapBuilderValues(this);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public PersistentHashMap build() {
        TrieNode trieNode = this.h;
        PersistentHashMap persistentHashMap = this.f;
        if (trieNode != persistentHashMap.h) {
            this.g = new MutabilityOwnership();
            persistentHashMap = new PersistentHashMap(this.h, getK());
        }
        this.f = persistentHashMap;
        return persistentHashMap;
    }

    public final void f(int i) {
        this.k = i;
        this.j++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.h.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.i = null;
        this.h = this.h.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        PersistentHashMap persistentHashMapBuild = null;
        PersistentHashMap persistentHashMap = map instanceof PersistentHashMap ? (PersistentHashMap) map : null;
        if (persistentHashMap == null) {
            PersistentHashMapBuilder persistentHashMapBuilder = map instanceof PersistentHashMapBuilder ? (PersistentHashMapBuilder) map : null;
            if (persistentHashMapBuilder != null) {
                persistentHashMapBuild = persistentHashMapBuilder.build();
            }
        } else {
            persistentHashMapBuild = persistentHashMap;
        }
        if (persistentHashMapBuild == null) {
            super.putAll(map);
            return;
        }
        DeltaCounter deltaCounter = new DeltaCounter();
        int i = this.k;
        TrieNode trieNode = this.h;
        TrieNode trieNode2 = persistentHashMapBuild.h;
        trieNode2.getClass();
        this.h = trieNode.m(trieNode2, 0, deltaCounter, this);
        int i2 = (persistentHashMapBuild.i + i) - deltaCounter.a;
        if (i != i2) {
            f(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int k = getK();
        TrieNode trieNodeO = this.h.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (trieNodeO == null) {
            trieNodeO = TrieNode.e;
        }
        this.h = trieNodeO;
        return k != getK();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.i = null;
        TrieNode trieNodeN = this.h.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (trieNodeN == null) {
            trieNodeN = TrieNode.e;
        }
        this.h = trieNodeN;
        return this.i;
    }
}
