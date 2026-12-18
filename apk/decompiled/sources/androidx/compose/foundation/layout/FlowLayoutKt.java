package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FlowLayoutKt {
    public static final int a(List list, Function3 function3, Function3 function4, int i, int i2, int i3) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int i4;
        if (list.isEmpty()) {
            return 0;
        }
        Object objB = CollectionsKt.B(0, list);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) objB;
        if (intrinsicMeasurable != null) {
            iIntValue = ((Number) ((FlowLayoutKt$intrinsicCrossAxisSize$2) function4).g(intrinsicMeasurable, 0, Integer.valueOf(i))).intValue();
        } else {
            iIntValue = 0;
        }
        if (intrinsicMeasurable != null) {
            iIntValue2 = ((Number) ((FlowLayoutKt$intrinsicCrossAxisSize$1) function3).g(intrinsicMeasurable, 0, Integer.valueOf(iIntValue))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size = list.size();
        int i5 = i;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < size) {
            objB.getClass();
            i5 -= iIntValue2;
            int iMax = Math.max(i8, iIntValue);
            i6++;
            objB = CollectionsKt.B(i6, list);
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) objB;
            if (intrinsicMeasurable2 != null) {
                iIntValue3 = ((Number) ((FlowLayoutKt$intrinsicCrossAxisSize$2) function4).g(intrinsicMeasurable2, Integer.valueOf(i6), Integer.valueOf(i))).intValue();
            } else {
                iIntValue3 = 0;
            }
            if (intrinsicMeasurable2 != null) {
                iIntValue4 = ((Number) ((FlowLayoutKt$intrinsicCrossAxisSize$1) function3).g(intrinsicMeasurable2, Integer.valueOf(i6), Integer.valueOf(iIntValue3))).intValue() + i2;
            } else {
                iIntValue4 = 0;
            }
            if (i5 < 0 || i6 == list.size() || i6 - i9 == 0 || i5 - iIntValue4 < 0) {
                i7 += iMax + i3;
                i5 = i;
                iIntValue2 = iIntValue4 - i2;
                i9 = i6;
                i4 = 0;
            } else {
                int i10 = iIntValue4;
                i4 = iMax;
                iIntValue2 = i10;
            }
            int i11 = iIntValue3;
            i8 = i4;
            iIntValue = i11;
        }
        return i7 - i3;
    }

    public static final int b(Measurable measurable, long j, Function1 function1) {
        if (RowColumnImplKt.c(RowColumnImplKt.b(measurable)) != 0.0f) {
            return measurable.N(Integer.MAX_VALUE);
        }
        Placeable placeableV = measurable.v(OrientationIndependentConstraints.c(OrientationIndependentConstraints.b(0, 0, 14, j), null));
        function1.i(placeableV);
        return placeableV.g;
    }
}
