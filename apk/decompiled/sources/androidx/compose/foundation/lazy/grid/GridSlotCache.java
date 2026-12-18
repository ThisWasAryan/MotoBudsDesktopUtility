package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/lazy/grid/GridSlotCache;", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class GridSlotCache implements LazyGridSlotsProvider {
    public final Function2 a;
    public long b = ConstraintsKt.b(0, 0, 15);
    public float c;
    public LazyGridSlots d;

    public GridSlotCache(Function2 function2) {
        this.a = function2;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider
    public final LazyGridSlots a(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
        if (this.d != null && Constraints.c(this.b, j) && this.c == lazyLayoutMeasureScope.getF()) {
            LazyGridSlots lazyGridSlots = this.d;
            lazyGridSlots.getClass();
            return lazyGridSlots;
        }
        this.b = j;
        this.c = lazyLayoutMeasureScope.getF();
        LazyGridSlots lazyGridSlots2 = (LazyGridSlots) this.a.invoke(lazyLayoutMeasureScope, new Constraints(j));
        this.d = lazyGridSlots2;
        return lazyGridSlots2;
    }
}
