package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet;", "E", "Lkotlin/collections/AbstractSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PersistentOrderedSet<E> extends AbstractSet<E> implements PersistentSet<E> {
    public static final PersistentOrderedSet i;
    public final Object f;
    public final Object g;
    public final PersistentHashMap h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet$Companion;", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet;", "", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        EndOfChain endOfChain = EndOfChain.a;
        i = new PersistentOrderedSet(endOfChain, endOfChain, PersistentHashMap.j);
    }

    public PersistentOrderedSet(Object obj, Object obj2, PersistentHashMap persistentHashMap) {
        this.f = obj;
        this.g = obj2;
        this.h = persistentHashMap;
    }

    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet
    public final PersistentSet add(Object obj) {
        PersistentHashMap persistentHashMap = this.h;
        if (persistentHashMap.containsKey(obj)) {
            return this;
        }
        boolean zIsEmpty = isEmpty();
        EndOfChain endOfChain = EndOfChain.a;
        if (zIsEmpty) {
            return new PersistentOrderedSet(obj, obj, persistentHashMap.h(obj, new Links(endOfChain, endOfChain)));
        }
        Object obj2 = this.g;
        Object obj3 = persistentHashMap.get(obj2);
        obj3.getClass();
        return new PersistentOrderedSet(this.f, obj, persistentHashMap.h(obj2, new Links(((Links) obj3).a, obj)).h(obj, new Links(obj2, endOfChain)));
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: b */
    public final int getG() {
        return this.h.i;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.h.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractSet, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new PersistentOrderedSetIterator(this.f, this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet
    public final PersistentSet remove(Object obj) {
        PersistentHashMap persistentHashMapH = this.h;
        Links links = (Links) persistentHashMapH.get(obj);
        if (links == null) {
            return this;
        }
        Object obj2 = links.a;
        Object obj3 = links.b;
        TrieNode trieNode = persistentHashMapH.h;
        TrieNode trieNodeV = trieNode.v(obj != null ? obj.hashCode() : 0, 0, obj);
        if (trieNode != trieNodeV) {
            persistentHashMapH = trieNodeV == null ? PersistentHashMap.j : new PersistentHashMap(trieNodeV, persistentHashMapH.i - 1);
        }
        EndOfChain endOfChain = EndOfChain.a;
        if (obj2 != endOfChain) {
            V v = persistentHashMapH.get(obj2);
            v.getClass();
            persistentHashMapH = persistentHashMapH.h(obj2, new Links(((Links) v).a, obj3));
        }
        if (obj3 != endOfChain) {
            V v2 = persistentHashMapH.get(obj3);
            v2.getClass();
            persistentHashMapH = persistentHashMapH.h(obj3, new Links(obj2, ((Links) v2).b));
        }
        Object obj4 = obj2 != endOfChain ? this.f : obj3;
        if (obj3 != endOfChain) {
            obj2 = this.g;
        }
        return new PersistentOrderedSet(obj4, obj2, persistentHashMapH);
    }
}
