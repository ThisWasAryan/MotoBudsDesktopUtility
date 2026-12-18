package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollableNestedScrollConnection implements NestedScrollConnection {
    public final ScrollingLogic f;
    public boolean g;

    public ScrollableNestedScrollConnection(ScrollingLogic scrollingLogic, boolean z) {
        this.f = scrollingLogic;
        this.g = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long A0(long j, int i) {
        if (i == 2) {
            this.f.g.setValue(Boolean.TRUE);
        }
        return Offset.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object M(long j, long j2, Continuation continuation) {
        ScrollableNestedScrollConnection$onPostFling$1 scrollableNestedScrollConnection$onPostFling$1;
        long jD;
        if (continuation instanceof ScrollableNestedScrollConnection$onPostFling$1) {
            scrollableNestedScrollConnection$onPostFling$1 = (ScrollableNestedScrollConnection$onPostFling$1) continuation;
            int i = scrollableNestedScrollConnection$onPostFling$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                scrollableNestedScrollConnection$onPostFling$1.m = i - Integer.MIN_VALUE;
            } else {
                scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, (ContinuationImpl) continuation);
            }
        } else {
            scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, (ContinuationImpl) continuation);
        }
        Object objB = scrollableNestedScrollConnection$onPostFling$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = scrollableNestedScrollConnection$onPostFling$1.m;
        if (i2 == 0) {
            ResultKt.b(objB);
            if (this.g) {
                scrollableNestedScrollConnection$onPostFling$1.i = this;
                scrollableNestedScrollConnection$onPostFling$1.j = j2;
                scrollableNestedScrollConnection$onPostFling$1.m = 1;
                objB = this.f.b(j2, scrollableNestedScrollConnection$onPostFling$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                jD = Velocity.b;
            }
            Velocity velocity = new Velocity(jD);
            this.f.g.setValue(Boolean.FALSE);
            return velocity;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = scrollableNestedScrollConnection$onPostFling$1.j;
        this = (ScrollableNestedScrollConnection) scrollableNestedScrollConnection$onPostFling$1.i;
        ResultKt.b(objB);
        jD = Velocity.d(j2, ((Velocity) objB).a);
        Velocity velocity2 = new Velocity(jD);
        this.f.g.setValue(Boolean.FALSE);
        return velocity2;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long X(long j, int i, long j2) {
        if (!this.g) {
            return Offset.b;
        }
        ScrollingLogic scrollingLogic = this.f;
        if (scrollingLogic.a.b()) {
            return Offset.b;
        }
        ScrollableState scrollableState = scrollingLogic.a;
        float fD = scrollingLogic.b == Orientation.g ? Offset.d(j2) : Offset.e(j2);
        if (scrollingLogic.d) {
            fD *= -1.0f;
        }
        float fE = scrollableState.e(fD);
        if (scrollingLogic.d) {
            fE *= -1.0f;
        }
        return scrollingLogic.d(fE);
    }
}
