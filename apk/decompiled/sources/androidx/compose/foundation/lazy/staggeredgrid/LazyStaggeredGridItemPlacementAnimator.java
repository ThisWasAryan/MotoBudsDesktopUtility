package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyStaggeredGridItemPlacementAnimator {
    public final MutableScatterMap a;
    public LazyLayoutKeyIndexMap b;
    public int c;
    public final MutableScatterSet d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;

    public LazyStaggeredGridItemPlacementAnimator() {
        long[] jArr = ScatterMapKt.a;
        this.a = new MutableScatterMap();
        this.b = LazyLayoutKeyIndexMap.Empty.a;
        int i = ScatterSetKt.a;
        this.d = new MutableScatterSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public static void a(LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem, int i, ItemInfo itemInfo) {
        long j = lazyStaggeredGridMeasuredItem.r;
        long jA = lazyStaggeredGridMeasuredItem.d ? IntOffset.a(0, i, 1, j) : IntOffset.a(i, 0, 2, j);
        for (LazyLayoutAnimation lazyLayoutAnimation : itemInfo.d) {
            if (lazyLayoutAnimation != null) {
                long j2 = lazyStaggeredGridMeasuredItem.r;
                int i2 = IntOffset.c;
                long jA2 = IntOffsetKt.a(((int) (j2 >> 32)) - ((int) (j >> 32)), ((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)));
                lazyLayoutAnimation.d = IntOffsetKt.a(((int) (jA >> 32)) + ((int) (jA2 >> 32)), ((int) (jA & 4294967295L)) + ((int) (jA2 & 4294967295L)));
            }
        }
    }

    public final void b(LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem) {
        Object objB = this.a.b(lazyStaggeredGridMeasuredItem.b);
        objB.getClass();
        for (LazyLayoutAnimation lazyLayoutAnimation : ((ItemInfo) objB).d) {
            if (lazyLayoutAnimation != null) {
                long j = lazyStaggeredGridMeasuredItem.r;
                long j2 = lazyLayoutAnimation.d;
                if (!IntOffset.b(j2, LazyLayoutAnimation.k) && !IntOffset.b(j2, j)) {
                    IntOffsetKt.a(((int) (j >> 32)) - ((int) (j2 >> 32)), ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)));
                }
                lazyLayoutAnimation.d = j;
            }
        }
    }
}
