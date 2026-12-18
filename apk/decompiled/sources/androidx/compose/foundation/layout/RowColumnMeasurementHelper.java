package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurementHelper;", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RowColumnMeasurementHelper {
    public final LayoutOrientation a;
    public final Arrangement.Horizontal b;
    public final Arrangement.Vertical c;
    public final float d;
    public final SizeMode e;
    public final CrossAxisAlignment f;
    public final List g;
    public final Placeable[] h;
    public final RowColumnParentData[] i;

    public RowColumnMeasurementHelper(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, List list, Placeable[] placeableArr) {
        this.a = layoutOrientation;
        this.b = horizontal;
        this.c = vertical;
        this.d = f;
        this.e = sizeMode;
        this.f = crossAxisAlignment;
        this.g = list;
        this.h = placeableArr;
        int size = list.size();
        RowColumnParentData[] rowColumnParentDataArr = new RowColumnParentData[size];
        for (int i = 0; i < size; i++) {
            rowColumnParentDataArr[i] = RowColumnImplKt.b((IntrinsicMeasurable) this.g.get(i));
        }
        this.i = rowColumnParentDataArr;
    }

    public final int a(Placeable placeable) {
        return this.a == LayoutOrientation.f ? placeable.g : placeable.f;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b4  */
    public final RowColumnMeasureHelperResult b(MeasureScope measureScope, long j, int i, int i2) {
        LayoutOrientation layoutOrientation;
        boolean z;
        List list;
        int i3;
        RowColumnParentData[] rowColumnParentDataArr;
        Placeable[] placeableArr;
        int iE;
        float f;
        boolean z2;
        int iMax;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        LayoutOrientation layoutOrientation2 = this.a;
        long jA = OrientationIndependentConstraints.a(j, layoutOrientation2);
        long jB1 = measureScope.b1(this.d);
        int i7 = i2 - i;
        int i8 = i;
        int iMin = 0;
        int iMax2 = 0;
        boolean z3 = false;
        int i9 = 0;
        float f2 = 0.0f;
        long j2 = 0;
        while (true) {
            layoutOrientation = LayoutOrientation.f;
            z = z3;
            list = this.g;
            i3 = i9;
            rowColumnParentDataArr = this.i;
            placeableArr = this.h;
            if (i8 >= i2) {
                break;
            }
            Measurable measurable = (Measurable) list.get(i8);
            int i10 = i8;
            RowColumnParentData rowColumnParentData = rowColumnParentDataArr[i10];
            float fC = RowColumnImplKt.c(rowColumnParentData);
            if (fC > 0.0f) {
                f2 += fC;
                i9 = i3 + 1;
                z3 = z;
            } else {
                int i11 = Constraints.i(jA);
                Placeable placeableV = placeableArr[i10];
                if (placeableV == null) {
                    if (i11 == Integer.MAX_VALUE) {
                        i6 = Integer.MAX_VALUE;
                    } else {
                        long j3 = ((long) i11) - j2;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        i6 = (int) j3;
                    }
                    placeableV = measurable.v(OrientationIndependentConstraints.c(OrientationIndependentConstraints.b(0, i6, 8, jA), layoutOrientation2));
                } else {
                    f2 = f2;
                }
                Placeable placeable = placeableV;
                int i12 = (int) jB1;
                long j4 = (((long) i11) - j2) - ((long) (layoutOrientation2 == layoutOrientation ? placeable.f : placeable.g));
                if (j4 < 0) {
                    j4 = 0;
                }
                iMin = Math.min(i12, (int) j4);
                j2 += (long) ((layoutOrientation2 == layoutOrientation ? placeable.f : placeable.g) + iMin);
                iMax2 = Math.max(iMax2, a(placeable));
                if (z) {
                    z3 = true;
                } else {
                    CrossAxisAlignment crossAxisAlignment = rowColumnParentData != null ? rowColumnParentData.c : null;
                    if (crossAxisAlignment != null ? crossAxisAlignment instanceof CrossAxisAlignment.AlignmentLineCrossAxisAlignment : false) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                placeableArr[i10] = placeable;
                i9 = i3;
                f2 = f2;
            }
            i8 = i10 + 1;
            jA = jA;
        }
        long j5 = jA;
        float f3 = f2;
        if (i3 == 0) {
            j2 -= (long) iMin;
            iE = 0;
        } else {
            long j6 = jB1 * ((long) (i3 - 1));
            long jK = (((long) ((f3 <= 0.0f || Constraints.i(j5) == Integer.MAX_VALUE) ? Constraints.k(j5) : Constraints.i(j5))) - j2) - j6;
            if (jK < 0) {
                jK = 0;
            }
            float f4 = f3 > 0.0f ? jK / f3 : 0.0f;
            IntProgressionIterator it = RangesKt.i(i, i2).iterator();
            int iB = 0;
            while (it.h) {
                iB += MathKt.b(RowColumnImplKt.c(rowColumnParentDataArr[it.nextInt()]) * f4);
            }
            int i13 = iMax2;
            long j7 = jK - ((long) iB);
            int i14 = i;
            int i15 = 0;
            while (i14 < i2) {
                if (placeableArr[i14] == null) {
                    Measurable measurable2 = (Measurable) list.get(i14);
                    RowColumnParentData rowColumnParentData2 = rowColumnParentDataArr[i14];
                    float fC2 = RowColumnImplKt.c(rowColumnParentData2);
                    if (fC2 <= 0.0f) {
                        j.m("All weights <= 0 should have placeables");
                        return null;
                    }
                    f = f4;
                    int iSignum = Long.signum(j7);
                    long j8 = j7 - ((long) iSignum);
                    int iMax3 = Math.max(0, MathKt.b(f * fC2) + iSignum);
                    Placeable placeableV2 = measurable2.v(OrientationIndependentConstraints.c(ConstraintsKt.a((!(rowColumnParentData2 != null ? rowColumnParentData2.b : true) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, 0, Constraints.h(j5)), layoutOrientation2));
                    int i16 = (layoutOrientation2 == layoutOrientation ? placeableV2.f : placeableV2.g) + i15;
                    int iMax4 = Math.max(i13, a(placeableV2));
                    if (z) {
                        z2 = true;
                    } else {
                        CrossAxisAlignment crossAxisAlignment2 = rowColumnParentData2 != null ? rowColumnParentData2.c : null;
                        if (crossAxisAlignment2 != null ? crossAxisAlignment2 instanceof CrossAxisAlignment.AlignmentLineCrossAxisAlignment : false) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    placeableArr[i14] = placeableV2;
                    z = z2;
                    j7 = j8;
                    i13 = iMax4;
                    i15 = i16;
                } else {
                    f = f4;
                }
                i14++;
                f4 = f;
                j6 = j6;
            }
            iE = (int) RangesKt.e(((long) i15) + j6, 0L, ((long) Constraints.i(j5)) - j2);
            iMax2 = i13;
        }
        if (z) {
            int iMax5 = 0;
            iMax = 0;
            for (int i17 = i; i17 < i2; i17++) {
                Placeable placeable2 = placeableArr[i17];
                placeable2.getClass();
                RowColumnParentData rowColumnParentData3 = rowColumnParentDataArr[i17];
                CrossAxisAlignment crossAxisAlignment3 = rowColumnParentData3 != null ? rowColumnParentData3.c : null;
                Integer numB = crossAxisAlignment3 != null ? crossAxisAlignment3.b(placeable2) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = 0;
                    }
                    iMax5 = Math.max(iMax5, iIntValue);
                    int iA = a(placeable2);
                    int iIntValue2 = numB.intValue();
                    if (iIntValue2 == Integer.MIN_VALUE) {
                        iIntValue2 = a(placeable2);
                    }
                    iMax = Math.max(iMax, iA - iIntValue2);
                }
            }
            i4 = iMax5;
        } else {
            iMax = 0;
            i4 = 0;
        }
        long j9 = j2 + ((long) iE);
        int iMax6 = Math.max((int) (j9 < 0 ? 0L : j9), Constraints.k(j5));
        int iMax7 = (Constraints.h(j5) == Integer.MAX_VALUE || this.e != SizeMode.g) ? Math.max(iMax2, Math.max(Constraints.j(j5), iMax + i4)) : Constraints.h(j5);
        int[] iArr2 = new int[i7];
        for (int i18 = 0; i18 < i7; i18++) {
            iArr2[i18] = 0;
        }
        int[] iArr3 = new int[i7];
        for (int i19 = 0; i19 < i7; i19++) {
            Placeable placeable3 = placeableArr[i19 + i];
            placeable3.getClass();
            iArr3[i19] = layoutOrientation2 == layoutOrientation ? placeable3.f : placeable3.g;
        }
        if (layoutOrientation2 == LayoutOrientation.g) {
            Arrangement.Vertical vertical = this.c;
            if (vertical == null) {
                j.x("null verticalArrangement in Column");
                return null;
            }
            vertical.b(measureScope, iMax6, iArr3, iArr2);
            i5 = iMax6;
            iArr = iArr2;
        } else {
            Arrangement.Horizontal horizontal = this.b;
            if (horizontal == null) {
                j.x("null horizontalArrangement in Row");
                return null;
            }
            iArr = iArr2;
            i5 = iMax6;
            horizontal.c(measureScope, i5, iArr3, measureScope.getF(), iArr);
        }
        return new RowColumnMeasureHelperResult(iMax7, i5, i, i2, i4, iArr);
    }
}
