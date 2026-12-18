package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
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
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class AppBarKt$TopAppBarLayout$2$1 implements MeasurePolicy {
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(final MeasureScope measureScope, List list, final long j) {
        int i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable = (Measurable) list.get(i2);
            if (Intrinsics.a(LayoutIdKt.a(measurable), "navigationIcon")) {
                final Placeable placeableV = measurable.v(Constraints.b(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Measurable measurable2 = (Measurable) list.get(i3);
                    if (Intrinsics.a(LayoutIdKt.a(measurable2), "actionIcons")) {
                        final Placeable placeableV2 = measurable2.v(Constraints.b(j, 0, 0, 0, 0, 14));
                        if (Constraints.i(j) == Integer.MAX_VALUE) {
                            i = Constraints.i(j);
                        } else {
                            i = (Constraints.i(j) - placeableV.f) - placeableV2.f;
                            if (i < 0) {
                                i = 0;
                            }
                        }
                        int i4 = i;
                        int size3 = list.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            Measurable measurable3 = (Measurable) list.get(i5);
                            if (Intrinsics.a(LayoutIdKt.a(measurable3), "title")) {
                                final Placeable placeableV3 = measurable3.v(Constraints.b(j, 0, i4, 0, 0, 12));
                                HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.b;
                                final int iA = placeableV3.A(horizontalAlignmentLine) != Integer.MIN_VALUE ? placeableV3.A(horizontalAlignmentLine) : 0;
                                final int iB = Float.isNaN(0.0f) ? 0 : MathKt.b(0.0f);
                                final Arrangement.Vertical vertical = null;
                                final int i6 = 0;
                                final Arrangement.Horizontal horizontal = null;
                                return measureScope.V(Constraints.i(j), iB, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj) {
                                        int i7;
                                        int i8;
                                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                        Placeable placeable = placeableV;
                                        int i9 = placeable.g;
                                        int i10 = iB;
                                        int iMax = 0;
                                        Placeable.PlacementScope.g(placementScope, placeable, 0, (i10 - i9) / 2);
                                        Arrangement.Horizontal horizontal2 = horizontal;
                                        Arrangement$Center$1 arrangement$Center$1 = Arrangement.e;
                                        boolean zEquals = horizontal2.equals(arrangement$Center$1);
                                        Placeable placeable2 = placeableV2;
                                        long j2 = j;
                                        Placeable placeable3 = placeableV3;
                                        if (zEquals) {
                                            int i11 = Constraints.i(j2);
                                            int i12 = placeable3.f;
                                            i7 = (i11 - i12) / 2;
                                            int i13 = placeable.f;
                                            if (i7 < i13) {
                                                i8 = i13 - i7;
                                            } else if (i12 + i7 > Constraints.i(j2) - placeable2.f) {
                                                i8 = (Constraints.i(j2) - placeable2.f) - (placeable3.f + i7);
                                            }
                                            i7 += i8;
                                        } else {
                                            i7 = horizontal2.equals(Arrangement.b) ? (Constraints.i(j2) - placeable3.f) - placeable2.f : Math.max(measureScope.b1(AppBarKt.a), placeable.f);
                                        }
                                        Arrangement.Vertical vertical2 = vertical;
                                        if (vertical2.equals(arrangement$Center$1)) {
                                            iMax = (i10 - placeable3.g) / 2;
                                        } else if (vertical2.equals(Arrangement.d)) {
                                            int i14 = placeable3.g;
                                            int i15 = i6;
                                            iMax = i15 == 0 ? i10 - i14 : (i10 - i14) - Math.max(0, (i15 - i14) + iA);
                                        }
                                        Placeable.PlacementScope.g(placementScope, placeable3, i7, iMax);
                                        Placeable.PlacementScope.g(placementScope, placeable2, Constraints.i(j2) - placeable2.f, (i10 - placeable2.g) / 2);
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
        j.z("Collection contains no element matching the predicate.");
        return null;
    }
}
