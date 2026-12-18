package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AlignmentLineKt {
    public static final MeasureResult a(MeasureScope measureScope, final AlignmentLine alignmentLine, final float f, float f2, Measurable measurable, long j) {
        long j2;
        long jB;
        boolean z = alignmentLine instanceof HorizontalAlignmentLine;
        if (z) {
            j2 = j;
            jB = Constraints.b(j2, 0, 0, 0, 0, 11);
        } else {
            j2 = j;
            jB = Constraints.b(j2, 0, 0, 0, 0, 14);
        }
        final Placeable placeableV = measurable.v(jB);
        int iA = placeableV.A(alignmentLine);
        if (iA == Integer.MIN_VALUE) {
            iA = 0;
        }
        int i = z ? placeableV.g : placeableV.f;
        int iH = (z ? Constraints.h(j2) : Constraints.i(j2)) - i;
        final int iC = RangesKt.c((!Dp.a(f, Float.NaN) ? measureScope.b1(f) : 0) - iA, 0, iH);
        final int iC2 = RangesKt.c(((!Dp.a(f2, Float.NaN) ? measureScope.b1(f2) : 0) - i) + iA, 0, iH - iC);
        int iMax = placeableV.f;
        if (!z) {
            iMax = Math.max(iMax + iC + iC2, Constraints.k(j2));
        }
        int iMax2 = placeableV.g;
        if (z) {
            iMax2 = Math.max(iMax2 + iC + iC2, Constraints.j(j2));
        }
        final int i2 = iMax2;
        final int i3 = iMax;
        return measureScope.V(i3, i2, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                boolean z2 = alignmentLine instanceof HorizontalAlignmentLine;
                Placeable placeable = placeableV;
                int i5 = iC2;
                int i6 = iC;
                float f3 = f;
                if (z2) {
                    i4 = 0;
                } else {
                    i4 = !Dp.a(f3, Float.NaN) ? i6 : (i3 - i5) - placeable.f;
                }
                if (!z2) {
                    i6 = 0;
                } else if (Dp.a(f3, Float.NaN)) {
                    i6 = (i2 - i5) - placeable.g;
                }
                Placeable.PlacementScope.g(placementScope, placeable, i4, i6);
                return Unit.a;
            }
        });
    }

    public static Modifier b(AlignmentLine alignmentLine, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        if ((i & 4) != 0) {
            f2 = Float.NaN;
        }
        return new AlignmentLineOffsetDpElement(alignmentLine, f, f2, InspectableValueKt.a());
    }
}
