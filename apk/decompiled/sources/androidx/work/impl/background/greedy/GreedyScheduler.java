package androidx.work.impl.background.greedy;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.WorkInfo;
import androidx.work.impl.DefaultRunnableScheduler;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.Scheduler;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.ProcessUtils;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.HashSet;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class GreedyScheduler implements Scheduler, OnConstraintsStateChangedListener, ExecutionListener {
    public static final String t = Logger.g("GreedyScheduler");
    public final Context f;
    public final DelayedWorkTracker h;
    public boolean i;
    public final Processor l;
    public final WorkLauncherImpl m;
    public final Configuration n;
    public Boolean p;
    public final WorkConstraintsTracker q;
    public final TaskExecutor r;
    public final TimeLimiter s;
    public final HashMap g = new HashMap();
    public final Object j = new Object();
    public final StartStopTokens k = StartStopTokens.Companion.a(true);
    public final HashMap o = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AttemptData {
        public final int a;
        public final long b;

        public AttemptData(long j, int i) {
            this.a = i;
            this.b = j;
        }
    }

    public GreedyScheduler(Context context, Configuration configuration, Trackers trackers, Processor processor, WorkLauncherImpl workLauncherImpl, TaskExecutor taskExecutor) {
        this.f = context;
        DefaultRunnableScheduler defaultRunnableScheduler = configuration.g;
        this.h = new DelayedWorkTracker(this, defaultRunnableScheduler, configuration.d);
        this.s = new TimeLimiter(defaultRunnableScheduler, workLauncherImpl);
        this.r = taskExecutor;
        this.q = new WorkConstraintsTracker(trackers);
        this.n = configuration;
        this.l = processor;
        this.m = workLauncherImpl;
    }

    @Override // androidx.work.impl.Scheduler
    public final void a(WorkSpec... workSpecArr) {
        long jMax;
        if (this.p == null) {
            this.p = Boolean.valueOf(ProcessUtils.a(this.f, this.n));
        }
        if (!this.p.booleanValue()) {
            Logger.e().f(t, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.i) {
            this.l.a(this);
            this.i = true;
        }
        HashSet<WorkSpec> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (final WorkSpec workSpec : workSpecArr) {
            if (!this.k.c(WorkSpecKt.a(workSpec))) {
                synchronized (this.j) {
                    try {
                        WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workSpec);
                        AttemptData attemptData = (AttemptData) this.o.get(workGenerationalIdA);
                        if (attemptData == null) {
                            int i = workSpec.runAttemptCount;
                            this.n.d.getClass();
                            attemptData = new AttemptData(System.currentTimeMillis(), i);
                            this.o.put(workGenerationalIdA, attemptData);
                        }
                        jMax = (((long) Math.max((workSpec.runAttemptCount - attemptData.a) - 5, 0)) * 30000) + attemptData.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(workSpec.calculateNextRunTime(), jMax);
                this.n.d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (workSpec.state == WorkInfo.State.f) {
                    if (jCurrentTimeMillis < jMax2) {
                        final DelayedWorkTracker delayedWorkTracker = this.h;
                        if (delayedWorkTracker != null) {
                            RunnableScheduler runnableScheduler = delayedWorkTracker.b;
                            HashMap map = delayedWorkTracker.d;
                            Runnable runnable = (Runnable) map.remove(workSpec.id);
                            if (runnable != null) {
                                runnableScheduler.b(runnable);
                            }
                            Runnable runnable2 = new Runnable() { // from class: androidx.work.impl.background.greedy.DelayedWorkTracker.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Logger loggerE = Logger.e();
                                    String str = DelayedWorkTracker.e;
                                    StringBuilder sb = new StringBuilder("Scheduling work ");
                                    WorkSpec workSpec2 = workSpec;
                                    sb.append(workSpec2.id);
                                    loggerE.a(str, sb.toString());
                                    DelayedWorkTracker.this.a.a(workSpec2);
                                }
                            };
                            map.put(workSpec.id, runnable2);
                            runnableScheduler.a(runnable2, jMax2 - delayedWorkTracker.c.a());
                        }
                    } else if (workSpec.hasConstraints()) {
                        Constraints constraints = workSpec.constraints;
                        if (constraints.d) {
                            Logger.e().a(t, "Ignoring " + workSpec + ". Requires device idle.");
                        } else if (constraints.i.isEmpty()) {
                            hashSet.add(workSpec);
                            hashSet2.add(workSpec.id);
                        } else {
                            Logger.e().a(t, "Ignoring " + workSpec + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.k.c(WorkSpecKt.a(workSpec))) {
                        Logger.e().a(t, "Starting work for " + workSpec.id);
                        StartStopToken startStopTokenA = this.k.a(workSpec);
                        this.s.b(startStopTokenA);
                        this.m.c(startStopTokenA, null);
                    }
                }
            }
        }
        synchronized (this.j) {
            try {
                if (!hashSet.isEmpty()) {
                    Logger.e().a(t, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (WorkSpec workSpec2 : hashSet) {
                        WorkGenerationalId workGenerationalIdA2 = WorkSpecKt.a(workSpec2);
                        if (!this.g.containsKey(workGenerationalIdA2)) {
                            this.g.put(workGenerationalIdA2, WorkConstraintsTrackerKt.a(this.q, workSpec2, this.r.a(), this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void b(WorkGenerationalId workGenerationalId, boolean z) {
        Job job;
        StartStopToken startStopTokenD = this.k.d(workGenerationalId);
        if (startStopTokenD != null) {
            this.s.a(startStopTokenD);
        }
        synchronized (this.j) {
            job = (Job) this.g.remove(workGenerationalId);
        }
        if (job != null) {
            Logger.e().a(t, "Stopping tracking for " + workGenerationalId);
            job.i(null);
        }
        if (z) {
            return;
        }
        synchronized (this.j) {
            this.o.remove(workGenerationalId);
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final boolean c() {
        return false;
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    public final void d(WorkSpec workSpec, ConstraintsState constraintsState) {
        WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workSpec);
        boolean z = constraintsState instanceof ConstraintsState.ConstraintsMet;
        WorkLauncherImpl workLauncherImpl = this.m;
        TimeLimiter timeLimiter = this.s;
        String str = t;
        StartStopTokens startStopTokens = this.k;
        if (z) {
            if (startStopTokens.c(workGenerationalIdA)) {
                return;
            }
            Logger.e().a(str, "Constraints met: Scheduling work ID " + workGenerationalIdA);
            StartStopToken startStopTokenB = startStopTokens.b(workGenerationalIdA);
            timeLimiter.b(startStopTokenB);
            workLauncherImpl.c(startStopTokenB, null);
            return;
        }
        Logger.e().a(str, "Constraints not met: Cancelling work ID " + workGenerationalIdA);
        StartStopToken startStopTokenD = startStopTokens.d(workGenerationalIdA);
        if (startStopTokenD != null) {
            timeLimiter.a(startStopTokenD);
            workLauncherImpl.a(startStopTokenD, ((ConstraintsState.ConstraintsNotMet) constraintsState).a);
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void e(String str) {
        Runnable runnable;
        if (this.p == null) {
            this.p = Boolean.valueOf(ProcessUtils.a(this.f, this.n));
        }
        boolean zBooleanValue = this.p.booleanValue();
        String str2 = t;
        if (!zBooleanValue) {
            Logger.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.i) {
            this.l.a(this);
            this.i = true;
        }
        Logger.e().a(str2, "Cancelling work ID " + str);
        DelayedWorkTracker delayedWorkTracker = this.h;
        if (delayedWorkTracker != null && (runnable = (Runnable) delayedWorkTracker.d.remove(str)) != null) {
            delayedWorkTracker.b.b(runnable);
        }
        for (StartStopToken startStopToken : this.k.remove(str)) {
            this.s.a(startStopToken);
            WorkLauncherImpl workLauncherImpl = this.m;
            workLauncherImpl.getClass();
            workLauncherImpl.a(startStopToken, -512);
        }
    }
}
