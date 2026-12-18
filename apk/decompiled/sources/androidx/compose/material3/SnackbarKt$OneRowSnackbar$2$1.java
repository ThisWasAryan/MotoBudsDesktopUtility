package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class SnackbarKt$OneRowSnackbar$2$1 implements MeasurePolicy {
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[PHI: r4 r6
  0x0105: PHI (r4v11 int) = (r4v10 int), (r4v15 int), (r4v15 int) binds: [B:63:0x011f, B:56:0x00fa, B:58:0x0100] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r6v14 int) = (r6v13 int), (r6v19 int), (r6v19 int) binds: [B:63:0x011f, B:56:0x00fa, B:58:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
        Object obj;
        Object obj2;
        int iB1;
        int iMax;
        int i;
        int iA;
        List list2 = list;
        int iMin = Math.min(Constraints.i(j), measureScope.b1(600.0f));
        int size = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i2);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj), "action")) {
                break;
            }
            i2++;
        }
        Measurable measurable = (Measurable) obj;
        Placeable placeableV = measurable != null ? measurable.v(j) : null;
        int size2 = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i3);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj2), "dismissAction")) {
                break;
            }
            i3++;
        }
        Measurable measurable2 = (Measurable) obj2;
        final Placeable placeableV2 = measurable2 != null ? measurable2.v(j) : null;
        int i4 = placeableV != null ? placeableV.f : 0;
        int i5 = placeableV != null ? placeableV.g : 0;
        int i6 = placeableV2 != null ? placeableV2.f : 0;
        int i7 = placeableV2 != null ? placeableV2.g : 0;
        int iB2 = ((iMin - i4) - i6) - (i6 == 0 ? measureScope.b1(8.0f) : 0);
        int iK = Constraints.k(j);
        if (iB2 < iK) {
            iB2 = iK;
        }
        int size3 = list2.size();
        int i8 = 0;
        while (i8 < size3) {
            Measurable measurable3 = (Measurable) list2.get(i8);
            if (Intrinsics.a(LayoutIdKt.a(measurable3), "text")) {
                int i9 = i7;
                final Placeable placeableV3 = measurable3.v(Constraints.b(j, 0, iB2, 0, 0, 9));
                HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.a;
                int iA2 = placeableV3.A(horizontalAlignmentLine);
                if (iA2 == Integer.MIN_VALUE) {
                    j.x("No baselines for text");
                    return null;
                }
                int iA3 = placeableV3.A(AlignmentLineKt.b);
                if (iA3 == Integer.MIN_VALUE) {
                    j.x("No baselines for text");
                    return null;
                }
                final int i10 = iMin - i6;
                final int i11 = i10 - i4;
                if (iA2 == iA3) {
                    iMax = Math.max(measureScope.b1(48.0f), Math.max(i5, i9));
                    iB1 = (iMax - placeableV3.g) / 2;
                    if (placeableV == null || (iA = placeableV.A(horizontalAlignmentLine)) == Integer.MIN_VALUE) {
                        i = 0;
                    } else {
                        i = (iA2 + iB1) - iA;
                    }
                } else {
                    iB1 = measureScope.b1(30.0f) - iA2;
                    iMax = Math.max(measureScope.b1(68.0f), placeableV3.g + iB1);
                    if (placeableV != null) {
                        i = (iMax - placeableV.g) / 2;
                    } else {
                        i = 0;
                    }
                }
                final int i12 = i;
                final int i13 = iB1;
                final int i14 = placeableV2 != null ? (iMax - placeableV2.g) / 2 : 0;
                final Placeable placeable = placeableV;
                return measureScope.V(iMin, iMax, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                        Placeable.PlacementScope.g(placementScope, placeableV3, 0, i13);
                        Placeable placeable2 = placeableV2;
                        if (placeable2 != null) {
                            Placeable.PlacementScope.g(placementScope, placeable2, i10, i14);
                        }
                        Placeable placeable3 = placeable;
                        if (placeable3 != null) {
                            Placeable.PlacementScope.g(placementScope, placeable3, i11, i12);
                        }
                        return Unit.a;
                    }
                });
            }
            i8++;
            list2 = list;
            i7 = i7;
        }
        j.z("Collection contains no element matching the predicate.");
        return null;
    }
}
