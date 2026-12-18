package androidx.compose.material3;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class FloatingActionButtonKt$FloatingActionButton$4 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ Shape i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ FloatingActionButtonElevation l;
    public final /* synthetic */ MutableInteractionSource m;
    public final /* synthetic */ ComposableLambdaImpl n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonKt$FloatingActionButton$4(Function0 function0, Modifier modifier, Shape shape, long j, long j2, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.g = function0;
        this.h = modifier;
        this.i = shape;
        this.j = j;
        this.k = j2;
        this.l = floatingActionButtonElevation;
        this.m = mutableInteractionSource;
        this.n = composableLambdaImpl;
        this.o = i;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134  */
    /* JADX WARN: Code duplicated, block: B:96:0x0174  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        boolean z;
        Object objF;
        boolean z2;
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable;
        boolean zK;
        Object objF2;
        boolean zK2;
        Object objF3;
        ComposerImpl composerImpl;
        long j;
        long j2;
        Function0 function0;
        Shape shape;
        MutableInteractionSource mutableInteractionSource;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.o | 1);
        int i3 = FloatingActionButtonKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-731723913);
        int i4 = iA & 6;
        Function0 function1 = this.g;
        if (i4 == 0) {
            i = (composerImplO.k(function1) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i5 = iA & 48;
        Modifier modifier = this.h;
        if (i5 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i6 = iA & 384;
        Shape shape2 = this.i;
        if (i6 == 0) {
            i |= composerImplO.I(shape2) ? 256 : 128;
        }
        int i7 = iA & 3072;
        long j3 = this.j;
        if (i7 == 0) {
            i |= composerImplO.i(j3) ? 2048 : 1024;
        }
        int i8 = iA & 24576;
        final long j4 = this.k;
        if (i8 == 0) {
            i |= composerImplO.i(j4) ? 16384 : 8192;
        }
        int i9 = 196608 & iA;
        FloatingActionButtonElevation floatingActionButtonElevation = this.l;
        if (i9 == 0) {
            i |= composerImplO.I(floatingActionButtonElevation) ? 131072 : 65536;
        }
        int i10 = 1572864 & iA;
        MutableInteractionSource mutableInteractionSource2 = this.m;
        if (i10 == 0) {
            i |= composerImplO.I(mutableInteractionSource2) ? 1048576 : 524288;
        }
        int i11 = 12582912 & iA;
        final ComposableLambdaImpl composableLambdaImpl = this.n;
        if (i11 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if ((4793491 & i) == 4793490 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            function0 = function1;
            shape = shape2;
            j = j3;
            j2 = j4;
            mutableInteractionSource = mutableInteractionSource2;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            Modifier modifierB = SemanticsModifierKt.b(modifier, false, FloatingActionButtonKt$FloatingActionButton$2.g);
            floatingActionButtonElevation.getClass();
            int i12 = ((i >> 18) & 14) | ((i >> 12) & 112);
            composerImplO.e(-424810125);
            composerImplO.e(-1845106002);
            composerImplO.e(1849274698);
            int i13 = (i12 & 14) ^ 6;
            if (i13 <= 4 || !composerImplO.I(mutableInteractionSource2)) {
                i2 = i;
                if ((i12 & 6) != 4) {
                    z = false;
                }
                objF = composerImplO.f();
                z2 = z;
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (z2 || objF == composer$Companion$Empty$1) {
                    objF = new FloatingActionButtonElevationAnimatable();
                    composerImplO.C(objF);
                }
                floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) objF;
                composerImplO.T(false);
                composerImplO.e(1849275046);
                zK = composerImplO.k(floatingActionButtonElevationAnimatable) | ((((i12 & 112) ^ 48) <= 32 && composerImplO.I(floatingActionButtonElevation)) || (i12 & 48) == 32);
                objF2 = composerImplO.f();
                if (zK || objF2 == composer$Companion$Empty$1) {
                    objF2 = new FloatingActionButtonElevation$animateElevation$1$1(floatingActionButtonElevationAnimatable, floatingActionButtonElevation, null);
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, floatingActionButtonElevation, (Function2) objF2);
                composerImplO.e(1849275366);
                zK2 = ((i13 <= 4 && composerImplO.I(mutableInteractionSource2)) || (i12 & 6) == 4) | composerImplO.k(floatingActionButtonElevationAnimatable);
                objF3 = composerImplO.f();
                if (zK2 || objF3 == composer$Companion$Empty$1) {
                    objF3 = new FloatingActionButtonElevation$animateElevation$2$1(mutableInteractionSource2, floatingActionButtonElevationAnimatable, null);
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                AnimationState animationState = floatingActionButtonElevationAnimatable.a.c;
                composerImplO.T(false);
                composerImplO.T(false);
                int i14 = i2 << 3;
                int i15 = (i2 & 14) | (i14 & 7168) | (57344 & i14) | (i14 & 458752) | (1879048192 & (i2 << 9));
                composerImpl = composerImplO;
                j = j3;
                j2 = j4;
                function0 = function1;
                shape = shape2;
                SurfaceKt.c(function0, modifierB, false, shape, j, j2, 6.0f, ((Dp) animationState.g.getF()).f, null, mutableInteractionSource2, ComposableLambdaKt.b(composerImplO, 1249316354, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Composer composer = (Composer) obj3;
                        if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                            composer.v();
                        } else {
                            TextStyle textStyleA = TypographyKt.a(MaterialTheme.b(composer), TypographyKeyTokens.i);
                            final ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            ProvideContentColorTextStyleKt.a(j4, textStyleA, ComposableLambdaKt.b(composer, -1771489750, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    Composer composer2 = (Composer) obj5;
                                    if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                        composer2.v();
                                    } else {
                                        Modifier modifierA = SizeKt.a(Modifier.Companion.f, 56.0f, 56.0f);
                                        composer2.e(733328855);
                                        MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                                        composer2.e(-1323940314);
                                        int p = composer2.getP();
                                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                                        ComposeUiNode.b.getClass();
                                        Function0 function2 = ComposeUiNode.Companion.b;
                                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                        if (composer2.s() == null) {
                                            ComposablesKt.b();
                                            throw null;
                                        }
                                        composer2.q();
                                        if (composer2.getO()) {
                                            composer2.t(function2);
                                        } else {
                                            composer2.A();
                                        }
                                        Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                        Function2 function3 = ComposeUiNode.Companion.j;
                                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                            e3.t(p, composer2, p, function3);
                                        }
                                        e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                                        composableLambdaImpl2.invoke(composer2, 0);
                                        composer2.G();
                                        composer2.H();
                                        composer2.G();
                                        composer2.G();
                                    }
                                    return Unit.a;
                                }
                            }), composer, 384);
                        }
                        return Unit.a;
                    }
                }), composerImpl, i15, 260);
                mutableInteractionSource = mutableInteractionSource2;
            } else {
                i2 = i;
            }
            z = true;
            objF = composerImplO.f();
            z2 = z;
            Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
            if (z2) {
                objF = new FloatingActionButtonElevationAnimatable();
                composerImplO.C(objF);
            } else {
                objF = new FloatingActionButtonElevationAnimatable();
                composerImplO.C(objF);
            }
            floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) objF;
            composerImplO.T(false);
            composerImplO.e(1849275046);
            zK = composerImplO.k(floatingActionButtonElevationAnimatable) | ((((i12 & 112) ^ 48) <= 32 && composerImplO.I(floatingActionButtonElevation)) || (i12 & 48) == 32);
            objF2 = composerImplO.f();
            if (zK) {
                objF2 = new FloatingActionButtonElevation$animateElevation$1$1(floatingActionButtonElevationAnimatable, floatingActionButtonElevation, null);
                composerImplO.C(objF2);
            } else {
                objF2 = new FloatingActionButtonElevation$animateElevation$1$1(floatingActionButtonElevationAnimatable, floatingActionButtonElevation, null);
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, floatingActionButtonElevation, (Function2) objF2);
            composerImplO.e(1849275366);
            zK2 = ((i13 <= 4 && composerImplO.I(mutableInteractionSource2)) || (i12 & 6) == 4) | composerImplO.k(floatingActionButtonElevationAnimatable);
            objF3 = composerImplO.f();
            if (zK2) {
                objF3 = new FloatingActionButtonElevation$animateElevation$2$1(mutableInteractionSource2, floatingActionButtonElevationAnimatable, null);
                composerImplO.C(objF3);
            } else {
                objF3 = new FloatingActionButtonElevation$animateElevation$2$1(mutableInteractionSource2, floatingActionButtonElevationAnimatable, null);
                composerImplO.C(objF3);
            }
            composerImplO.T(false);
            EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
            AnimationState animationState2 = floatingActionButtonElevationAnimatable.a.c;
            composerImplO.T(false);
            composerImplO.T(false);
            int i16 = i2 << 3;
            int i17 = (i2 & 14) | (i16 & 7168) | (57344 & i16) | (i16 & 458752) | (1879048192 & (i2 << 9));
            composerImpl = composerImplO;
            j = j3;
            j2 = j4;
            function0 = function1;
            shape = shape2;
            SurfaceKt.c(function0, modifierB, false, shape, j, j2, 6.0f, ((Dp) animationState2.g.getF()).f, null, mutableInteractionSource2, ComposableLambdaKt.b(composerImplO, 1249316354, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        TextStyle textStyleA = TypographyKt.a(MaterialTheme.b(composer), TypographyKeyTokens.i);
                        final ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        ProvideContentColorTextStyleKt.a(j4, textStyleA, ComposableLambdaKt.b(composer, -1771489750, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3.1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                Composer composer2 = (Composer) obj5;
                                if ((((Number) obj6).intValue() & 3) == 2 && composer2.r()) {
                                    composer2.v();
                                } else {
                                    Modifier modifierA = SizeKt.a(Modifier.Companion.f, 56.0f, 56.0f);
                                    composer2.e(733328855);
                                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composer2);
                                    composer2.e(-1323940314);
                                    int p = composer2.getP();
                                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                                    ComposeUiNode.b.getClass();
                                    Function0 function2 = ComposeUiNode.Companion.b;
                                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                                    if (composer2.s() == null) {
                                        ComposablesKt.b();
                                        throw null;
                                    }
                                    composer2.q();
                                    if (composer2.getO()) {
                                        composer2.t(function2);
                                    } else {
                                        composer2.A();
                                    }
                                    Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                                    Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                    Function2 function3 = ComposeUiNode.Companion.j;
                                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                        e3.t(p, composer2, p, function3);
                                    }
                                    e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                                    composableLambdaImpl2.invoke(composer2, 0);
                                    composer2.G();
                                    composer2.H();
                                    composer2.G();
                                    composer2.G();
                                }
                                return Unit.a;
                            }
                        }), composer, 384);
                    }
                    return Unit.a;
                }
            }), composerImpl, i17, 260);
            mutableInteractionSource = mutableInteractionSource2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new FloatingActionButtonKt$FloatingActionButton$4(function0, modifier, shape, j, j2, floatingActionButtonElevation, mutableInteractionSource, composableLambdaImpl, iA);
        }
        return Unit.a;
    }
}
