package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {174, 187}, m = "invokeSuspend")
@SourceDebugExtension
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {
    public Ref.FloatRef j;
    public int k;
    public final /* synthetic */ SnapFlingBehavior l;
    public final /* synthetic */ float m;
    public final /* synthetic */ Function1 n;
    public final /* synthetic */ ScrollScope o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1(SnapFlingBehavior snapFlingBehavior, float f, Function1 function1, ScrollScope scrollScope, Continuation continuation) {
        super(2, continuation);
        this.l = snapFlingBehavior;
        this.m = f;
        this.n = function1;
        this.o = scrollScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SnapFlingBehavior$fling$result$1(this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnapFlingBehavior$fling$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.FloatRef floatRef;
        Object objB;
        SnapFlingBehavior snapFlingBehavior = this.l;
        SnapLayoutInfoProvider snapLayoutInfoProvider = snapFlingBehavior.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        final Function1 function1 = this.n;
        if (i == 0) {
            ResultKt.b(obj);
            float f = this.m;
            float fSignum = Math.signum(f) * Math.abs(snapLayoutInfoProvider.a(f));
            floatRef = new Ref.FloatRef();
            floatRef.f = fSignum;
            function1.i(new Float(fSignum));
            float f2 = floatRef.f;
            Function1<Float, Unit> function2 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    float fFloatValue = ((Number) obj2).floatValue();
                    Ref.FloatRef floatRef2 = floatRef;
                    float f3 = floatRef2.f - fFloatValue;
                    floatRef2.f = f3;
                    function1.i(Float.valueOf(f3));
                    return Unit.a;
                }
            };
            this.j = floatRef;
            this.k = 1;
            objB = SnapFlingBehavior.b(snapFlingBehavior, this.o, f2, this.m, function2, this);
            if (objB != coroutineSingletons) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref.FloatRef floatRef2 = this.j;
        ResultKt.b(obj);
        floatRef = floatRef2;
        objB = obj;
        AnimationState animationState = (AnimationState) objB;
        float fB = snapLayoutInfoProvider.b(((Number) animationState.c()).floatValue());
        floatRef.f = fB;
        AnimationState animationStateB = AnimationStateKt.b(animationState, 0.0f, 0.0f, 30);
        SpringSpec springSpec = snapFlingBehavior.d;
        Function1<Float, Unit> function3 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj2) {
                float fFloatValue = ((Number) obj2).floatValue();
                Ref.FloatRef floatRef3 = floatRef;
                float f3 = floatRef3.f - fFloatValue;
                floatRef3.f = f3;
                function1.i(Float.valueOf(f3));
                return Unit.a;
            }
        };
        this.j = null;
        this.k = 2;
        Object objB2 = SnapFlingBehaviorKt.b(this.o, fB, fB, animationStateB, springSpec, function3, this);
        return objB2 == coroutineSingletons ? coroutineSingletons : objB2;
    }
}
