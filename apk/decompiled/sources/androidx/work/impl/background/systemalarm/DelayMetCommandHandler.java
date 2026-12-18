package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import defpackage.f5;
import defpackage.l;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.JobImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DelayMetCommandHandler implements OnConstraintsStateChangedListener, WorkTimer.TimeLimitExceededListener {
    public static final String t = Logger.g("DelayMetCommandHandler");
    public final Context f;
    public final int g;
    public final WorkGenerationalId h;
    public final SystemAlarmDispatcher i;
    public final WorkConstraintsTracker j;
    public final Object k;
    public int l;
    public final SerialExecutor m;
    public final Executor n;
    public PowerManager.WakeLock o;
    public boolean p;
    public final StartStopToken q;
    public final CoroutineDispatcher r;
    public volatile JobImpl s;

    public DelayMetCommandHandler(Context context, int i, SystemAlarmDispatcher systemAlarmDispatcher, StartStopToken startStopToken) {
        this.f = context;
        this.g = i;
        this.i = systemAlarmDispatcher;
        this.h = startStopToken.a;
        this.q = startStopToken;
        Trackers trackers = systemAlarmDispatcher.j.j;
        TaskExecutor taskExecutor = systemAlarmDispatcher.g;
        this.m = taskExecutor.c();
        this.n = taskExecutor.b();
        this.r = taskExecutor.a();
        this.j = new WorkConstraintsTracker(trackers);
        this.p = false;
        this.l = 0;
        this.k = new Object();
    }

    public static void b(DelayMetCommandHandler delayMetCommandHandler) {
        int i = delayMetCommandHandler.g;
        Executor executor = delayMetCommandHandler.n;
        Context context = delayMetCommandHandler.f;
        SystemAlarmDispatcher systemAlarmDispatcher = delayMetCommandHandler.i;
        WorkGenerationalId workGenerationalId = delayMetCommandHandler.h;
        String str = workGenerationalId.a;
        int i2 = delayMetCommandHandler.l;
        String str2 = t;
        if (i2 >= 2) {
            Logger.e().a(str2, "Already stopped work for " + str);
            return;
        }
        delayMetCommandHandler.l = 2;
        Logger.e().a(str2, "Stopping work for WorkSpec " + str);
        String str3 = CommandHandler.k;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        CommandHandler.d(intent, workGenerationalId);
        executor.execute(new SystemAlarmDispatcher.AddRunnable(i, intent, systemAlarmDispatcher));
        if (!systemAlarmDispatcher.i.e(workGenerationalId.a)) {
            Logger.e().a(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        Logger.e().a(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        CommandHandler.d(intent2, workGenerationalId);
        executor.execute(new SystemAlarmDispatcher.AddRunnable(i, intent2, systemAlarmDispatcher));
    }

    public static void c(DelayMetCommandHandler delayMetCommandHandler) {
        if (delayMetCommandHandler.l != 0) {
            Logger.e().a(t, "Already started work for " + delayMetCommandHandler.h);
            return;
        }
        delayMetCommandHandler.l = 1;
        Logger.e().a(t, "onAllConstraintsMet for " + delayMetCommandHandler.h);
        if (!delayMetCommandHandler.i.i.g(delayMetCommandHandler.q, null)) {
            delayMetCommandHandler.e();
            return;
        }
        WorkTimer workTimer = delayMetCommandHandler.i.h;
        WorkGenerationalId workGenerationalId = delayMetCommandHandler.h;
        synchronized (workTimer.d) {
            Logger.e().a(WorkTimer.e, "Starting timer for " + workGenerationalId);
            workTimer.a(workGenerationalId);
            WorkTimer.WorkTimerRunnable workTimerRunnable = new WorkTimer.WorkTimerRunnable(workTimer, workGenerationalId);
            workTimer.b.put(workGenerationalId, workTimerRunnable);
            workTimer.c.put(workGenerationalId, delayMetCommandHandler);
            workTimer.a.a(workTimerRunnable, 600000L);
        }
    }

    @Override // androidx.work.impl.utils.WorkTimer.TimeLimitExceededListener
    public final void a(WorkGenerationalId workGenerationalId) {
        Logger.e().a(t, "Exceeded time limits on execution for " + workGenerationalId);
        this.m.execute(new f5(this, 0));
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    public final void d(WorkSpec workSpec, ConstraintsState constraintsState) {
        boolean z = constraintsState instanceof ConstraintsState.ConstraintsMet;
        SerialExecutor serialExecutor = this.m;
        if (z) {
            serialExecutor.execute(new f5(this, 1));
        } else {
            serialExecutor.execute(new f5(this, 0));
        }
    }

    public final void e() {
        synchronized (this.k) {
            try {
                if (this.s != null) {
                    this.s.i(null);
                }
                this.i.h.a(this.h);
                PowerManager.WakeLock wakeLock = this.o;
                if (wakeLock != null && wakeLock.isHeld()) {
                    Logger.e().a(t, "Releasing wakelock " + this.o + "for WorkSpec " + this.h);
                    this.o.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        String str = this.h.a;
        Context context = this.f;
        StringBuilder sbR = l.r(str, " (");
        sbR.append(this.g);
        sbR.append(")");
        this.o = WakeLocks.b(context, sbR.toString());
        Logger loggerE = Logger.e();
        String str2 = t;
        loggerE.a(str2, "Acquiring wakelock " + this.o + "for WorkSpec " + str);
        this.o.acquire();
        WorkSpec workSpec = this.i.j.c.E().getWorkSpec(str);
        if (workSpec == null) {
            this.m.execute(new f5(this, 0));
            return;
        }
        boolean zHasConstraints = workSpec.hasConstraints();
        this.p = zHasConstraints;
        if (zHasConstraints) {
            this.s = WorkConstraintsTrackerKt.a(this.j, workSpec, this.r, this);
            return;
        }
        Logger.e().a(str2, "No constraints for " + str);
        this.m.execute(new f5(this, 1));
    }

    public final void g(boolean z) {
        Logger loggerE = Logger.e();
        StringBuilder sb = new StringBuilder("onExecuted ");
        WorkGenerationalId workGenerationalId = this.h;
        sb.append(workGenerationalId);
        sb.append(", ");
        sb.append(z);
        loggerE.a(t, sb.toString());
        e();
        int i = this.g;
        SystemAlarmDispatcher systemAlarmDispatcher = this.i;
        Executor executor = this.n;
        Context context = this.f;
        if (z) {
            String str = CommandHandler.k;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            CommandHandler.d(intent, workGenerationalId);
            executor.execute(new SystemAlarmDispatcher.AddRunnable(i, intent, systemAlarmDispatcher));
        }
        if (this.p) {
            String str2 = CommandHandler.k;
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executor.execute(new SystemAlarmDispatcher.AddRunnable(i, intent2, systemAlarmDispatcher));
        }
    }
}
