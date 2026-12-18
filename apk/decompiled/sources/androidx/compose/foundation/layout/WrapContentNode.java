package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    public Direction s;
    public Function2 t;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(ConstraintsKt.a(this.s != Direction.f ? 0 : Constraints.k(j), Constraints.i(j), this.s == Direction.g ? Constraints.j(j) : 0, Constraints.h(j)));
        final int iC = RangesKt.c(placeableV.f, Constraints.k(j), Constraints.i(j));
        final int iC2 = RangesKt.c(placeableV.g, Constraints.j(j), Constraints.h(j));
        return measureScope.V(iC, iC2, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.WrapContentNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Function2 function2 = this.g.t;
                Placeable placeable = placeableV;
                Placeable.PlacementScope.f((Placeable.PlacementScope) obj, placeable, ((IntOffset) function2.invoke(new IntSize(IntSizeKt.a(iC - placeable.f, iC2 - placeable.g)), measureScope.getF())).a);
                return Unit.a;
            }
        });
    }
}
