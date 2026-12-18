package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl", f = "PullToRefresh.kt", l = {364}, m = "onRelease")
final class PullToRefreshStateImpl$onRelease$1 extends ContinuationImpl {
    public PullToRefreshStateImpl i;
    public float j;
    public /* synthetic */ Object k;
    public final /* synthetic */ PullToRefreshStateImpl l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshStateImpl$onRelease$1(PullToRefreshStateImpl pullToRefreshStateImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = pullToRefreshStateImpl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PullToRefreshStateImpl$onRelease$1 pullToRefreshStateImpl$onRelease$1;
        float f;
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        final PullToRefreshStateImpl pullToRefreshStateImpl = this.l;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = pullToRefreshStateImpl.b;
        if (this instanceof PullToRefreshStateImpl$onRelease$1) {
            int i = this.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                this.m = i - Integer.MIN_VALUE;
                pullToRefreshStateImpl$onRelease$1 = this;
            } else {
                pullToRefreshStateImpl$onRelease$1 = new PullToRefreshStateImpl$onRelease$1(pullToRefreshStateImpl, this);
            }
        } else {
            pullToRefreshStateImpl$onRelease$1 = new PullToRefreshStateImpl$onRelease$1(pullToRefreshStateImpl, this);
        }
        Object obj2 = pullToRefreshStateImpl$onRelease$1.k;
        Object obj3 = CoroutineSingletons.f;
        int i2 = pullToRefreshStateImpl$onRelease$1.m;
        if (i2 == 0) {
            ResultKt.b(obj2);
            if (pullToRefreshStateImpl.a()) {
                return new Float(0.0f);
            }
            if (pullToRefreshStateImpl.a.d() * 0.5f > 0.0f) {
                pullToRefreshStateImpl.c.setValue(Boolean.TRUE);
                parcelableSnapshotMutableFloatState.l(0.0f);
            } else {
                pullToRefreshStateImpl$onRelease$1.i = pullToRefreshStateImpl;
                pullToRefreshStateImpl$onRelease$1.j = 0.0f;
                pullToRefreshStateImpl$onRelease$1.m = 1;
                Object objC = SuspendAnimationKt.c(parcelableSnapshotMutableFloatState.d(), 0.0f, null, new Function2<Float, Float, Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$animateTo$2
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        float fFloatValue = ((Number) obj4).floatValue();
                        ((Number) obj5).floatValue();
                        pullToRefreshStateImpl.b.l(fFloatValue);
                        return Unit.a;
                    }
                }, pullToRefreshStateImpl$onRelease$1, 12);
                if (objC != obj3) {
                    objC = Unit.a;
                }
                if (objC == obj3) {
                    return obj3;
                }
            }
            f = 0.0f;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f2 = pullToRefreshStateImpl$onRelease$1.j;
            PullToRefreshStateImpl pullToRefreshStateImpl2 = pullToRefreshStateImpl$onRelease$1.i;
            ResultKt.b(obj2);
            f = f2;
            pullToRefreshStateImpl = pullToRefreshStateImpl2;
        }
        if (pullToRefreshStateImpl.a.d() == 0.0f || f < 0.0f) {
            f = 0.0f;
        }
        pullToRefreshStateImpl.a.l(0.0f);
        return new Float(f);
    }
}
