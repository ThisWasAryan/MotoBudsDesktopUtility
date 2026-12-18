package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnitKt;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "color", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TabKt {
    public static final float a = PrimaryNavigationTabTokens.c;
    public static final float b = 72.0f;
    public static final float c = 16.0f;
    public static final float d = 14.0f;
    public static final float e = 6.0f;
    public static final long f = TextUnitKt.b(20);

    public static final void a(final Function2 function2, final Function2 function3, Composer composer, final int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        ComposerImpl composerImplO = composer.o(514131524);
        if ((i & 6) == 0) {
            i2 = i | (composerImplO.k(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function3) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.e(150513508);
            int i3 = i2 & 14;
            boolean z4 = (i3 == 4) | ((i2 & 112) == 32);
            Object objF = composerImplO.f();
            if (z4 || objF == Composer.Companion.a) {
                objF = new MeasurePolicy() { // from class: androidx.compose.material3.TabKt$TabBaselineLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
                        Placeable placeableV;
                        Placeable placeableV2;
                        if (function2 != null) {
                            int size = list.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    j.z("Collection contains no element matching the predicate.");
                                    return null;
                                }
                                Measurable measurable = (Measurable) list.get(i4);
                                if (Intrinsics.a(LayoutIdKt.a(measurable), "text")) {
                                    placeableV = measurable.v(Constraints.b(j, 0, 0, 0, 0, 11));
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            placeableV = null;
                        }
                        if (function3 != null) {
                            int size2 = list.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    j.z("Collection contains no element matching the predicate.");
                                    return null;
                                }
                                Measurable measurable2 = (Measurable) list.get(i5);
                                if (Intrinsics.a(LayoutIdKt.a(measurable2), "icon")) {
                                    placeableV2 = measurable2.v(j);
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            placeableV2 = null;
                        }
                        final int iMax = Math.max(placeableV != null ? placeableV.f : 0, placeableV2 != null ? placeableV2.f : 0);
                        final int iMax2 = Math.max(measureScope.b1((placeableV == null || placeableV2 == null) ? TabKt.a : TabKt.b), measureScope.U0(TabKt.f) + (placeableV2 != null ? placeableV2.g : 0) + (placeableV != null ? placeableV.g : 0));
                        final Integer numValueOf = placeableV != null ? Integer.valueOf(placeableV.A(AlignmentLineKt.a)) : null;
                        final Integer numValueOf2 = placeableV != null ? Integer.valueOf(placeableV.A(AlignmentLineKt.b)) : null;
                        final Placeable placeable = placeableV;
                        final Placeable placeable2 = placeableV2;
                        return measureScope.V(iMax, iMax2, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TabKt$TabBaselineLayout$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj) {
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                Placeable placeable3 = placeable2;
                                int i6 = iMax2;
                                Placeable placeable4 = placeable;
                                if (placeable4 != null && placeable3 != null) {
                                    Integer num = numValueOf;
                                    num.getClass();
                                    int iIntValue = num.intValue();
                                    Integer num2 = numValueOf2;
                                    num2.getClass();
                                    int iIntValue2 = num2.intValue();
                                    float f2 = iIntValue == iIntValue2 ? TabKt.d : TabKt.e;
                                    MeasureScope measureScope2 = measureScope;
                                    int iB1 = measureScope2.b1(f2);
                                    RoundedCornerShape roundedCornerShape = PrimaryNavigationTabTokens.a;
                                    int iB2 = measureScope2.b1(3.0f) + iB1;
                                    int iU0 = (measureScope2.U0(TabKt.f) + placeable3.g) - iIntValue;
                                    int i7 = placeable4.f;
                                    int i8 = iMax;
                                    int i9 = (i6 - iIntValue2) - iB2;
                                    Placeable.PlacementScope.g(placementScope, placeable4, (i8 - i7) / 2, i9);
                                    Placeable.PlacementScope.g(placementScope, placeable3, (i8 - placeable3.f) / 2, i9 - iU0);
                                } else if (placeable4 != null) {
                                    float f3 = TabKt.a;
                                    Placeable.PlacementScope.g(placementScope, placeable4, 0, (i6 - placeable4.g) / 2);
                                } else if (placeable3 != null) {
                                    float f4 = TabKt.a;
                                    Placeable.PlacementScope.g(placementScope, placeable3, 0, (i6 - placeable3.g) / 2);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                composerImplO.C(objF);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF;
            composerImplO.T(false);
            composerImplO.e(-1323940314);
            int i4 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            Modifier.Companion companion = Modifier.Companion.f;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function4 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicy, function4);
            Function2 function5 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function5);
            Function2 function6 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                l.v(i4, composerImplO, i4, function6);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composerImplO.e(720851373);
            BiasAlignment biasAlignment = Alignment.Companion.a;
            if (function2 != null) {
                Modifier modifierH = PaddingKt.h(LayoutIdKt.b(companion, "text"), c, 0.0f, 2);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                int i5 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierH);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, function4);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, function5);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                    l.v(i5, composerImplO, i5, function6);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                z = false;
                e3.u(i3, function2, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                z = false;
            }
            composerImplO.T(z);
            composerImplO.e(150513400);
            if (function3 != null) {
                Modifier modifierB = LayoutIdKt.b(companion, "icon");
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, z, composerImplO);
                composerImplO.e(-1323940314);
                int i6 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierB);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC2, function4);
                Updater.a(composerImplO, persistentCompositionLocalMapO3, function5);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i6))) {
                    l.v(i6, composerImplO, i6, function6);
                }
                l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                z3 = true;
                z2 = false;
                e3.u((i2 >> 3) & 14, function3, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                z2 = z;
                z3 = true;
            }
            l.z(composerImplO, z2, z2, z3, z2);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TabKt$TabBaselineLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    TabKt.a(function2, function3, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
