package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBaseIterator;", "K", "V", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class PersistentHashMapBaseIterator<K, V, T> implements Iterator<T>, KMappedMarker {
    public final TrieNodeBaseIterator[] f;
    public int g;
    public boolean h = true;

    public PersistentHashMapBaseIterator(TrieNode trieNode, TrieNodeBaseIterator[] trieNodeBaseIteratorArr) {
        this.f = trieNodeBaseIteratorArr;
        trieNodeBaseIteratorArr[0].a(Integer.bitCount(trieNode.a) * 2, 0, trieNode.d);
        this.g = 0;
        a();
    }

    public final void a() {
        int i = this.g;
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = this.f;
        TrieNodeBaseIterator trieNodeBaseIterator = trieNodeBaseIteratorArr[i];
        if (trieNodeBaseIterator.h < trieNodeBaseIterator.g) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                TrieNodeBaseIterator trieNodeBaseIterator2 = trieNodeBaseIteratorArr[i];
                int i2 = trieNodeBaseIterator2.h;
                Object[] objArr = trieNodeBaseIterator2.f;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    trieNodeBaseIterator2.h = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.g = iB;
                return;
            }
            if (i > 0) {
                TrieNodeBaseIterator trieNodeBaseIterator3 = trieNodeBaseIteratorArr[i - 1];
                int i3 = trieNodeBaseIterator3.h;
                int length2 = trieNodeBaseIterator3.f.length;
                trieNodeBaseIterator3.h = i3 + 1;
            }
            trieNodeBaseIteratorArr[i].a(0, 0, TrieNode.e.d);
            i--;
        }
        this.h = false;
    }

    public final int b(int i) {
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr = this.f;
        TrieNodeBaseIterator trieNodeBaseIterator = trieNodeBaseIteratorArr[i];
        int i2 = trieNodeBaseIterator.h;
        if (i2 < trieNodeBaseIterator.g) {
            return i;
        }
        Object[] objArr = trieNodeBaseIterator.f;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        TrieNode trieNode = (TrieNode) obj;
        if (i == 6) {
            TrieNodeBaseIterator trieNodeBaseIterator2 = trieNodeBaseIteratorArr[i + 1];
            Object[] objArr2 = trieNode.d;
            trieNodeBaseIterator2.a(objArr2.length, 0, objArr2);
        } else {
            trieNodeBaseIteratorArr[i + 1].a(Integer.bitCount(trieNode.a) * 2, 0, trieNode.d);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.h) {
            y5.n();
            return null;
        }
        T next = this.f[this.g].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
