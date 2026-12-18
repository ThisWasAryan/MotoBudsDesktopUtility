package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ScaffoldKt {
    public static final ParcelableSnapshotMutableState a = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
    public static final StaticProvidableCompositionLocal b = new StaticProvidableCompositionLocal(ScaffoldKt$LocalFabPlacement$1.g);
    public static final float c = 16.0f;

    public static final void a(final int i, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl, final Function2 function3, final Function2 function4, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2) {
        int i3;
        ComposableLambdaImpl composableLambdaImpl3;
        WindowInsets windowInsets2;
        final ComposableLambdaImpl composableLambdaImpl4;
        ComposerImpl composerImplO = composer.o(1307205667);
        if ((i2 & 6) == 0) {
            i3 = (composerImplO.h(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            composableLambdaImpl3 = composableLambdaImpl;
            i3 |= composerImplO.k(composableLambdaImpl3) ? 256 : 128;
        } else {
            composableLambdaImpl3 = composableLambdaImpl;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImplO.k(function3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImplO.k(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            windowInsets2 = windowInsets;
            i3 |= composerImplO.I(windowInsets2) ? 131072 : 65536;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((1572864 & i2) == 0) {
            composableLambdaImpl4 = composableLambdaImpl2;
            i3 |= composerImplO.k(composableLambdaImpl4) ? 1048576 : 524288;
        } else {
            composableLambdaImpl4 = composableLambdaImpl2;
        }
        if ((i3 & 599187) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(1646578117);
            boolean z = ((i3 & 896) == 256) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576);
            Object objF = composerImplO.f();
            if (z || objF == Composer.Companion.a) {
                final ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl3;
                final WindowInsets windowInsets3 = windowInsets2;
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function5 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        final SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                        long j = ((Constraints) obj2).a;
                        final int i4 = Constraints.i(j);
                        final int iH = Constraints.h(j);
                        final long jB = Constraints.b(j, 0, 0, 0, 0, 10);
                        final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl4;
                        final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl5;
                        final Function2 function6 = function2;
                        final Function2 function7 = function3;
                        final Function2 function8 = function4;
                        final int i5 = i;
                        final WindowInsets windowInsets4 = windowInsets3;
                        return subcomposeMeasureScope.V(i4, iH, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj3) {
                                long j2;
                                Object obj4;
                                WindowInsets windowInsets5;
                                Object obj5;
                                int i6;
                                Object obj6;
                                final FabPlacement fabPlacement;
                                Object obj7;
                                Integer numValueOf;
                                int iIntValue;
                                int i7;
                                int iIntValue2;
                                int iB1;
                                Object obj8;
                                Object obj9;
                                int i8;
                                int iB2;
                                int iB3;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.f;
                                Function2 function9 = function6;
                                SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                List listF = subcomposeMeasureScope2.F(scaffoldLayoutContent, function9);
                                ArrayList arrayList = new ArrayList(listF.size());
                                int size = listF.size();
                                int iD = 0;
                                while (true) {
                                    j2 = jB;
                                    if (iD >= size) {
                                        break;
                                    }
                                    iD = l.d((Measurable) listF.get(iD), j2, arrayList, iD, 1);
                                }
                                int i9 = 1;
                                if (!arrayList.isEmpty()) {
                                    obj4 = arrayList.get(0);
                                    int i10 = ((Placeable) obj4).g;
                                    int size2 = arrayList.size() - 1;
                                    if (1 <= size2) {
                                        int i11 = 1;
                                        while (true) {
                                            Object obj10 = arrayList.get(i11);
                                            int i12 = ((Placeable) obj10).g;
                                            if (i10 < i12) {
                                                obj4 = obj10;
                                                i10 = i12;
                                            }
                                            if (i11 == size2) {
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                } else {
                                    obj4 = null;
                                }
                                Placeable placeable = (Placeable) obj4;
                                int i13 = placeable != null ? placeable.g : 0;
                                List listF2 = subcomposeMeasureScope2.F(ScaffoldLayoutContent.h, function7);
                                ArrayList arrayList2 = new ArrayList(listF2.size());
                                int size3 = listF2.size();
                                int iD2 = 0;
                                while (true) {
                                    windowInsets5 = windowInsets4;
                                    if (iD2 >= size3) {
                                        break;
                                    }
                                    iD2 = l.d((Measurable) listF2.get(iD2), ConstraintsKt.h((-windowInsets5.d(subcomposeMeasureScope2, subcomposeMeasureScope2.getF())) - windowInsets5.b(subcomposeMeasureScope2, subcomposeMeasureScope2.getF()), -windowInsets5.c(subcomposeMeasureScope2), j2), arrayList2, iD2, 1);
                                    i9 = 1;
                                }
                                if (arrayList2.isEmpty()) {
                                    i6 = i9;
                                    obj5 = null;
                                } else {
                                    obj5 = arrayList2.get(0);
                                    int i14 = ((Placeable) obj5).g;
                                    int size4 = arrayList2.size() - i9;
                                    if (i9 <= size4) {
                                        int i15 = i9;
                                        while (true) {
                                            Object obj11 = arrayList2.get(i15);
                                            i6 = i9;
                                            int i16 = ((Placeable) obj11).g;
                                            if (i14 < i16) {
                                                i14 = i16;
                                                obj5 = obj11;
                                            }
                                            if (i15 == size4) {
                                                break;
                                            }
                                            i15++;
                                            i9 = i6;
                                        }
                                    } else {
                                        i6 = i9;
                                    }
                                }
                                Placeable placeable2 = (Placeable) obj5;
                                int i17 = placeable2 != null ? placeable2.g : 0;
                                if (!arrayList2.isEmpty()) {
                                    obj6 = arrayList2.get(0);
                                    int i18 = ((Placeable) obj6).f;
                                    int size5 = arrayList2.size() - 1;
                                    if (i6 <= size5) {
                                        int i19 = 1;
                                        while (true) {
                                            Object obj12 = arrayList2.get(i19);
                                            int i20 = ((Placeable) obj12).f;
                                            if (i18 < i20) {
                                                i18 = i20;
                                                obj6 = obj12;
                                            }
                                            if (i19 == size5) {
                                                break;
                                            }
                                            i19++;
                                        }
                                    }
                                } else {
                                    obj6 = null;
                                }
                                Placeable placeable3 = (Placeable) obj6;
                                int i21 = placeable3 != null ? placeable3.f : 0;
                                List listF3 = subcomposeMeasureScope2.F(ScaffoldLayoutContent.i, function8);
                                ArrayList arrayList3 = new ArrayList(listF3.size());
                                int size6 = listF3.size();
                                int i22 = 0;
                                while (i22 < size6) {
                                    int i23 = i17;
                                    List list = listF3;
                                    ArrayList arrayList4 = arrayList;
                                    int i24 = i13;
                                    Placeable placeableV = ((Measurable) listF3.get(i22)).v(ConstraintsKt.h((-windowInsets5.d(subcomposeMeasureScope2, subcomposeMeasureScope2.getF())) - windowInsets5.b(subcomposeMeasureScope2, subcomposeMeasureScope2.getF()), -windowInsets5.c(subcomposeMeasureScope2), j2));
                                    if (placeableV.g == 0 || placeableV.f == 0) {
                                        placeableV = null;
                                    }
                                    if (placeableV != null) {
                                        arrayList3.add(placeableV);
                                    }
                                    i22++;
                                    listF3 = list;
                                    i17 = i23;
                                    arrayList = arrayList4;
                                    i13 = i24;
                                }
                                int i25 = i17;
                                final ArrayList arrayList5 = arrayList;
                                final int i26 = i13;
                                boolean zIsEmpty = arrayList3.isEmpty();
                                int i27 = i4;
                                if (zIsEmpty) {
                                    fabPlacement = null;
                                } else {
                                    if (!arrayList3.isEmpty()) {
                                        obj8 = arrayList3.get(0);
                                        int i28 = ((Placeable) obj8).f;
                                        int size7 = arrayList3.size() - 1;
                                        if (1 <= size7) {
                                            int i29 = 1;
                                            while (true) {
                                                Object obj13 = arrayList3.get(i29);
                                                int i30 = ((Placeable) obj13).f;
                                                if (i28 < i30) {
                                                    i28 = i30;
                                                    obj8 = obj13;
                                                }
                                                if (i29 == size7) {
                                                    break;
                                                }
                                                i29++;
                                            }
                                        }
                                    } else {
                                        obj8 = null;
                                    }
                                    obj8.getClass();
                                    int i31 = ((Placeable) obj8).f;
                                    if (arrayList3.isEmpty()) {
                                        i8 = i31;
                                        obj9 = null;
                                    } else {
                                        obj9 = arrayList3.get(0);
                                        int i32 = ((Placeable) obj9).g;
                                        int size8 = arrayList3.size() - 1;
                                        if (1 <= size8) {
                                            int i33 = 1;
                                            while (true) {
                                                Object obj14 = arrayList3.get(i33);
                                                i8 = i31;
                                                int i34 = ((Placeable) obj14).g;
                                                if (i32 < i34) {
                                                    i32 = i34;
                                                    obj9 = obj14;
                                                }
                                                if (i33 == size8) {
                                                    break;
                                                }
                                                i33++;
                                                i31 = i8;
                                            }
                                        } else {
                                            i8 = i31;
                                        }
                                    }
                                    obj9.getClass();
                                    int i35 = ((Placeable) obj9).g;
                                    LayoutDirection layoutDirection = LayoutDirection.f;
                                    int i36 = i5;
                                    if (i36 == 0) {
                                        if (subcomposeMeasureScope2.getF() == layoutDirection) {
                                            iB2 = subcomposeMeasureScope2.b1(ScaffoldKt.c);
                                        } else {
                                            iB3 = subcomposeMeasureScope2.b1(ScaffoldKt.c);
                                            iB2 = (i27 - iB3) - i8;
                                        }
                                    } else if (i36 != 2) {
                                        iB2 = (i27 - i8) / 2;
                                    } else if (subcomposeMeasureScope2.getF() == layoutDirection) {
                                        iB3 = subcomposeMeasureScope2.b1(ScaffoldKt.c);
                                        iB2 = (i27 - iB3) - i8;
                                    } else {
                                        iB2 = subcomposeMeasureScope2.b1(ScaffoldKt.c);
                                    }
                                    fabPlacement = new FabPlacement(iB2, i35);
                                }
                                final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl6;
                                List listF4 = subcomposeMeasureScope2.F(ScaffoldLayoutContent.j, new ComposableLambdaImpl(-791102355, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bottomBarPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj15, Object obj16) {
                                        Composer composer2 = (Composer) obj15;
                                        if ((((Number) obj16).intValue() & 3) == 2 && composer2.r()) {
                                            composer2.v();
                                        } else {
                                            CompositionLocalKt.a(ScaffoldKt.b.b(fabPlacement), composableLambdaImpl8, composer2, 0);
                                        }
                                        return Unit.a;
                                    }
                                }, true));
                                ArrayList arrayList6 = new ArrayList(listF4.size());
                                int size9 = listF4.size();
                                int iD3 = 0;
                                while (iD3 < size9) {
                                    ArrayList arrayList7 = arrayList6;
                                    long j3 = j2;
                                    windowInsets5 = windowInsets5;
                                    arrayList6 = arrayList7;
                                    iD3 = l.d((Measurable) listF4.get(iD3), j3, arrayList7, iD3, 1);
                                    j2 = j3;
                                }
                                final ArrayList arrayList8 = arrayList6;
                                long j4 = j2;
                                WindowInsets windowInsets6 = windowInsets5;
                                if (!arrayList8.isEmpty()) {
                                    obj7 = arrayList8.get(0);
                                    int i37 = ((Placeable) obj7).g;
                                    int size10 = arrayList8.size() - 1;
                                    if (1 <= size10) {
                                        int i38 = 1;
                                        while (true) {
                                            Object obj15 = arrayList8.get(i38);
                                            int i39 = ((Placeable) obj15).g;
                                            if (i37 < i39) {
                                                i37 = i39;
                                                obj7 = obj15;
                                            }
                                            if (i38 == size10) {
                                                break;
                                            }
                                            i38++;
                                        }
                                    }
                                } else {
                                    obj7 = null;
                                }
                                Placeable placeable4 = (Placeable) obj7;
                                final Integer numValueOf2 = placeable4 != null ? Integer.valueOf(placeable4.g) : null;
                                if (fabPlacement != null) {
                                    int i40 = fabPlacement.b;
                                    if (numValueOf2 == null) {
                                        iIntValue2 = subcomposeMeasureScope2.b1(ScaffoldKt.c) + i40;
                                        iB1 = windowInsets6.c(subcomposeMeasureScope2);
                                    } else {
                                        iIntValue2 = numValueOf2.intValue() + i40;
                                        iB1 = subcomposeMeasureScope2.b1(ScaffoldKt.c);
                                    }
                                    numValueOf = Integer.valueOf(iB1 + iIntValue2);
                                } else {
                                    numValueOf = null;
                                }
                                if (i25 != 0) {
                                    iIntValue = i25 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets6.c(subcomposeMeasureScope2));
                                } else {
                                    iIntValue = 0;
                                }
                                final WindowInsets windowInsets7 = windowInsets4;
                                final ComposableLambdaImpl composableLambdaImpl9 = composableLambdaImpl7;
                                final SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope;
                                int i41 = i21;
                                ArrayList arrayList9 = arrayList3;
                                List listF5 = subcomposeMeasureScope3.F(ScaffoldLayoutContent.g, new ComposableLambdaImpl(495329982, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bodyContentPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj16, Object obj17) {
                                        Integer num;
                                        Composer composer2 = (Composer) obj16;
                                        if ((((Number) obj17).intValue() & 3) == 2 && composer2.r()) {
                                            composer2.v();
                                        } else {
                                            WindowInsets windowInsets8 = windowInsets7;
                                            SubcomposeMeasureScope subcomposeMeasureScope4 = subcomposeMeasureScope3;
                                            PaddingValues paddingValuesB = WindowInsetsKt.b(windowInsets8, subcomposeMeasureScope4);
                                            composableLambdaImpl9.g(new PaddingValuesImpl(PaddingKt.d(paddingValuesB, subcomposeMeasureScope4.getF()), arrayList5.isEmpty() ? paddingValuesB.getB() : subcomposeMeasureScope4.n(i26), PaddingKt.c(paddingValuesB, subcomposeMeasureScope4.getF()), (arrayList8.isEmpty() || (num = numValueOf2) == null) ? paddingValuesB.getD() : subcomposeMeasureScope4.n(num.intValue())), composer2, 0);
                                        }
                                        return Unit.a;
                                    }
                                }, true));
                                ArrayList arrayList10 = new ArrayList(listF5.size());
                                int size11 = listF5.size();
                                int iD4 = 0;
                                while (iD4 < size11) {
                                    ArrayList arrayList11 = arrayList10;
                                    arrayList9 = arrayList9;
                                    iD4 = l.d((Measurable) listF5.get(iD4), j4, arrayList11, iD4, 1);
                                    arrayList10 = arrayList11;
                                }
                                ArrayList arrayList12 = arrayList10;
                                ArrayList arrayList13 = arrayList9;
                                int size12 = arrayList12.size();
                                for (int i42 = 0; i42 < size12; i42++) {
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList12.get(i42), 0, 0);
                                }
                                int i43 = 0;
                                int size13 = arrayList5.size();
                                int i44 = 0;
                                while (i44 < size13) {
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList5.get(i44), i43, i43);
                                    i44++;
                                    i43 = 0;
                                }
                                int size14 = arrayList2.size();
                                int i45 = 0;
                                while (true) {
                                    i7 = iH;
                                    if (i45 >= size14) {
                                        break;
                                    }
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList2.get(i45), windowInsets6.d(subcomposeMeasureScope2, subcomposeMeasureScope2.getF()) + ((i27 - i41) / 2), i7 - iIntValue);
                                    i45++;
                                }
                                int size15 = arrayList8.size();
                                for (int i46 = 0; i46 < size15; i46++) {
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList8.get(i46), 0, i7 - (numValueOf2 != null ? numValueOf2.intValue() : 0));
                                }
                                if (fabPlacement != null) {
                                    int size16 = arrayList13.size();
                                    for (int i47 = 0; i47 < size16; i47++) {
                                        Placeable placeable5 = (Placeable) arrayList13.get(i47);
                                        int i48 = fabPlacement.a;
                                        numValueOf.getClass();
                                        Placeable.PlacementScope.d(placementScope, placeable5, i48, i7 - numValueOf.intValue());
                                    }
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(function5);
                objF = function5;
            }
            composerImplO.T(false);
            SubcomposeLayoutKt.a(null, (Function2) objF, composerImplO, 0, 1);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ScaffoldKt.a(i, function2, composableLambdaImpl, function3, function4, windowInsets, composableLambdaImpl2, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(Modifier modifier, Function2 function2, final ComposableLambdaImpl composableLambdaImpl, Function2 function3, Function2 function4, int i, final long j, long j2, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2) {
        long jB;
        int i3;
        final Function2 function5;
        Modifier modifier2;
        final Function2 function6;
        final Function2 function7;
        final int i4;
        final Modifier modifier3;
        final int i5;
        final Function2 function8;
        final long j3;
        final Function2 function9;
        final Function2 function10;
        ComposerImpl composerImplO = composer.o(-1219521777);
        int i6 = i2 | 224310 | (composerImplO.i(j) ? 1048576 : 524288) | 4194304 | (composerImplO.I(windowInsets) ? 67108864 : 33554432);
        if ((306783379 & i6) == 306783378 && composerImplO.r()) {
            composerImplO.v();
            modifier3 = modifier;
            function8 = function2;
            function9 = function3;
            function10 = function4;
            i5 = i;
            j3 = j2;
        } else {
            composerImplO.n0();
            if ((i2 & 1) == 0 || composerImplO.Z()) {
                ComposableLambdaImpl composableLambdaImpl3 = ComposableSingletons$ScaffoldKt.a;
                ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$ScaffoldKt.b;
                ComposableLambdaImpl composableLambdaImpl5 = ComposableSingletons$ScaffoldKt.c;
                jB = ColorSchemeKt.b(j, composerImplO);
                i3 = i6 & (-29360129);
                function5 = composableLambdaImpl3;
                modifier2 = Modifier.Companion.f;
                function6 = composableLambdaImpl4;
                function7 = composableLambdaImpl5;
                i4 = 2;
            } else {
                composerImplO.v();
                i3 = i6 & (-29360129);
                modifier2 = modifier;
                function5 = function2;
                function6 = function3;
                function7 = function4;
                i4 = i;
                jB = j2;
            }
            composerImplO.U();
            composerImplO.e(-889185358);
            int i7 = (234881024 & i3) ^ 100663296;
            boolean z = true;
            boolean z2 = (i7 > 67108864 && composerImplO.I(windowInsets)) || (i3 & 100663296) == 67108864;
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z2 || objF == composer$Companion$Empty$1) {
                objF = new MutableWindowInsets(windowInsets);
                composerImplO.C(objF);
            }
            final MutableWindowInsets mutableWindowInsets = (MutableWindowInsets) objF;
            composerImplO.T(false);
            composerImplO.e(-889185200);
            boolean zI = composerImplO.I(mutableWindowInsets);
            if ((i7 <= 67108864 || !composerImplO.I(windowInsets)) && (i3 & 100663296) != 67108864) {
                z = false;
            }
            boolean z3 = zI | z;
            Object objF2 = composerImplO.f();
            if (z3 || objF2 == composer$Companion$Empty$1) {
                objF2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        mutableWindowInsets.a.setValue(WindowInsetsKt.c(windowInsets, (WindowInsets) obj));
                        return Unit.a;
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            long j4 = jB;
            SurfaceKt.a(WindowInsetsPaddingKt.a(modifier2, (Function1) objF2), null, j, j4, 0.0f, 0.0f, null, ComposableLambdaKt.b(composerImplO, -1979205334, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        ScaffoldKt.d(i4, function5, composableLambdaImpl2, function6, function7, mutableWindowInsets, composableLambdaImpl, composer2, 0);
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i3 >> 12) & 896) | 12582912, 114);
            modifier3 = modifier2;
            i5 = i4;
            function8 = function5;
            j3 = j4;
            function9 = function6;
            function10 = function7;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(function8, composableLambdaImpl, function9, function10, i5, j, j3, windowInsets, composableLambdaImpl2, i2) { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                public final /* synthetic */ Function2 h;
                public final /* synthetic */ ComposableLambdaImpl i;
                public final /* synthetic */ Function2 j;
                public final /* synthetic */ Function2 k;
                public final /* synthetic */ int l;
                public final /* synthetic */ long m;
                public final /* synthetic */ long n;
                public final /* synthetic */ WindowInsets o;
                public final /* synthetic */ ComposableLambdaImpl p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(805306753);
                    ScaffoldKt.b(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final int i, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl, final Function2 function3, final Function2 function4, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2) {
        int i3;
        ComposableLambdaImpl composableLambdaImpl3;
        WindowInsets windowInsets2;
        final ComposableLambdaImpl composableLambdaImpl4;
        ComposerImpl composerImplO = composer.o(-2037614249);
        if ((i2 & 6) == 0) {
            i3 = (composerImplO.h(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            composableLambdaImpl3 = composableLambdaImpl;
            i3 |= composerImplO.k(composableLambdaImpl3) ? 256 : 128;
        } else {
            composableLambdaImpl3 = composableLambdaImpl;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImplO.k(function3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImplO.k(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            windowInsets2 = windowInsets;
            i3 |= composerImplO.I(windowInsets2) ? 131072 : 65536;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((1572864 & i2) == 0) {
            composableLambdaImpl4 = composableLambdaImpl2;
            i3 |= composerImplO.k(composableLambdaImpl4) ? 1048576 : 524288;
        } else {
            composableLambdaImpl4 = composableLambdaImpl2;
        }
        if ((i3 & 599187) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(-273325894);
            boolean z = ((i3 & 896) == 256) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576);
            Object objF = composerImplO.f();
            if (z || objF == Composer.Companion.a) {
                final ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl3;
                final WindowInsets windowInsets3 = windowInsets2;
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function5 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Object obj3;
                        WindowInsets windowInsets4;
                        Object obj4;
                        int i4;
                        Object obj5;
                        final FabPlacement fabPlacement;
                        Object obj6;
                        Integer numValueOf;
                        final int iIntValue;
                        int iB1;
                        int iC;
                        Object obj7;
                        Object obj8;
                        int i5;
                        int iB2;
                        int iB3;
                        final SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                        long j = ((Constraints) obj2).a;
                        final int i6 = Constraints.i(j);
                        final int iH = Constraints.h(j);
                        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
                        List listF = subcomposeMeasureScope.F(ScaffoldLayoutContent.f, function2);
                        ArrayList arrayList = new ArrayList(listF.size());
                        for (int iD = 0; iD < listF.size(); iD = l.d((Measurable) listF.get(iD), jB, arrayList, iD, 1)) {
                        }
                        int i7 = 1;
                        if (!arrayList.isEmpty()) {
                            obj3 = arrayList.get(0);
                            int i8 = ((Placeable) obj3).g;
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                int i9 = 1;
                                while (true) {
                                    Object obj9 = arrayList.get(i9);
                                    int i10 = ((Placeable) obj9).g;
                                    if (i8 < i10) {
                                        obj3 = obj9;
                                        i8 = i10;
                                    }
                                    if (i9 == size) {
                                        break;
                                    }
                                    i9++;
                                }
                            }
                        } else {
                            obj3 = null;
                        }
                        Placeable placeable = (Placeable) obj3;
                        int i11 = placeable != null ? placeable.g : 0;
                        List listF2 = subcomposeMeasureScope.F(ScaffoldLayoutContent.h, function3);
                        ArrayList arrayList2 = new ArrayList(listF2.size());
                        int size2 = listF2.size();
                        int iD2 = 0;
                        while (true) {
                            windowInsets4 = windowInsets3;
                            if (iD2 >= size2) {
                                break;
                            }
                            iD2 = l.d((Measurable) listF2.get(iD2), ConstraintsKt.h((-windowInsets4.d(subcomposeMeasureScope, subcomposeMeasureScope.getF())) - windowInsets4.b(subcomposeMeasureScope, subcomposeMeasureScope.getF()), -windowInsets4.c(subcomposeMeasureScope), jB), arrayList2, iD2, 1);
                            i7 = 1;
                        }
                        ArrayList arrayList3 = arrayList2;
                        if (arrayList3.isEmpty()) {
                            i4 = i7;
                            obj4 = null;
                        } else {
                            obj4 = arrayList3.get(0);
                            int i12 = ((Placeable) obj4).g;
                            int size3 = arrayList3.size() - i7;
                            if (i7 <= size3) {
                                int i13 = i7;
                                while (true) {
                                    Object obj10 = arrayList3.get(i13);
                                    i4 = i7;
                                    int i14 = ((Placeable) obj10).g;
                                    if (i12 < i14) {
                                        i12 = i14;
                                        obj4 = obj10;
                                    }
                                    if (i13 == size3) {
                                        break;
                                    }
                                    i13++;
                                    i7 = i4;
                                }
                            } else {
                                i4 = i7;
                            }
                        }
                        Placeable placeable2 = (Placeable) obj4;
                        int i15 = placeable2 != null ? placeable2.g : 0;
                        if (!arrayList3.isEmpty()) {
                            obj5 = arrayList3.get(0);
                            int i16 = ((Placeable) obj5).f;
                            int size4 = arrayList3.size() - 1;
                            if (i4 <= size4) {
                                int i17 = 1;
                                while (true) {
                                    Object obj11 = arrayList3.get(i17);
                                    int i18 = ((Placeable) obj11).f;
                                    if (i16 < i18) {
                                        i16 = i18;
                                        obj5 = obj11;
                                    }
                                    if (i17 == size4) {
                                        break;
                                    }
                                    i17++;
                                }
                            }
                        } else {
                            obj5 = null;
                        }
                        Placeable placeable3 = (Placeable) obj5;
                        int i19 = placeable3 != null ? placeable3.f : 0;
                        List listF3 = subcomposeMeasureScope.F(ScaffoldLayoutContent.i, function4);
                        final ArrayList arrayList4 = new ArrayList(listF3.size());
                        int size5 = listF3.size();
                        int i20 = 0;
                        while (i20 < size5) {
                            int i21 = i11;
                            ArrayList arrayList5 = arrayList;
                            ArrayList arrayList6 = arrayList3;
                            int i22 = i15;
                            Placeable placeableV = ((Measurable) listF3.get(i20)).v(ConstraintsKt.h((-windowInsets4.d(subcomposeMeasureScope, subcomposeMeasureScope.getF())) - windowInsets4.b(subcomposeMeasureScope, subcomposeMeasureScope.getF()), -windowInsets4.c(subcomposeMeasureScope), jB));
                            if (placeableV.g == 0 || placeableV.f == 0) {
                                placeableV = null;
                            }
                            if (placeableV != null) {
                                arrayList4.add(placeableV);
                            }
                            i20++;
                            i11 = i21;
                            arrayList = arrayList5;
                            arrayList3 = arrayList6;
                            i15 = i22;
                        }
                        final int i23 = i11;
                        final ArrayList arrayList7 = arrayList;
                        final ArrayList arrayList8 = arrayList3;
                        int i24 = i15;
                        boolean zIsEmpty = arrayList4.isEmpty();
                        int i25 = i;
                        if (zIsEmpty) {
                            fabPlacement = null;
                        } else {
                            if (!arrayList4.isEmpty()) {
                                obj7 = arrayList4.get(0);
                                int i26 = ((Placeable) obj7).f;
                                int size6 = arrayList4.size() - 1;
                                if (1 <= size6) {
                                    int i27 = 1;
                                    while (true) {
                                        Object obj12 = arrayList4.get(i27);
                                        int i28 = ((Placeable) obj12).f;
                                        if (i26 < i28) {
                                            i26 = i28;
                                            obj7 = obj12;
                                        }
                                        if (i27 == size6) {
                                            break;
                                        }
                                        i27++;
                                    }
                                }
                            } else {
                                obj7 = null;
                            }
                            obj7.getClass();
                            int i29 = ((Placeable) obj7).f;
                            if (arrayList4.isEmpty()) {
                                i5 = i29;
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i30 = ((Placeable) obj8).g;
                                int size7 = arrayList4.size() - 1;
                                if (1 <= size7) {
                                    int i31 = 1;
                                    while (true) {
                                        Object obj13 = arrayList4.get(i31);
                                        i5 = i29;
                                        int i32 = ((Placeable) obj13).g;
                                        if (i30 < i32) {
                                            i30 = i32;
                                            obj8 = obj13;
                                        }
                                        if (i31 == size7) {
                                            break;
                                        }
                                        i31++;
                                        i29 = i5;
                                    }
                                } else {
                                    i5 = i29;
                                }
                            }
                            obj8.getClass();
                            int i33 = ((Placeable) obj8).g;
                            LayoutDirection layoutDirection = LayoutDirection.f;
                            if (i25 == 0) {
                                if (subcomposeMeasureScope.getF() == layoutDirection) {
                                    iB2 = subcomposeMeasureScope.b1(ScaffoldKt.c);
                                } else {
                                    iB3 = subcomposeMeasureScope.b1(ScaffoldKt.c);
                                    iB2 = (i6 - iB3) - i5;
                                }
                            } else if (i25 != 2 && i25 != 3) {
                                iB2 = (i6 - i5) / 2;
                            } else if (subcomposeMeasureScope.getF() == layoutDirection) {
                                iB3 = subcomposeMeasureScope.b1(ScaffoldKt.c);
                                iB2 = (i6 - iB3) - i5;
                            } else {
                                iB2 = subcomposeMeasureScope.b1(ScaffoldKt.c);
                            }
                            fabPlacement = new FabPlacement(iB2, i33);
                        }
                        final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl4;
                        List listF4 = subcomposeMeasureScope.F(ScaffoldLayoutContent.j, new ComposableLambdaImpl(1843374446, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bottomBarPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj14, Object obj15) {
                                Composer composer2 = (Composer) obj14;
                                if ((((Number) obj15).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    CompositionLocalKt.a(ScaffoldKt.b.b(fabPlacement), composableLambdaImpl6, composer2, 0);
                                }
                                return Unit.a;
                            }
                        }, true));
                        ArrayList arrayList9 = new ArrayList(listF4.size());
                        int size8 = listF4.size();
                        int iD3 = 0;
                        while (iD3 < size8) {
                            ArrayList arrayList10 = arrayList9;
                            iD3 = l.d((Measurable) listF4.get(iD3), jB, arrayList10, iD3, 1);
                            windowInsets4 = windowInsets4;
                            arrayList9 = arrayList10;
                        }
                        final ArrayList arrayList11 = arrayList9;
                        WindowInsets windowInsets5 = windowInsets4;
                        int i34 = 1;
                        if (!arrayList11.isEmpty()) {
                            obj6 = arrayList11.get(0);
                            int i35 = ((Placeable) obj6).g;
                            int size9 = arrayList11.size() - 1;
                            if (1 <= size9) {
                                while (true) {
                                    Object obj14 = arrayList11.get(i34);
                                    Object obj15 = obj6;
                                    int i36 = ((Placeable) obj14).g;
                                    if (i35 < i36) {
                                        i35 = i36;
                                        obj6 = obj14;
                                    } else {
                                        obj6 = obj15;
                                    }
                                    if (i34 == size9) {
                                        break;
                                    }
                                    i34++;
                                }
                            }
                        } else {
                            obj6 = null;
                        }
                        Placeable placeable4 = (Placeable) obj6;
                        Integer numValueOf2 = placeable4 != null ? Integer.valueOf(placeable4.g) : null;
                        if (fabPlacement != null) {
                            int i37 = fabPlacement.b;
                            if (numValueOf2 == null || i25 == 3) {
                                iB1 = subcomposeMeasureScope.b1(ScaffoldKt.c) + i37;
                                iC = windowInsets5.c(subcomposeMeasureScope);
                            } else {
                                iB1 = numValueOf2.intValue() + i37;
                                iC = subcomposeMeasureScope.b1(ScaffoldKt.c);
                            }
                            numValueOf = Integer.valueOf(iC + iB1);
                        } else {
                            numValueOf = null;
                        }
                        if (i24 != 0) {
                            iIntValue = i24 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets5.c(subcomposeMeasureScope));
                        } else {
                            iIntValue = 0;
                        }
                        final FabPlacement fabPlacement2 = fabPlacement;
                        final Integer num = numValueOf2;
                        final WindowInsets windowInsets6 = windowInsets3;
                        final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl5;
                        List listF5 = subcomposeMeasureScope.F(ScaffoldLayoutContent.g, new ComposableLambdaImpl(1655277373, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bodyContentPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj16, Object obj17) {
                                Integer num2;
                                Composer composer2 = (Composer) obj16;
                                if ((((Number) obj17).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    WindowInsets windowInsets7 = windowInsets6;
                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                    PaddingValues paddingValuesB = WindowInsetsKt.b(windowInsets7, subcomposeMeasureScope2);
                                    composableLambdaImpl7.g(new PaddingValuesImpl(PaddingKt.d(paddingValuesB, subcomposeMeasureScope2.getF()), arrayList7.isEmpty() ? paddingValuesB.getB() : subcomposeMeasureScope2.n(i23), PaddingKt.c(paddingValuesB, subcomposeMeasureScope2.getF()), (arrayList11.isEmpty() || (num2 = num) == null) ? paddingValuesB.getD() : subcomposeMeasureScope2.n(num2.intValue())), composer2, 0);
                                }
                                return Unit.a;
                            }
                        }, true));
                        final ArrayList arrayList12 = new ArrayList(listF5.size());
                        for (int iD4 = 0; iD4 < listF5.size(); iD4 = l.d((Measurable) listF5.get(iD4), jB, arrayList12, iD4, 1)) {
                        }
                        final WindowInsets windowInsets7 = windowInsets3;
                        final Integer num2 = numValueOf;
                        final int i38 = i19;
                        return subcomposeMeasureScope.V(i6, iH, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj16) {
                                int i39;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj16;
                                ArrayList arrayList13 = arrayList12;
                                int size10 = arrayList13.size();
                                for (int i40 = 0; i40 < size10; i40++) {
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList13.get(i40), 0, 0);
                                }
                                ArrayList arrayList14 = arrayList7;
                                int size11 = arrayList14.size();
                                for (int i41 = 0; i41 < size11; i41++) {
                                    Placeable.PlacementScope.d(placementScope, (Placeable) arrayList14.get(i41), 0, 0);
                                }
                                ArrayList arrayList15 = arrayList8;
                                int size12 = arrayList15.size();
                                int i42 = 0;
                                while (true) {
                                    i39 = iH;
                                    if (i42 >= size12) {
                                        break;
                                    }
                                    Placeable placeable5 = (Placeable) arrayList15.get(i42);
                                    int i43 = (i6 - i38) / 2;
                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                    Placeable.PlacementScope.d(placementScope, placeable5, windowInsets7.d(subcomposeMeasureScope2, subcomposeMeasureScope2.getF()) + i43, i39 - iIntValue);
                                    i42++;
                                }
                                ArrayList arrayList16 = arrayList11;
                                int size13 = arrayList16.size();
                                for (int i44 = 0; i44 < size13; i44++) {
                                    Placeable placeable6 = (Placeable) arrayList16.get(i44);
                                    Integer num3 = num;
                                    Placeable.PlacementScope.d(placementScope, placeable6, 0, i39 - (num3 != null ? num3.intValue() : 0));
                                }
                                FabPlacement fabPlacement3 = fabPlacement2;
                                if (fabPlacement3 != null) {
                                    ArrayList arrayList17 = arrayList4;
                                    int size14 = arrayList17.size();
                                    for (int i45 = 0; i45 < size14; i45++) {
                                        Placeable placeable7 = (Placeable) arrayList17.get(i45);
                                        int i46 = fabPlacement3.a;
                                        Integer num4 = num2;
                                        num4.getClass();
                                        Placeable.PlacementScope.d(placementScope, placeable7, i46, i39 - num4.intValue());
                                    }
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(function5);
                objF = function5;
            }
            composerImplO.T(false);
            SubcomposeLayoutKt.a(null, (Function2) objF, composerImplO, 0, 1);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ScaffoldKt.c(i, function2, composableLambdaImpl, function3, function4, windowInsets, composableLambdaImpl2, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(final int i, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl, final Function2 function3, final Function2 function4, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2) {
        int i3;
        ComposerImpl composerImplO = composer.o(-975511942);
        if ((i2 & 6) == 0) {
            i3 = (composerImplO.h(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImplO.k(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImplO.k(function3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImplO.k(function4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerImplO.I(windowInsets) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerImplO.k(composableLambdaImpl2) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && composerImplO.r()) {
            composerImplO.v();
        } else if (((Boolean) a.getF()).booleanValue()) {
            composerImplO.e(-915303637);
            c(i, function2, composableLambdaImpl, function3, function4, windowInsets, composableLambdaImpl2, composerImplO, i3 & 4194302);
            composerImplO.T(false);
        } else {
            composerImplO.e(-915303332);
            a(i, function2, composableLambdaImpl, function3, function4, windowInsets, composableLambdaImpl2, composerImplO, i3 & 4194302);
            composerImplO.T(false);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    ScaffoldKt.d(i, function2, composableLambdaImpl, function3, function4, windowInsets, composableLambdaImpl2, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}
