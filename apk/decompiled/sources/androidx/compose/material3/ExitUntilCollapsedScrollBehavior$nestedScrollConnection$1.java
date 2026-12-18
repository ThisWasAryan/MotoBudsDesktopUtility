package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/material3/ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long A0(long j, int i) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object M(long j, long j2, Continuation continuation) {
        ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1;
        ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1;
        if (continuation instanceof ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) {
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 = (ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) continuation;
            int i = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.m = i - Integer.MIN_VALUE;
            } else {
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 = new ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1(this, (ContinuationImpl) continuation);
            }
        } else {
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 = new ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1(this, (ContinuationImpl) continuation);
        }
        ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1;
        Object objM = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.m;
        if (i2 == 0) {
            ResultKt.b(objM);
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.i = this;
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.j = j2;
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.m = 1;
            objM = super.M(j, j2, exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j3 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.j;
                ResultKt.b(objM);
                return new Velocity(Velocity.e(j3, ((Velocity) objM).a));
            }
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$2.i;
            ResultKt.b(objM);
        }
        ((Velocity) objM).getClass();
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1.getClass();
        throw null;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long X(long j, int i, long j2) {
        throw null;
    }
}
