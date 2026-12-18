package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/flow/SubscribedStateFlow;", "T", "Lkotlinx/coroutines/flow/StateFlow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class SubscribedStateFlow<T> implements StateFlow<T> {
    @Override // kotlinx.coroutines.flow.SharedFlow
    public final List a() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) {
        SubscribedStateFlow$collect$1 subscribedStateFlow$collect$1;
        if (continuation instanceof SubscribedStateFlow$collect$1) {
            subscribedStateFlow$collect$1 = (SubscribedStateFlow$collect$1) continuation;
            int i = subscribedStateFlow$collect$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                subscribedStateFlow$collect$1.k = i - Integer.MIN_VALUE;
            } else {
                subscribedStateFlow$collect$1 = new SubscribedStateFlow$collect$1(this, continuation);
            }
        } else {
            subscribedStateFlow$collect$1 = new SubscribedStateFlow$collect$1(this, continuation);
        }
        Object obj = subscribedStateFlow$collect$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = subscribedStateFlow$collect$1.k;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw l.u(obj);
        }
        ResultKt.b(obj);
        subscribedStateFlow$collect$1.k = 1;
        throw null;
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        throw null;
    }
}
