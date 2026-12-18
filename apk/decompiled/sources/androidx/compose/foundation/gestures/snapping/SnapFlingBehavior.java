package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableKt$DefaultScrollMotionDurationScale$1;
import androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$scope$1;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class SnapFlingBehavior implements FlingBehavior {
    public final SnapLayoutInfoProvider a;
    public final AnimationSpec b;
    public final DecayAnimationSpec c;
    public final SpringSpec d;
    public final ScrollableKt$DefaultScrollMotionDurationScale$1 e = ScrollableKt.e;

    public SnapFlingBehavior(SnapLayoutInfoProvider snapLayoutInfoProvider, TweenSpec tweenSpec, DecayAnimationSpec decayAnimationSpec, SpringSpec springSpec) {
        this.a = snapLayoutInfoProvider;
        this.b = tweenSpec;
        this.c = decayAnimationSpec;
        this.d = springSpec;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(SnapFlingBehavior snapFlingBehavior, ScrollScope scrollScope, float f, float f2, Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$1;
        if (continuationImpl instanceof SnapFlingBehavior$tryApproach$1) {
            snapFlingBehavior$tryApproach$1 = (SnapFlingBehavior$tryApproach$1) continuationImpl;
            int i = snapFlingBehavior$tryApproach$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$tryApproach$1.k = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(snapFlingBehavior, continuationImpl);
            }
        } else {
            snapFlingBehavior$tryApproach$1 = new SnapFlingBehavior$tryApproach$1(snapFlingBehavior, continuationImpl);
        }
        SnapFlingBehavior$tryApproach$1 snapFlingBehavior$tryApproach$2 = snapFlingBehavior$tryApproach$1;
        Object objA = snapFlingBehavior$tryApproach$2.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$tryApproach$2.k;
        if (i2 == 0) {
            ResultKt.b(objA);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return AnimationStateKt.a(f, f2, 28);
            }
            snapFlingBehavior$tryApproach$2.k = 1;
            DecayAnimationSpec decayAnimationSpec = snapFlingBehavior.c;
            objA = (Math.abs(DecayAnimationSpecKt.a(decayAnimationSpec, f2)) >= Math.abs(f) ? new HighVelocityApproachAnimation(decayAnimationSpec) : new LowVelocityApproachAnimation(snapFlingBehavior.b)).a(scrollScope, new Float(f), new Float(f2), function1, snapFlingBehavior$tryApproach$2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objA);
        }
        return ((AnimationResult) objA).b;
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    public final Object a(ScrollingLogic$doFlingAnimation$2$scope$1 scrollingLogic$doFlingAnimation$2$scope$1, float f, Continuation continuation) {
        return d(scrollingLogic$doFlingAnimation$2$scope$1, f, SnapFlingBehavior$performFling$2.g, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ScrollScope scrollScope, float f, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$fling$1 snapFlingBehavior$fling$1;
        Function1 function2;
        if (continuationImpl instanceof SnapFlingBehavior$fling$1) {
            snapFlingBehavior$fling$1 = (SnapFlingBehavior$fling$1) continuationImpl;
            int i = snapFlingBehavior$fling$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$fling$1.l = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$fling$1 = new SnapFlingBehavior$fling$1(this, continuationImpl);
        }
        Object objF = snapFlingBehavior$fling$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$fling$1.l;
        if (i2 == 0) {
            ResultKt.b(objF);
            SnapFlingBehavior$fling$result$1 snapFlingBehavior$fling$result$1 = new SnapFlingBehavior$fling$result$1(this, f, function1, scrollScope, null);
            snapFlingBehavior$fling$1.i = function1;
            snapFlingBehavior$fling$1.l = 1;
            objF = BuildersKt.f(this.e, snapFlingBehavior$fling$result$1, snapFlingBehavior$fling$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            function2 = function1;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = snapFlingBehavior$fling$1.i;
            ResultKt.b(objF);
        }
        AnimationResult animationResult = (AnimationResult) objF;
        function2.i(new Float(0.0f));
        return animationResult;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ScrollScope scrollScope, float f, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        SnapFlingBehavior$performFling$3 snapFlingBehavior$performFling$3;
        if (continuationImpl instanceof SnapFlingBehavior$performFling$3) {
            snapFlingBehavior$performFling$3 = (SnapFlingBehavior$performFling$3) continuationImpl;
            int i = snapFlingBehavior$performFling$3.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                snapFlingBehavior$performFling$3.k = i - Integer.MIN_VALUE;
            } else {
                snapFlingBehavior$performFling$3 = new SnapFlingBehavior$performFling$3(this, continuationImpl);
            }
        } else {
            snapFlingBehavior$performFling$3 = new SnapFlingBehavior$performFling$3(this, continuationImpl);
        }
        Object objC = snapFlingBehavior$performFling$3.i;
        Object obj = CoroutineSingletons.f;
        int i2 = snapFlingBehavior$performFling$3.k;
        if (i2 == 0) {
            ResultKt.b(objC);
            snapFlingBehavior$performFling$3.k = 1;
            objC = c(scrollScope, f, function1, snapFlingBehavior$performFling$3);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objC);
        }
        AnimationResult animationResult = (AnimationResult) objC;
        return new Float(animationResult.a.floatValue() != 0.0f ? ((Number) animationResult.b.c()).floatValue() : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SnapFlingBehavior)) {
            return false;
        }
        SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) obj;
        return snapFlingBehavior.d.equals(this.d) && Intrinsics.a(snapFlingBehavior.c, this.c) && Intrinsics.a(snapFlingBehavior.b, this.b) && Intrinsics.a(snapFlingBehavior.a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + ((this.c.hashCode() + (this.d.hashCode() * 31)) * 31)) * 31);
    }
}
