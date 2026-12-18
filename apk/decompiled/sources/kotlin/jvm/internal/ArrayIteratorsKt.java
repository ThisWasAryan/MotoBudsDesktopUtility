package kotlin.jvm.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.collections.DoubleIterator;
import kotlin.collections.FloatIterator;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ArrayIteratorsKt {
    public static final DoubleIterator a(double[] dArr) {
        dArr.getClass();
        return new ArrayDoubleIterator(dArr);
    }

    public static final FloatIterator b(float[] fArr) {
        fArr.getClass();
        return new ArrayFloatIterator(fArr);
    }

    public static final IntIterator c(int[] iArr) {
        iArr.getClass();
        return new ArrayIntIterator(iArr);
    }

    public static final LongIterator d(long[] jArr) {
        jArr.getClass();
        return new ArrayLongIterator(jArr);
    }
}
