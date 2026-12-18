package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DispatchedTaskKt {
    public static final void a(CancellableContinuationImpl cancellableContinuationImpl, Continuation continuation, boolean z) {
        Object obj = CancellableContinuationImpl.l.get(cancellableContinuationImpl);
        Throwable thE = cancellableContinuationImpl.e(obj);
        Object failure = thE != null ? new Result.Failure(thE) : cancellableContinuationImpl.f(obj);
        if (!z) {
            continuation.resumeWith(failure);
            return;
        }
        continuation.getClass();
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        ContinuationImpl continuationImpl = dispatchedContinuation.j;
        Object obj2 = dispatchedContinuation.l;
        CoroutineContext g = continuationImpl.getJ();
        Object objC = ThreadContextKt.c(g, obj2);
        UndispatchedCoroutine undispatchedCoroutineC = objC != ThreadContextKt.a ? CoroutineContextKt.c(continuationImpl, g, objC) : null;
        try {
            continuationImpl.resumeWith(failure);
        } finally {
            if (undispatchedCoroutineC == null || undispatchedCoroutineC.D0()) {
                ThreadContextKt.a(g, objC);
            }
        }
    }
}
