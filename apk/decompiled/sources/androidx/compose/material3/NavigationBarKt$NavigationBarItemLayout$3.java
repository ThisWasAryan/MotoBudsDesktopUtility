package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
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
final class NavigationBarKt$NavigationBarItemLayout$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ ComposableLambdaImpl g;
    public final /* synthetic */ ComposableLambdaImpl h;
    public final /* synthetic */ ComposableLambdaImpl i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBarKt$NavigationBarItemLayout$3(ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, Function2 function2, boolean z, Function0 function0, int i) {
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
    /* JADX WARN: Code duplicated, block: B:107:0x0206  */
    /* JADX WARN: Code duplicated, block: B:110:0x0246  */
    /* JADX WARN: Code duplicated, block: B:111:0x024a  */
    /* JADX WARN: Code duplicated, block: B:118:0x026a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0283  */
    /* JADX WARN: Code duplicated, block: B:82:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f1  */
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
        Object obj3;
        BiasAlignment biasAlignment;
        int i4;
        ComposableLambdaImpl composableLambdaImpl;
        final Function0 function0;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objF;
        int i5;
        ComposableLambdaImpl composableLambdaImpl2;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1427075886);
        int i6 = iA & 6;
        ComposableLambdaImpl composableLambdaImpl3 = this.g;
        if (i6 == 0) {
            i = (composerImplO.k(composableLambdaImpl3) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i7 = iA & 48;
        int i8 = i;
        ComposableLambdaImpl composableLambdaImpl4 = this.h;
        if (i7 == 0) {
            i2 = (composerImplO.k(composableLambdaImpl4) ? 32 : 16) | i8;
        } else {
            i2 = i8;
        }
        int i9 = iA & 384;
        ComposableLambdaImpl composableLambdaImpl5 = this.i;
        if (i9 == 0) {
            i2 |= composerImplO.k(composableLambdaImpl5) ? 256 : 128;
        }
        int i10 = iA & 3072;
        int i11 = i2;
        final Function2 function2 = this.j;
        if (i10 == 0) {
            i3 = (composerImplO.k(function2) ? 2048 : 1024) | i11;
        } else {
            i3 = i11;
        }
        int i12 = iA & 24576;
        int i13 = i3;
        final boolean z6 = this.k;
        if (i12 == 0) {
            i13 = (composerImplO.c(z6) ? 16384 : 8192) | i13;
        }
        int i14 = 196608 & iA;
        final Function0 function1 = this.l;
        if (i14 == 0) {
            i13 |= composerImplO.k(function1) ? 131072 : 65536;
        }
        if ((74899 & i13) == 74898 && composerImplO.r()) {
            composerImplO.v();
            composableLambdaImpl2 = composableLambdaImpl5;
            function0 = function1;
        } else {
            composerImplO.e(-1250032068);
            int i15 = 458752 & i13;
            int i16 = 57344 & i13;
            boolean z7 = ((i13 & 7168) == 2048) | (i15 == 131072) | (i16 == 16384);
            Object objF2 = composerImplO.f();
            Object obj4 = Composer.Companion.a;
            if (z7 || objF2 == obj4) {
                objF2 = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult a(final MeasureScope measureScope, List list, long j) {
                        Object obj5;
                        Placeable placeableV;
                        final float fFloatValue = ((Number) function1.invoke()).floatValue();
                        long jB = Constraints.b(j, 0, 0, 0, 0, 10);
                        int size = list.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            Measurable measurable = (Measurable) list.get(i17);
                            if (Intrinsics.a(LayoutIdKt.a(measurable), "icon")) {
                                final Placeable placeableV2 = measurable.v(jB);
                                int iB1 = measureScope.b1(40.0f) + placeableV2.f;
                                int iB = MathKt.b(iB1 * fFloatValue);
                                int iB2 = measureScope.b1(8.0f) + placeableV2.g;
                                int size2 = list.size();
                                for (int i18 = 0; i18 < size2; i18++) {
                                    Measurable measurable2 = (Measurable) list.get(i18);
                                    if (Intrinsics.a(LayoutIdKt.a(measurable2), "indicatorRipple")) {
                                        final Placeable placeableV3 = measurable2.v(Constraints.Companion.c(iB1, iB2));
                                        int size3 = list.size();
                                        int i19 = 0;
                                        while (true) {
                                            if (i19 >= size3) {
                                                obj5 = null;
                                                break;
                                            }
                                            obj5 = list.get(i19);
                                            if (Intrinsics.a(LayoutIdKt.a((Measurable) obj5), "indicator")) {
                                                break;
                                            }
                                            i19++;
                                        }
                                        Measurable measurable3 = (Measurable) obj5;
                                        final Placeable placeableV4 = measurable3 != null ? measurable3.v(Constraints.Companion.c(iB, iB2)) : null;
                                        Function2 function3 = function2;
                                        if (function3 != null) {
                                            int size4 = list.size();
                                            int i20 = 0;
                                            while (true) {
                                                if (i20 >= size4) {
                                                    j.z("Collection contains no element matching the predicate.");
                                                    return null;
                                                }
                                                Measurable measurable4 = (Measurable) list.get(i20);
                                                if (Intrinsics.a(LayoutIdKt.a(measurable4), "label")) {
                                                    placeableV = measurable4.v(jB);
                                                    break;
                                                }
                                                i20++;
                                            }
                                        } else {
                                            placeableV = null;
                                        }
                                        if (function3 == null) {
                                            final int i21 = Constraints.i(j);
                                            final int iE = ConstraintsKt.e(j, measureScope.b1(80.0f));
                                            final int i22 = (i21 - placeableV2.f) / 2;
                                            final int i23 = (iE - placeableV2.g) / 2;
                                            final int i24 = (i21 - placeableV3.f) / 2;
                                            final int i25 = (iE - placeableV3.g) / 2;
                                            return measureScope.V(i21, iE, EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj6) {
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj6;
                                                    Placeable placeable = placeableV4;
                                                    if (placeable != null) {
                                                        Placeable.PlacementScope.g(placementScope, placeable, (i21 - placeable.f) / 2, (iE - placeable.g) / 2);
                                                    }
                                                    Placeable.PlacementScope.g(placementScope, placeableV2, i22, i23);
                                                    Placeable.PlacementScope.g(placementScope, placeableV3, i24, i25);
                                                    return Unit.a;
                                                }
                                            });
                                        }
                                        final Placeable placeable = placeableV4;
                                        placeableV.getClass();
                                        float fG0 = measureScope.G0(4.0f) + measureScope.G0(4.0f) + placeableV2.g + placeableV.g;
                                        float fJ = (Constraints.j(j) - fG0) / 2.0f;
                                        float fG1 = measureScope.G0(4.0f);
                                        if (fJ < fG1) {
                                            fJ = fG1;
                                        }
                                        float f = (fJ * 2.0f) + fG0;
                                        final boolean z8 = z6;
                                        final float f2 = (1.0f - fFloatValue) * ((z8 ? fJ : (f - placeableV2.g) / 2.0f) - fJ);
                                        final float fG2 = measureScope.G0(4.0f) + measureScope.G0(4.0f) + placeableV2.g + fJ;
                                        final int i26 = Constraints.i(j);
                                        final int i27 = (i26 - placeableV.f) / 2;
                                        final int i28 = (i26 - placeableV2.f) / 2;
                                        final int i29 = (i26 - placeableV3.f) / 2;
                                        final float fG3 = fJ - measureScope.G0(4.0f);
                                        final Placeable placeable2 = placeableV;
                                        final float f3 = fJ;
                                        return measureScope.V(i26, MathKt.b(f), EmptyMap.f, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj6) {
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj6;
                                                float f4 = f3;
                                                float f5 = f2;
                                                Placeable placeable3 = placeable;
                                                if (placeable3 != null) {
                                                    Placeable.PlacementScope.g(placementScope, placeable3, (i26 - placeable3.f) / 2, MathKt.b((f4 - measureScope.b1(4.0f)) + f5));
                                                }
                                                if (z8 || fFloatValue != 0.0f) {
                                                    Placeable.PlacementScope.g(placementScope, placeable2, i27, MathKt.b(fG2 + f5));
                                                }
                                                Placeable.PlacementScope.g(placementScope, placeableV2, i28, MathKt.b(f4 + f5));
                                                Placeable.PlacementScope.g(placementScope, placeableV3, i29, MathKt.b(fG3 + f5));
                                                return Unit.a;
                                            }
                                        });
                                    }
                                }
                                j.z("Collection contains no element matching the predicate.");
                                return null;
                            }
                        }
                        j.z("Collection contains no element matching the predicate.");
                        return null;
                    }
                };
                composerImplO.C(objF2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF2;
            composerImplO.T(false);
            composerImplO.e(-1323940314);
            int i17 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function3 = ComposeUiNode.Companion.b;
            int i18 = i13;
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
                if (!Intrinsics.a(composerImplO.f(), Integer.valueOf(i17))) {
                }
                l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
                composableLambdaImpl3.invoke(composerImplO, Integer.valueOf(i18 & 14));
                composableLambdaImpl4.invoke(composerImplO, Integer.valueOf((i18 >> 3) & 14));
                Modifier modifierB = LayoutIdKt.b(companion, "icon");
                composerImplO.e(733328855);
                biasAlignment = Alignment.Companion.a;
                MeasurePolicy measurePolicyC = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                i4 = composerImplO.P;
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
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i4))) {
                    l.v(i4, composerImplO, i4, function6);
                }
                l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
                composableLambdaImpl5.invoke(composerImplO, Integer.valueOf((i18 >> 6) & 14));
                composerImplO.T(false);
                composerImplO.T(true);
                composerImplO.T(false);
                composerImplO.T(false);
                composerImplO.e(-1250032400);
                if (function2 != null) {
                    Modifier modifierB2 = LayoutIdKt.b(companion, "label");
                    composerImplO.e(1836184867);
                    if (i16 == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i15 == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objF = composerImplO.f();
                    if (!z5 || objF == obj3) {
                        function0 = function1;
                        z6 = z6;
                        objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1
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
                    Modifier modifierH = PaddingKt.h(GraphicsLayerModifierKt.a(modifierB2, (Function1) objF), 4.0f, 0.0f, 2);
                    composerImplO.e(733328855);
                    MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImplO);
                    composerImplO.e(-1323940314);
                    i5 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                    ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierH);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function3);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyC2, function4);
                    Updater.a(composerImplO, persistentCompositionLocalMapO3, function5);
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                        l.v(i5, composerImplO, i5, function6);
                    }
                    l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                    function2 = function2;
                    z = false;
                    z2 = true;
                    e3.u((i18 >> 9) & 14, function2, composerImplO, false, true);
                    composerImplO.T(false);
                    composerImplO.T(false);
                    composableLambdaImpl = composableLambdaImpl5;
                } else {
                    composableLambdaImpl = composableLambdaImpl5;
                    function2 = function2;
                    function0 = function1;
                    z6 = z6;
                    z = false;
                    z2 = true;
                }
                l.z(composerImplO, z, z, z2, z);
                composableLambdaImpl2 = composableLambdaImpl;
            }
            l.v(i17, composerImplO, i17, function6);
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            composableLambdaImpl3.invoke(composerImplO, Integer.valueOf(i18 & 14));
            composableLambdaImpl4.invoke(composerImplO, Integer.valueOf((i18 >> 3) & 14));
            Modifier modifierB3 = LayoutIdKt.b(companion, "icon");
            composerImplO.e(733328855);
            biasAlignment = Alignment.Companion.a;
            MeasurePolicy measurePolicyC3 = BoxKt.c(biasAlignment, false, composerImplO);
            composerImplO.e(-1323940314);
            i4 = composerImplO.P;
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
                l.v(i4, composerImplO, i4, function6);
            } else {
                l.v(i4, composerImplO, i4, function6);
            }
            l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
            composableLambdaImpl5.invoke(composerImplO, Integer.valueOf((i18 >> 6) & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-1250032400);
            if (function2 != null) {
                Modifier modifierB4 = LayoutIdKt.b(companion, "label");
                composerImplO.e(1836184867);
                if (i16 == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i15 == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objF = composerImplO.f();
                if (z5) {
                    function0 = function1;
                    z6 = z6;
                    objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1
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
                    objF = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1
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
                Modifier modifierH2 = PaddingKt.h(GraphicsLayerModifierKt.a(modifierB4, (Function1) objF), 4.0f, 0.0f, 2);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC4 = BoxKt.c(biasAlignment, false, composerImplO);
                composerImplO.e(-1323940314);
                i5 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierH2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function3);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC4, function4);
                Updater.a(composerImplO, persistentCompositionLocalMapO5, function5);
                if (composerImplO.O) {
                    l.v(i5, composerImplO, i5, function6);
                } else {
                    l.v(i5, composerImplO, i5, function6);
                }
                l.y(composerImplO, composableLambdaImplC5, composerImplO, 0, 2058660585);
                function2 = function2;
                z = false;
                z2 = true;
                e3.u((i18 >> 9) & 14, function2, composerImplO, false, true);
                composerImplO.T(false);
                composerImplO.T(false);
                composableLambdaImpl = composableLambdaImpl5;
            } else {
                composableLambdaImpl = composableLambdaImpl5;
                function2 = function2;
                function0 = function1;
                z6 = z6;
                z = false;
                z2 = true;
            }
            l.z(composerImplO, z, z, z2, z);
            composableLambdaImpl2 = composableLambdaImpl;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new NavigationBarKt$NavigationBarItemLayout$3(composableLambdaImpl3, composableLambdaImpl4, composableLambdaImpl2, function2, z6, function0, iA);
        }
        return Unit.a;
    }
}
