package androidx.compose.animation.core;

import androidx.compose.animation.EnterExitState;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TransitionKt {
    public static final Transition a(final Transition transition, EnterExitState enterExitState, EnterExitState enterExitState2, Composer composer, int i) {
        composer.e(-198307638);
        composer.e(1157296644);
        boolean zI = composer.I(transition);
        Object objF = composer.f();
        Object obj = Composer.Companion.a;
        if (zI || objF == obj) {
            objF = new Transition(new MutableTransitionState(enterExitState), l.p(new StringBuilder(), transition.b, " > EnterExitTransition"), 0);
            composer.C(objF);
        }
        composer.G();
        final Transition transition2 = (Transition) objF;
        composer.e(-561014285);
        boolean zI2 = composer.I(transition) | composer.I(transition2);
        Object objF2 = composer.f();
        if (zI2 || objF2 == obj) {
            objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    final Transition transition3 = transition;
                    SnapshotStateList snapshotStateList = transition3.i;
                    final Transition transition4 = transition2;
                    snapshotStateList.add(transition4);
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            transition3.i.remove(transition4);
                        }
                    };
                }
            };
            composer.C(objF2);
        }
        composer.G();
        EffectsKt.b(transition2, (Function1) objF2, composer);
        if (transition.c()) {
            transition2.f(enterExitState, enterExitState2);
        } else {
            transition2.g(enterExitState2, composer, ((i >> 3) & 8) | ((i >> 6) & 14));
            transition2.j.setValue(Boolean.FALSE);
        }
        composer.G();
        return transition2;
    }

    public static final Transition.DeferredAnimation b(final Transition transition, TwoWayConverter twoWayConverter, String str, Composer composer, int i) {
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData;
        composer.e(-1714122528);
        if ((i & 2) != 0) {
            str = "DeferredAnimation";
        }
        composer.e(1157296644);
        boolean zI = composer.I(transition);
        Object objF = composer.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new Transition.DeferredAnimation(twoWayConverter, str);
            composer.C(objF);
        }
        composer.G();
        final Transition.DeferredAnimation deferredAnimation = (Transition.DeferredAnimation) objF;
        EffectsKt.b(deferredAnimation, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                final Transition transition2 = transition;
                final Transition.DeferredAnimation deferredAnimation2 = deferredAnimation;
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() {
                        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData2 = (Transition.DeferredAnimation.DeferredAnimationData) deferredAnimation2.b.getF();
                        if (deferredAnimationData2 != null) {
                            transition2.h.remove(deferredAnimationData2.f);
                        }
                    }
                };
            }
        }, composer);
        if (transition.c() && (deferredAnimationData = (Transition.DeferredAnimation.DeferredAnimationData) deferredAnimation.b.getF()) != null) {
            Transition transition2 = Transition.this;
            deferredAnimationData.f.i(deferredAnimationData.h.i(transition2.b().getA()), deferredAnimationData.h.i(transition2.b().getB()), (FiniteAnimationSpec) deferredAnimationData.g.i(transition2.b()));
        }
        composer.G();
        return deferredAnimation;
    }

    public static final Transition.TransitionAnimationState c(final Transition transition, Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec, TwoWayConverter twoWayConverter, Composer composer) {
        composer.e(-304821198);
        composer.e(1157296644);
        boolean zI = composer.I(transition);
        Object objF = composer.f();
        Object obj3 = Composer.Companion.a;
        if (zI || objF == obj3) {
            AnimationVector animationVector = (AnimationVector) twoWayConverter.getA().i(obj2);
            animationVector.d();
            objF = new Transition.TransitionAnimationState(obj, animationVector, twoWayConverter);
            composer.C(objF);
        }
        composer.G();
        final Transition.TransitionAnimationState transitionAnimationState = (Transition.TransitionAnimationState) objF;
        if (transition.c()) {
            transitionAnimationState.i(obj, obj2, finiteAnimationSpec);
        } else {
            transitionAnimationState.j(obj2, finiteAnimationSpec);
        }
        composer.e(-561010487);
        boolean zI2 = composer.I(transition) | composer.I(transitionAnimationState);
        Object objF2 = composer.f();
        if (zI2 || objF2 == obj3) {
            objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj4) {
                    final Transition transition2 = transition;
                    SnapshotStateList snapshotStateList = transition2.h;
                    final Transition.TransitionAnimationState transitionAnimationState2 = transitionAnimationState;
                    snapshotStateList.add(transitionAnimationState2);
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            transition2.h.remove(transitionAnimationState2);
                        }
                    };
                }
            };
            composer.C(objF2);
        }
        composer.G();
        EffectsKt.b(transitionAnimationState, (Function1) objF2, composer);
        composer.G();
        return transitionAnimationState;
    }

    public static final Transition d(MutableTransitionState mutableTransitionState, String str, Composer composer) {
        composer.e(882913843);
        composer.e(1643203617);
        composer.e(1157296644);
        boolean zI = composer.I(mutableTransitionState);
        Object objF = composer.f();
        Object obj = Composer.Companion.a;
        if (zI || objF == obj) {
            objF = new Transition(mutableTransitionState, str, 0);
            composer.C(objF);
        }
        composer.G();
        final Transition transition = (Transition) objF;
        transition.a(mutableTransitionState.c.getF(), composer, 0);
        composer.e(-561041970);
        boolean zI2 = composer.I(transition);
        Object objF2 = composer.f();
        if (zI2 || objF2 == obj) {
            objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    final Transition transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            transition2.e();
                        }
                    };
                }
            };
            composer.C(objF2);
        }
        composer.G();
        EffectsKt.b(transition, (Function1) objF2, composer);
        composer.G();
        composer.G();
        return transition;
    }

    public static final Transition e(Object obj, String str, Composer composer, int i, int i2) {
        composer.e(2029166765);
        if ((i2 & 2) != 0) {
            str = null;
        }
        composer.e(-492369756);
        Object objF = composer.f();
        Object obj2 = Composer.Companion.a;
        if (objF == obj2) {
            objF = new Transition(new MutableTransitionState(obj), str, 0);
            composer.C(objF);
        }
        composer.G();
        final Transition transition = (Transition) objF;
        transition.a(obj, composer, (i & 8) | 48 | (i & 14));
        composer.e(-561051652);
        boolean zI = composer.I(transition);
        Object objF2 = composer.f();
        if (zI || objF2 == obj2) {
            objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj3) {
                    final Transition transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void b() {
                            transition2.e();
                        }
                    };
                }
            };
            composer.C(objF2);
        }
        composer.G();
        EffectsKt.b(transition, (Function1) objF2, composer);
        composer.G();
        return transition;
    }
}
