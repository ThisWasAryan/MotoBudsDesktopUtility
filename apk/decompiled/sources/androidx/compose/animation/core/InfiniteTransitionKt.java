package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InfiniteTransitionKt {
    public static final InfiniteTransition.TransitionAnimationState a(InfiniteTransition infiniteTransition, float f, InfiniteRepeatableSpec infiniteRepeatableSpec, Composer composer) {
        composer.e(-644770905);
        InfiniteTransition.TransitionAnimationState transitionAnimationStateB = b(infiniteTransition, Float.valueOf(0.0f), Float.valueOf(f), VectorConvertersKt.a, infiniteRepeatableSpec, composer, 0);
        composer.G();
        return transitionAnimationStateB;
    }

    public static final InfiniteTransition.TransitionAnimationState b(InfiniteTransition infiniteTransition, Number number, Number number2, TwoWayConverter twoWayConverter, InfiniteRepeatableSpec infiniteRepeatableSpec, Composer composer, int i) {
        final InfiniteTransition infiniteTransition2;
        final Number number3;
        final Number number4;
        final InfiniteRepeatableSpec infiniteRepeatableSpec2;
        composer.e(-1062847727);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            infiniteTransition2 = infiniteTransition;
            number3 = number;
            number4 = number2;
            infiniteRepeatableSpec2 = infiniteRepeatableSpec;
            InfiniteTransition.TransitionAnimationState transitionAnimationState = infiniteTransition2.new TransitionAnimationState(number3, number4, twoWayConverter, infiniteRepeatableSpec2);
            composer.C(transitionAnimationState);
            objF = transitionAnimationState;
        } else {
            infiniteTransition2 = infiniteTransition;
            number3 = number;
            number4 = number2;
            infiniteRepeatableSpec2 = infiniteRepeatableSpec;
        }
        composer.G();
        final InfiniteTransition.TransitionAnimationState transitionAnimationState2 = (InfiniteTransition.TransitionAnimationState) objF;
        composer.J(new Function0<Unit>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InfiniteTransition.TransitionAnimationState transitionAnimationState3 = transitionAnimationState2;
                Number number5 = transitionAnimationState3.f;
                Number number6 = number3;
                boolean zEquals = number6.equals(number5);
                Number number7 = number4;
                if (!zEquals || !number7.equals(transitionAnimationState3.g)) {
                    transitionAnimationState3.f = number6;
                    transitionAnimationState3.g = number7;
                    InfiniteRepeatableSpec infiniteRepeatableSpec3 = infiniteRepeatableSpec2;
                    transitionAnimationState3.j = infiniteRepeatableSpec3;
                    transitionAnimationState3.k = new TargetBasedAnimation(infiniteRepeatableSpec3, transitionAnimationState3.h, number6, number7, null);
                    InfiniteTransition.this.b.setValue(Boolean.TRUE);
                    transitionAnimationState3.l = false;
                    transitionAnimationState3.m = true;
                }
                return Unit.a;
            }
        });
        EffectsKt.b(transitionAnimationState2, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                final InfiniteTransition infiniteTransition3 = infiniteTransition2;
                MutableVector mutableVector = infiniteTransition3.a;
                final InfiniteTransition.TransitionAnimationState transitionAnimationState3 = transitionAnimationState2;
                mutableVector.c(transitionAnimationState3);
                infiniteTransition3.b.setValue(Boolean.TRUE);
                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void b() {
                        infiniteTransition3.a.o(transitionAnimationState3);
                    }
                };
            }
        }, composer);
        composer.G();
        return transitionAnimationState2;
    }

    public static final InfiniteTransition c(Composer composer) {
        composer.e(1013651573);
        composer.e(-492369756);
        Object objF = composer.f();
        if (objF == Composer.Companion.a) {
            objF = new InfiniteTransition();
            composer.C(objF);
        }
        composer.G();
        InfiniteTransition infiniteTransition = (InfiniteTransition) objF;
        infiniteTransition.a(8, composer);
        composer.G();
        return infiniteTransition;
    }
}
