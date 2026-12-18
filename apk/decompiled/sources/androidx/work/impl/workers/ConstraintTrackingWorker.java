package androidx.work.impl.workers;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import defpackage.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ConstraintUnsatisfiedException", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final class ConstraintTrackingWorker extends CoroutineWorker {
    public final WorkerParameters g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker$ConstraintUnsatisfiedException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class ConstraintUnsatisfiedException extends CancellationException {
        public final int f;

        public ConstraintUnsatisfiedException(int i) {
            this.f = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = workerParameters;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(ConstraintTrackingWorker constraintTrackingWorker, ListenableWorker listenableWorker, WorkConstraintsTracker workConstraintsTracker, WorkSpec workSpec, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorker$runWorker$1 constraintTrackingWorker$runWorker$1;
        if (continuationImpl instanceof ConstraintTrackingWorker$runWorker$1) {
            constraintTrackingWorker$runWorker$1 = (ConstraintTrackingWorker$runWorker$1) continuationImpl;
            int i = constraintTrackingWorker$runWorker$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$runWorker$1.k = i - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
            }
        } else {
            constraintTrackingWorker$runWorker$1 = new ConstraintTrackingWorker$runWorker$1(constraintTrackingWorker, continuationImpl);
        }
        Object objC = constraintTrackingWorker$runWorker$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = constraintTrackingWorker$runWorker$1.k;
        if (i2 == 0) {
            ResultKt.b(objC);
            ConstraintTrackingWorker$runWorker$2 constraintTrackingWorker$runWorker$2 = new ConstraintTrackingWorker$runWorker$2(listenableWorker, workConstraintsTracker, workSpec, null);
            constraintTrackingWorker$runWorker$1.k = 1;
            objC = CoroutineScopeKt.c(constraintTrackingWorker$runWorker$2, constraintTrackingWorker$runWorker$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0121  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final Object d(ConstraintTrackingWorker constraintTrackingWorker, ContinuationImpl continuationImpl) {
        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1 constraintTrackingWorker$setupAndRunConstraintTrackingWork$1;
        ListenableWorker listenableWorker;
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        int i;
        ConstraintTrackingWorker constraintTrackingWorker2 = constraintTrackingWorker;
        WorkerParameters workerParameters = constraintTrackingWorker2.g;
        Context context = constraintTrackingWorker2.a;
        WorkerParameters workerParameters2 = constraintTrackingWorker2.b;
        if (continuationImpl instanceof ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = (ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1) continuationImpl;
            int i2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1.m = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker2, continuationImpl);
            }
        } else {
            constraintTrackingWorker$setupAndRunConstraintTrackingWork$1 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1(constraintTrackingWorker2, continuationImpl);
        }
        ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$1 constraintTrackingWorker$setupAndRunConstraintTrackingWork$2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$1;
        Object objF = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.m;
        if (i3 != 0) {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ListenableWorker listenableWorker2 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.j;
            ConstraintTrackingWorker constraintTrackingWorker3 = constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.i;
            try {
                ResultKt.b(objF);
                listenableWorker = listenableWorker2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
                return (ListenableWorker.Result) objF;
            } catch (CancellationException e) {
                e = e;
                listenableWorker = listenableWorker2;
                constraintTrackingWorker2 = constraintTrackingWorker3;
                atomicInteger = constraintTrackingWorker2.c;
                atomicInteger2 = constraintTrackingWorker2.c;
                if (atomicInteger.get() == -256) {
                    if (atomicInteger2.get() != -256) {
                        i = atomicInteger2.get();
                    } else {
                        if (!(e instanceof ConstraintUnsatisfiedException)) {
                            j.m("Unreachable");
                            return null;
                        }
                        i = ((ConstraintUnsatisfiedException) e).f;
                    }
                    listenableWorker.c.compareAndSet(-256, i);
                } else {
                    if (atomicInteger2.get() != -256) {
                        i = atomicInteger2.get();
                    } else {
                        if (!(e instanceof ConstraintUnsatisfiedException)) {
                            j.m("Unreachable");
                            return null;
                        }
                        i = ((ConstraintUnsatisfiedException) e).f;
                    }
                    listenableWorker.c.compareAndSet(-256, i);
                }
                if (e instanceof ConstraintUnsatisfiedException) {
                    return new ListenableWorker.Result.Retry();
                }
                throw e;
            }
        }
        ResultKt.b(objF);
        Object obj = workerParameters2.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            Logger.e().c(ConstraintTrackingWorkerKt.a, "No worker to delegate to.");
            return new ListenableWorker.Result.Failure();
        }
        WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
        workManagerImplC.getClass();
        WorkSpecDao workSpecDaoE = workManagerImplC.c.E();
        String string = workerParameters2.a.toString();
        string.getClass();
        WorkSpec workSpec = workSpecDaoE.getWorkSpec(string);
        if (workSpec == null) {
            return new ListenableWorker.Result.Failure();
        }
        Trackers trackers = workManagerImplC.j;
        trackers.getClass();
        WorkConstraintsTracker workConstraintsTracker = new WorkConstraintsTracker(trackers);
        if (!workConstraintsTracker.a(workSpec)) {
            String str2 = ConstraintTrackingWorkerKt.a;
            Logger.e().a(str2, "Constraints not met for delegate " + str + ". Requesting retry.");
            return new ListenableWorker.Result.Retry();
        }
        Logger.e().a(ConstraintTrackingWorkerKt.a, "Constraints met for delegate ".concat(str));
        try {
            WorkerFactory workerFactory = workerParameters2.f;
            context.getClass();
            ListenableWorker listenableWorkerB = workerFactory.b(context, str, workerParameters);
            Executor executor = workerParameters.e.d;
            executor.getClass();
            try {
                CoroutineDispatcher coroutineDispatcherA = ExecutorsKt.a(executor);
                listenableWorker = listenableWorkerB;
                try {
                    ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5 constraintTrackingWorker$setupAndRunConstraintTrackingWork$5 = new ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5(constraintTrackingWorker2, listenableWorker, workConstraintsTracker, workSpec, null);
                    constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.i = constraintTrackingWorker2;
                    constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.j = listenableWorker;
                    constraintTrackingWorker$setupAndRunConstraintTrackingWork$2.m = 1;
                    objF = BuildersKt.f(coroutineDispatcherA, constraintTrackingWorker$setupAndRunConstraintTrackingWork$5, constraintTrackingWorker$setupAndRunConstraintTrackingWork$2);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return (ListenableWorker.Result) objF;
                } catch (CancellationException e2) {
                    e = e2;
                    atomicInteger = constraintTrackingWorker2.c;
                    atomicInteger2 = constraintTrackingWorker2.c;
                    if (atomicInteger.get() == -256) {
                        if (atomicInteger2.get() != -256) {
                            i = atomicInteger2.get();
                        } else {
                            if (!(e instanceof ConstraintUnsatisfiedException)) {
                                j.m("Unreachable");
                                return null;
                            }
                            i = ((ConstraintUnsatisfiedException) e).f;
                        }
                        listenableWorker.c.compareAndSet(-256, i);
                    } else {
                        if (atomicInteger2.get() != -256) {
                            i = atomicInteger2.get();
                        } else {
                            if (!(e instanceof ConstraintUnsatisfiedException)) {
                                j.m("Unreachable");
                                return null;
                            }
                            i = ((ConstraintUnsatisfiedException) e).f;
                        }
                        listenableWorker.c.compareAndSet(-256, i);
                    }
                    if (e instanceof ConstraintUnsatisfiedException) {
                        return new ListenableWorker.Result.Retry();
                    }
                    throw e;
                }
            } catch (CancellationException e3) {
                e = e3;
                listenableWorker = listenableWorkerB;
                atomicInteger = constraintTrackingWorker2.c;
                atomicInteger2 = constraintTrackingWorker2.c;
                if (atomicInteger.get() == -256 || (e instanceof ConstraintUnsatisfiedException)) {
                    if (atomicInteger2.get() != -256) {
                        i = atomicInteger2.get();
                    } else {
                        if (!(e instanceof ConstraintUnsatisfiedException)) {
                            j.m("Unreachable");
                            return null;
                        }
                        i = ((ConstraintUnsatisfiedException) e).f;
                    }
                    listenableWorker.c.compareAndSet(-256, i);
                }
                if (e instanceof ConstraintUnsatisfiedException) {
                    return new ListenableWorker.Result.Retry();
                }
                throw e;
            }
        } catch (Throwable unused) {
            Logger.e().a(ConstraintTrackingWorkerKt.a, "No worker to delegate to.");
            workManagerImplC.b.getClass();
            return new ListenableWorker.Result.Failure();
        }
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        ExecutorService executorService = this.b.c;
        executorService.getClass();
        return BuildersKt.f(ExecutorsKt.a(executorService), new ConstraintTrackingWorker$doWork$2(this, null), continuation);
    }
}
