package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class BadgeKt$BadgedBox$3$1 implements MeasurePolicy {
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            if (Intrinsics.a(LayoutIdKt.a(measurable), "badge")) {
                final Placeable placeableV = measurable.v(Constraints.b(j, 0, 0, 0, 0, 11));
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (Intrinsics.a(LayoutIdKt.a(measurable2), "anchor")) {
                        final Placeable placeableV2 = measurable2.v(j);
                        HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.a;
                        int iA = placeableV2.A(horizontalAlignmentLine);
                        HorizontalAlignmentLine horizontalAlignmentLine2 = AlignmentLineKt.b;
                        final MutableFloatState mutableFloatState = null;
                        final MutableFloatState mutableFloatState2 = null;
                        final MutableFloatState mutableFloatState3 = null;
                        final MutableFloatState mutableFloatState4 = null;
                        return measureScope.V(placeableV2.f, placeableV2.g, MapsKt.g(new Pair(horizontalAlignmentLine, Integer.valueOf(iA)), new Pair(horizontalAlignmentLine2, Integer.valueOf(placeableV2.A(horizontalAlignmentLine2)))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                Placeable placeable = placeableV;
                                int i3 = placeable.f;
                                MeasureScope measureScope2 = measureScope;
                                boolean z = i3 > measureScope2.b1(6.0f);
                                float f = z ? -6.0f : 0.0f;
                                float f2 = z ? 6.0f : 0.0f;
                                Placeable placeable2 = placeableV2;
                                Placeable.PlacementScope.g(placementScope, placeable2, 0, 0);
                                int iB1 = measureScope2.b1(f) + placeable2.f;
                                int iB2 = measureScope2.b1(f2) + ((-placeable.g) / 2);
                                float fD = mutableFloatState3.d() + iB2;
                                float fD2 = mutableFloatState.d() - ((mutableFloatState4.d() + iB1) + placeable.f);
                                float fD3 = fD - mutableFloatState2.d();
                                if (fD2 < 0.0f) {
                                    iB1 += MathKt.b(fD2);
                                }
                                if (fD3 < 0.0f) {
                                    iB2 -= MathKt.b(fD3);
                                }
                                Placeable.PlacementScope.g(placementScope, placeable, iB1, iB2);
                                return Unit.a;
                            }
                        });
                    }
                }
                j.z("Collection contains no element matching the predicate.");
                return null;
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return null;
    }
}
