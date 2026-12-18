package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull", v = 1)
final class FlowKt__ReduceKt$firstOrNull$1<T> extends ContinuationImpl {
    public Ref.ObjectRef i;
    public FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1 j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r0;
        Ref.ObjectRef objectRef;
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
            r0 = this.j;
            objectRef = this.i;
            try {
                ResultKt.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.f == r0) {
                    throw e;
                }
                JobKt.f(getJ());
            }
            return objectRef.f;
        }
        ResultKt.b(obj);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        r0 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                objectRef2.f = obj2;
                throw new AbortFlowException(this);
            }
        };
        try {
            this.i = objectRef2;
            this.j = r0;
            this.l = 1;
            throw null;
        } catch (AbortFlowException e3) {
            objectRef = objectRef2;
            e = e3;
        }
        if (e.f == r0) {
            throw e;
        }
        JobKt.f(getJ());
        return objectRef.f;
    }
}
