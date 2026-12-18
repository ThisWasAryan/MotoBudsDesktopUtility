package androidx.work.impl;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.tracing.Trace;
import androidx.work.Configuration;
import androidx.work.ConfigurationKt$createDefaultTracer$tracer$1;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.InputMergerKt;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.NoOpInputMergerFactory;
import androidx.work.SystemClock;
import androidx.work.WorkInfo;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.WorkerWrapperKt;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor;
import defpackage.j;
import defpackage.l;
import defpackage.qa;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/impl/WorkerWrapper;", "", "Builder", "Resolution", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@RestrictTo
@SourceDebugExtension
public final class WorkerWrapper {
    public final WorkSpec a;
    public final Context b;
    public final String c;
    public final WorkManagerTaskExecutor d;
    public final Configuration e;
    public final SystemClock f;
    public final Processor g;
    public final WorkDatabase h;
    public final WorkSpecDao i;
    public final DependencyDao j;
    public final ArrayList k;
    public final String l;
    public final JobImpl m;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkerWrapper$Builder;", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @RestrictTo
    public static final class Builder {
        public final Configuration a;
        public final WorkManagerTaskExecutor b;
        public final Processor c;
        public final WorkDatabase d;
        public final WorkSpec e;
        public final ArrayList f;
        public final Context g;

        public Builder(Context context, Configuration configuration, WorkManagerTaskExecutor workManagerTaskExecutor, Processor processor, WorkDatabase workDatabase, WorkSpec workSpec, ArrayList arrayList) {
            context.getClass();
            configuration.getClass();
            this.a = configuration;
            this.b = workManagerTaskExecutor;
            this.c = processor;
            this.d = workDatabase;
            this.e = workSpec;
            this.f = arrayList;
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            this.g = applicationContext;
            new WorkerParameters.RuntimeExtras();
        }
    }

