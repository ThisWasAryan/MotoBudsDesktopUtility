package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.DoubleIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/jvm/internal/ArrayDoubleIterator;", "Lkotlin/collections/DoubleIterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class ArrayDoubleIterator extends DoubleIterator {
    public final double[] f;
    public int g;

    public ArrayDoubleIterator(double[] dArr) {
        dArr.getClass();
        this.f = dArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f.length;
    }

    @Override // kotlin.collections.DoubleIterator
    public final double nextDouble() {
        try {
            double[] dArr = this.f;
            int i = this.g;
            this.g = i + 1;
            return dArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.g--;
            j.z(e.getMessage());
            return 0.0d;
        }
    }
}
