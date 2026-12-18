package kotlinx.coroutines.flow;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {163}, m = "lastOrNull", v = 1)
final class FlowKt__ReduceKt$lastOrNull$1<T> extends ContinuationImpl {
    public Ref.ObjectRef i;
    public /* synthetic */ Object j;
    public int k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        int i = (this.k | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.k = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            this.i = new Ref.ObjectRef();
            this.k = 1;
            throw null;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Ref.ObjectRef objectRef = this.i;
        ResultKt.b(obj);
        return objectRef.f;
    }
}