    public WorkerWrapper(Builder builder) {
        WorkSpec workSpec = builder.e;
        this.a = workSpec;
        this.b = builder.g;
        String str = workSpec.id;
        this.c = str;
        this.d = builder.b;
        Configuration configuration = builder.a;
        this.e = configuration;
        this.f = configuration.d;
        this.g = builder.c;
        WorkDatabase workDatabase = builder.d;
        this.h = workDatabase;
        this.i = workDatabase.E();
        this.j = workDatabase.y();
        ArrayList arrayList = builder.f;
        this.k = arrayList;
        this.l = l.p(l.s("Work [ id=", str, ", tags={ "), CollectionsKt.D(arrayList, ",", null, null, null, 62), " } ]");
        this.m = JobKt.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public static final Object a(WorkerWrapper workerWrapper, ContinuationImpl continuationImpl) {
        WorkerWrapper$runWorker$1 workerWrapper$runWorker$1;
        InputMerger inputMerger;
        Data dataA;
        final WorkerWrapper workerWrapper2 = workerWrapper;
        String str = workerWrapper2.c;
        WorkManagerTaskExecutor workManagerTaskExecutor = workerWrapper2.d;
        WorkDatabase workDatabase = workerWrapper2.h;
        Configuration configuration = workerWrapper2.e;
        WorkSpec workSpec = workerWrapper2.a;
        if (continuationImpl instanceof WorkerWrapper$runWorker$1) {
            workerWrapper$runWorker$1 = (WorkerWrapper$runWorker$1) continuationImpl;
            int i = workerWrapper$runWorker$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                workerWrapper$runWorker$1.l = i - Integer.MIN_VALUE;
            } else {
                workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(workerWrapper2, continuationImpl);
            }
        } else {
            workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(workerWrapper2, continuationImpl);
        }
        Object objF = workerWrapper$runWorker$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = workerWrapper$runWorker$1.l;
        try {
            if (i2 == 0) {
                ResultKt.b(objF);
                ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1 = configuration.m;
                WorkerFactory workerFactory = configuration.e;
                configurationKt$createDefaultTracer$tracer$1.getClass();
                final boolean zA = Trace.a();
                final String traceTag = workSpec.getTraceTag();
                if (zA && traceTag != null) {
                    ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$2 = configuration.m;
                    int iHashCode = workSpec.hashCode();
                    configurationKt$createDefaultTracer$tracer$2.getClass();
                    android.os.Trace.beginAsyncSection(Trace.b(traceTag), iHashCode);
                }
                final int i3 = 0;
                Boolean bool = (Boolean) workDatabase.v(new qa(8, new Callable(workerWrapper2) { // from class: yd
                    public final /* synthetic */ WorkerWrapper b;

                    {
                        this.b = workerWrapper2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z;
                        int i4 = i3;
                        WorkInfo.State state = WorkInfo.State.f;
                        WorkerWrapper workerWrapper3 = this.b;
                        switch (i4) {
                            case 0:
                                WorkSpec workSpec2 = workerWrapper3.a;
                                if (workSpec2.state != state) {
                                    String str2 = WorkerWrapperKt.a;
                                    Logger.e().a(str2, workSpec2.workerClassName + " is not in ENQUEUED state. Nothing more to do");
                                    return Boolean.TRUE;
                                }
                                if (workSpec2.isPeriodic() || workSpec2.isBackedOff()) {
                                    workerWrapper3.f.getClass();
                                    if (System.currentTimeMillis() < workSpec2.calculateNextRunTime()) {
                                        Logger.e().a(WorkerWrapperKt.a, "Delaying execution for " + workSpec2.workerClassName + " because it is being executed before schedule.");
                                        return Boolean.TRUE;
                                    }
                                }
                                return Boolean.FALSE;
                            default:
                                WorkSpecDao workSpecDao = workerWrapper3.i;
                                String str3 = workerWrapper3.c;
                                if (workSpecDao.getState(str3) == state) {
                                    workSpecDao.setState(WorkInfo.State.g, str3);
                                    workSpecDao.incrementWorkSpecRunAttemptCount(str3);
                                    workSpecDao.setStopReason(str3, -256);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                }));
                bool.getClass();
                if (bool.booleanValue()) {
                    return new Resolution.ResetWorkerStatus();
                }
                if (workSpec.isPeriodic()) {
                    dataA = workSpec.input;
                } else {
                    NoOpInputMergerFactory noOpInputMergerFactory = configuration.f;
                    String str2 = workSpec.inputMergerClassName;
                    noOpInputMergerFactory.getClass();
                    str2.getClass();
                    String str3 = InputMergerKt.a;
                    try {
                        Object objNewInstance = Class.forName(str2).getDeclaredConstructor(null).newInstance(null);
                        objNewInstance.getClass();
                        inputMerger = (InputMerger) objNewInstance;
                    } catch (Exception e) {
                        Logger.e().d(InputMergerKt.a, "Trouble instantiating ".concat(str2), e);
                        inputMerger = null;
                    }
                    if (inputMerger == null) {
                        String str4 = WorkerWrapperKt.a;
                        Logger.e().c(str4, "Could not create Input Merger " + workSpec.inputMergerClassName);
                        return new Resolution.Failed();
                    }
                    dataA = inputMerger.a(CollectionsKt.P(CollectionsKt.G(workSpec.input), workerWrapper2.i.getInputsFromPrerequisites(str)));
                }
                UUID uuidFromString = UUID.fromString(str);
                ArrayList arrayList = workerWrapper2.k;
                workSpec.getGeneration();
                ExecutorService executorService = configuration.a;
                DefaultScheduler defaultScheduler = configuration.b;
                WorkForegroundUpdater workForegroundUpdater = new WorkForegroundUpdater(workDatabase, workerWrapper2.g, workManagerTaskExecutor);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.a = uuidFromString;
                workerParameters.b = dataA;
                new HashSet(arrayList);
                workerParameters.c = executorService;
                workerParameters.d = defaultScheduler;
                workerParameters.e = workManagerTaskExecutor;
                workerParameters.f = workerFactory;
                try {
                    final ListenableWorker listenableWorkerB = workerFactory.b(workerWrapper2.b, workSpec.workerClassName, workerParameters);
                    final int i4 = 1;
                    listenableWorkerB.d = true;
                    CoroutineContext.Element elementF = workerWrapper$runWorker$1.getJ().F(Job.Key.f);
                    elementF.getClass();
                    Job job = (Job) elementF;
                    job.L0(new Function1<Throwable, Unit>() { // from class: androidx.work.impl.WorkerWrapper$runWorker$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            String str5;
                            Throwable th = (Throwable) obj;
                            if (th instanceof WorkerStoppedException) {
                                listenableWorkerB.c.compareAndSet(-256, ((WorkerStoppedException) th).f);
                            }
                            if (zA && (str5 = traceTag) != null) {
                                WorkerWrapper workerWrapper3 = workerWrapper2;
                                ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$3 = workerWrapper3.e.m;
                                int iHashCode2 = workerWrapper3.a.hashCode();
                                configurationKt$createDefaultTracer$tracer$3.getClass();
                                android.os.Trace.endAsyncSection(Trace.b(str5), iHashCode2);
                            }
                            return Unit.a;
                        }
                    });
                    Object objV = workDatabase.v(new qa(8, new Callable(workerWrapper2) { // from class: yd
                        public final /* synthetic */ WorkerWrapper b;

                        {
                            this.b = workerWrapper2;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z;
                            int i5 = i4;
                            WorkInfo.State state = WorkInfo.State.f;
                            WorkerWrapper workerWrapper3 = this.b;
                            switch (i5) {
                                case 0:
                                    WorkSpec workSpec2 = workerWrapper3.a;
                                    if (workSpec2.state != state) {
                                        String str5 = WorkerWrapperKt.a;
                                        Logger.e().a(str5, workSpec2.workerClassName + " is not in ENQUEUED state. Nothing more to do");
                                        return Boolean.TRUE;
                                    }
                                    if (workSpec2.isPeriodic() || workSpec2.isBackedOff()) {
                                        workerWrapper3.f.getClass();
                                        if (System.currentTimeMillis() < workSpec2.calculateNextRunTime()) {
                                            Logger.e().a(WorkerWrapperKt.a, "Delaying execution for " + workSpec2.workerClassName + " because it is being executed before schedule.");
                                            return Boolean.TRUE;
                                        }
                                    }
                                    return Boolean.FALSE;
                                default:
                                    WorkSpecDao workSpecDao = workerWrapper3.i;
                                    String str6 = workerWrapper3.c;
                                    if (workSpecDao.getState(str6) == state) {
                                        workSpecDao.setState(WorkInfo.State.g, str6);
                                        workSpecDao.incrementWorkSpecRunAttemptCount(str6);
                                        workSpecDao.setStopReason(str6, -256);
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    return Boolean.valueOf(z);
                            }
                        }
                    }));
                    objV.getClass();
                    if (!((Boolean) objV).booleanValue()) {
                        return new Resolution.ResetWorkerStatus();
                    }
                    if (job.isCancelled()) {
                        return new Resolution.ResetWorkerStatus();
                    }
                    Executor executor = workManagerTaskExecutor.d;
                    executor.getClass();
                    CoroutineDispatcher coroutineDispatcherA = ExecutorsKt.a(executor);
                    WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1 = new WorkerWrapper$runWorker$result$1(workerWrapper2, listenableWorkerB, workForegroundUpdater, null);
                    workerWrapper$runWorker$1.i = workerWrapper2;
                    workerWrapper$runWorker$1.l = 1;
                    objF = BuildersKt.f(coroutineDispatcherA, workerWrapper$runWorker$result$1, workerWrapper$runWorker$1);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable unused) {
                    String str5 = WorkerWrapperKt.a;
                    Logger.e().c(str5, "Could not create Worker " + workSpec.workerClassName);
                    return new Resolution.Failed();
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                workerWrapper2 = workerWrapper$runWorker$1.i;
                ResultKt.b(objF);
            }
            ListenableWorker.Result result = (ListenableWorker.Result) objF;
            result.getClass();
            return new Resolution.Finished(result);
        } catch (CancellationException e2) {
            String str6 = WorkerWrapperKt.a;
            Logger loggerE = Logger.e();
            String strP = l.p(new StringBuilder(), workerWrapper2.l, " was cancelled");
            if (((Logger.LogcatLogger) loggerE).c <= 4) {
                Log.i(str6, strP, e2);
            }
            throw e2;
        } catch (Throwable th) {
            Logger.e().d(WorkerWrapperKt.a, l.p(new StringBuilder(), workerWrapper2.l, " failed because it threw an exception/error"), th);
            workerWrapper2.e.getClass();
            return new Resolution.Failed();
        }
    }

    public final void b(int i) {
        WorkSpecDao workSpecDao = this.i;
        WorkInfo.State state = WorkInfo.State.f;
        String str = this.c;
        workSpecDao.setState(state, str);
        this.f.getClass();
        workSpecDao.setLastEnqueueTime(str, System.currentTimeMillis());
        workSpecDao.resetWorkSpecNextScheduleTimeOverride(str, this.a.getNextScheduleTimeOverrideGeneration());
        workSpecDao.markWorkSpecScheduled(str, -1L);
        workSpecDao.setStopReason(str, i);
    }

    public final void c() {
        this.f.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkSpecDao workSpecDao = this.i;
        String str = this.c;
        workSpecDao.setLastEnqueueTime(str, jCurrentTimeMillis);
        workSpecDao.setState(WorkInfo.State.f, str);
        workSpecDao.resetWorkSpecRunAttemptCount(str);
        workSpecDao.resetWorkSpecNextScheduleTimeOverride(str, this.a.getNextScheduleTimeOverrideGeneration());
        workSpecDao.incrementPeriodCount(str);
        workSpecDao.markWorkSpecScheduled(str, -1L);
    }

    public final void d(ListenableWorker.Result result) {
        result.getClass();
        String str = this.c;
        ArrayList arrayListN = CollectionsKt.N(str);
        while (true) {
            boolean zIsEmpty = arrayListN.isEmpty();
            WorkSpecDao workSpecDao = this.i;
            if (zIsEmpty) {
                Data data = ((ListenableWorker.Result.Failure) result).a;
                data.getClass();
                workSpecDao.resetWorkSpecNextScheduleTimeOverride(str, this.a.getNextScheduleTimeOverrideGeneration());
                workSpecDao.setOutput(str, data);
                return;
            }
            String str2 = (String) CollectionsKt.U(arrayListN);
            if (workSpecDao.getState(str2) != WorkInfo.State.k) {
                workSpecDao.setState(WorkInfo.State.i, str2);
            }
            arrayListN.addAll(this.j.getDependentWorkIds(str2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/WorkerWrapper$Resolution;", "", "Failed", "Finished", "ResetWorkerStatus", "Landroidx/work/impl/WorkerWrapper$Resolution$Failed;", "Landroidx/work/impl/WorkerWrapper$Resolution$Finished;", "Landroidx/work/impl/WorkerWrapper$Resolution$ResetWorkerStatus;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static abstract class Resolution {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkerWrapper$Resolution$Failed;", "Landroidx/work/impl/WorkerWrapper$Resolution;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Failed extends Resolution {
            public final ListenableWorker.Result a = new ListenableWorker.Result.Failure();
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkerWrapper$Resolution$Finished;", "Landroidx/work/impl/WorkerWrapper$Resolution;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class Finished extends Resolution {
            public final ListenableWorker.Result a;

            public Finished(ListenableWorker.Result result) {
                this.a = result;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkerWrapper$Resolution$ResetWorkerStatus;", "Landroidx/work/impl/WorkerWrapper$Resolution;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class ResetWorkerStatus extends Resolution {
            public final int a;

            public ResetWorkerStatus(int i) {
                this.a = i;
            }

            public /* synthetic */ ResetWorkerStatus() {
                this(-256);
            }
        }
    }
}
