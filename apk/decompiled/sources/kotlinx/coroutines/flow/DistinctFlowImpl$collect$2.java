package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class DistinctFlowImpl$collect$2<T> implements FlowCollector {
    public final /* synthetic */ DistinctFlowImpl f;
    public final /* synthetic */ Ref.ObjectRef g;
    public final /* synthetic */ FlowCollector h;

    public DistinctFlowImpl$collect$2(DistinctFlowImpl distinctFlowImpl, Ref.ObjectRef objectRef, FlowCollector flowCollector) {
        this.f = distinctFlowImpl;
        this.g = objectRef;
        this.h = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (continuation instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) continuation;
            int i = distinctFlowImpl$collect$2$emit$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                distinctFlowImpl$collect$2$emit$1.k = i - Integer.MIN_VALUE;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
        }
        Object obj2 = distinctFlowImpl$collect$2$emit$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = distinctFlowImpl$collect$2$emit$1.k;
        Unit unit = Unit.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.b(obj2);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj2);
        Ref.ObjectRef objectRef = this.g;
        Object obj3 = objectRef.f;
        if (obj3 == NullSurrogateKt.a || !((Boolean) this.f.g.invoke(obj3, obj)).booleanValue()) {
            objectRef.f = obj;
            distinctFlowImpl$collect$2$emit$1.k = 1;
            if (this.h.emit(obj, distinctFlowImpl$collect$2$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
