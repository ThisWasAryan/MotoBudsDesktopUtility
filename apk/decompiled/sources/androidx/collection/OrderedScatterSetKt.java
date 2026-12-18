package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"collection"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OrderedScatterSetKt {
    static {
        long[] jArr;
        MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet();
        mutableOrderedScatterSet.a = ScatterMapKt.a;
        Object[] objArr = ContainerHelpersKt.c;
        mutableOrderedScatterSet.b = objArr;
        long[] jArr2 = SieveCacheKt.a;
        mutableOrderedScatterSet.c = jArr2;
        mutableOrderedScatterSet.d = Integer.MAX_VALUE;
        int iD = ScatterMapKt.d(0);
        int iMax = iD > 0 ? Math.max(7, ScatterMapKt.c(iD)) : 0;
        mutableOrderedScatterSet.e = iMax;
        if (iMax == 0) {
            jArr = ScatterMapKt.a;
        } else {
            int i = ((iMax + 15) & (-8)) >> 3;
            long[] jArr3 = new long[i];
            Arrays.fill(jArr3, 0, i, -9187201950435737472L);
            jArr = jArr3;
        }
        mutableOrderedScatterSet.a = jArr;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        ScatterMapKt.a(mutableOrderedScatterSet.e);
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        mutableOrderedScatterSet.b = objArr;
        if (iMax != 0) {
            jArr2 = new long[iMax];
            Arrays.fill(jArr2, 0, iMax, 4611686018427387903L);
        }
        mutableOrderedScatterSet.c = jArr2;
    }
}
