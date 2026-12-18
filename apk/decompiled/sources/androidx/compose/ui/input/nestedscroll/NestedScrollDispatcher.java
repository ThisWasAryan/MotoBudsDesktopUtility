package androidx.compose.ui.input.nestedscroll;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Velocity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class NestedScrollDispatcher {
    public NestedScrollNode a;
    public Function0 b = new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.c;
        }
    };
    public CoroutineScope c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        long j3;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuationImpl;
            int i = nestedScrollDispatcher$dispatchPostFling$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.k = i - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
        }
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$2 = nestedScrollDispatcher$dispatchPostFling$1;
        Object objM = nestedScrollDispatcher$dispatchPostFling$2.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = nestedScrollDispatcher$dispatchPostFling$2.k;
        if (i2 == 0) {
            ResultKt.b(objM);
            NestedScrollNode nestedScrollNodeD = d();
            if (nestedScrollNodeD != null) {
                nestedScrollDispatcher$dispatchPostFling$2.k = 1;
                objM = nestedScrollNodeD.M(j, j2, nestedScrollDispatcher$dispatchPostFling$2);
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j3 = Velocity.b;
            }
            return new Velocity(j3);
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(objM);
        j3 = ((Velocity) objM).a;
        return new Velocity(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        long j2;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuationImpl;
            int i = nestedScrollDispatcher$dispatchPreFling$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.k = i - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
        }
        Object objQ0 = nestedScrollDispatcher$dispatchPreFling$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = nestedScrollDispatcher$dispatchPreFling$1.k;
        if (i2 == 0) {
            ResultKt.b(objQ0);
            NestedScrollNode nestedScrollNodeD = d();
            if (nestedScrollNodeD != null) {
                nestedScrollDispatcher$dispatchPreFling$1.k = 1;
                objQ0 = nestedScrollNodeD.Q0(j, nestedScrollDispatcher$dispatchPreFling$1);
                if (objQ0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j2 = Velocity.b;
            }
            return new Velocity(j2);
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(objQ0);
        j2 = ((Velocity) objQ0).a;
        return new Velocity(j2);
    }

    public final CoroutineScope c() {
        CoroutineScope coroutineScope = (CoroutineScope) this.b.invoke();
        if (coroutineScope != null) {
            return coroutineScope;
        }
        j.m("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final NestedScrollNode d() {
        NestedScrollNode nestedScrollNode = this.a;
        if (nestedScrollNode != null) {
            return (NestedScrollNode) nestedScrollNode.k(NestedScrollNodeKt.a);
        }
        return null;
    }
}
