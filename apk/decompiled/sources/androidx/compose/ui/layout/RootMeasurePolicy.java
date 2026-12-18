package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/layout/RootMeasurePolicy;", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final RootMeasurePolicy b = new RootMeasurePolicy("Undefined intrinsics block and it is required");

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
        if (list.isEmpty()) {
            return measureScope.V(Constraints.k(j), Constraints.j(j), EmptyMap.f, RootMeasurePolicy$measure$1.g);
        }
        if (list.size() == 1) {
            final Placeable placeableV = ((Measurable) list.get(0)).v(j);
            return measureScope.V(ConstraintsKt.f(j, placeableV.f), ConstraintsKt.e(j, placeableV.g), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Placeable.PlacementScope.h((Placeable.PlacementScope) obj, placeableV, 0, 0);
                    return Unit.a;
                }
            });
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iD = 0;
        while (iD < size) {
            iD = l.d((Measurable) list.get(iD), j, arrayList, iD, 1);
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size2; i++) {
            Placeable placeable = (Placeable) arrayList.get(i);
            iMax = Math.max(placeable.f, iMax);
            iMax2 = Math.max(placeable.g, iMax2);
        }
        return measureScope.V(ConstraintsKt.f(j, iMax), ConstraintsKt.e(j, iMax2), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                ArrayList arrayList2 = arrayList;
                int size3 = arrayList2.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Placeable.PlacementScope.h(placementScope, (Placeable) arrayList2.get(i2), 0, 0);
                }
                return Unit.a;
            }
        });
    }
}
