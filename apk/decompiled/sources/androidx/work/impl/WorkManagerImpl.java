package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.arch.core.util.Function;
import androidx.tracing.Trace;
import androidx.work.Configuration;
import androidx.work.ConfigurationKt$createDefaultTracer$tracer$1;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.OperationKt;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.utils.EnqueueRunnable;
import androidx.work.impl.utils.EnqueueUtilsKt;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.ProcessUtils;
import androidx.work.impl.utils.SerialExecutorImpl;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.qa;
import defpackage.y5;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class WorkManagerImpl extends WorkManager {
    public static WorkManagerImpl k;
    public static WorkManagerImpl l;
    public static final Object m;
    public final Context a;
    public final Configuration b;
    public final WorkDatabase c;
    public final TaskExecutor d;
    public final List e;
    public final Processor f;
    public final PreferenceUtils g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final Trackers j;

    /* JADX INFO: renamed from: androidx.work.impl.WorkManagerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Function<List<WorkSpec.WorkInfoPojo>, WorkInfo> {
        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            if (list == null || list.size() <= 0) {
                return null;
            }
            return ((WorkSpec.WorkInfoPojo) list.get(0)).a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api24Impl {
    }

    static {
        Logger.g("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public WorkManagerImpl(Context context, final Configuration configuration, TaskExecutor taskExecutor, final WorkDatabase workDatabase, final List list, Processor processor, Trackers trackers) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            j.m("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        Logger.LogcatLogger logcatLogger = new Logger.LogcatLogger(configuration.h);
        synchronized (Logger.a) {
            try {
                if (Logger.b == null) {
                    Logger.b = logcatLogger;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = applicationContext;
        this.d = taskExecutor;
        this.c = workDatabase;
        this.f = processor;
        this.j = trackers;
        this.b = configuration;
        this.e = list;
        CoroutineDispatcher coroutineDispatcherA = taskExecutor.a();
        coroutineDispatcherA.getClass();
        ContextScope contextScopeA = CoroutineScopeKt.a(coroutineDispatcherA);
        this.g = new PreferenceUtils(workDatabase);
        final SerialExecutorImpl serialExecutorImplC = taskExecutor.c();
        String str = Schedulers.a;
        processor.a(new ExecutionListener() { // from class: dc
            @Override // androidx.work.impl.ExecutionListener
            public final void b(final WorkGenerationalId workGenerationalId, boolean z) {
                String str2 = Schedulers.a;
                final List list2 = list;
                final Configuration configuration2 = configuration;
                final WorkDatabase workDatabase2 = workDatabase;
                serialExecutorImplC.execute(new Runnable() { // from class: ec
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = Schedulers.a;
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            ((Scheduler) it.next()).e(workGenerationalId.a);
                        }
                        Schedulers.b(configuration2, workDatabase2, list3);
                    }
                });
            }
        });
        taskExecutor.d(new ForceStopRunnable(applicationContext, this));
        String str2 = UnfinishedWorkListenerKt.a;
        if (ProcessUtils.a(applicationContext, configuration)) {
            FlowKt.s(new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2(applicationContext, null), FlowKt.k(FlowKt.d(new FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1(workDatabase.E().hasUnfinishedWorkFlow(), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(4, null)), -1))), contextScopeA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static WorkManagerImpl c(Context context) {
        WorkManagerImpl workManagerImplC;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        workManagerImplC = k;
                        if (workManagerImplC == null) {
                            workManagerImplC = l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return workManagerImplC;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (workManagerImplC == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof Configuration.Provider)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            d(applicationContext, ((Configuration.Provider) applicationContext).b());
            workManagerImplC = c(applicationContext);
        }
        return workManagerImplC;
    }

    public static void d(Context context, Configuration configuration) {
        synchronized (m) {
            try {
                WorkManagerImpl workManagerImpl = k;
                if (workManagerImpl != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (workManagerImpl == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = WorkManagerImplExtKt.a(applicationContext, configuration);
                    }
                    k = l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Operation b(final String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, final PeriodicWorkRequest periodicWorkRequest) {
        if (existingPeriodicWorkPolicy != ExistingPeriodicWorkPolicy.g) {
            return new WorkContinuationImpl(this, str, existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.f ? ExistingWorkPolicy.g : ExistingWorkPolicy.f, Collections.singletonList(periodicWorkRequest), 0).a();
        }
        periodicWorkRequest.getClass();
        ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1 = this.b.m;
        String strConcat = "enqueueUniquePeriodic_".concat(str);
        SerialExecutorImpl serialExecutorImplC = this.d.c();
        serialExecutorImplC.getClass();
        return OperationKt.a(configurationKt$createDefaultTracer$tracer$1, strConcat, serialExecutorImplC, new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                final WorkRequest workRequest = periodicWorkRequest;
                final WorkManagerImpl workManagerImpl = this.g;
                final String str2 = str;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1$enqueueNew$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List listG = CollectionsKt.G(workRequest);
                        EnqueueRunnable.a(new WorkContinuationImpl(workManagerImpl, str2, ExistingWorkPolicy.g, listG, 0));
                        return Unit.a;
                    }
                };
                final WorkDatabase workDatabase = workManagerImpl.c;
                WorkSpecDao workSpecDaoE = workDatabase.E();
                List<WorkSpec.IdAndState> workSpecIdAndStatesForName = workSpecDaoE.getWorkSpecIdAndStatesForName(str2);
                if (workSpecIdAndStatesForName.size() > 1) {
                    y5.s("Can't apply UPDATE policy to the chains of work.");
                    return null;
                }
                WorkSpec.IdAndState idAndState = (WorkSpec.IdAndState) CollectionsKt.y(workSpecIdAndStatesForName);
                if (idAndState == null) {
                    function0.invoke();
                } else {
                    String str3 = idAndState.a;
                    WorkSpec workSpec = workSpecDaoE.getWorkSpec(str3);
                    if (workSpec == null) {
                        j.m(e3.m("WorkSpec with ", str3, ", that matches a name \"", str2, "\", wasn't found"));
                        return null;
                    }
                    if (!workSpec.isPeriodic()) {
                        y5.s("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                        return null;
                    }
                    if (idAndState.b == WorkInfo.State.k) {
                        workSpecDaoE.delete(str3);
                        function0.invoke();
                    } else {
                        final WorkSpec workSpecCopy$default = WorkSpec.copy$default(workRequest.b, idAndState.a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777214, null);
                        Processor processor = workManagerImpl.f;
                        processor.getClass();
                        workDatabase.getClass();
                        Configuration configuration = workManagerImpl.b;
                        configuration.getClass();
                        final List list = workManagerImpl.e;
                        list.getClass();
                        final Set set = workRequest.c;
                        final String str4 = workSpecCopy$default.id;
                        final WorkSpec workSpec2 = workDatabase.E().getWorkSpec(str4);
                        if (workSpec2 == null) {
                            j.x(l.k("Worker with ", str4, " doesn't exist"));
                            return null;
                        }
                        if (!workSpec2.state.a()) {
                            if (workSpec2.isPeriodic() ^ workSpecCopy$default.isPeriodic()) {
                                StringBuilder sb = new StringBuilder("Can't update ");
                                WorkerUpdater$updateWorkImpl$type$1 workerUpdater$updateWorkImpl$type$1 = WorkerUpdater$updateWorkImpl$type$1.g;
                                sb.append((String) workerUpdater$updateWorkImpl$type$1.i(workSpec2));
                                sb.append(" Worker to ");
                                y5.s(l.p(sb, (String) workerUpdater$updateWorkImpl$type$1.i(workSpecCopy$default), " Worker. Update operation must preserve worker's type."));
                                return null;
                            }
                            final boolean zE = processor.e(str4);
                            if (!zE) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Scheduler) it.next()).e(str4);
                                }
                            }
                            workDatabase.v(new qa(7, new Runnable() { // from class: xd
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase2 = workDatabase;
                                    WorkSpecDao workSpecDaoE2 = workDatabase2.E();
                                    WorkTagDao workTagDaoF = workDatabase2.F();
                                    WorkSpec workSpec3 = workSpec2;
                                    WorkInfo.State state = workSpec3.state;
                                    int i = workSpec3.runAttemptCount;
                                    long j = workSpec3.lastEnqueueTime;
                                    int generation = workSpec3.getGeneration() + 1;
                                    int periodCount = workSpec3.getPeriodCount();
                                    long nextScheduleTimeOverride = workSpec3.getNextScheduleTimeOverride();
                                    int nextScheduleTimeOverrideGeneration = workSpec3.getNextScheduleTimeOverrideGeneration();
                                    WorkSpec workSpec4 = workSpecCopy$default;
                                    WorkSpec workSpecCopy$default2 = WorkSpec.copy$default(workSpec4, null, state, null, null, null, null, 0L, 0L, 0L, null, i, null, 0L, j, 0L, 0L, false, null, periodCount, generation, nextScheduleTimeOverride, nextScheduleTimeOverrideGeneration, 0, null, 12835837, null);
                                    if (workSpec4.getNextScheduleTimeOverrideGeneration() == 1) {
                                        workSpecCopy$default2.setNextScheduleTimeOverride(workSpec4.getNextScheduleTimeOverride());
                                        workSpecCopy$default2.setNextScheduleTimeOverrideGeneration(workSpecCopy$default2.getNextScheduleTimeOverrideGeneration() + 1);
                                    }
                                    workSpecDaoE2.updateWorkSpec(EnqueueUtilsKt.b(list, workSpecCopy$default2));
                                    String str5 = str4;
                                    workTagDaoF.deleteByWorkSpecId(str5);
                                    workTagDaoF.insertTags(str5, set);
                                    if (zE) {
                                        return;
                                    }
                                    workSpecDaoE2.markWorkSpecScheduled(str5, -1L);
                                    workDatabase2.D().delete(str5);
                                }
                            }));
                            if (!zE) {
                                Schedulers.b(configuration, workDatabase, list);
                            }
                        }
                    }
                }
                return Unit.a;
            }
        });
    }

    public final void e() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1 = this.b.m;
        qa qaVar = new qa(17, this);
        configurationKt$createDefaultTracer$tracer$1.getClass();
        boolean zA = Trace.a();
        if (zA) {
            try {
                android.os.Trace.beginSection(Trace.b("ReschedulingWork"));
            } finally {
                if (zA) {
                    android.os.Trace.endSection();
                }
            }
        }
        qaVar.invoke();
    }
}
