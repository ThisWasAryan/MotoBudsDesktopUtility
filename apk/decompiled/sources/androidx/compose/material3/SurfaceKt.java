package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SurfaceKt {
    public static final DynamicProvidableCompositionLocal a = new DynamicProvidableCompositionLocal(SurfaceKt$LocalAbsoluteTonalElevation$1.g);

    public static final void a(final Modifier modifier, Shape shape, final long j, long j2, float f, float f2, BorderStroke borderStroke, final ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        composer.e(-513881741);
        if ((i2 & 2) != 0) {
            shape = RectangleShapeKt.a;
        }
        final Shape shape2 = shape;
        long jB = (i2 & 8) != 0 ? ColorSchemeKt.b(j, composer) : j2;
        float f3 = (i2 & 16) != 0 ? 0.0f : f;
        final float f4 = (i2 & 32) != 0 ? 0.0f : f2;
        final BorderStroke borderStroke2 = (i2 & 64) != 0 ? null : borderStroke;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = a;
        final float f5 = ((Dp) composer.w(dynamicProvidableCompositionLocal)).f + f3;
        CompositionLocalKt.b(new ProvidedValue[]{ContentColorKt.a.b(new Color(jB)), dynamicProvidableCompositionLocal.b(new Dp(f5))}, ComposableLambdaKt.b(composer, -70914509, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$1

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            final class AnonymousClass2 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
                public static final AnonymousClass2 g = new AnonymousClass2(1);

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    SemanticsPropertiesKt.j((SemanticsPropertyReceiver) obj);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            @DebugMetadata(c = "androidx.compose.material3.SurfaceKt$Surface$1$3", f = "Surface.kt", l = {}, m = "invokeSuspend")
            final class AnonymousClass3 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((PointerInputScope) obj, (Continuation) obj2);
                    Unit unit = Unit.a;
                    anonymousClass3.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    ResultKt.b(obj);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer2 = (Composer) obj;
                int iIntValue = ((Number) obj2).intValue() & 3;
                Unit unit = Unit.a;
                if (iIntValue == 2 && composer2.r()) {
                    composer2.v();
                    return unit;
                }
                Modifier modifierA = SuspendingPointerInputFilterKt.a(SemanticsModifierKt.b(SurfaceKt.d(modifier, shape2, SurfaceKt.e(j, f5, composer2), borderStroke2, ((Density) composer2.w(CompositionLocalsKt.e)).G0(f4)), false, AnonymousClass2.g), unit, new AnonymousClass3(2, null));
                composer2.e(733328855);
                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer2);
                composer2.e(-1323940314);
                int p = composer2.getP();
                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                ComposeUiNode.b.getClass();
                Function0 function0 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                if (composer2.s() == null) {
                    ComposablesKt.b();
                    throw null;
                }
                composer2.q();
                if (composer2.getO()) {
                    composer2.t(function0);
                } else {
                    composer2.A();
                }
                Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                Function2 function2 = ComposeUiNode.Companion.j;
                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                    e3.t(p, composer2, p, function2);
                }
                e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                composableLambdaImpl.invoke(composer2, 0);
                composer2.G();
                composer2.H();
                composer2.G();
                composer2.G();
                return unit;
            }
        }), composer, 48);
        composer.G();
    }

    public static final void b(final boolean z, final Function0 function0, final Modifier modifier, boolean z2, final Shape shape, final long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        final MutableInteractionSource mutableInteractionSource2;
        composer.e(540296512);
        final boolean z3 = (i2 & 8) != 0 ? true : z2;
        long jB = (i2 & 64) != 0 ? ColorSchemeKt.b(j, composer) : j2;
        float f3 = (i2 & 128) != 0 ? 0.0f : f;
        final float f4 = (i2 & 256) != 0 ? 0.0f : f2;
        final BorderStroke borderStroke2 = (i2 & 512) != 0 ? null : borderStroke;
        if ((i2 & 1024) != 0) {
            composer.e(-746935250);
            Object objF = composer.f();
            if (objF == Composer.Companion.a) {
                objF = InteractionSourceKt.a();
                composer.C(objF);
            }
            composer.G();
            mutableInteractionSource2 = (MutableInteractionSource) objF;
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
        }
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = a;
        final float f5 = ((Dp) composer.w(dynamicProvidableCompositionLocal)).f + f3;
        CompositionLocalKt.b(new ProvidedValue[]{ContentColorKt.a.b(new Color(jB)), dynamicProvidableCompositionLocal.b(new Dp(f5))}, ComposableLambdaKt.b(composer, -1164547968, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$5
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
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.a;
                    Modifier modifierA = SelectableKt.a(SurfaceKt.d(modifier.K(MinimumInteractiveModifier.f), shape, SurfaceKt.e(j, f5, composer2), borderStroke2, ((Density) composer2.w(CompositionLocalsKt.e)).G0(f4)), z, mutableInteractionSource2, RippleKt.a(false, 0.0f, 0L, composer2, 0, 7), z3, null, function0);
                    composer2.e(733328855);
                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer2);
                    composer2.e(-1323940314);
                    int p = composer2.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                    ComposeUiNode.b.getClass();
                    Function0 function1 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierA);
                    if (composer2.s() == null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer2.q();
                    if (composer2.getO()) {
                        composer2.t(function1);
                    } else {
                        composer2.A();
                    }
                    Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                    Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                    Function2 function2 = ComposeUiNode.Companion.j;
                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                        e3.t(p, composer2, p, function2);
                    }
                    e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                    composableLambdaImpl.invoke(composer2, 0);
                    composer2.G();
                    composer2.H();
                    composer2.G();
                    composer2.G();
                }
                return Unit.a;
            }
        }), composer, 48);
        composer.G();
    }

    public static final void c(final Function0 function0, final Modifier modifier, boolean z, final Shape shape, final long j, long j2, float f, float f2, BorderStroke borderStroke, final MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        composer.e(-789752804);
        final boolean z2 = (i2 & 4) != 0 ? true : z;
        long jB = (i2 & 32) != 0 ? ColorSchemeKt.b(j, composer) : j2;
        float f3 = (i2 & 64) != 0 ? 0.0f : f;
        final float f4 = (i2 & 128) != 0 ? 0.0f : f2;
        final BorderStroke borderStroke2 = (i2 & 256) != 0 ? null : borderStroke;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = a;
        final float f5 = ((Dp) composer.w(dynamicProvidableCompositionLocal)).f + f3;
        CompositionLocalKt.b(new ProvidedValue[]{ContentColorKt.a.b(new Color(jB)), dynamicProvidableCompositionLocal.b(new Dp(f5))}, ComposableLambdaKt.b(composer, 1279702876, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$3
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
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.a;
                    Modifier modifierB = ClickableKt.b(SurfaceKt.d(modifier.K(MinimumInteractiveModifier.f), shape, SurfaceKt.e(j, f5, composer2), borderStroke2, ((Density) composer2.w(CompositionLocalsKt.e)).G0(f4)), mutableInteractionSource, RippleKt.a(false, 0.0f, 0L, composer2, 0, 7), z2, null, function0, 24);
                    composer2.e(733328855);
                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, true, composer2);
                    composer2.e(-1323940314);
                    int p = composer2.getP();
                    PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                    ComposeUiNode.b.getClass();
                    Function0 function1 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
                    if (composer2.s() == null) {
                        ComposablesKt.b();
                        throw null;
                    }
                    composer2.q();
                    if (composer2.getO()) {
                        composer2.t(function1);
                    } else {
                        composer2.A();
                    }
                    Updater.a(composer2, measurePolicyC, ComposeUiNode.Companion.g);
                    Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                    Function2 function2 = ComposeUiNode.Companion.j;
                    if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                        e3.t(p, composer2, p, function2);
                    }
                    e3.w(composer2, composableLambdaImplC, composer2, 0, 2058660585);
                    composableLambdaImpl.invoke(composer2, 0);
                    composer2.G();
                    composer2.H();
                    composer2.G();
                    composer2.G();
                }
                return Unit.a;
            }
        }), composer, 48);
        composer.G();
    }

    public static final Modifier d(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        return ClipKt.a(BackgroundKt.a(GraphicsLayerModifierKt.b(modifier, 0.0f, 0.0f, 0.0f, f, 0.0f, shape, false, 124895).K(borderStroke != null ? new BorderModifierNodeElement(borderStroke.a, borderStroke.b, shape) : Modifier.Companion.f), j, shape), shape);
    }

    public static final long e(long j, float f, Composer composer) {
        composer.e(-2079918090);
        ColorScheme colorSchemeA = MaterialTheme.a(composer);
        boolean zBooleanValue = ((Boolean) composer.w(ColorSchemeKt.b)).booleanValue();
        if (Color.c(j, colorSchemeA.p) && zBooleanValue) {
            j = ColorSchemeKt.f(colorSchemeA, f);
        }
        composer.G();
        return j;
    }
}
