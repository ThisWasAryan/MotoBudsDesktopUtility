package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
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
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class NavigationRailKt$NavigationRailItemLayout$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ComposableLambdaImpl g;
    public final /* synthetic */ ComposableLambdaImpl h;
    public final /* synthetic */ ComposableLambdaImpl i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRailItemLayout$3(ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, Function2 function2, boolean z, Function0 function0, int i) {
        super(2);
        this.g = composableLambdaImpl;
        this.h = composableLambdaImpl2;
        this.i = composableLambdaImpl3;
        this.j = function2;
        this.k = z;
        this.l = function0;
        this.m = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0207  */
    /* JADX WARN: Code duplicated, block: B:111:0x023e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0242  */
    /* JADX WARN: Code duplicated, block: B:119:0x0262  */
    /* JADX WARN: Code duplicated, block: B:121:0x027b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01db  */
    /* JADX WARN: Code duplicated, block: B:96:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ef  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        Object obj3;
        BiasAlignment biasAlignment;
        int i5;
        final Function0 function0;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objF;
        int i6;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(1498399348);
        int i7 = iA & 6;
        ComposableLambdaImpl composableLambdaImpl = this.g;
        if (i7 == 0) {
            i = (composerImplO.k(composableLambdaImpl) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i8 = iA & 48;
        int i9 = i;
        ComposableLambdaImpl composableLambdaImpl2 = this.h;
        if (i8 == 0) {
            i2 = (composerImplO.k(composableLambdaImpl2) ? 32 : 16) | i9;
        } else {
            i2 = i9;
        }
        int i10 = iA & 384;
        int i11 = i2;
        ComposableLambdaImpl composableLambdaImpl3 = this.i;
        if (i10 == 0) {
            i3 = (composerImplO.k(composableLambdaImpl3) ? 256 : 128) | i11;
        } else {
            i3 = i11;
        }
        int i12 = iA & 3072;
        int i13 = i3;
        final Function2 function2 = this.j;
        if (i12 == 0) {
            i4 = (composerImplO.k(function2) ? 2048 : 1024) | i13;
        } else {
            i4 = i13;
        }
        int i14 = iA & 24576;
        int i15 = i4;
        final boolean z6 = this.k;
        if (i14 == 0) {
            i15 = (composerImplO.c(z6) ? 16384 : 8192) | i15;
        }
        int i16 = 196608 & iA;
        final Function0 function1 = this.l;
        if (i16 == 0) {
            i15 |= composerImplO.k(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && composerImplO.r()) {
            composerImplO.v();
            function0 = function1;
        } else {
            composerImplO.e(-753441910);
            int i17 = 458752 & i15;
            int i18 = 57344 & i15;
            boolean z7 = (i17 == 131072) | ((i15 & 7168) == 2048) | (i18 == 16384);
            Object objF2 = composerImplO.f();
            Object obj4 = Composer.Companion.a;
            if (z7 || objF2 == obj4) {
                objF2 = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
                        Object obj5;
                        final Placeable placeableV;
                        float fFloatValue = ((Number) function1.invoke()).floatValue();
                        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
                        int size = list.size();
                        int i19 = 0;
                        while (true) {
                            String str = "Collection contains no element matching the predicate.";
                            if (i19 >= size) {
                                j.z("Collection contains no element matching the predicate.");
                                return null;
                            }
                            Measurable measurable = (Measurable) list.get(i19);
                            if (Intrinsics.a(LayoutIdKt.a(measurable), "icon")) {
                                final Placeable placeableV2 = measurable.v(jB);
                                int iB1 = measureScope.b1(32.0f) + placeableV2.f;
                                int iB = MathKt.b(iB1 * fFloatValue);
                                Function2 function3 = function2;
                                int iB2 = measureScope.b1((function3 == null ? 16.0f : 4.0f) * 2.0f) + placeableV2.g;
                                int size2 = list.size();
                                int i20 = 0;
                                while (i20 < size2) {
                                    int i21 = size2;
                                    Measurable measurable2 = (Measurable) list.get(i20);
                                    final float f = fFloatValue;
                                    String str2 = str;
                                    if (Intrinsics.a(LayoutIdKt.a(measurable2), "indicatorRipple")) {
                                        final Placeable placeableV3 = measurable2.v(Constraints.Companion.c(iB1, iB2));
                                        int size3 = list.size();
                                        int i22 = 0;
                                        while (true) {
                                            if (i22 >= size3) {
                                                obj5 = null;
                                                break;
                                            }
                                            obj5 = list.get(i22);
                                            int i23 = size3;
                                            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj5), "indicator")) {
                                                break;
                                            }
                                            i22++;
                                            size3 = i23;
                                        }
                                        Measurable measurable3 = (Measurable) obj5;
                                        Placeable placeableV4 = measurable3 != null ? measurable3.v(Constraints.Companion.c(iB, iB2)) : null;
                                        if (function3 != null) {
                                            int size4 = list.size();
                                            int i24 = 0;
                                            while (true) {
                                                if (i24 >= size4) {
                                                    j.z(str2);
                                                    return null;
                                                }
                                                Measurable measurable4 = (Measurable) list.get(i24);
                                                if (Intrinsics.a(LayoutIdKt.a(measurable4), "label")) {
                                                    placeableV = measurable4.v(jB);
                                                    break;
                                                }
                                                i24++;
                                            }
                                        } else {
                                            placeableV = null;
                                        }
                                        if (function3 == null) {
                                            final int iF = ConstraintsKt.f(j, Math.max(placeableV2.f, Math.max(placeableV3.f, placeableV4 != null ? placeableV4.f : 0)));
                                            final int iE = ConstraintsKt.e(j, measureScope.b1(56.0f));
                                            final int i25 = (iF - placeableV2.f) / 2;
                                            final int i26 = (iE - placeableV2.g) / 2;
                                            final int i27 = (iF - placeableV3.f) / 2;
                                            final int i28 = (iE - placeableV3.g) / 2;
                                            final Placeable placeable = placeableV4;
                                            return measureScope.V(iF, iE, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeIcon$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj6) {
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj6;
                                                    Placeable placeable2 = placeable;
                                                    if (placeable2 != null) {
                                                        Placeable.PlacementScope.g(placementScope, placeable2, (iF - placeable2.f) / 2, (iE - placeable2.g) / 2);
                                                    }
                                                    Placeable.PlacementScope.g(placementScope, placeableV2, i25, i26);
                                                    Placeable.PlacementScope.g(placementScope, placeableV3, i27, i28);
                                                    return Unit.a;
                                                }
                                            });
                                        }
                                        final Placeable placeable2 = placeableV4;
                                        placeableV.getClass();
                                        float fG0 = measureScope.G0(4.0f) + measureScope.G0(4.0f) + placeableV2.g + placeableV.g;
                                        float fJ = (Constraints.j(j) - fG0) / 2.0f;
                                        float fG1 = measureScope.G0(4.0f);
                                        final float f2 = fJ < fG1 ? fG1 : fJ;
                                        float f3 = (f2 * 2.0f) + fG0;
                                        final boolean z8 = z6;
                                        final float f4 = (1.0f - f) * ((z8 ? f2 : (f3 - placeableV2.g) / 2.0f) - f2);
                                        final float fG2 = measureScope.G0(4.0f) + measureScope.G0(4.0f) + placeableV2.g + f2;
                                        final int iF2 = ConstraintsKt.f(j, Math.max(placeableV2.f, Math.max(placeableV.f, placeable2 != null ? placeable2.f : 0)));
                                        final int i29 = (iF2 - placeableV.f) / 2;
                                        final int i30 = (iF2 - placeableV2.f) / 2;
                                        final int i31 = (iF2 - placeableV3.f) / 2;
                                        final float fG3 = f2 - measureScope.G0(4.0f);
                                        return measureScope.V(iF2, MathKt.b(f3), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj6) {
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj6;
                                                float f5 = f2;
                                                float f6 = f4;
                                                Placeable placeable3 = placeable2;
                                                if (placeable3 != null) {
                                                    Placeable.PlacementScope.g(placementScope, placeable3, (iF2 - placeable3.f) / 2, MathKt.b((f5 - measureScope.G0(4.0f)) + f6));
                                                }
                                                if (z8 || f != 0.0f) {
                                                    Placeable.PlacementScope.g(placementScope, placeableV, i29, MathKt.b(fG2 + f6));
                                                }
                                                Placeable.PlacementScope.g(placementScope, placeableV2, i30, MathKt.b(f5 + f6));
                                                Placeable.PlacementScope.g(placementScope, placeableV3, i31, MathKt.b(fG3 + f6));
                                                return Unit.a;
                                            }
                                        });
                                    }
                                    i20++;
                                    fFloatValue = f;
                                    size2 = i21;
                                    str = str2;
                                }
                                j.z(str);
                                return null;
                            }
                            i19++;
                        }
                    }
                };
                composerImplO.C(objF2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF2;
            composerImplO.T(false);
            composerImplO.e(-1323940314);
            int i19 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function3 = ComposeUiNode.Companion.b;
            int i20 = i15;
            Modifier.Companion companion = Modifier.Companion.f;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function3);
            } else {
                composerImplO.A();
            }
            Function2 function4 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicy, function4);
            Function2 function5 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function5);
            Function2 function6 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                obj3 = obj4;
            } else {
                obj3 = obj4;
                if (!Intrinsics.a(composerImplO.f(), Integer.valueOf(i19))) {
                }
                l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
                composableLambdaImpl.invoke(composerImplO, Integer.valueOf(i20 & 14));
                composableLambdaImpl2.invoke(composerImplO, Integer.valueOf((i20 >> 3) & 14));
                Modifier modifierB = LayoutIdKt.b(companion, "icon");
                composerImplO.e(733328855);
                biasAlignment = Alignment.Companion.a;
                MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                i5 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function3);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC, function4);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, function5);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                    l.v(i5, composerImplO, i5, function6);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                composableLambdaImpl3.invoke(composerImplO, Integer.valueOf((i20 >> 6) & 14));
                composerImplO.T(false);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
                composerImplO.e(-753442160);
                if (function2 != null) {
                    Modifier modifierB2 = LayoutIdKt.b(companion, "label");
                    composerImplO.e(484847171);
                    if (i18 == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i17 == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objF = composerImplO.f();
                    if (!z5 || objF == obj3) {
                        function0 = function1;
                        z6 = z6;
                        objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj5) {
                                ((GraphicsLayerScope) obj5).q(z6 ? 1.0f : ((Number) function0.invoke()).floatValue());
                                return Unit.a;
                            }
                        };
                        composerImplO.C(objF);
                    } else {
                        function0 = function1;
                        z6 = z6;
                    }
                    composerImplO.T(false);
                    Modifier modifierA = GraphicsLayerModifierKt.a(modifierB2, (Function1) objF);
                    composerImplO.e(733328855);
                    MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImplO);
                    composerImplO.e(-1323940314);
                    i6 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierA);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function3);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyC2, function4);
                    Updater.a(composerImplO, persistentCompositionLocalMapO3, function5);
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i6))) {
                        l.v(i6, composerImplO, i6, function6);
                    }
                    l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                    function2 = function2;
                    z = false;
                    z2 = true;
                    e3.u((i20 >> 9) & 14, function2, composerImplO, false, true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                } else {
                    function2 = function2;
                    function0 = function1;
                    z6 = z6;
                    z = false;
                    z2 = true;
                }
                l.z(composerImplO, z, z, z2, z);
            }
            l.v(i19, composerImplO, i19, function6);
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf(i20 & 14));
            composableLambdaImpl2.invoke(composerImplO, Integer.valueOf((i20 >> 3) & 14));
            Modifier modifierB3 = LayoutIdKt.b(companion, "icon");
            composerImplO.e(733328855);
            biasAlignment = Alignment.Companion.a;
            MeasurePolicy measurePolicyC3 = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            i5 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
            ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierB3);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function3);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC3, function4);
            Updater.a(composerImplO, persistentCompositionLocalMapO4, function5);
            if (composerImplO.O) {
                l.v(i5, composerImplO, i5, function6);
            } else {
                l.v(i5, composerImplO, i5, function6);
            }
            l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
            composableLambdaImpl3.invoke(composerImplO, Integer.valueOf((i20 >> 6) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-753442160);
            if (function2 != null) {
                Modifier modifierB4 = LayoutIdKt.b(companion, "label");
                composerImplO.e(484847171);
                if (i18 == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i17 == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objF = composerImplO.f();
                if (z5) {
                    function0 = function1;
                    z6 = z6;
                    objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj5) {
                            ((GraphicsLayerScope) obj5).q(z6 ? 1.0f : ((Number) function0.invoke()).floatValue());
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                } else {
                    function0 = function1;
                    z6 = z6;
                    objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj5) {
                            ((GraphicsLayerScope) obj5).q(z6 ? 1.0f : ((Number) function0.invoke()).floatValue());
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                Modifier modifierA2 = GraphicsLayerModifierKt.a(modifierB4, (Function1) objF);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC4 = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                i6 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierA2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function3);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC4, function4);
                Updater.a(composerImplO, persistentCompositionLocalMapO5, function5);
                if (composerImplO.O) {
                    l.v(i6, composerImplO, i6, function6);
                } else {
                    l.v(i6, composerImplO, i6, function6);
                }
                l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                function2 = function2;
                z = false;
                z2 = true;
                e3.u((i20 >> 9) & 14, function2, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
            } else {
                function2 = function2;
                function0 = function1;
                z6 = z6;
                z = false;
                z2 = true;
            }
            l.z(composerImplO, z, z, z2, z);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new NavigationRailKt$NavigationRailItemLayout$3(composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, function2, z6, function0, iA);
        }
        return Unit.a;
    }
}
