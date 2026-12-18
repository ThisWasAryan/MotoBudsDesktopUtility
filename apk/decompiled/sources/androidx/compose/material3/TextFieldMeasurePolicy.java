package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class TextFieldMeasurePolicy implements MeasurePolicy {
    public final boolean a;
    public final float b;
    public final PaddingValues c;

    public TextFieldMeasurePolicy(boolean z, float f, PaddingValues paddingValues) {
        this.a = z;
        this.b = f;
        this.c = paddingValues;
    }

    public static int g(List list, int i, Function2 function2) {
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
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj4), "Prefix")) {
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
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj5), "Suffix")) {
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
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj6), "Leading")) {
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
                int i9 = iIntValue4 + iIntValue5;
                return Math.max(Math.max(iIntValue + i9, Math.max((intrinsicMeasurable6 != null ? ((Number) function2.invoke(intrinsicMeasurable6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, Constraints.k(TextFieldImplKt.a));
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r18v5, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.ui.layout.Placeable] */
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
        int i2;
        Object obj7;
        List list2 = list;
        PaddingValues paddingValues = this.c;
        final int iB1 = measureScope.b1(paddingValues.getB());
        int iB2 = measureScope.b1(paddingValues.getD());
        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i3);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj), "Leading")) {
                break;
            }
            i3++;
        }
        Measurable measurable = (Measurable) obj;
        final Placeable placeableV = measurable != null ? measurable.v(jB) : null;
        float f = TextFieldImplKt.b;
        int i4 = placeableV != null ? placeableV.f : 0;
        int iMax = Math.max(0, placeableV != null ? placeableV.g : 0);
        int size2 = list2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                measureResult = null;
                obj2 = null;
                break;
            }
            obj2 = list2.get(i5);
            measureResult = null;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj2), "Trailing")) {
                break;
            }
            i5++;
        }
        Measurable measurable2 = (Measurable) obj2;
        ?? V = measurable2 != null ? measurable2.v(ConstraintsKt.i(-i4, 0, 2, jB)) : measureResult;
        int i6 = i4 + (V != 0 ? V.f : 0);
        int iMax2 = Math.max(iMax, V != 0 ? V.g : 0);
        int size3 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = measureResult;
                break;
            }
            obj3 = list2.get(i7);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj3), "Prefix")) {
                break;
            }
            i7++;
        }
        Measurable measurable3 = (Measurable) obj3;
        ?? V2 = measurable3 != null ? measurable3.v(ConstraintsKt.i(-i6, 0, 2, jB)) : measureResult;
        int i8 = (V2 != 0 ? V2.f : 0) + i6;
        int iMax3 = Math.max(iMax2, V2 != 0 ? V2.g : 0);
        int size4 = list2.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size4) {
                obj4 = measureResult;
                break;
            }
            obj4 = list2.get(i9);
            int i10 = size4;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj4), "Suffix")) {
                break;
            }
            i9++;
            size4 = i10;
        }
        Measurable measurable4 = (Measurable) obj4;
        ?? V3 = measurable4 != null ? measurable4.v(ConstraintsKt.i(-i8, 0, 2, jB)) : measureResult;
        int i11 = i8 + (V3 != 0 ? V3.f : 0);
        int iMax4 = Math.max(iMax3, V3 != 0 ? V3.g : 0);
        int i12 = -i11;
        long jH = ConstraintsKt.h(i12, -iB2, jB);
        int size5 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size5) {
                i = iB2;
                obj5 = measureResult;
                break;
            }
            obj5 = list2.get(i13);
            i = iB2;
            int i14 = size5;
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj5), "Label")) {
                break;
            }
            i13++;
            size5 = i14;
            iB2 = i;
        }
        Measurable measurable5 = (Measurable) obj5;
        ?? V4 = measurable5 != null ? measurable5.v(jH) : measureResult;
        int size6 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size6) {
                obj6 = measureResult;
                break;
            }
            obj6 = list2.get(i15);
            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj6), "Supporting")) {
                break;
            }
            i15++;
        }
        Measurable measurable6 = (Measurable) obj6;
        int iN = measurable6 != null ? measurable6.N(Constraints.k(j)) : 0;
        int i16 = iB1 + (V4 != 0 ? V4.g : 0);
        long jH2 = ConstraintsKt.h(i12, ((-i16) - i) - iN, Constraints.b(j, 0, 0, 0, 0, 11));
        int size7 = list2.size();
        int i17 = 0;
        ?? r1 = V4;
        ?? r8 = V3;
        while (i17 < size7) {
            Measurable measurable7 = (Measurable) list2.get(i17);
            int i18 = size7;
            int i19 = i17;
            if (Intrinsics.a(LayoutIdKt.a(measurable7), "TextField")) {
                Placeable placeableV2 = measurable7.v(jH2);
                long jB2 = Constraints.b(jH2, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size8) {
                        i2 = i16;
                        obj7 = measureResult;
                        break;
                    }
                    obj7 = list2.get(i20);
                    int i21 = size8;
                    i2 = i16;
                    if (Intrinsics.a(LayoutIdKt.a((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i20++;
                    size8 = i21;
                    i16 = i2;
                }
                Measurable measurable8 = (Measurable) obj7;
                ?? V5 = measurable8 != null ? measurable8.v(jB2) : measureResult;
                int iMax5 = Math.max(iMax4, Math.max(placeableV2.g, V5 != 0 ? V5.g : 0) + i2 + i);
                int i22 = placeableV != null ? placeableV.f : 0;
                int i23 = V != 0 ? V.f : 0;
                int i24 = (V2 != 0 ? V2.f : 0) + (r8 != 0 ? r8.f : 0);
                final int iMax6 = Math.max(Math.max(placeableV2.f + i24, Math.max((V5 != 0 ? V5.f : 0) + i24, r1 != 0 ? r1.f : 0)) + i22 + i23, Constraints.k(j));
                final ?? V6 = measurable6 != null ? measurable6.v(Constraints.b(ConstraintsKt.i(0, -iMax5, 1, jB), 0, iMax6, 0, 0, 9)) : measureResult;
                int i25 = V6 != 0 ? V6.g : 0;
                int iB = TextFieldKt.b(placeableV2.g, r1 != 0 ? r1.g : 0, placeableV != null ? placeableV.g : 0, V != 0 ? V.g : 0, V2 != 0 ? V2.g : 0, r8 != 0 ? r8.g : 0, V5 != 0 ? V5.g : 0, V6 != 0 ? V6.g : 0, this.b, j, measureScope.getG(), this.c);
                int i26 = iB - i25;
                int size9 = list2.size();
                int i27 = 0;
                ?? r2 = r1;
                ?? r3 = V2;
                ?? r9 = r8;
                while (i27 < size9) {
                    Measurable measurable9 = (Measurable) list2.get(i27);
                    final ?? r18 = r2;
                    if (Intrinsics.a(LayoutIdKt.a(measurable9), "Container")) {
                        final Placeable placeableV3 = measurable9.v(ConstraintsKt.a(iMax6 != Integer.MAX_VALUE ? iMax6 : 0, iMax6, i26 != Integer.MAX_VALUE ? i26 : 0, i26));
                        final ?? r5 = V5;
                        final ?? r4 = r9;
                        final ?? r10 = r3;
                        final ?? r7 = V;
                        final Placeable placeable = placeableV2;
                        final int i28 = iB;
                        return measureScope.V(iMax6, i28, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj8) {
                                boolean z;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj8;
                                TextFieldMeasurePolicy textFieldMeasurePolicy = this;
                                boolean z2 = textFieldMeasurePolicy.a;
                                BiasAlignment.Vertical vertical = Alignment.Companion.i;
                                MeasureScope measureScope2 = measureScope;
                                Placeable placeable2 = V6;
                                Placeable placeable3 = r4;
                                Placeable placeable4 = r10;
                                Placeable placeable5 = r7;
                                Placeable placeable6 = placeableV;
                                Placeable placeable7 = r5;
                                int i29 = i28;
                                Placeable placeable8 = r18;
                                int i30 = iMax6;
                                Placeable placeable9 = placeable;
                                Placeable placeable10 = placeableV3;
                                if (placeable8 != null) {
                                    int i31 = placeable8.g;
                                    int i32 = iB1;
                                    int i33 = i31 + i32;
                                    float f2 = textFieldMeasurePolicy.b;
                                    float g = measureScope2.getG();
                                    Placeable.PlacementScope.f(placementScope, placeable10, IntOffset.b);
                                    float f3 = TextFieldImplKt.b;
                                    int i34 = i29 - (placeable2 != null ? placeable2.g : 0);
                                    if (placeable6 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable6, 0, vertical.a(placeable6.g, i34));
                                    }
                                    if (placeable5 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable5, i30 - placeable5.f, vertical.a(placeable5.g, i34));
                                    }
                                    int iA = z2 ? vertical.a(placeable8.g, i34) : MathKt.b(TextFieldImplKt.b * g);
                                    Placeable.PlacementScope.g(placementScope, placeable8, placeable6 != null ? placeable6.f : 0, iA - MathKt.b((iA - i32) * f2));
                                    if (placeable4 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable4, placeable6 != null ? placeable6.f : 0, i33);
                                    }
                                    if (placeable3 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable3, (i30 - (placeable5 != null ? placeable5.f : 0)) - placeable3.f, i33);
                                    }
                                    int i35 = (placeable6 != null ? placeable6.f : 0) + (placeable4 != null ? placeable4.f : 0);
                                    Placeable.PlacementScope.g(placementScope, placeable9, i35, i33);
                                    if (placeable7 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable7, i35, i33);
                                    }
                                    if (placeable2 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable2, 0, i34);
                                    }
                                } else {
                                    float g2 = measureScope2.getG();
                                    PaddingValues paddingValues2 = textFieldMeasurePolicy.c;
                                    Placeable.PlacementScope.f(placementScope, placeable10, IntOffset.b);
                                    float f4 = TextFieldImplKt.b;
                                    int i36 = i29 - (placeable2 != null ? placeable2.g : 0);
                                    int iB3 = MathKt.b(paddingValues2.getB() * g2);
                                    if (placeable6 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable6, 0, vertical.a(placeable6.g, i36));
                                    }
                                    if (placeable5 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable5, i30 - placeable5.f, vertical.a(placeable5.g, i36));
                                    }
                                    if (placeable4 != null) {
                                        z = z2;
                                        Placeable.PlacementScope.g(placementScope, placeable4, placeable6 != null ? placeable6.f : 0, TextFieldKt.c(z, i36, iB3, placeable4));
                                    } else {
                                        z = z2;
                                    }
                                    if (placeable3 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable3, (i30 - (placeable5 != null ? placeable5.f : 0)) - placeable3.f, TextFieldKt.c(z, i36, iB3, placeable3));
                                    }
                                    int i37 = (placeable6 != null ? placeable6.f : 0) + (placeable4 != null ? placeable4.f : 0);
                                    Placeable.PlacementScope.g(placementScope, placeable9, i37, TextFieldKt.c(z, i36, iB3, placeable9));
                                    if (placeable7 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable7, i37, TextFieldKt.c(z, i36, iB3, placeable7));
                                    }
                                    if (placeable2 != null) {
                                        Placeable.PlacementScope.g(placementScope, placeable2, 0, i36);
                                    }
                                }
                                return Unit.a;
                            }
                        });
                    }
                    i27++;
                    list2 = list;
                    r3 = r3;
                    r9 = r9;
                    iB = iB;
                    placeableV2 = placeableV2;
                    r2 = r18;
                }
                j.z("Collection contains no element matching the predicate.");
                return measureResult;
            }
            i17 = i19 + 1;
            list2 = list;
            size7 = i18;
            jH2 = jH2;
            r8 = r8;
            r1 = r1;
        }
        j.z("Collection contains no element matching the predicate.");
        return measureResult;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return g(list, i, TextFieldMeasurePolicy$maxIntrinsicWidth$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return f(intrinsicMeasureScope, list, i, TextFieldMeasurePolicy$minIntrinsicHeight$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return g(list, i, TextFieldMeasurePolicy$minIntrinsicWidth$1.g);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int e(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return f(intrinsicMeasureScope, list, i, TextFieldMeasurePolicy$maxIntrinsicHeight$1.g);
    }

    public final int f(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int iU;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i2;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj), "Leading")) {
                break;
            }
            i5++;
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
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj2), "Trailing")) {
                break;
            }
            i6++;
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
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (IntrinsicMeasurable) obj3;
        int iIntValue3 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iU))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
        if (intrinsicMeasurable3 != null) {
            int iIntValue4 = ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iU))).intValue();
            int iU3 = intrinsicMeasurable3.u(Integer.MAX_VALUE);
            if (iU != Integer.MAX_VALUE) {
                iU -= iU3;
            }
            i2 = iIntValue4;
        } else {
            i2 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                i3 = 0;
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            i3 = 0;
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
        if (intrinsicMeasurable4 != null) {
            int iIntValue5 = ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(iU))).intValue();
            int iU4 = intrinsicMeasurable4.u(Integer.MAX_VALUE);
            if (iU != Integer.MAX_VALUE) {
                iU -= iU4;
            }
            i4 = iIntValue5;
        } else {
            i4 = i3;
        }
        int size6 = list.size();
        for (int i10 = i3; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iU))).intValue();
                int size7 = list.size();
                int i11 = i3;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (IntrinsicMeasurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iU))).intValue() : i3;
                int size8 = list.size();
                int i12 = i3;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i12);
                    if (Intrinsics.a(TextFieldImplKt.d((IntrinsicMeasurable) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i12++;
                }
                Object obj12 = (IntrinsicMeasurable) obj7;
                return TextFieldKt.b(iIntValue6, iIntValue3, iIntValue, iIntValue2, i2, i4, iIntValue7, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i))).intValue() : i3, this.b, TextFieldImplKt.a, intrinsicMeasureScope.getG(), this.c);
            }
        }
        j.z("Collection contains no element matching the predicate.");
        return i3;
    }
}
