package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class FlowKt__LimitKt$drop$2$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.IntRef f;
    public final /* synthetic */ FlowCollector g;

    public FlowKt__LimitKt$drop$2$1(Ref.IntRef intRef, FlowCollector flowCollector) {
        this.f = intRef;
        this.g = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$drop$2$1$emit$1 flowKt__LimitKt$drop$2$1$emit$1;
        if (continuation instanceof FlowKt__LimitKt$drop$2$1$emit$1) {
            flowKt__LimitKt$drop$2$1$emit$1 = (FlowKt__LimitKt$drop$2$1$emit$1) continuation;
            int i = flowKt__LimitKt$drop$2$1$emit$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$drop$2$1$emit$1.k = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__LimitKt$drop$2$1$emit$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__LimitKt$drop$2$1$emit$1.k;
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
        Ref.IntRef intRef = this.f;
        int i3 = intRef.f;
        if (i3 >= 1) {
            flowKt__LimitKt$drop$2$1$emit$1.k = 1;
            return this.g.emit(obj, flowKt__LimitKt$drop$2$1$emit$1) == coroutineSingletons ? coroutineSingletons : unit;
        }
        intRef.f = i3 + 1;
        return unit;
    }
}
