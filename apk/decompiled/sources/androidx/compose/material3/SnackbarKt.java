package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnackbarKt {
    public static final void a(final Modifier modifier, final Function2 function2, final Function2 function3, final Shape shape, final long j, final long j2, final long j3, final long j4, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        Function2 function4;
        int i3;
        ComposableLambdaImpl composableLambdaImpl2;
        ComposerImpl composerImplO = composer.o(-1235788955);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function4 = function2;
            i2 |= composerImplO.k(function4) ? 32 : 16;
        } else {
            function4 = function2;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.c(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(shape) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.i(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImplO.i(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImplO.i(j3) ? 8388608 : 4194304;
        }
        int i4 = i2;
        if ((100663296 & i) == 0) {
            i3 = i4 | (composerImplO.i(j4) ? 67108864 : 33554432);
        } else {
            i3 = i4;
        }
        if ((805306368 & i) == 0) {
            composableLambdaImpl2 = composableLambdaImpl;
            i3 |= composerImplO.k(composableLambdaImpl2) ? 536870912 : 268435456;
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
        }
        int i5 = i3;
        if ((306783379 & i5) == 306783378 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            final Function2 function5 = function4;
            final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
            int i6 = i5 >> 9;
            SurfaceKt.a(modifier, shape, j, j2, 0.0f, 6.0f, null, ComposableLambdaKt.b(composerImplO, -1829663446, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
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
                        TextStyle textStyleA = TypographyKt.a(MaterialTheme.b(composer2), TypographyKeyTokens.g);
                        final TextStyle textStyleA2 = TypographyKt.a(MaterialTheme.b(composer2), TypographyKeyTokens.i);
                        ProvidedValue providedValueB = TextKt.a.b(textStyleA);
                        final long j5 = j3;
                        final long j6 = j4;
                        final Function2 function6 = function5;
                        final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                        final Function2 function7 = function3;
                        CompositionLocalKt.a(providedValueB, ComposableLambdaKt.b(composer2, 835891690, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Composer composer3 = (Composer) obj3;
                                if ((((Number) obj4).intValue() & 3) == 2 && composer3.r()) {
                                    composer3.v();
                                } else {
                                    Function2 function8 = function6;
                                    ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl4;
                                    if (function8 == null) {
                                        composer3.e(-2104362406);
                                        SnackbarKt.c(composableLambdaImpl5, null, function7, textStyleA2, j5, j6, composer3, 48);
                                        composer3.G();
                                    } else {
                                        composer3.e(-2104361812);
                                        SnackbarKt.c(composableLambdaImpl5, function6, function7, textStyleA2, j5, j6, composer3, 0);
                                        composer3.G();
                                    }
                                }
                                return Unit.a;
                            }
                        }), composer2, 48);
                    }
                    return Unit.a;
                }
            }), composerImplO, (i5 & 14) | 12779520 | (i6 & 112) | (i6 & 896) | (i6 & 7168), 80);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    SnackbarKt.a(modifier, function2, function3, shape, j, j2, j3, j4, composableLambdaImpl, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final SnackbarData snackbarData, Modifier modifier, Shape shape, long j, long j2, long j3, long j4, long j5, Composer composer, final int i) {
        int i2;
        long jD;
        Modifier modifier2;
        long j6;
        long j7;
        long j8;
        long j9;
        Shape shape2;
        int i3;
        ComposerImpl composerImpl;
        final Modifier modifier3;
        final long j10;
        final Shape shape3;
        final long j11;
        final long j12;
        final long j13;
        final long j14;
        ComposerImpl composerImplO = composer.o(274621471);
        if ((i & 6) == 0) {
            i2 = (composerImplO.I(snackbarData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if ((38347923 & i4) == 38347922 && composerImplO.r()) {
            composerImplO.v();
            modifier3 = modifier;
            shape3 = shape;
            j11 = j;
            j12 = j2;
            j10 = j3;
            j13 = j4;
            j14 = j5;
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                composerImplO.e(-551629101);
                Shape shapeA = ShapesKt.a(ShapeKeyTokens.f, composerImplO);
                composerImplO.G();
                composerImplO.e(987938253);
                long jD2 = ColorSchemeKt.d(ColorSchemeKeyTokens.h, composerImplO);
                composerImplO.G();
                composerImplO.e(1021310823);
                ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.f;
                long jD3 = ColorSchemeKt.d(colorSchemeKeyTokens, composerImplO);
                composerImplO.G();
                composerImplO.e(743425465);
                ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.g;
                jD = ColorSchemeKt.d(colorSchemeKeyTokens2, composerImplO);
                composerImplO.T(false);
                composerImplO.e(-1313141593);
                long jD4 = ColorSchemeKt.d(colorSchemeKeyTokens2, composerImplO);
                composerImplO.G();
                composerImplO.e(-528602817);
                long jD5 = ColorSchemeKt.d(colorSchemeKeyTokens, composerImplO);
                composerImplO.G();
                modifier2 = Modifier.Companion.f;
                j6 = jD2;
                j7 = jD3;
                j8 = jD4;
                j9 = jD5;
                shape2 = shapeA;
                i3 = i4 & (-268434433);
            } else {
                composerImplO.v();
                i3 = i4 & (-268434433);
                modifier2 = modifier;
                shape2 = shape;
                j6 = j;
                j7 = j2;
                jD = j3;
                j8 = j4;
                j9 = j5;
            }
            composerImplO.U();
            snackbarData.b().getClass();
            snackbarData.b().getClass();
            composerImpl = composerImplO;
            a(PaddingKt.f(modifier2, 12.0f), null, null, shape2, j6, j7, j8, j9, ComposableLambdaKt.b(composerImplO, -1266389126, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        snackbarData.b().getClass();
                        TextKt.b(null, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    }
                    return Unit.a;
                }
            }), composerImpl, ((i3 << 3) & 7168) | 805306368);
            modifier3 = modifier2;
            j10 = jD;
            shape3 = shape2;
            j11 = j6;
            j12 = j7;
            j13 = j8;
            j14 = j9;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    SnackbarKt.b(snackbarData, modifier3, shape3, j11, j12, j10, j13, j14, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final ComposableLambdaImpl composableLambdaImpl, Function2 function2, Function2 function3, TextStyle textStyle, final long j, long j2, Composer composer, final int i) {
        int i2;
        boolean z;
        Function2 function4;
        long j3;
        boolean z2;
        final Function2 function5 = function3;
        final TextStyle textStyle2 = textStyle;
        ComposerImpl composerImplO = composer.o(-903235475);
        if ((i & 6) == 0) {
            i2 = (composerImplO.k(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.k(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.k(function5) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(textStyle2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.i(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.i(j2) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
            j3 = j2;
            function4 = function2;
        } else {
            float f = function5 == null ? 8.0f : 0.0f;
            Modifier.Companion companion = Modifier.Companion.f;
            Modifier modifierJ = PaddingKt.j(companion, 16.0f, 0.0f, f, 0.0f, 10);
            composerImplO.e(44739392);
            Object objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                objF = new SnackbarKt$OneRowSnackbar$2$1();
                composerImplO.C(objF);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objF;
            composerImplO.T(false);
            composerImplO.e(-1323940314);
            int i3 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            int i4 = i2;
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierJ);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Function2 function6 = ComposeUiNode.Companion.g;
            Updater.a(composerImplO, measurePolicy, function6);
            Function2 function7 = ComposeUiNode.Companion.f;
            Updater.a(composerImplO, persistentCompositionLocalMapO, function7);
            Function2 function8 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i3))) {
                l.v(i3, composerImplO, i3, function8);
            }
            l.y(composerImplO, composableLambdaImplC, composerImplO, 0, 2058660585);
            Modifier modifierH = PaddingKt.h(LayoutIdKt.b(companion, "text"), 0.0f, 6.0f, 1);
            composerImplO.e(733328855);
            BiasAlignment biasAlignment = Alignment.Companion.a;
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
            Updater.a(composerImplO, measurePolicyC, function6);
            Updater.a(composerImplO, persistentCompositionLocalMapO2, function7);
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i5))) {
                l.v(i5, composerImplO, i5, function8);
            }
            l.y(composerImplO, composableLambdaImplC2, composerImplO, 0, 2058660585);
            composableLambdaImpl.invoke(composerImplO, Integer.valueOf(i4 & 14));
            composerImplO.T(false);
            composerImplO.T(true);
            composerImplO.T(false);
            composerImplO.T(false);
            composerImplO.e(-167734260);
            if (function2 != null) {
                Modifier modifierB = LayoutIdKt.b(companion, "action");
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC2 = BoxKt.c(biasAlignment, false, composerImplO);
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
                Updater.a(composerImplO, measurePolicyC2, function6);
                Updater.a(composerImplO, persistentCompositionLocalMapO3, function7);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i6))) {
                    l.v(i6, composerImplO, i6, function8);
                }
                l.y(composerImplO, composableLambdaImplC3, composerImplO, 0, 2058660585);
                textStyle2 = textStyle;
                function4 = function2;
                CompositionLocalKt.b(new ProvidedValue[]{ContentColorKt.a.b(new Color(j)), TextKt.a.b(textStyle2)}, function4, composerImplO, i4 & 112);
                z = false;
                l.z(composerImplO, false, true, false, false);
            } else {
                textStyle2 = textStyle;
                z = false;
                function4 = function2;
            }
            composerImplO.T(z);
            composerImplO.e(44738899);
            if (function3 != null) {
                Modifier modifierB2 = LayoutIdKt.b(companion, "dismissAction");
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC3 = BoxKt.c(biasAlignment, z, composerImplO);
                composerImplO.e(-1323940314);
                int i7 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierB2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function0);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC3, function6);
                Updater.a(composerImplO, persistentCompositionLocalMapO4, function7);
                if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                    l.v(i7, composerImplO, i7, function8);
                }
                l.y(composerImplO, composableLambdaImplC4, composerImplO, 0, 2058660585);
                j3 = j2;
                function5 = function3;
                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j3)), function5, composerImplO, (i4 >> 3) & 112);
                z2 = true;
                z = false;
                l.z(composerImplO, false, true, false, false);
            } else {
                function5 = function3;
                j3 = j2;
                z2 = true;
            }
            l.z(composerImplO, z, z, z2, z);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            final Function2 function9 = function4;
            final long j4 = j3;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    SnackbarKt.c(composableLambdaImpl, function9, function5, textStyle2, j, j4, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
