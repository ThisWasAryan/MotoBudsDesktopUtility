package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/jvm/internal/ArrayIterator;", "T", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class ArrayIterator<T> implements Iterator<T>, KMappedMarker {
    public final Object[] f;
    public int g;

    public ArrayIterator(Object[] objArr) {
        objArr.getClass();
        this.f = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f;
            int i = this.g;
            this.g = i + 1;
            return objArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.g--;
            j.z(e.getMessage());
            return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
