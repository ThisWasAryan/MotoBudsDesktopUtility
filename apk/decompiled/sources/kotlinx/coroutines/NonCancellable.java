package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/NonCancellable;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/Job;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class NonCancellable extends AbstractCoroutineContextElement implements Job {
    public static final NonCancellable g = new NonCancellable(Job.Key.f);

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle L0(Function1 function1) {
        return NonDisposableHandle.f;
    }

    @Override // kotlinx.coroutines.Job
    public final Object M(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle O(boolean z, boolean z2, Function1 function1) {
        return NonDisposableHandle.f;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException R() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.Job
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle a0(JobSupport jobSupport) {
        return NonDisposableHandle.f;
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence d() {
        return EmptySequence.a;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.Job
    public final boolean x1() {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    public final void i(CancellationException cancellationException) {
    }
}
