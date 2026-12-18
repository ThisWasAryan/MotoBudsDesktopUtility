package kotlinx.coroutines.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DispatchedContinuationKt {
    public static final Symbol a = new Symbol("UNDEFINED");
    public static final Symbol b = new Symbol("REUSABLE_CLAIMED");

    public static final void a(Object obj, Continuation continuation) throws DispatchException {
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.i;
        ContinuationImpl continuationImpl = dispatchedContinuation.j;
        Throwable thA = Result.a(obj);
        Object completedExceptionally = thA == null ? obj : new CompletedExceptionally(thA, false);
        if (c(coroutineDispatcher, continuationImpl.getJ())) {
            dispatchedContinuation.k = completedExceptionally;
            dispatchedContinuation.h = 1;
            b(coroutineDispatcher, continuationImpl.getJ(), dispatchedContinuation);
            return;
        }
        EventLoop eventLoopA = ThreadLocalEventLoop.a();
        if (eventLoopA.h >= 4294967296L) {
            dispatchedContinuation.k = completedExceptionally;
            dispatchedContinuation.h = 1;
            eventLoopA.f1(dispatchedContinuation);
            return;
        }
        eventLoopA.A1(true);
        try {
            Job job = (Job) continuationImpl.getJ().F(Job.Key.f);
            if (job == null || job.a()) {
                Object obj2 = dispatchedContinuation.l;
                CoroutineContext h = continuationImpl.getJ();
                Object objC = ThreadContextKt.c(h, obj2);
                UndispatchedCoroutine undispatchedCoroutineC = objC != ThreadContextKt.a ? CoroutineContextKt.c(continuationImpl, h, objC) : null;
                try {
                    continuationImpl.resumeWith(obj);
                    if (undispatchedCoroutineC == null || undispatchedCoroutineC.D0()) {
                        ThreadContextKt.a(h, objC);
                    }
                } catch (Throwable th) {
                    if (undispatchedCoroutineC == null || undispatchedCoroutineC.D0()) {
                        ThreadContextKt.a(h, objC);
                    }
                    throw th;
                }
            } else {
                dispatchedContinuation.resumeWith(ResultKt.a(job.R()));
            }
            while (eventLoopA.K1()) {
            }
        } catch (Throwable th2) {
            try {
                dispatchedContinuation.g(th2);
            } finally {
                eventLoopA.T0(true);
            }
        }
    }

    public static final void b(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        try {
            coroutineDispatcher.n0(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, coroutineDispatcher, coroutineContext);
        }
    }

    public static final boolean c(CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return coroutineDispatcher.E0(coroutineContext);
        } catch (Throwable th) {
            throw new DispatchException(th, coroutineDispatcher, coroutineContext);
        }
    }
}
