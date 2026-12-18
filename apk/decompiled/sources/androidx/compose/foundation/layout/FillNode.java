package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class FillNode extends Modifier.Node implements LayoutModifierNode {
    public Direction s;
    public float t;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(MeasureScope measureScope, Measurable measurable, long j) {
        int iK;
        int i;
        int iJ;
        int iH;
        if (!Constraints.e(j) || this.s == Direction.f) {
            iK = Constraints.k(j);
            i = Constraints.i(j);
        } else {
            iK = RangesKt.c(MathKt.b(Constraints.i(j) * this.t), Constraints.k(j), Constraints.i(j));
            i = iK;
        }
        if (!Constraints.d(j) || this.s == Direction.g) {
            iJ = Constraints.j(j);
            iH = Constraints.h(j);
        } else {
            iJ = RangesKt.c(MathKt.b(Constraints.h(j) * this.t), Constraints.j(j), Constraints.h(j));
            iH = iJ;
        }
        final Placeable placeableV = measurable.v(ConstraintsKt.a(iK, i, iJ, iH));
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FillNode$measure$1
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
