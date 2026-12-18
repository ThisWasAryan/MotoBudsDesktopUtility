package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long N1(MeasureScope measureScope) {
        int iB1;
        int iB2;
        int iB3;
        int i = 0;
        if (Dp.a(this.u, Float.NaN)) {
            iB1 = Integer.MAX_VALUE;
        } else {
            iB1 = measureScope.b1(this.u);
            if (iB1 < 0) {
                iB1 = 0;
            }
        }
        if (Dp.a(this.v, Float.NaN)) {
            iB2 = Integer.MAX_VALUE;
        } else {
            iB2 = measureScope.b1(this.v);
            if (iB2 < 0) {
                iB2 = 0;
            }
        }
        if (Dp.a(this.s, Float.NaN)) {
            iB3 = 0;
        } else {
            iB3 = measureScope.b1(this.s);
            if (iB3 > iB1) {
                iB3 = iB1;
            }
            if (iB3 < 0) {
                iB3 = 0;
            }
            if (iB3 == Integer.MAX_VALUE) {
                iB3 = 0;
            }
        }
        if (!Dp.a(this.t, Float.NaN)) {
            int iB4 = measureScope.b1(this.t);
            if (iB4 > iB2) {
                iB4 = iB2;
            }
            if (iB4 < 0) {
                iB4 = 0;
            }
            if (iB4 != Integer.MAX_VALUE) {
                i = iB4;
            }
        }
        return ConstraintsKt.a(iB3, iB1, i, iB2);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jN1 = N1(lookaheadCapablePlaceable);
        return Constraints.g(jN1) ? Constraints.i(jN1) : ConstraintsKt.f(jN1, intrinsicMeasurable.s(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jN1 = N1(lookaheadCapablePlaceable);
        return Constraints.f(jN1) ? Constraints.h(jN1) : ConstraintsKt.e(jN1, intrinsicMeasurable.N(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jN1 = N1(lookaheadCapablePlaceable);
        return Constraints.g(jN1) ? Constraints.i(jN1) : ConstraintsKt.f(jN1, intrinsicMeasurable.u(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jN1 = N1(lookaheadCapablePlaceable);
        return Constraints.f(jN1) ? Constraints.h(jN1) : ConstraintsKt.e(jN1, intrinsicMeasurable.c(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        int iK;
        int i;
        int iJ;
        int iH;
        long jA;
        long jN1 = N1(measureScope);
        if (this.w) {
            jA = ConstraintsKt.d(j, jN1);
        } else {
            if (Dp.a(this.s, Float.NaN)) {
                iK = Constraints.k(j);
                int i2 = Constraints.i(jN1);
                if (iK > i2) {
                    iK = i2;
                }
            } else {
                iK = Constraints.k(jN1);
            }
            if (Dp.a(this.u, Float.NaN)) {
                i = Constraints.i(j);
                int iK2 = Constraints.k(jN1);
                if (i < iK2) {
                    i = iK2;
                }
            } else {
                i = Constraints.i(jN1);
            }
            if (Dp.a(this.t, Float.NaN)) {
                iJ = Constraints.j(j);
                int iH2 = Constraints.h(jN1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = Constraints.j(jN1);
            }
            if (Dp.a(this.v, Float.NaN)) {
                iH = Constraints.h(j);
                int iJ2 = Constraints.j(jN1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = Constraints.h(jN1);
            }
            jA = ConstraintsKt.a(iK, i, iJ, iH);
        }
        final Placeable placeableV = measurable.v(jA);
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.SizeNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope.g((Placeable.PlacementScope) obj, placeableV, 0, 0);
                return Unit.a;
            }
        });
    }
}
