package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class DefaultIntrinsicMeasurable implements Measurable {
    public final IntrinsicMeasurable f;
    public final IntrinsicMinMax g;
    public final IntrinsicWidthHeight h;

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
        this.f = intrinsicMeasurable;
        this.g = intrinsicMinMax;
        this.h = intrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int N(int i) {
        return this.f.N(i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: b */
    public final Object getV() {
        return this.f.getV();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int c(int i) {
        return this.f.c(i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int s(int i) {
        return this.f.s(i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int u(int i) {
        return this.f.u(i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable v(long j) {
        IntrinsicMeasurable intrinsicMeasurable = this.f;
        IntrinsicMinMax intrinsicMinMax = IntrinsicMinMax.g;
        IntrinsicWidthHeight intrinsicWidthHeight = this.h;
        IntrinsicWidthHeight intrinsicWidthHeight2 = IntrinsicWidthHeight.f;
        IntrinsicMinMax intrinsicMinMax2 = this.g;
        if (intrinsicWidthHeight == intrinsicWidthHeight2) {
            return new FixedSizeIntrinsicsPlaceable(intrinsicMinMax2 == intrinsicMinMax ? intrinsicMeasurable.u(Constraints.h(j)) : intrinsicMeasurable.s(Constraints.h(j)), Constraints.d(j) ? Constraints.h(j) : 32767);
        }
        return new FixedSizeIntrinsicsPlaceable(Constraints.e(j) ? Constraints.i(j) : 32767, intrinsicMinMax2 == intrinsicMinMax ? intrinsicMeasurable.c(Constraints.i(j)) : intrinsicMeasurable.N(Constraints.i(j)));
    }
}
