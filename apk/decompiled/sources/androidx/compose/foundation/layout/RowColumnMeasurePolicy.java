package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final /* data */ class RowColumnMeasurePolicy implements MeasurePolicy {
    public final LayoutOrientation a;
    public final Arrangement.Horizontal b;
    public final Arrangement.Vertical c;
    public final float d;
    public final CrossAxisAlignment e;

    public RowColumnMeasurePolicy(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, CrossAxisAlignment crossAxisAlignment) {
        this.a = layoutOrientation;
        this.b = horizontal;
        this.c = vertical;
        this.d = f;
        this.e = crossAxisAlignment;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
        Placeable[] placeableArr = new Placeable[list.size()];
        SizeMode sizeMode = SizeMode.f;
        CrossAxisAlignment crossAxisAlignment = this.e;
        LayoutOrientation layoutOrientation = this.a;
        final RowColumnMeasurementHelper rowColumnMeasurementHelper = new RowColumnMeasurementHelper(layoutOrientation, this.b, this.c, this.d, sizeMode, crossAxisAlignment, list, placeableArr);
        final RowColumnMeasureHelperResult rowColumnMeasureHelperResultB = rowColumnMeasurementHelper.b(measureScope, j, 0, list.size());
        int i = rowColumnMeasureHelperResultB.a;
        int i2 = rowColumnMeasureHelperResultB.b;
        if (layoutOrientation == LayoutOrientation.f) {
            i2 = i;
            i = i2;
        }
        return measureScope.V(i, i2, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.RowColumnMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                CrossAxisAlignment crossAxisAlignment2;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                LayoutDirection f = measureScope.getF();
                RowColumnMeasurementHelper rowColumnMeasurementHelper2 = rowColumnMeasurementHelper;
                LayoutOrientation layoutOrientation2 = rowColumnMeasurementHelper2.a;
                RowColumnMeasureHelperResult rowColumnMeasureHelperResult = rowColumnMeasureHelperResultB;
                int i3 = rowColumnMeasureHelperResult.c;
                int i4 = rowColumnMeasureHelperResult.d;
                for (int i5 = i3; i5 < i4; i5++) {
                    Placeable placeable = rowColumnMeasurementHelper2.h[i5];
                    placeable.getClass();
                    int[] iArr = rowColumnMeasureHelperResult.f;
                    Object v = ((Measurable) rowColumnMeasurementHelper2.g.get(i5)).getV();
                    RowColumnParentData rowColumnParentData = v instanceof RowColumnParentData ? (RowColumnParentData) v : null;
                    int i6 = rowColumnMeasureHelperResult.a;
                    int i7 = rowColumnMeasureHelperResult.e;
                    if (rowColumnParentData == null || (crossAxisAlignment2 = rowColumnParentData.c) == null) {
                        crossAxisAlignment2 = rowColumnMeasurementHelper2.f;
                    }
                    int iA = i6 - rowColumnMeasurementHelper2.a(placeable);
                    LayoutOrientation layoutOrientation3 = LayoutOrientation.f;
                    int iA2 = crossAxisAlignment2.a(iA, layoutOrientation2 == layoutOrientation3 ? LayoutDirection.f : f, placeable, i7);
                    if (layoutOrientation2 == layoutOrientation3) {
                        Placeable.PlacementScope.d(placementScope, placeable, iArr[i5 - i3], iA2);
                    } else {
                        Placeable.PlacementScope.d(placementScope, placeable, iA2, iArr[i5 - i3]);
                    }
                }
                return Unit.a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Function3 function3;
        if (this.a == LayoutOrientation.f) {
            Function3 function4 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$HorizontalMaxWidth$1.g;
        } else {
            Function3 function5 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$VerticalMaxWidth$1.g;
        }
        return ((Number) function3.g(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.b1(this.d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Function3 function3;
        if (this.a == LayoutOrientation.f) {
            Function3 function4 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$HorizontalMinHeight$1.g;
        } else {
            Function3 function5 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$VerticalMinHeight$1.g;
        }
        return ((Number) function3.g(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.b1(this.d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Function3 function3;
        if (this.a == LayoutOrientation.f) {
            Function3 function4 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$HorizontalMinWidth$1.g;
        } else {
            Function3 function5 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$VerticalMinWidth$1.g;
        }
        return ((Number) function3.g(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.b1(this.d)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        Function3 function3;
        if (this.a == LayoutOrientation.f) {
            Function3 function4 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$HorizontalMaxHeight$1.g;
        } else {
            Function3 function5 = IntrinsicMeasureBlocks.a;
            function3 = IntrinsicMeasureBlocks$VerticalMaxHeight$1.g;
        }
        return ((Number) function3.g(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.b1(this.d)))).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RowColumnMeasurePolicy)) {
            return false;
        }
        RowColumnMeasurePolicy rowColumnMeasurePolicy = (RowColumnMeasurePolicy) obj;
        return this.a == rowColumnMeasurePolicy.a && Intrinsics.a(this.b, rowColumnMeasurePolicy.b) && Intrinsics.a(this.c, rowColumnMeasurePolicy.c) && Dp.a(this.d, rowColumnMeasurePolicy.d) && this.e.equals(rowColumnMeasurePolicy.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Arrangement.Horizontal horizontal = this.b;
        int iHashCode2 = (iHashCode + (horizontal == null ? 0 : horizontal.hashCode())) * 31;
        Arrangement.Vertical vertical = this.c;
        return this.e.hashCode() + ((SizeMode.f.hashCode() + e3.b(this.d, (iHashCode2 + (vertical != null ? vertical.hashCode() : 0)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "RowColumnMeasurePolicy(orientation=" + this.a + ", horizontalArrangement=" + this.b + ", verticalArrangement=" + this.c + ", arrangementSpacing=" + ((Object) Dp.b(this.d)) + ", crossAxisSize=" + SizeMode.f + ", crossAxisAlignment=" + this.e + ')';
    }
}
