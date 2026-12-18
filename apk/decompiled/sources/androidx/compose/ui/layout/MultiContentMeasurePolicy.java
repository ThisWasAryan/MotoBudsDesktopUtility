package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public interface MultiContentMeasurePolicy {
    default int a(IntrinsicMeasureScope intrinsicMeasureScope, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new DefaultIntrinsicMeasurable((IntrinsicMeasurable) list.get(i3), IntrinsicMinMax.f, IntrinsicWidthHeight.f));
            }
            arrayList2.add(arrayList3);
        }
        return c(new IntrinsicsMeasureScope(intrinsicMeasureScope, intrinsicMeasureScope.getF()), arrayList2, ConstraintsKt.b(0, i, 7)).getA();
    }

    default int b(IntrinsicMeasureScope intrinsicMeasureScope, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new DefaultIntrinsicMeasurable((IntrinsicMeasurable) list.get(i3), IntrinsicMinMax.g, IntrinsicWidthHeight.f));
            }
            arrayList2.add(arrayList3);
        }
        return c(new IntrinsicsMeasureScope(intrinsicMeasureScope, intrinsicMeasureScope.getF()), arrayList2, ConstraintsKt.b(0, i, 7)).getA();
    }

    MeasureResult c(MeasureScope measureScope, ArrayList arrayList, long j);

    default int d(IntrinsicMeasureScope intrinsicMeasureScope, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new DefaultIntrinsicMeasurable((IntrinsicMeasurable) list.get(i3), IntrinsicMinMax.g, IntrinsicWidthHeight.g));
            }
            arrayList2.add(arrayList3);
        }
        return c(new IntrinsicsMeasureScope(intrinsicMeasureScope, intrinsicMeasureScope.getF()), arrayList2, ConstraintsKt.b(i, 0, 13)).getB();
    }

    default int e(IntrinsicMeasureScope intrinsicMeasureScope, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new DefaultIntrinsicMeasurable((IntrinsicMeasurable) list.get(i3), IntrinsicMinMax.f, IntrinsicWidthHeight.g));
            }
            arrayList2.add(arrayList3);
        }
        return c(new IntrinsicsMeasureScope(intrinsicMeasureScope, intrinsicMeasureScope.getF()), arrayList2, ConstraintsKt.b(i, 0, 13)).getB();
    }
}
