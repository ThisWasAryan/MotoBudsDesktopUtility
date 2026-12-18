package androidx.compose.foundation.pager;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {508, 517}, m = "animateScrollToPage")
final class PagerState$animateScrollToPage$1 extends ContinuationImpl {
    public PagerState i;
    public SpringSpec j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ PagerState m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$animateScrollToPage$1(PagerState pagerState, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = pagerState;
    }

    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PagerState pagerState;
        int i;
        SpringSpec springSpec;
        PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1 pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1;
        PagerState$animateScrollToPage$3$1 pagerState$animateScrollToPage$3$1;
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        PagerState pagerState2 = this.m;
        pagerState2.getClass();
        if (this instanceof PagerState$animateScrollToPage$1) {
            int i2 = this.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                this.n = i2 - Integer.MIN_VALUE;
            } else {
                this = new PagerState$animateScrollToPage$1(pagerState2, this);
            }
        } else {
            this = new PagerState$animateScrollToPage$1(pagerState2, this);
        }
        Object obj2 = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.n;
        Unit unit = Unit.a;
        if (i3 == 0) {
            ResultKt.b(obj2);
            if ((pagerState2.g() != 0 || pagerState2.h() != 0.0f) && pagerState2.j() != 0) {
                this.i = pagerState2;
                this.j = null;
                this.k = 0;
                this.n = 1;
                Object objA = pagerState2.x.a(this);
                if (objA != coroutineSingletons) {
                    objA = unit;
                }
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pagerState = pagerState2;
                i = 0;
                springSpec = null;
                int iF = pagerState.f(i);
                int iB = MathKt.b(0.0f * pagerState.l());
                pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1 = pagerState.c;
                pagerState$animateScrollToPage$3$1 = new PagerState$animateScrollToPage$3$1(pagerState, iF, pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1, iB, springSpec, null);
                this.i = null;
                this.j = null;
                this.n = 2;
                if (pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1.e(pagerState$animateScrollToPage$3$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i3 == 1) {
            i = this.k;
            SpringSpec springSpec2 = this.j;
            PagerState pagerState3 = this.i;
            ResultKt.b(obj2);
            springSpec = springSpec2;
            pagerState = pagerState3;
            int iF2 = pagerState.f(i);
            int iB2 = MathKt.b(0.0f * pagerState.l());
            pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1 = pagerState.c;
            pagerState$animateScrollToPage$3$1 = new PagerState$animateScrollToPage$3$1(pagerState, iF2, pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1, iB2, springSpec, null);
            this.i = null;
            this.j = null;
            this.n = 2;
            if (pagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1.e(pagerState$animateScrollToPage$3$1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj2);
        }
        return unit;
    }
}
