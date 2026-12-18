package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/jvm/internal/ArrayLongIterator;", "Lkotlin/collections/LongIterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class ArrayLongIterator extends LongIterator {
    public final long[] f;
    public int g;

    public ArrayLongIterator(long[] jArr) {
        jArr.getClass();
        this.f = jArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f.length;
    }

    @Override // kotlin.collections.LongIterator
    public final long nextLong() {
        try {
            long[] jArr = this.f;
            int i = this.g;
            this.g = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.g--;
            j.z(e.getMessage());
            return 0L;
        }
    }
}
