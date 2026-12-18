package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SnackbarHostKt$FadeInFadeOutWithScale$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ SnackbarData g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$FadeInFadeOutWithScale$3(SnackbarData snackbarData, int i) {
        super(2);
        ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$SnackbarHostKt.a;
        this.g = snackbarData;
        this.h = i;
    }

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
        ((Number) obj2).intValue();
        ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$SnackbarHostKt.a;
        int iA = RecomposeScopeImplKt.a(this.h | 1);
        ComposableLambdaImpl composableLambdaImpl2 = ComposableSingletons$SnackbarHostKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-1316639904);
        int i = iA & 6;
        final SnackbarData snackbarData = this.g;
        int i2 = i == 0 ? (composerImplO.I(snackbarData) ? 4 : 2) | iA : iA;
        int i3 = iA & 48;
        Modifier.Companion companion = Modifier.Companion.f;
        if (i3 == 0) {
            i2 |= composerImplO.I(companion) ? 32 : 16;
        }
        if ((iA & 384) == 0) {
            i2 |= composerImplO.k(composableLambdaImpl2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerImplO.r()) {
            composerImplO.e(-733279506);
            Object objF = composerImplO.f();
            Object obj3 = objF;
            if (objF == Composer.Companion.a) {
                FadeInFadeOutState fadeInFadeOutState = new FadeInFadeOutState();
                fadeInFadeOutState.a = new Object();
                fadeInFadeOutState.b = new ArrayList();
                composerImplO.C(fadeInFadeOutState);
                obj3 = fadeInFadeOutState;
            }
            final FadeInFadeOutState fadeInFadeOutState2 = (FadeInFadeOutState) obj3;
            composerImplO.T(false);
            Object obj4 = fadeInFadeOutState2.a;
            ArrayList arrayList = fadeInFadeOutState2.b;
            if (!Intrinsics.a(snackbarData, obj4)) {
                fadeInFadeOutState2.a = snackbarData;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList2.add((SnackbarData) ((FadeInFadeOutAnimationItem) arrayList.get(i4)).a);
                }
                final ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(snackbarData)) {
                    arrayList3.add(snackbarData);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    Object obj5 = arrayList3.get(i5);
                    if (obj5 != null) {
                        arrayList4.add(obj5);
                    }
                }
                int size3 = arrayList4.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    final SnackbarData snackbarData2 = (SnackbarData) arrayList4.get(i6);
                    arrayList.add(new FadeInFadeOutAnimationItem(snackbarData2, ComposableLambdaKt.b(composerImplO, -1654683077, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX WARN: Code duplicated, block: B:30:0x006c  */
                        @Override // kotlin.jvm.functions.Function3
                        public final Object g(Object obj6, Object obj7, Object obj8) {
                            int i7;
                            Function2 function2 = (Function2) obj6;
                            Composer composer = (Composer) obj7;
                            int iIntValue = ((Number) obj8).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= composer.k(function2) ? 4 : 2;
                            }
                            if ((iIntValue & 19) == 18 && composer.r()) {
                                composer.v();
                            } else {
                                SnackbarData snackbarData3 = snackbarData;
                                final SnackbarData snackbarData4 = snackbarData2;
                                boolean zA = Intrinsics.a(snackbarData4, snackbarData3);
                                int i8 = zA ? 150 : 75;
                                if (zA) {
                                    ArrayList arrayList5 = arrayList3;
                                    ArrayList arrayList6 = new ArrayList(arrayList5.size());
                                    int size4 = arrayList5.size();
                                    for (int i9 = 0; i9 < size4; i9++) {
                                        Object obj9 = arrayList5.get(i9);
                                        if (obj9 != null) {
                                            arrayList6.add(obj9);
                                        }
                                    }
                                    i7 = arrayList6.size() == 1 ? 0 : 75;
                                }
                                TweenSpec tweenSpec = new TweenSpec(i8, i7, EasingKt.c);
                                composer.e(870026295);
                                boolean zI = composer.I(snackbarData4);
                                final FadeInFadeOutState fadeInFadeOutState3 = fadeInFadeOutState2;
                                boolean zK = zI | composer.k(fadeInFadeOutState3);
                                Object objF2 = composer.f();
                                Object obj10 = Composer.Companion.a;
                                if (zK || objF2 == obj10) {
                                    objF2 = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            FadeInFadeOutState fadeInFadeOutState4 = fadeInFadeOutState3;
                                            Object obj11 = fadeInFadeOutState4.a;
                                            final SnackbarData snackbarData5 = snackbarData4;
                                            if (!Intrinsics.a(snackbarData5, obj11)) {
                                                CollectionsKt.R(fadeInFadeOutState4.b, new Function1<FadeInFadeOutAnimationItem<SnackbarData>, Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object i(Object obj12) {
                                                        return Boolean.valueOf(Intrinsics.a(((FadeInFadeOutAnimationItem) obj12).a, snackbarData5));
                                                    }
                                                });
                                                RecomposeScope recomposeScope = fadeInFadeOutState4.c;
                                                if (recomposeScope != null) {
                                                    recomposeScope.invalidate();
                                                }
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    composer.C(objF2);
                                }
                                Function0 function0 = (Function0) objF2;
                                composer.G();
                                composer.e(1431889134);
                                composer.e(1730440772);
                                Object objF3 = composer.f();
                                if (objF3 == obj10) {
                                    objF3 = AnimatableKt.a(!zA ? 1.0f : 0.0f);
                                    composer.C(objF3);
                                }
                                Animatable animatable = (Animatable) objF3;
                                composer.G();
                                Boolean boolValueOf = Boolean.valueOf(zA);
                                composer.e(1730440850);
                                boolean zK2 = composer.k(animatable) | composer.c(zA) | composer.k(tweenSpec) | composer.I(function0);
                                Object objF4 = composer.f();
                                if (zK2 || objF4 == obj10) {
                                    Object snackbarHostKt$animatedOpacity$2$1 = new SnackbarHostKt$animatedOpacity$2$1(animatable, zA, tweenSpec, function0, null);
                                    composer.C(snackbarHostKt$animatedOpacity$2$1);
                                    objF4 = snackbarHostKt$animatedOpacity$2$1;
                                }
                                composer.G();
                                EffectsKt.c(composer, boolValueOf, (Function2) objF4);
                                AnimationState animationState = animatable.c;
                                composer.G();
                                TweenSpec tweenSpec2 = new TweenSpec(i8, i7, EasingKt.a);
                                composer.e(1966809761);
                                composer.e(-92311588);
                                Object objF5 = composer.f();
                                if (objF5 == obj10) {
                                    objF5 = AnimatableKt.a(zA ? 0.8f : 1.0f);
                                    composer.C(objF5);
                                }
                                Animatable animatable2 = (Animatable) objF5;
                                composer.G();
                                Boolean boolValueOf2 = Boolean.valueOf(zA);
                                composer.e(-92311508);
                                boolean zK3 = composer.k(animatable2) | composer.c(zA) | composer.k(tweenSpec2);
                                Object objF6 = composer.f();
                                if (zK3 || objF6 == obj10) {
                                    objF6 = new SnackbarHostKt$animatedScale$1$1(animatable2, zA, tweenSpec2, null);
                                    composer.C(objF6);
                                }
                                composer.G();
                                EffectsKt.c(composer, boolValueOf2, (Function2) objF6);
                                AnimationState animationState2 = animatable2.c;
                                composer.G();
                                Modifier modifierB = GraphicsLayerModifierKt.b(Modifier.Companion.f, ((Number) animationState2.g.getF()).floatValue(), ((Number) animationState2.g.getF()).floatValue(), ((Number) animationState.g.getF()).floatValue(), 0.0f, 0.0f, null, false, 131064);
                                composer.e(870027225);
                                boolean zI2 = composer.I(snackbarData4);
                                Object objF7 = composer.f();
                                if (zI2 || objF7 == obj10) {
                                    objF7 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj11) {
                                            SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj11;
                                            SemanticsPropertiesKt.m(semanticsPropertyReceiver, 0);
                                            final SnackbarData snackbarData5 = snackbarData4;
                                            semanticsPropertyReceiver.b(SemanticsActions.s, new AccessibilityAction(null, new Function0<Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    snackbarData5.dismiss();
                                                    return Boolean.TRUE;
                                                }
                                            }));
                                            return Unit.a;
                                        }
                                    };
                                    composer.C(objF7);
                                }
                                composer.G();
                                Modifier modifierB2 = SemanticsModifierKt.b(modifierB, false, (Function1) objF7);
                                composer.e(733328855);
                                MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composer);
                                composer.e(-1323940314);
                                int p = composer.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer.z();
                                ComposeUiNode.b.getClass();
                                Function0 function1 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB2);
                                if (composer.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer.q();
                                if (composer.getO()) {
                                    composer.t(function1);
                                } else {
                                    composer.A();
                                }
                                Updater.a(composer, measurePolicyC, ComposeUiNode.Companion.g);
                                Updater.a(composer, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                Function2 function3 = ComposeUiNode.Companion.j;
                                if (composer.getO() || !Intrinsics.a(composer.f(), Integer.valueOf(p))) {
                                    e3.t(p, composer, p, function3);
                                }
                                l.w(0, composableLambdaImplC, new SkippableUpdater(composer), composer, 2058660585);
                                function2.invoke(composer, Integer.valueOf(iIntValue & 14));
                                composer.G();
                                composer.H();
                                composer.G();
                                composer.G();
                            }
                            return Unit.a;
                        }
                    })));
                }
            }
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.a, false, composerImplO);
            composerImplO.e(-1323940314);
            int i7 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
            ComposeUiNode.b.getClass();
            Function0 function0 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(companion);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function0);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
            Function2 function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i7))) {
                l.v(i7, composerImplO, i7, function2);
            }
            composableLambdaImplC.g(new SkippableUpdater(composerImplO), composerImplO, 0);
            composerImplO.e(2058660585);
            RecomposeScopeImpl recomposeScopeImplB = composerImplO.b();
            if (recomposeScopeImplB != null) {
                composerImplO.B(recomposeScopeImplB);
                fadeInFadeOutState2.c = recomposeScopeImplB;
                composerImplO.e(-733277083);
                int size4 = arrayList.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) arrayList.get(i8);
                    final SnackbarData snackbarData3 = (SnackbarData) fadeInFadeOutAnimationItem.a;
                    ComposableLambdaImpl composableLambdaImpl3 = fadeInFadeOutAnimationItem.b;
                    composerImplO.p(870027604, snackbarData3);
                    composableLambdaImpl3.g(ComposableLambdaKt.b(composerImplO, -1135367807, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$SnackbarHostKt.a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            Composer composer = (Composer) obj6;
                            if ((((Number) obj7).intValue() & 3) == 2 && composer.r()) {
                                composer.v();
                            } else {
                                ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$SnackbarHostKt.a;
                                SnackbarData snackbarData4 = snackbarData3;
                                snackbarData4.getClass();
                                composableLambdaImpl4.g(snackbarData4, composer, 0);
                            }
                            return Unit.a;
                        }
                    }), composerImplO, 6);
                    composerImplO.T(false);
                }
                l.z(composerImplO, false, false, true, false);
                composerImplO.T(false);
            } else {
                j.m("no recompose scope found");
            }
            return Unit.a;
        }
        composerImplO.v();
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new SnackbarHostKt$FadeInFadeOutWithScale$3(snackbarData, iA);
        }
        return Unit.a;
    }
}
