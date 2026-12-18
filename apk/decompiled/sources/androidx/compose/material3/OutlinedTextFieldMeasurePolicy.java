package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    public final Function1 a;
    public final boolean b;
    public final float c;
    public final PaddingValues d;

    public OutlinedTextFieldMeasurePolicy(Function1 function1, boolean z, float f, PaddingValues paddingValues) {
        this.a = function1;
        this.b = z;
        this.c = f;
        this.d = paddingValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r11v29, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r4v14, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v14, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r9v23 */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
        Object obj;
        MeasureResult measureResult;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        Object obj5;
        Object obj6;
        Object obj7;
        final OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        List list2 = list;
        PaddingValues paddingValues = outlinedTextFieldMeasurePolicy.d;
        int iB1 = measureScope.b1(paddingValues.getD());
        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i2);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj), "Leading")) {
                break;
            }
            i2++;
        }
        Measurable measurable = (Measurable) obj;
        Placeable placeableV = measurable != null ? measurable.v(jB) : null;
        float f = TextFieldImplKt.b;
        int i3 = placeableV != null ? placeableV.f : 0;
        int iMax = Math.max(0, placeableV != null ? placeableV.g : 0);
        int size2 = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                measureResult = null;
                obj2 = null;
                break;
            }
            obj2 = list2.get(i4);
            measureResult = null;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        Measurable measurable2 = (Measurable) obj2;
        ?? V = measurable2 != null ? measurable2.v(ConstraintsKt.i(-i3, 0, 2, jB)) : measureResult;
        int i5 = i3 + (V != 0 ? V.f : 0);
        int iMax2 = Math.max(iMax, V != 0 ? V.g : 0);
        int size3 = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj3 = measureResult;
                break;
            }
            obj3 = list2.get(i6);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj3), "Prefix")) {
                break;
            }
            i6++;
        }
        Measurable measurable3 = (Measurable) obj3;
        ?? V2 = measurable3 != null ? measurable3.v(ConstraintsKt.i(-i5, 0, 2, jB)) : measureResult;
        int i7 = i5 + (V2 != 0 ? V2.f : 0);
        int iMax3 = Math.max(iMax2, V2 != 0 ? V2.g : 0);
        int size4 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = measureResult;
                break;
            }
            obj4 = list2.get(i8);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj4), "Suffix")) {
                break;
            }
            i8++;
        }
        Measurable measurable4 = (Measurable) obj4;
        ?? V3 = measurable4 != null ? measurable4.v(ConstraintsKt.i(-i7, 0, 2, jB)) : measureResult;
        int i9 = i7 + (V3 != 0 ? V3.f : 0);
        int iMax4 = Math.max(iMax3, V3 != 0 ? V3.g : 0);
        int iB2 = measureScope.b1(paddingValues.c(measureScope.getF())) + measureScope.b1(paddingValues.b(measureScope.getF()));
        int i10 = -i9;
        int iB = MathHelpersKt.b(outlinedTextFieldMeasurePolicy.c, i10 - iB2, -iB2);
        int i11 = -iB1;
        long jH = ConstraintsKt.h(iB, i11, jB);
        int size5 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size5) {
                i = iB1;
                obj5 = measureResult;
                break;
            }
            obj5 = list2.get(i12);
            int i13 = i12;
            i = iB1;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj5), "Label")) {
                break;
            }
            i12 = i13 + 1;
            iB1 = i;
        }
        Measurable measurable5 = (Measurable) obj5;
        ?? V4 = measurable5 != null ? measurable5.v(jH) : measureResult;
        if (V4 != 0) {
            outlinedTextFieldMeasurePolicy.a.i(new Size(SizeKt.a(V4.f, V4.g)));
        }
        int size6 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size6) {
                obj6 = measureResult;
                break;
            }
            obj6 = list2.get(i14);
            int i15 = size6;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj6), "Supporting")) {
                break;
            }
            i14++;
            size6 = i15;
        }
        Measurable measurable6 = (Measurable) obj6;
        int iN = measurable6 != null ? measurable6.N(Constraints.k(j)) : 0;
        int iMax5 = Math.max((V4 != 0 ? V4.g : 0) / 2, measureScope.b1(paddingValues.getB()));
        long jB2 = Constraints.b(ConstraintsKt.h(i10, (i11 - iMax5) - iN, j), 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i16 = 0;
        while (i16 < size7) {
            int i17 = i16;
            Measurable measurable7 = (Measurable) list2.get(i16);
            if (Intrinsics.a(LayoutIdKt.a(measurable7), "TextField")) {
                Placeable placeableV2 = measurable7.v(jB2);
                long jB3 = Constraints.b(jB2, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size8) {
                        obj7 = measureResult;
                        break;
                    }
                    obj7 = list2.get(i18);
                    int i19 = size8;
                    int i20 = i18;
                    if (Intrinsics.a(LayoutIdKt.a((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i18 = i20 + 1;
                    size8 = i19;
                }
                Measurable measurable8 = (Measurable) obj7;
                final ?? V5 = measurable8 != null ? measurable8.v(jB3) : measureResult;
                int iMax6 = Math.max(iMax4, Math.max(placeableV2.g, V5 != 0 ? V5.g : 0) + iMax5 + i);
                Placeable placeable = placeableV;
                int iD = OutlinedTextFieldKt.d(placeableV != null ? placeable.f : 0, V != 0 ? V.f : 0, V2 != 0 ? V2.f : 0, V3 != 0 ? V3.f : 0, placeableV2.f, V4 != 0 ? V4.f : 0, V5 != 0 ? V5.f : 0, outlinedTextFieldMeasurePolicy.c, j, measureScope.getG(), outlinedTextFieldMeasurePolicy.d);
                int i21 = 0;
                int i22 = iD;
                ?? V6 = measurable6 != null ? measurable6.v(Constraints.b(ConstraintsKt.i(0, -iMax6, 1, jB), 0, iD, 0, 0, 9)) : measureResult;
                int i23 = V6 != 0 ? V6.g : 0;
                if (placeable != null) {
                    i21 = placeable.g;
                }
                ?? r29 = V4;
                final int iC = OutlinedTextFieldKt.c(i21, V != 0 ? V.g : i21, V2 != 0 ? V2.g : i21, V3 != 0 ? V3.g : i21, placeableV2.g, V4 != 0 ? V4.g : i21, V5 != 0 ? V5.g : i21, V6 != 0 ? V6.g : i21, outlinedTextFieldMeasurePolicy.c, j, measureScope.getG(), outlinedTextFieldMeasurePolicy.d);
                int i24 = iC - i23;
                int size9 = list2.size();
                int i25 = i21;
                ?? r2 = V6;
                while (i25 < size9) {
                    Measurable measurable9 = (Measurable) list2.get(i25);
                    if (Intrinsics.a(LayoutIdKt.a(measurable9), "Container")) {
                        final Placeable placeableV3 = measurable9.v(ConstraintsKt.a(i22 != Integer.MAX_VALUE ? i22 : i21, i22, i24 != Integer.MAX_VALUE ? i24 : 0, i24));
                        final ?? r4 = V;
                        final Placeable placeable2 = placeableV2;
                        final ?? r11 = r2;
                        final int i26 = i22;
                        final ?? r6 = V3;
                        final ?? r5 = V2;
                        final Placeable placeable3 = placeable;
                        final ?? r8 = r29;
                        return measureScope.V(i26, iC, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj8) {
                                float f2;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj8;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy2 = outlinedTextFieldMeasurePolicy;
                                float f3 = outlinedTextFieldMeasurePolicy2.c;
                                boolean z = outlinedTextFieldMeasurePolicy2.b;
                                MeasureScope measureScope2 = measureScope;
                                float g = measureScope2.getG();
                                LayoutDirection f4 = measureScope2.getF();
                                PaddingValues paddingValues2 = outlinedTextFieldMeasurePolicy2.d;
                                Placeable.PlacementScope.f(placementScope, placeableV3, IntOffset.b);
                                float f5 = TextFieldImplKt.b;
                                Placeable placeable4 = r11;
                                int i27 = iC - (placeable4 != null ? placeable4.g : 0);
                                int iB3 = MathKt.b(paddingValues2.getB() * g);
                                int iB4 = MathKt.b(PaddingKt.d(paddingValues2, f4) * g);
                                float f6 = TextFieldImplKt.c * g;
                                Placeable placeable5 = placeable3;
                                BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                if (placeable5 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable5, 0, vertical.a(placeable5.g, i27));
                                }
                                int i28 = i26;
                                Placeable placeable6 = r4;
                                if (placeable6 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable6, i28 - placeable6.f, vertical.a(placeable6.g, i27));
                                }
                                Placeable placeable7 = r8;
                                if (placeable7 != null) {
                                    int iB5 = MathHelpersKt.b(f3, z ? vertical.a(placeable7.g, i27) : iB3, -(placeable7.g / 2));
                                    if (placeable5 == null) {
                                        f2 = 0.0f;
                                    } else {
                                        f2 = (1.0f - f3) * (placeable5.f - f6);
                                    }
                                    Placeable.PlacementScope.g(placementScope, placeable7, MathKt.b(f2) + iB4, iB5);
                                }
                                Placeable placeable8 = r5;
                                if (placeable8 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable8, placeable5 != null ? placeable5.f : 0, OutlinedTextFieldKt.e(z, i27, iB3, placeable7, placeable8));
                                }
                                Placeable placeable9 = r6;
                                if (placeable9 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable9, (i28 - (placeable6 != null ? placeable6.f : 0)) - placeable9.f, OutlinedTextFieldKt.e(z, i27, iB3, placeable7, placeable9));
                                }
                                int i29 = (placeable5 != null ? placeable5.f : 0) + (placeable8 != null ? placeable8.f : 0);
                                Placeable placeable10 = placeable2;
                                Placeable.PlacementScope.g(placementScope, placeable10, i29, OutlinedTextFieldKt.e(z, i27, iB3, placeable7, placeable10));
                                Placeable placeable11 = V5;
                                if (placeable11 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable11, i29, OutlinedTextFieldKt.e(z, i27, iB3, placeable7, placeable11));
                                }
                                if (placeable4 != null) {
                                    Placeable.PlacementScope.g(placementScope, placeable4, 0, i27);
                                }
                                return Unit.a;
                            }
                        });
                    }
                    i25++;
                    i22 = i22;
                    r2 = r2;
                    placeableV2 = placeableV2;
                    r29 = r29;
                    placeable = placeable;
                    outlinedTextFieldMeasurePolicy = this;
                    list2 = list;
                }
                j.z("Collection contains no element matching the predicate.");
                return measureResult;
            }
            i16 = i17 + 1;
            outlinedTextFieldMeasurePolicy = this;
            list2 = list;
            jB2 = jB2;
        }
        j.z("Collection contains no element matching the predicate.");
        return measureResult;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return g(intrinsicMeasureScope, list, i, OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return f(intrinsicMeasureScope, list, i, OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return g(intrinsicMeasureScope, list, i, OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return f(intrinsicMeasureScope, list, i, OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1.g);
    }

    public final int f(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int iU;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        int i2;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj), "Leading")) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        if (intrinsicMeasurable != null) {
            iU = i == Integer.MAX_VALUE ? i : i - intrinsicMeasurable.u(Integer.MAX_VALUE);
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
        } else {
            iU = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i5);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj2), "Trailing")) {
                break;
            }
            i5++;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj2;
        if (intrinsicMeasurable2 != null) {
            int iU2 = intrinsicMeasurable2.u(Integer.MAX_VALUE);
            if (iU != Integer.MAX_VALUE) {
                iU -= iU2;
            }
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i6);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj3), "Label")) {
                break;
            }
            i6++;
        }
        Object obj8 = (IntrinsicMeasurable) obj3;
        int iIntValue4 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(MathHelpersKt.b(this.c, iU, i)))).intValue() : 0;
        int size4 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i7);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj4), "Prefix")) {
                break;
            }
            i7++;
        }
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
        if (intrinsicMeasurable3 != null) {
            iIntValue3 = ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iU))).intValue();
            int iU3 = intrinsicMeasurable3.u(Integer.MAX_VALUE);
            if (iU != Integer.MAX_VALUE) {
                iU -= iU3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size5) {
                i2 = 0;
                obj5 = null;
                break;
            }
            obj5 = list.get(i8);
            i2 = 0;
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj5), "Suffix")) {
                break;
            }
            i8++;
        }
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
        if (intrinsicMeasurable4 != null) {
            int iIntValue5 = ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(iU))).intValue();
            int iU4 = intrinsicMeasurable4.u(Integer.MAX_VALUE);
            if (iU != Integer.MAX_VALUE) {
                iU -= iU4;
            }
            i3 = iIntValue5;
        } else {
            i3 = i2;
        }
        int size6 = list.size();
        for (int i9 = i2; i9 < size6; i9++) {
            Object obj9 = list.get(i9);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iU))).intValue();
                int size7 = list.size();
                int i10 = i2;
                while (true) {
                    if (i10 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i10);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj6), "Hint")) {
                        break;
                    }
                    i10++;
                }
                Object obj10 = (IntrinsicMeasurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iU))).intValue() : i2;
                int size8 = list.size();
                int i11 = i2;
                while (true) {
                    if (i11 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i11);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i11++;
                }
                Object obj12 = (IntrinsicMeasurable) obj7;
                return OutlinedTextFieldKt.c(iIntValue, iIntValue2, iIntValue3, i3, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i))).intValue() : i2, this.c, TextFieldImplKt.a, intrinsicMeasureScope.getG(), this.d);
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return i2;
    }

    public final int g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj2;
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj3;
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) obj6;
                int iIntValue6 = intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable6 = (IntrinsicMeasurable) obj;
                return OutlinedTextFieldKt.d(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, intrinsicMeasurable6 != null ? ((Number) function2.invoke(intrinsicMeasurable6, Integer.valueOf(i))).intValue() : 0, this.c, TextFieldImplKt.a, intrinsicMeasureScope.getG(), this.d);
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return 0;
    }
}
