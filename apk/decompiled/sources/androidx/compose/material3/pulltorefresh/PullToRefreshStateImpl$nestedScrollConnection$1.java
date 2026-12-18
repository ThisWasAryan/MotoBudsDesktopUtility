package androidx.compose.material3.pulltorefresh;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/material3/pulltorefresh/PullToRefreshStateImpl$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PullToRefreshStateImpl$nestedScrollConnection$1 implements NestedScrollConnection {
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long A0(long j, int i) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object Q0(long j, Continuation continuation) {
        PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1;
        if (continuation instanceof PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) {
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = (PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) continuation;
            int i = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.k = i - Integer.MIN_VALUE;
            } else {
                pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = new PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1(this, (ContinuationImpl) continuation);
            }
        } else {
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = new PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1(this, (ContinuationImpl) continuation);
        }
        Object obj = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            Velocity.c(j);
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.k = 1;
            throw null;
        }
        if (i2 == 1) {
            ResultKt.b(obj);
            return new Velocity(VelocityKt.a(0.0f, ((Number) obj).floatValue()));
        }
        j.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long X(long j, int i, long j2) {
        throw null;
    }
}
