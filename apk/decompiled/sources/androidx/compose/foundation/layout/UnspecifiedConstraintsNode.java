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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    public float s;
    public float t;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int b(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iS = intrinsicMeasurable.s(i);
        int iB1 = !Dp.a(this.s, Float.NaN) ? lookaheadCapablePlaceable.b1(this.s) : 0;
        return iS < iB1 ? iB1 : iS;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int e(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iN = intrinsicMeasurable.N(i);
        int iB1 = !Dp.a(this.t, Float.NaN) ? lookaheadCapablePlaceable.b1(this.t) : 0;
        return iN < iB1 ? iB1 : iN;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int i(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iU = intrinsicMeasurable.u(i);
        int iB1 = !Dp.a(this.s, Float.NaN) ? lookaheadCapablePlaceable.b1(this.s) : 0;
        return iU < iB1 ? iB1 : iU;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int j(LookaheadCapablePlaceable lookaheadCapablePlaceable, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iC = intrinsicMeasurable.c(i);
        int iB1 = !Dp.a(this.t, Float.NaN) ? lookaheadCapablePlaceable.b1(this.t) : 0;
        return iC < iB1 ? iB1 : iC;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        int iK;
        int iJ = 0;
        if (Dp.a(this.s, Float.NaN) || Constraints.k(j) != 0) {
            iK = Constraints.k(j);
        } else {
            iK = measureScope.b1(this.s);
            int i = Constraints.i(j);
            if (iK > i) {
                iK = i;
            }
            if (iK < 0) {
                iK = 0;
            }
        }
        int i2 = Constraints.i(j);
        if (Dp.a(this.t, Float.NaN) || Constraints.j(j) != 0) {
            iJ = Constraints.j(j);
        } else {
            int iB1 = measureScope.b1(this.t);
            int iH = Constraints.h(j);
            if (iB1 > iH) {
                iB1 = iH;
            }
            if (iB1 >= 0) {
                iJ = iB1;
            }
        }
        final Placeable placeableV = measurable.v(ConstraintsKt.a(iK, i2, iJ, Constraints.h(j)));
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.UnspecifiedConstraintsNode$measure$1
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
