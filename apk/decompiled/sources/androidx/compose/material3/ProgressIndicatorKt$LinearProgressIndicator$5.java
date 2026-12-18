package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ProgressIndicatorKt$LinearProgressIndicator$5 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$5(Modifier modifier, long j, long j2, int i) {
        super(2);
        this.g = modifier;
        this.h = j;
        this.i = j2;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        final long j;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.j | 1);
        Modifier modifier = ProgressIndicatorKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(-476865359);
        int i2 = iA & 6;
        Modifier modifier2 = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(modifier2) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        long j2 = this.h;
        if (i3 == 0) {
            i |= composerImplO.i(j2) ? 32 : 16;
        }
        int i4 = iA & 384;
        final long j3 = this.i;
        if (i4 == 0) {
            i |= composerImplO.i(j3) ? 256 : 128;
        }
        if ((iA & 3072) == 0) {
            i |= composerImplO.h(0) ? 2048 : 1024;
        }
        if ((i & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            j = j2;
            j3 = j3;
        } else {
            composerImplO.n0();
            if ((iA & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            InfiniteTransition infiniteTransitionC = InfiniteTransitionKt.c(composerImplO);
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateA = InfiniteTransitionKt.a(infiniteTransitionC, 1.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1.g), 0L, 6), composerImplO);
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateA2 = InfiniteTransitionKt.a(infiniteTransitionC, 1.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1.g), 0L, 6), composerImplO);
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateA3 = InfiniteTransitionKt.a(infiniteTransitionC, 1.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1.g), 0L, 6), composerImplO);
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateA4 = InfiniteTransitionKt.a(infiniteTransitionC, 1.0f, AnimationSpecKt.a(AnimationSpecKt.b(ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1.g), 0L, 6), composerImplO);
            Modifier modifierL = SizeKt.l(ProgressSemanticsKt.a(modifier2.K(ProgressIndicatorKt.a)), ProgressIndicatorKt.b, ProgressIndicatorKt.c);
            composerImplO.e(-1348537245);
            boolean zI = ((((i & 112) ^ 48) > 32 && composerImplO.i(j2)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composerImplO.i(j3)) || (i & 384) == 256) | ((i & 7168) == 2048) | composerImplO.I(transitionAnimationStateA) | composerImplO.I(transitionAnimationStateA2) | composerImplO.I(transitionAnimationStateA3) | composerImplO.I(transitionAnimationStateA4);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                j = j2;
                Function1<DrawScope, Unit> function1 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj3) {
                        DrawScope drawScope = (DrawScope) obj3;
                        float fB = Size.b(drawScope.t());
                        ProgressIndicatorKt.c(drawScope, 0.0f, 1.0f, j3, fB, 0);
                        State state = transitionAnimationStateA;
                        float fFloatValue = ((Number) state.getF()).floatValue();
                        State state2 = transitionAnimationStateA2;
                        if (fFloatValue - ((Number) state2.getF()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.c(drawScope, ((Number) state.getF()).floatValue(), ((Number) state2.getF()).floatValue(), j, fB, 0);
                        }
                        State state3 = transitionAnimationStateA3;
                        float fFloatValue2 = ((Number) state3.getF()).floatValue();
                        State state4 = transitionAnimationStateA4;
                        if (fFloatValue2 - ((Number) state4.getF()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.c(drawScope, ((Number) state3.getF()).floatValue(), ((Number) state4.getF()).floatValue(), j, fB, 0);
                        }
                        return Unit.a;
                    }
                };
                composerImplO.C(function1);
                objF = function1;
            } else {
                j = j2;
            }
            composerImplO.T(false);
            CanvasKt.a(modifierL, (Function1) objF, composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ProgressIndicatorKt$LinearProgressIndicator$5(modifier2, j, j3, iA);
        }
        return Unit.a;
    }
}
