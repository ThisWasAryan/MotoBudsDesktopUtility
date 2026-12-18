package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMin;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        LazyStaggeredGridState lazyStaggeredGridState = (LazyStaggeredGridState) this.g;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = lazyStaggeredGridState.c;
        int[] iArr = new int[iIntValue2];
        LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider = lazyStaggeredGridState.o;
        if (lazyStaggeredGridSpanProvider != null) {
            lazyStaggeredGridSpanProvider.a(iIntValue);
        }
        lazyStaggeredGridLaneInfo.c(iIntValue + iIntValue2);
        int iF = lazyStaggeredGridLaneInfo.f(iIntValue);
        if (iF == -2 || iF == -1) {
            iMin = 0;
        } else {
            if (iF < 0) {
                j.v(e3.j("Expected positive lane number, got ", iF, " instead."));
                return null;
            }
            iMin = Math.min(iF, iIntValue2);
        }
        int iD = iIntValue;
        for (int i = iMin - 1; -1 < i; i--) {
            iD = lazyStaggeredGridLaneInfo.d(iD, i);
            iArr[i] = iD;
            if (iD == -1) {
                ArraysKt.u(iArr, -1, i, 2);
                break;
            }
        }
        iArr[iMin] = iIntValue;
        while (true) {
            iMin++;
            if (iMin >= iIntValue2) {
                return iArr;
            }
            iIntValue++;
            int length = lazyStaggeredGridLaneInfo.a + lazyStaggeredGridLaneInfo.b.length;
            while (true) {
                if (iIntValue >= length) {
                    iIntValue = lazyStaggeredGridLaneInfo.a + lazyStaggeredGridLaneInfo.b.length;
                    break;
                }
                if (lazyStaggeredGridLaneInfo.a(iIntValue, iMin)) {
                    break;
                }
                iIntValue++;
            }
            iArr[iMin] = iIntValue;
        }
    }
}
