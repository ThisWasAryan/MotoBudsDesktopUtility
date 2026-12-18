package kotlinx.coroutines.guava;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"kotlinx/coroutines/guava/ListenableFutureKt$asDeferred$6", "Lkotlinx/coroutines/Deferred;", "kotlinx-coroutines-guava"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ListenableFutureKt$asDeferred$6 implements Deferred<Object> {
    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element F(CoroutineContext.Key key) {
        throw null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext G(CoroutineContext coroutineContext) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle L0(Function1 function1) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final Object M(Continuation continuation) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle O(boolean z, boolean z2, Function1 function1) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException R() {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean a() {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle a0(JobSupport jobSupport) {
        throw null;
    }

    @Override // kotlinx.coroutines.Deferred
    public final Object b0(Continuation continuation) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence d() {
        throw null;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    /* JADX INFO: renamed from: getKey */
    public final CoroutineContext.Key getF() {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final void i(CancellationException cancellationException) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        throw null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext l0(CoroutineContext.Key key) {
        throw null;
    }

    @Override // kotlinx.coroutines.Deferred
    public final Object s() {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        throw null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object t1(Object obj, Function2 function2) {
        throw null;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean x1() {
        throw null;
    }
}
