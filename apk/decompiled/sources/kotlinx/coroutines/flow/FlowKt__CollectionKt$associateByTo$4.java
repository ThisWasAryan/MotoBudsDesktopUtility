package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@SourceDebugExtension
public final class FlowKt__CollectionKt$associateByTo$4<T> implements FlowCollector {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__CollectionKt$associateByTo$4$emit$1 flowKt__CollectionKt$associateByTo$4$emit$1;
        if (continuation instanceof FlowKt__CollectionKt$associateByTo$4$emit$1) {
            flowKt__CollectionKt$associateByTo$4$emit$1 = (FlowKt__CollectionKt$associateByTo$4$emit$1) continuation;
            int i = flowKt__CollectionKt$associateByTo$4$emit$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__CollectionKt$associateByTo$4$emit$1.k = i - Integer.MIN_VALUE;
            } else {
                flowKt__CollectionKt$associateByTo$4$emit$1 = new FlowKt__CollectionKt$associateByTo$4$emit$1(this, continuation);
            }
        } else {
            flowKt__CollectionKt$associateByTo$4$emit$1 = new FlowKt__CollectionKt$associateByTo$4$emit$1(this, continuation);
        }
        Object obj2 = flowKt__CollectionKt$associateByTo$4$emit$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = flowKt__CollectionKt$associateByTo$4$emit$1.k;
        if (i2 == 0) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 == 1) {
            ResultKt.b(obj2);
            throw null;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj2);
        throw null;
    }
}
