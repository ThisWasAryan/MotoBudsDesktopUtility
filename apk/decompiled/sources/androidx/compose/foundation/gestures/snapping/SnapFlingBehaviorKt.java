package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SnapFlingBehaviorKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(final ScrollScope scrollScope, final float f, AnimationState animationState, DecayAnimationSpec decayAnimationSpec, final Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateDecay$1 snapFlingBehaviorKt$animateDecay$1;
        Ref.FloatRef floatRef;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateDecay$1) {
            snapFlingBehaviorKt$animateDecay$1 = (SnapFlingBehaviorKt$animateDecay$1) continuationImpl;
            int i = snapFlingBehaviorKt$animateDecay$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateDecay$1.m = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
        }
        Object obj = snapFlingBehaviorKt$animateDecay$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehaviorKt$animateDecay$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z = ((Number) animationState.c()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    float fAbs = Math.abs(((Number) animationScope.e.getF()).floatValue());
                    float f2 = f;
                    float fAbs2 = Math.abs(f2);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.e;
                    Function1 function3 = function1;
                    ScrollScope scrollScope2 = scrollScope;
                    Ref.FloatRef floatRef3 = floatRef2;
                    if (fAbs >= fAbs2) {
                        float fC = SnapFlingBehaviorKt.c(((Number) parcelableSnapshotMutableState.getF()).floatValue(), f2);
                        float f3 = fC - floatRef3.f;
                        float fA = scrollScope2.a(f3);
                        function3.i(Float.valueOf(fA));
                        if (Math.abs(f3 - fA) > 0.5f) {
                            animationScope.a();
                        }
                        animationScope.a();
                        floatRef3.f = fC;
                    } else {
                        float fFloatValue = ((Number) parcelableSnapshotMutableState.getF()).floatValue() - floatRef3.f;
                        float fA2 = scrollScope2.a(fFloatValue);
                        function3.i(Float.valueOf(fA2));
                        if (Math.abs(fFloatValue - fA2) > 0.5f) {
                            animationScope.a();
                        }
                        floatRef3.f = ((Number) parcelableSnapshotMutableState.getF()).floatValue();
                    }
                    return Unit.a;
                }
            };
            snapFlingBehaviorKt$animateDecay$1.j = animationState;
            snapFlingBehaviorKt$animateDecay$1.k = floatRef2;
            snapFlingBehaviorKt$animateDecay$1.i = f;
            snapFlingBehaviorKt$animateDecay$1.m = 1;
            if (SuspendAnimationKt.e(animationState, decayAnimationSpec, !z, function2, snapFlingBehaviorKt$animateDecay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = snapFlingBehaviorKt$animateDecay$1.i;
            floatRef = snapFlingBehaviorKt$animateDecay$1.k;
            animationState = snapFlingBehaviorKt$animateDecay$1.j;
            ResultKt.b(obj);
        }
        return new AnimationResult(new Float(f - floatRef.f), animationState);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(final ScrollScope scrollScope, float f, final float f2, AnimationState animationState, AnimationSpec animationSpec, final Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$1;
        Ref.FloatRef floatRef;
        AnimationState animationState2;
        float f3;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateWithTarget$1) {
            snapFlingBehaviorKt$animateWithTarget$1 = (SnapFlingBehaviorKt$animateWithTarget$1) continuationImpl;
            int i = snapFlingBehaviorKt$animateWithTarget$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateWithTarget$1.n = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
        }
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$2 = snapFlingBehaviorKt$animateWithTarget$1;
        Object obj = snapFlingBehaviorKt$animateWithTarget$2.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehaviorKt$animateWithTarget$2.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fFloatValue = ((Number) animationState.c()).floatValue();
            Float f4 = new Float(f);
            boolean z = ((Number) animationState.c()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    AnimationScope animationScope = (AnimationScope) obj2;
                    float fC = SnapFlingBehaviorKt.c(((Number) animationScope.e.getF()).floatValue(), f2);
                    Ref.FloatRef floatRef3 = floatRef2;
                    float f5 = fC - floatRef3.f;
                    float fA = scrollScope.a(f5);
                    function1.i(Float.valueOf(fA));
                    if (Math.abs(f5 - fA) > 0.5f || fC != ((Number) animationScope.e.getF()).floatValue()) {
                        animationScope.a();
                    }
                    floatRef3.f += fA;
                    return Unit.a;
                }
            };
            snapFlingBehaviorKt$animateWithTarget$2.k = animationState;
            snapFlingBehaviorKt$animateWithTarget$2.l = floatRef2;
            snapFlingBehaviorKt$animateWithTarget$2.i = f;
            snapFlingBehaviorKt$animateWithTarget$2.j = fFloatValue;
            snapFlingBehaviorKt$animateWithTarget$2.n = 1;
            if (SuspendAnimationKt.f(animationState, f4, animationSpec, !z, function2, snapFlingBehaviorKt$animateWithTarget$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
            animationState2 = animationState;
            f3 = fFloatValue;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f3 = snapFlingBehaviorKt$animateWithTarget$2.j;
            f = snapFlingBehaviorKt$animateWithTarget$2.i;
            floatRef = snapFlingBehaviorKt$animateWithTarget$2.l;
            animationState2 = snapFlingBehaviorKt$animateWithTarget$2.k;
            ResultKt.b(obj);
        }
        return new AnimationResult(new Float(f - floatRef.f), AnimationStateKt.b(animationState2, 0.0f, c(((Number) animationState2.c()).floatValue(), f3), 29));
    }

    public static final float c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }
}
