package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "singleOrNull", v = 1)
final class FlowKt__ReduceKt$singleOrNull$1<T> extends ContinuationImpl {
    public Ref.ObjectRef i;
    public FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1 j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r0;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        Object obj2;
        this.k = obj;
        int i = (this.l | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.l = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        Symbol symbol = NullSurrogateKt.a;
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
            obj2 = objectRef.f;
            if (obj2 == symbol) {
                return null;
            }
            return obj2;
        }
        ResultKt.b(obj);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.f = symbol;
        r0 = new FlowCollector<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$$inlined$collectWhile$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj3, Continuation continuation) {
                Ref.ObjectRef objectRef3 = objectRef2;
                Object obj4 = objectRef3.f;
                Symbol symbol2 = NullSurrogateKt.a;
                if (obj4 == symbol2) {
                    objectRef3.f = obj3;
                    return Unit.a;
                }
                objectRef3.f = symbol2;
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
        obj2 = objectRef.f;
        if (obj2 == symbol) {
            return null;
        }
        return obj2;
    }
}
