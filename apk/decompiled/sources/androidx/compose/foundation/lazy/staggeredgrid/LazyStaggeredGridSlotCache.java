package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlotCache;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class LazyStaggeredGridSlotCache implements LazyGridStaggeredGridSlotsProvider {
    public long a;
    public float b;
    public LazyStaggeredGridSlots c;

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider
    public final LazyStaggeredGridSlots a(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
        if (this.c != null && Constraints.c(this.a, j) && this.b == lazyLayoutMeasureScope.getF()) {
            LazyStaggeredGridSlots lazyStaggeredGridSlots = this.c;
            lazyStaggeredGridSlots.getClass();
            return lazyStaggeredGridSlots;
        }
        this.a = j;
        this.b = lazyLayoutMeasureScope.getF();
        new Constraints(j);
        throw null;
    }
}
