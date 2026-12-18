package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilderBaseIterator;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public class PersistentHashMapBuilderBaseIterator<K, V, T> extends PersistentHashMapBaseIterator<K, V, T> implements Iterator<T>, KMutableIterator {
    public final PersistentHashMapBuilder i;
    public Object j;
    public boolean k;
    public int l;

    public PersistentHashMapBuilderBaseIterator(PersistentHashMapBuilder persistentHashMapBuilder, TrieNodeBaseIterator[] trieNodeBaseIteratorArr) {
        super(persistentHashMapBuilder.h, trieNodeBaseIteratorArr);
        this.i = persistentHashMapBuilder;
        this.l = persistentHashMapBuilder.j;
    }

    public final void c(int i, TrieNode trieNode, Object obj, int i2) {
        int i3 = i2 * 5;
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = this.f;
        if (i3 <= 30) {
            int iD = 1 << TrieNodeKt.d(i, i3);
            if (trieNode.h(iD)) {
                trieNodeBaseIteratorArr[i2].a(Integer.bitCount(trieNode.a) * 2, trieNode.f(iD), trieNode.d);
                this.g = i2;
                return;
            }
            int iT = trieNode.t(iD);
            TrieNode trieNodeS = trieNode.s(iT);
            trieNodeBaseIteratorArr[i2].a(Integer.bitCount(trieNode.a) * 2, iT, trieNode.d);
            c(i, trieNodeS, obj, i2 + 1);
            return;
        }
        TrieNodeBaseIterator trieNodeBaseIterator = trieNodeBaseIteratorArr[i2];
        Object[] objArr = trieNode.d;
        trieNodeBaseIterator.a(objArr.length, 0, objArr);
        while (true) {
            TrieNodeBaseIterator trieNodeBaseIterator2 = trieNodeBaseIteratorArr[i2];
            if (Intrinsics.a(trieNodeBaseIterator2.f[trieNodeBaseIterator2.h], obj)) {
                this.g = i2;
                return;
            } else {
                trieNodeBaseIteratorArr[i2].h += 2;
            }
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public final Object next() {
        if (this.i.j != this.l) {
            j.b();
            return null;
        }
        if (!this.h) {
            y5.n();
            return null;
        }
        TrieNodeBaseIterator trieNodeBaseIterator = this.f[this.g];
        this.j = trieNodeBaseIterator.f[trieNodeBaseIterator.h];
        this.k = true;
        return super.next();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBaseIterator, java.util.Iterator
    public final void remove() {
        if (!this.k) {
            throw new IllegalStateException();
        }
        boolean z = this.h;
        PersistentHashMapBuilder persistentHashMapBuilder = this.i;
        if (!z) {
            TypeIntrinsics.b(persistentHashMapBuilder).remove(this.j);
        } else {
            if (!z) {
                y5.n();
                return;
            }
            TrieNodeBaseIterator trieNodeBaseIterator = this.f[this.g];
            Object obj = trieNodeBaseIterator.f[trieNodeBaseIterator.h];
            TypeIntrinsics.b(persistentHashMapBuilder).remove(this.j);
            c(obj != null ? obj.hashCode() : 0, persistentHashMapBuilder.h, obj, 0);
        }
        this.j = null;
        this.k = false;
        this.l = persistentHashMapBuilder.j;
    }
}
