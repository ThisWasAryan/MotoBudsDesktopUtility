package kotlinx.coroutines.guava;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.Uninterruptibles;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/guava/ToContinuation;", "T", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "kotlinx-coroutines-guava"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class ToContinuation<T> implements Runnable {
    public final ListenableFuture f;
    public final CancellableContinuationImpl g;

    public ToContinuation(ListenableFuture listenableFuture, CancellableContinuationImpl cancellableContinuationImpl) {
        this.f = listenableFuture;
        this.g = cancellableContinuationImpl;
    }

    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        ListenableFuture listenableFuture = this.f;
        boolean zIsCancelled = listenableFuture.isCancelled();
        CancellableContinuationImpl cancellableContinuationImpl = this.g;
        if (zIsCancelled) {
            cancellableContinuationImpl.b(null);
            return;
        }
        try {
            cancellableContinuationImpl.resumeWith(Uninterruptibles.a(listenableFuture));
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            cancellableContinuationImpl.resumeWith(new Result.Failure(cause));
        }
    }
}
