package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Velocity;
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

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {844}, m = "invokeSuspend")
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    public Object j;
    public Ref.LongRef k;
    public long l;
    public int m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ScrollingLogic o;
    public final /* synthetic */ Ref.LongRef p;
    public final /* synthetic */ long q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, Ref.LongRef longRef, long j, Continuation continuation) {
        super(2, continuation);
        this.o = scrollingLogic;
        this.p = longRef;
        this.q = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.o, this.p, this.q, continuation);
        scrollingLogic$doFlingAnimation$2.n = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$doFlingAnimation$2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScrollingLogic scrollingLogic;
        Ref.LongRef longRef;
        ScrollingLogic scrollingLogic2;
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        Orientation orientation = Orientation.g;
        if (i == 0) {
            ResultKt.b(obj);
            ScrollScope scrollScope = (ScrollScope) this.n;
            scrollingLogic = this.o;
            ScrollingLogic$doFlingAnimation$2$scope$1 scrollingLogic$doFlingAnimation$2$scope$1 = new ScrollingLogic$doFlingAnimation$2$scope$1(scrollingLogic, new ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1(scrollingLogic, scrollScope));
            FlingBehavior flingBehavior = scrollingLogic.e;
            longRef = this.p;
            long j2 = longRef.f;
            Orientation orientation2 = scrollingLogic.b;
            long j3 = this.q;
            float fB = orientation2 == orientation ? Velocity.b(j3) : Velocity.c(j3);
            if (scrollingLogic.d) {
                fB *= -1.0f;
            }
            this.n = scrollingLogic;
            this.j = scrollingLogic;
            this.k = longRef;
            this.l = j2;
            this.m = 1;
            obj = flingBehavior.a(scrollingLogic$doFlingAnimation$2$scope$1, fB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            scrollingLogic2 = scrollingLogic;
            j = j2;
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.l;
            longRef = this.k;
            scrollingLogic = (ScrollingLogic) this.j;
            scrollingLogic2 = (ScrollingLogic) this.n;
            ResultKt.b(obj);
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (scrollingLogic2.d) {
            fFloatValue *= -1.0f;
        }
        longRef.f = scrollingLogic.b == orientation ? Velocity.a(fFloatValue, 0.0f, 2, j) : Velocity.a(0.0f, fFloatValue, 1, j);
        return Unit.a;
    }
}
