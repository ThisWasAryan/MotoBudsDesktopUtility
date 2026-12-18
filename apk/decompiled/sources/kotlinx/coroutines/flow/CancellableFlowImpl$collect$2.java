package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class CancellableFlowImpl$collect$2<T> implements FlowCollector {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        CancellableFlowImpl$collect$2$emit$1 cancellableFlowImpl$collect$2$emit$1;
        if (continuation instanceof CancellableFlowImpl$collect$2$emit$1) {
            cancellableFlowImpl$collect$2$emit$1 = (CancellableFlowImpl$collect$2$emit$1) continuation;
            int i = cancellableFlowImpl$collect$2$emit$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                cancellableFlowImpl$collect$2$emit$1.k = i - Integer.MIN_VALUE;
            } else {
                cancellableFlowImpl$collect$2$emit$1 = new CancellableFlowImpl$collect$2$emit$1(this, continuation);
            }
        } else {
            cancellableFlowImpl$collect$2$emit$1 = new CancellableFlowImpl$collect$2$emit$1(this, continuation);
        }
        Object obj2 = cancellableFlowImpl$collect$2$emit$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = cancellableFlowImpl$collect$2$emit$1.k;
        if (i2 == 0) {
            ResultKt.b(obj2);
            JobKt.f(cancellableFlowImpl$collect$2$emit$1.getH());
            throw null;
        }
        if (i2 == 1) {
            ResultKt.b(obj2);
            return Unit.a;
        }
        j.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
