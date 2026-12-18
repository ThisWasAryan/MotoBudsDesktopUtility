package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.Task;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class DispatchedTask<T> extends Task {
    public int h;

    public DispatchedTask(int i) {
        super(0L, false);
        this.h = i;
    }

    /* JADX INFO: renamed from: d */
    public abstract Continuation getI();

    public Throwable e(Object obj) {
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        if (completedExceptionally != null) {
            return completedExceptionally.a;
        }
        return null;
    }

    public final void g(Throwable th) {
        CoroutineExceptionHandlerKt.a(new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), getI().getJ());
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation i = getI();
            i.getClass();
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) i;
            ContinuationImpl continuationImpl = dispatchedContinuation.j;
            Object obj = dispatchedContinuation.l;
            CoroutineContext g = continuationImpl.getJ();
            Object objC = ThreadContextKt.c(g, obj);
            Job job = null;
            UndispatchedCoroutine undispatchedCoroutineC = objC != ThreadContextKt.a ? CoroutineContextKt.c(continuationImpl, g, objC) : null;
            try {
                CoroutineContext g2 = continuationImpl.getJ();
                Object objH = h();
                Throwable thE = e(objH);
                if (thE == null) {
                    int i2 = this.h;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        job = (Job) g2.F(Job.Key.f);
                    }
                }
                if (job != null && !job.a()) {
                    CancellationException cancellationExceptionR = job.R();
                    a(cancellationExceptionR);
                    continuationImpl.resumeWith(ResultKt.a(cancellationExceptionR));
                } else if (thE != null) {
                    continuationImpl.resumeWith(new Result.Failure(thE));
                } else {
                    continuationImpl.resumeWith(f(objH));
                }
            } finally {
                if (undispatchedCoroutineC == null || undispatchedCoroutineC.D0()) {
                    ThreadContextKt.a(g, objC);
                }
            }
        } catch (DispatchException e) {
            CoroutineExceptionHandlerKt.a(e.f, getI().getJ());
        } catch (Throwable th) {
            g(th);
        }
    }

    public void a(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
