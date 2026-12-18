package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.h9;
import defpackage.wa;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicsMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IntrinsicsMeasureScope implements MeasureScope, IntrinsicMeasureScope {
    public final LayoutDirection f;
    public final /* synthetic */ IntrinsicMeasureScope g;

    public IntrinsicsMeasureScope(IntrinsicMeasureScope intrinsicMeasureScope, LayoutDirection layoutDirection) {
        this.f = layoutDirection;
        this.g = intrinsicMeasureScope;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.g.getG();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean D0() {
        return this.g.D0();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float G0(float f) {
        return this.g.G0(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int U0(long j) {
        return this.g.U0(j);
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult V(final int i, final int i2, final Map map, Function1 function1) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new MeasureResult() { // from class: androidx.compose.ui.layout.IntrinsicsMeasureScope$layout$1
                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: b, reason: from getter */
                public final int getB() {
                    return i2;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: c, reason: from getter */
                public final int getA() {
                    return i;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: g, reason: from getter */
                public final Map getC() {
                    return map;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final void h() {
                }
            };
        }
        h9.g(wa.d(i, i2, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
        return null;
    }

    @Override // androidx.compose.ui.unit.Density
    public final int b1(float f) {
        return this.g.b1(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long d(float f) {
        return this.g.d(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long f(long j) {
        return this.g.f(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.g.getF();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: getLayoutDirection, reason: from getter */
    public final LayoutDirection getF() {
        return this.f;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float h(long j) {
        return this.g.h(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long l(float f) {
        return this.g.l(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float n(int i) {
        return this.g.n(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float o(float f) {
        return this.g.o(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float p1(long j) {
        return this.g.p1(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long w(long j) {
        return this.g.w(j);
    }
}
