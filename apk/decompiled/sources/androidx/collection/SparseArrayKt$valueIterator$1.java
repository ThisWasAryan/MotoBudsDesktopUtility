package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010(\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/collection/SparseArrayKt$valueIterator$1", "", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SparseArrayKt$valueIterator$1 implements Iterator<Object>, KMappedMarker {
    public int f;
    public final /* synthetic */ SparseArrayCompat g;

    public SparseArrayKt$valueIterator$1(SparseArrayCompat sparseArrayCompat) {
        this.g = sparseArrayCompat;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.g.f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f;
        this.f = i + 1;
        return this.g.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
