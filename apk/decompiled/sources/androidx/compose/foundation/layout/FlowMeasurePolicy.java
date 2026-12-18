package androidx.compose.foundation.layout;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import defpackage.j;
import defpackage.y5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final /* data */ class FlowMeasurePolicy implements MeasurePolicy {
    /* JADX WARN: Code duplicated, block: B:25:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(MeasureScope measureScope, List list, long j) {
        final int i = 0;
        if (list.isEmpty()) {
            return measureScope.V(0, 0, EmptyMap.f, FlowMeasurePolicy$measure$1.g);
        }
        final Placeable[] placeableArr = new Placeable[list.size()];
        RowColumnMeasurementHelper rowColumnMeasurementHelper = new RowColumnMeasurementHelper(null, null, null, 0.0f, null, null, list, placeableArr);
        long jA = OrientationIndependentConstraints.a(j, null);
        MutableVector mutableVector = new MutableVector(new RowColumnMeasureHelperResult[16]);
        int i2 = Constraints.i(jA);
        int iK = Constraints.k(jA);
        int iH = Constraints.h(jA);
        int iCeil = (int) Math.ceil(measureScope.G0(0.0f));
        long jA2 = ConstraintsKt.a(iK, i2, 0, iH);
        Measurable measurable = (Measurable) CollectionsKt.B(0, list);
        Integer numValueOf = measurable != null ? Integer.valueOf(FlowLayoutKt.b(measurable, jA2, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$nextSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                placeableArr[0] = (Placeable) obj;
                return Unit.a;
            }
        })) : null;
        Integer[] numArr = new Integer[list.size()];
        int size = list.size();
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i < size) {
            numValueOf.getClass();
            int iIntValue = numValueOf.intValue();
            RowColumnMeasurementHelper rowColumnMeasurementHelper2 = rowColumnMeasurementHelper;
            int i7 = i4 + iIntValue;
            i3 -= iIntValue;
            int i8 = i + 1;
            Measurable measurable2 = (Measurable) CollectionsKt.B(i8, list);
            int i9 = iCeil;
            Integer numValueOf2 = measurable2 != null ? Integer.valueOf(FlowLayoutKt.b(measurable2, jA2, new Function1<Placeable, Unit>() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$breakDownItems$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    int i10 = i + 1;
                    placeableArr[i10] = (Placeable) obj;
                    return Unit.a;
                }
            }) + i9) : null;
            if (i8 >= list.size() || i8 - i5 >= 0) {
                int iMin = Math.min(Math.max(iK, i7), i2);
                numArr[i6] = Integer.valueOf(i8);
                i6++;
                if (numValueOf2 != null) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() - i9);
                } else {
                    numValueOf2 = null;
                }
                iK = iMin;
                i3 = i2;
                i5 = i8;
                i7 = 0;
            } else if (i3 - (numValueOf2 != null ? numValueOf2.intValue() : 0) < 0) {
                int iMin2 = Math.min(Math.max(iK, i7), i2);
                numArr[i6] = Integer.valueOf(i8);
                i6++;
                if (numValueOf2 != null) {
                    numValueOf2 = Integer.valueOf(numValueOf2.intValue() - i9);
                } else {
                    numValueOf2 = null;
                }
                iK = iMin2;
                i3 = i2;
                i5 = i8;
                i7 = 0;
            }
            i = i8;
            iCeil = i9;
            i4 = i7;
            numValueOf = numValueOf2;
            rowColumnMeasurementHelper = rowColumnMeasurementHelper2;
        }
        RowColumnMeasurementHelper rowColumnMeasurementHelper3 = rowColumnMeasurementHelper;
        long jC = OrientationIndependentConstraints.c(OrientationIndependentConstraints.b(iK, 0, 14, jA2), null);
        Integer num = (Integer) ArraysKt.B(0, numArr);
        int iMax = iK;
        int iIntValue2 = 0;
        int i10 = 0;
        int i11 = 0;
        while (num != null) {
            long j2 = jC;
            RowColumnMeasureHelperResult rowColumnMeasureHelperResultB = rowColumnMeasurementHelper3.b(measureScope, j2, iIntValue2, num.intValue());
            i10 += rowColumnMeasureHelperResultB.a;
            iMax = Math.max(iMax, rowColumnMeasureHelperResultB.b);
            mutableVector.c(rowColumnMeasureHelperResultB);
            iIntValue2 = num.intValue();
            i11++;
            num = (Integer) ArraysKt.B(i11, numArr);
            jC = j2;
        }
        Math.max(i10, Constraints.j(jA));
        Math.max(iMax, Constraints.k(jA));
        int i12 = mutableVector.h;
        int[] iArr = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i13] = ((RowColumnMeasureHelperResult) mutableVector.f[i13]).a;
        }
        int[] iArr2 = new int[i12];
        measureScope.b1(0.0f);
        j.x("null horizontalArrangement");
        return null;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return FlowLayoutKt.a(list, null, null, i, intrinsicMeasureScope.b1(0.0f), intrinsicMeasureScope.b1(0.0f));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        int iB1 = intrinsicMeasureScope.b1(0.0f);
        int iB2 = intrinsicMeasureScope.b1(0.0f);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            iArr2[i3] = 0;
        }
        if (list.size() > 0) {
            throw null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += iArr[i5];
        }
        if (size2 == 0) {
            y5.n();
            return 0;
        }
        int iA = iArr2[0];
        IntProgressionIterator it = new IntRange(1, size2 - 1, 1).iterator();
        while (it.h) {
            int i6 = iArr2[it.nextInt()];
            if (iA < i6) {
                iA = i6;
            }
        }
        if (size == 0) {
            y5.n();
            return 0;
        }
        int i7 = iArr[0];
        IntProgressionIterator it2 = new IntRange(1, size - 1, 1).iterator();
        while (it2.h) {
            int i8 = iArr[it2.nextInt()];
            if (i7 < i8) {
                i7 = i8;
            }
        }
        int i9 = i7;
        int i10 = i4;
        while (i9 < i10 && iA != i) {
            i4 = (i9 + i10) / 2;
            iA = FlowLayoutKt.a(list, new FlowLayoutKt$intrinsicCrossAxisSize$1(iArr), new FlowLayoutKt$intrinsicCrossAxisSize$2(iArr2), i4, iB1, iB2);
            if (iA == i) {
                return i4;
            }
            if (iA > i) {
                i9 = i4 + 1;
            } else {
                i10 = i4 - 1;
            }
        }
        return i4;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return FlowLayoutKt.a(list, null, null, i, intrinsicMeasureScope.b1(0.0f), intrinsicMeasureScope.b1(0.0f));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        intrinsicMeasureScope.b1(0.0f);
        if (list.size() <= 0) {
            return 0;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FlowMeasurePolicy) && Dp.a(0.0f, 0.0f) && Dp.a(0.0f, 0.0f);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "FlowMeasurePolicy(orientation=null, horizontalArrangement=null, verticalArrangement=null, mainAxisArrangementSpacing=" + ((Object) Dp.b(0.0f)) + ", crossAxisSize=null, crossAxisAlignment=null, crossAxisArrangementSpacing=" + ((Object) Dp.b(0.0f)) + ", maxItemsInMainAxis=0)";
    }
}
