package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlowOperator;", "S", "T", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T> {
    public final Flow i;

    public ChannelFlowOperator(Flow flow, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.i = flow;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[RETURN] */
    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        Object objB;
        if (this.g == -3) {
            CoroutineContext j = continuation.getJ();
            Boolean bool = Boolean.FALSE;
            f1 f1Var = new f1(9);
            CoroutineContext coroutineContext = this.f;
            CoroutineContext coroutineContextG = !((Boolean) coroutineContext.t1(bool, f1Var)).booleanValue() ? j.G(coroutineContext) : CoroutineContextKt.a(j, coroutineContext, false);
            if (Intrinsics.a(coroutineContextG, j)) {
                Object objL = l(flowCollector, continuation);
                if (objL == CoroutineSingletons.f) {
                    return objL;
                }
            } else {
                ContinuationInterceptor.Key key = ContinuationInterceptor.Key.f;
                if (Intrinsics.a(coroutineContextG.F(key), j.F(key))) {
                    CoroutineContext j2 = continuation.getJ();
                    if (!(flowCollector instanceof SendingCollector) && !(flowCollector instanceof NopCollector)) {
                        flowCollector = new UndispatchedContextCollector(flowCollector, j2);
                    }
                    Object objA = ChannelFlowKt.a(coroutineContextG, flowCollector, ThreadContextKt.b(coroutineContextG), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation);
                    if (objA == CoroutineSingletons.f) {
                        return objA;
                    }
                } else {
                    objB = super.b(flowCollector, continuation);
                    if (objB == CoroutineSingletons.f) {
                        return objB;
                    }
                }
            }
        } else {
            objB = super.b(flowCollector, continuation);
            if (objB == CoroutineSingletons.f) {
                return objB;
            }
        }
        return Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object h(ProducerScope producerScope, Continuation continuation) {
        Object objL = l(new SendingCollector(producerScope), continuation);
        return objL == CoroutineSingletons.f ? objL : Unit.a;
    }

    public abstract Object l(FlowCollector flowCollector, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final String toString() {
        return this.i + " -> " + super.toString();
    }
}
