package androidx.compose.animation.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/animation/core/AnimationResult;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {312}, m = "invokeSuspend")
final class Animatable$runAnimation$2 extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Object, AnimationVector>>, Object> {
    public AnimationState j;
    public Ref.BooleanRef k;
    public int l;
    public final /* synthetic */ Animatable m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ TargetBasedAnimation o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Function1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(Animatable animatable, Object obj, TargetBasedAnimation targetBasedAnimation, long j, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.m = animatable;
        this.n = obj;
        this.o = targetBasedAnimation;
        this.p = j;
        this.q = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Animatable$runAnimation$2(this.m, this.n, this.o, this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        return ((Animatable$runAnimation$2) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnimationState animationState;
        Ref.BooleanRef booleanRef;
        TargetBasedAnimation targetBasedAnimation = this.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.l;
        final Animatable animatable = this.m;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                animatable.c.h = (AnimationVector) animatable.a.getA().i(this.n);
                animatable.e.setValue(targetBasedAnimation.d);
                animatable.d.setValue(Boolean.TRUE);
                AnimationState animationState2 = animatable.c;
                final AnimationState animationState3 = new AnimationState(animationState2.f, animationState2.g.getF(), AnimationVectorsKt.a(animationState2.h), animationState2.lastFrameTimeNanos, Long.MIN_VALUE, animationState2.isRunning);
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                long j = this.p;
                final Function1 function1 = this.q;
                Function1<AnimationScope<Object, AnimationVector>, Unit> function2 = new Function1<AnimationScope<Object, AnimationVector>, Unit>() { // from class: androidx.compose.animation.core.Animatable$runAnimation$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        AnimationScope animationScope = (AnimationScope) obj2;
                        Animatable animatable2 = animatable;
                        SuspendAnimationKt.j(animationScope, animatable2.c);
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = animationScope.e;
                        Object objC = animatable2.c(parcelableSnapshotMutableState.getF());
                        boolean zA = Intrinsics.a(objC, parcelableSnapshotMutableState.getF());
                        Function1 function3 = function1;
                        if (!zA) {
                            animatable2.c.g.setValue(objC);
                            animationState3.g.setValue(objC);
                            if (function3 != null) {
                                function3.i(animatable2);
                            }
                            animationScope.a();
                            booleanRef2.f = true;
                        } else if (function3 != null) {
                            function3.i(animatable2);
                        }
                        return Unit.a;
                    }
                };
                this.j = animationState3;
                this.k = booleanRef2;
                this.l = 1;
                if (SuspendAnimationKt.b(animationState3, targetBasedAnimation, j, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                animationState = animationState3;
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                booleanRef = this.k;
                animationState = this.j;
                ResultKt.b(obj);
            }
            AnimationEndReason animationEndReason = booleanRef.f ? AnimationEndReason.f : AnimationEndReason.g;
            Animatable.a(animatable);
            return new AnimationResult(animationState, animationEndReason);
        } catch (CancellationException e) {
            Animatable.a(animatable);
            throw e;
        }
    }
}
