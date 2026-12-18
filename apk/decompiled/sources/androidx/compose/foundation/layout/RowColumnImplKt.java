package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RowColumnImplKt {
    public static final int a(List list, Function2 function2, Function2 function3, int i, int i2, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        int i3 = 0;
        if (layoutOrientation == layoutOrientation2) {
            if (!list.isEmpty()) {
                int size = list.size();
                int iMax = 0;
                int i4 = 0;
                float f = 0.0f;
                while (i3 < size) {
                    IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i3);
                    float fC = c(b(intrinsicMeasurable));
                    int iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
                    if (fC == 0.0f) {
                        i4 += iIntValue;
                    } else if (fC > 0.0f) {
                        f += fC;
                        iMax = Math.max(iMax, MathKt.b(iIntValue / fC));
                    }
                    i3++;
                }
                return ((list.size() - 1) * i2) + MathKt.b(iMax * f) + i4;
            }
        } else if (!list.isEmpty()) {
            int iMin = Math.min((list.size() - 1) * i2, i);
            int size2 = list.size();
            int iMax2 = 0;
            float f2 = 0.0f;
            for (int i5 = 0; i5 < size2; i5++) {
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) list.get(i5);
                float fC2 = c(b(intrinsicMeasurable2));
                if (fC2 == 0.0f) {
                    int iMin2 = Math.min(((Number) function3.invoke(intrinsicMeasurable2, Integer.MAX_VALUE)).intValue(), i - iMin);
                    iMin += iMin2;
                    iMax2 = Math.max(iMax2, ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(iMin2))).intValue());
                } else if (fC2 > 0.0f) {
                    f2 += fC2;
                }
            }
            int iB = f2 == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : MathKt.b(Math.max(i - iMin, 0) / f2);
            int size3 = list.size();
            while (i3 < size3) {
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) list.get(i3);
                float fC3 = c(b(intrinsicMeasurable3));
                if (fC3 > 0.0f) {
                    iMax2 = Math.max(iMax2, ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iB != Integer.MAX_VALUE ? MathKt.b(iB * fC3) : Integer.MAX_VALUE))).intValue());
                }
                i3++;
            }
            return iMax2;
        }
        return 0;
    }

    public static final RowColumnParentData b(IntrinsicMeasurable intrinsicMeasurable) {
        Object objB = intrinsicMeasurable.b();
        if (objB instanceof RowColumnParentData) {
            return (RowColumnParentData) objB;
        }
        return null;
    }

    public static final float c(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.a;
        }
        return 0.0f;
    }
}
