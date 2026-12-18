package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/OffsetNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class OffsetNode extends Modifier.Node implements LayoutModifierNode {
    public float s;
    public float t;
    public boolean u;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableV = measurable.v(j);
        return measureScope.V(placeableV.f, placeableV.g, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.OffsetNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                OffsetNode offsetNode = this.g;
                boolean z = offsetNode.u;
                float f = offsetNode.s;
                MeasureScope measureScope2 = measureScope;
                Placeable placeable = placeableV;
                if (z) {
                    Placeable.PlacementScope.g(placementScope, placeable, measureScope2.b1(f), measureScope2.b1(offsetNode.t));
                } else {
                    Placeable.PlacementScope.d(placementScope, placeable, measureScope2.b1(f), measureScope2.b1(offsetNode.t));
                }
                return Unit.a;
            }
        });
    }
}
