package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"collection"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LongIntMapKt {
    static {
        long[] jArr = ScatterMapKt.a;
        long[] jArr2 = LongSetKt.a;
        int[] iArr = IntSetKt.a;
        int iD = ScatterMapKt.d(0);
        int iMax = iD > 0 ? Math.max(7, ScatterMapKt.c(iD)) : 0;
        if (iMax != 0) {
            int i = ((iMax + 15) & (-8)) >> 3;
            long[] jArr3 = new long[i];
            Arrays.fill(jArr3, 0, i, -9187201950435737472L);
            jArr = jArr3;
        }
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        long[] jArr4 = new long[iMax];
        int[] iArr2 = new int[iMax];
    }
}
