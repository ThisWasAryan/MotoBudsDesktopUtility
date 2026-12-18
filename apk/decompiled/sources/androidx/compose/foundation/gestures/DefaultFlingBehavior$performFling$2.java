package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", l = {965}, m = "invokeSuspend")
final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Float>, Object> {
    public Ref.FloatRef j;
    public AnimationState k;
    public int l;
    public final /* synthetic */ float m;
    public final /* synthetic */ DefaultFlingBehavior n;
    public final /* synthetic */ ScrollingLogic$doFlingAnimation$2$scope$1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollingLogic$doFlingAnimation$2$scope$1 scrollingLogic$doFlingAnimation$2$scope$1, Continuation continuation) {
        super(2, continuation);
        this.m = f;
        this.n = defaultFlingBehavior;
        this.o = scrollingLogic$doFlingAnimation$2$scope$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultFlingBehavior$performFling$2(this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultFlingBehavior$performFling$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        AnimationState animationState;
        Ref.FloatRef floatRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.l;
        if (i == 0) {
            ResultKt.b(obj);
            f = this.m;
            if (Math.abs(f) > 1.0f) {
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                floatRef2.f = f;
                Ref.FloatRef floatRef3 = new Ref.FloatRef();
                AnimationState animationStateA = AnimationStateKt.a(0.0f, f, 28);
                try {
                    DefaultFlingBehavior defaultFlingBehavior = this.n;
                    DecayAnimationSpec decayAnimationSpec = defaultFlingBehavior.a;
                    Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>(this.o, floatRef2, defaultFlingBehavior) { // from class: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2.1
                        public final /* synthetic */ ScrollingLogic$doFlingAnimation$2$scope$1 h;
                        public final /* synthetic */ Ref.FloatRef i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            AnimationScope animationScope = (AnimationScope) obj2;
                            float fFloatValue = ((Number) animationScope.e.getF()).floatValue();
                            Ref.FloatRef floatRef4 = this.g;
                            float f2 = fFloatValue - floatRef4.f;
                            float fA = this.h.a(f2);
                            floatRef4.f = ((Number) animationScope.e.getF()).floatValue();
                            this.i.f = ((Number) animationScope.a.getB().i(animationScope.f)).floatValue();
                            if (Math.abs(f2 - fA) > 0.5f) {
                                animationScope.a();
                            }
                            return Unit.a;
                        }
                    };
                    this.j = floatRef2;
                    this.k = animationStateA;
                    this.l = 1;
                    if (SuspendAnimationKt.e(animationStateA, decayAnimationSpec, false, function1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    floatRef = floatRef2;
                    f = floatRef.f;
                } catch (CancellationException unused) {
                    animationState = animationStateA;
                    floatRef = floatRef2;
                    floatRef.f = ((Number) animationState.c()).floatValue();
                }
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            animationState = this.k;
            floatRef = this.j;
            try {
                ResultKt.b(obj);
            } catch (CancellationException unused2) {
                floatRef.f = ((Number) animationState.c()).floatValue();
            }
            f = floatRef.f;
        }
        return new Float(f);
    }
}
