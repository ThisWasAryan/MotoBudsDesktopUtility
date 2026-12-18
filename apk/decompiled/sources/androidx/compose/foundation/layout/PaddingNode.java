package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PaddingNode extends Modifier.Node implements LayoutModifierNode {
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        int iB1 = measureScope.b1(this.u) + measureScope.b1(this.s);
        int iB2 = measureScope.b1(this.v) + measureScope.b1(this.t);
        final Placeable placeableV = measurable.v(ConstraintsKt.h(-iB1, -iB2, j));
        return measureScope.V(ConstraintsKt.f(j, placeableV.f + iB1), ConstraintsKt.e(j, placeableV.g + iB2), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.PaddingNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                PaddingNode paddingNode = this.g;
                boolean z = paddingNode.w;
                float f = paddingNode.s;
                MeasureScope measureScope2 = measureScope;
                Placeable placeable = placeableV;
                if (z) {
                    Placeable.PlacementScope.g(placementScope, placeable, measureScope2.b1(f), measureScope2.b1(paddingNode.t));
                } else {
                    Placeable.PlacementScope.d(placementScope, placeable, measureScope2.b1(f), measureScope2.b1(paddingNode.t));
                }
                return Unit.a;
            }
        });
    }
}
