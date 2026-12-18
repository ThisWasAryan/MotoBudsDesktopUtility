package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.y5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorIterator;", "T", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PersistentVectorIterator<T> extends AbstractListIterator<T> {
    public final Object[] h;
    public final TrieIterator i;

    public PersistentVectorIterator(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.h = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.i = new TrieIterator(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            y5.n();
            return null;
        }
        TrieIterator trieIterator = this.i;
        if (trieIterator.hasNext()) {
            this.f++;
            return trieIterator.next();
        }
        int i = this.f;
        this.f = i + 1;
        return this.h[i - trieIterator.g];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            y5.n();
            return null;
        }
        int i = this.f;
        TrieIterator trieIterator = this.i;
        int i2 = trieIterator.g;
        if (i <= i2) {
            this.f = i - 1;
            return trieIterator.previous();
        }
        int i3 = i - 1;
        this.f = i3;
        return this.h[i3 - i2];
    }
}
