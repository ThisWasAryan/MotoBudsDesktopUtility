package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3$1", f = "PagerState.kt", l = {552}, m = "invokeSuspend")
@SourceDebugExtension
final class PagerState$animateScrollToPage$3$1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ PagerState l;
    public final /* synthetic */ int m;
    public final /* synthetic */ LazyLayoutAnimateScrollScope n;
    public final /* synthetic */ int o;
    public final /* synthetic */ AnimationSpec p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$animateScrollToPage$3$1(PagerState pagerState, int i, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i2, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.l = pagerState;
        this.m = i;
        this.n = lazyLayoutAnimateScrollScope;
        this.o = i2;
        this.p = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PagerState$animateScrollToPage$3$1 pagerState$animateScrollToPage$3$1 = new PagerState$animateScrollToPage$3$1(this.l, this.m, this.n, this.o, this.p, continuation);
        pagerState$animateScrollToPage$3$1.k = obj;
        return pagerState$animateScrollToPage$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PagerState$animateScrollToPage$3$1) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iD;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            final ScrollScope scrollScope = (ScrollScope) this.k;
            PagerState pagerState = this.l;
            int i2 = this.m;
            pagerState.s.m(pagerState.f(i2));
            LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope = this.n;
            boolean z = i2 > lazyLayoutAnimateScrollScope.d();
            int iG = (lazyLayoutAnimateScrollScope.g() - lazyLayoutAnimateScrollScope.d()) + 1;
            if (((z && i2 > lazyLayoutAnimateScrollScope.g()) || (!z && i2 < lazyLayoutAnimateScrollScope.d())) && Math.abs(i2 - lazyLayoutAnimateScrollScope.d()) >= 3) {
                int iD2 = z ? iD : iD;
                lazyLayoutAnimateScrollScope.i(scrollScope, iD2);
            }
            int iF = lazyLayoutAnimateScrollScope.f();
            float fG = (((i2 * iF) - (pagerState.g() * iF)) + this.o) - (pagerState.h() * iF);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.pager.PagerState$animateScrollToPage$3$1.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    float fFloatValue = ((Number) obj2).floatValue();
                    ((Number) obj3).floatValue();
                    Ref.FloatRef floatRef2 = floatRef;
                    floatRef2.f += scrollScope.a(fFloatValue - floatRef2.f);
                    return Unit.a;
                }
            };
            this.j = 1;
            if (SuspendAnimationKt.c(0.0f, fG, this.p, function2, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
