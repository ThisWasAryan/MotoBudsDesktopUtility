package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt$associateWithTo$2", f = "Collection.kt", l = {250}, m = "emit", v = 1)
public final class FlowKt__CollectionKt$associateWithTo$2$emit$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ FlowKt__CollectionKt$associateWithTo$2 j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__CollectionKt$associateWithTo$2$emit$1(FlowKt__CollectionKt$associateWithTo$2 flowKt__CollectionKt$associateWithTo$2, Continuation continuation) {
        super(continuation);
        this.j = flowKt__CollectionKt$associateWithTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        this.j.emit(null, this);
        return Unit.a;
    }
}
