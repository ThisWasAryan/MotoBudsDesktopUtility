package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LogicKt", f = "Logic.kt", l = {119}, m = "all", v = 1)
final class FlowKt__LogicKt$all$1<T> extends ContinuationImpl {
    public Ref.BooleanRef i;
    public FlowKt__LogicKt$all$$inlined$collectWhile$1 j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowKt__LogicKt$all$$inlined$collectWhile$1 flowKt__LogicKt$all$$inlined$collectWhile$1;
        Ref.BooleanRef booleanRef;
        AbortFlowException e;
        this.k = obj;
        int i = (this.l | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.l = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            flowKt__LogicKt$all$$inlined$collectWhile$1 = this.j;
            booleanRef = this.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.f == flowKt__LogicKt$all$$inlined$collectWhile$1) {
                    throw e;
                }
                JobKt.f(getJ());
            }
            return Boolean.valueOf(!booleanRef.f);
        }
        ResultKt.b(obj);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        flowKt__LogicKt$all$$inlined$collectWhile$1 = new FlowKt__LogicKt$all$$inlined$collectWhile$1(booleanRef2);
        try {
            this.i = booleanRef2;
            this.j = flowKt__LogicKt$all$$inlined$collectWhile$1;
            this.l = 1;
            throw null;
        } catch (AbortFlowException e3) {
            booleanRef = booleanRef2;
            e = e3;
        }
        if (e.f == flowKt__LogicKt$all$$inlined$collectWhile$1) {
            throw e;
        }
        JobKt.f(getJ());
        return Boolean.valueOf(!booleanRef.f);
    }
}
