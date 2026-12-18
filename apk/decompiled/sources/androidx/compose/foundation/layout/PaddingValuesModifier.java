package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    public PaddingValues s;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult v(final MeasureScope measureScope, Measurable measurable, long j) {
        if (Float.compare(this.s.b(measureScope.getF()), 0.0f) < 0 || Float.compare(this.s.getB(), 0.0f) < 0 || Float.compare(this.s.c(measureScope.getF()), 0.0f) < 0 || Float.compare(this.s.getD(), 0.0f) < 0) {
            j.x("Padding must be non-negative");
            return null;
        }
        int iB1 = measureScope.b1(this.s.c(measureScope.getF())) + measureScope.b1(this.s.b(measureScope.getF()));
        int iB2 = measureScope.b1(this.s.getD()) + measureScope.b1(this.s.getB());
        final Placeable placeableV = measurable.v(ConstraintsKt.h(-iB1, -iB2, j));
        return measureScope.V(ConstraintsKt.f(j, placeableV.f + iB1), ConstraintsKt.e(j, placeableV.g + iB2), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.PaddingValuesModifier$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                PaddingValuesModifier paddingValuesModifier = this;
                PaddingValues paddingValues = paddingValuesModifier.s;
                MeasureScope measureScope2 = measureScope;
                Placeable.PlacementScope.d((Placeable.PlacementScope) obj, placeableV, measureScope2.b1(paddingValues.b(measureScope2.getF())), measureScope2.b1(paddingValuesModifier.s.getB()));
                return Unit.a;
            }
        });
    }
}
