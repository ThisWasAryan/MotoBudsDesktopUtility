package androidx.work.impl.background.systemalarm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.SystemClock;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class CommandHandler implements ExecutionListener {
    public static final String k = Logger.g("CommandHandler");
    public final Context f;
    public final HashMap g = new HashMap();
    public final Object h = new Object();
    public final Clock i;
    public final StartStopTokens j;

    public CommandHandler(Context context, SystemClock systemClock, StartStopTokens startStopTokens) {
        this.f = context;
        this.i = systemClock;
        this.j = startStopTokens;
    }

    public static WorkGenerationalId c(Intent intent) {
        return new WorkGenerationalId(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, WorkGenerationalId workGenerationalId) {
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", workGenerationalId.b);
    }

    public final void a(int i, Intent intent, SystemAlarmDispatcher systemAlarmDispatcher) {
        List<StartStopToken> listRemove;
        String action = intent.getAction();
        int i2 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            Logger.e().a(k, "Handling constraints changed " + intent);
            Context context = this.f;
            ConstraintsCommandHandler constraintsCommandHandler = new ConstraintsCommandHandler(context, this.i, i, systemAlarmDispatcher);
            List<WorkSpec> scheduledWork = systemAlarmDispatcher.j.c.E().getScheduledWork();
            String str = ConstraintProxy.a;
            Iterator<WorkSpec> it = scheduledWork.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                Constraints constraints = it.next().constraints;
                z |= constraints.e;
                z2 |= constraints.c;
                z3 |= constraints.f;
                z4 |= constraints.a != NetworkType.f;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(scheduledWork.size());
            long jA = constraintsCommandHandler.a.a();
            for (WorkSpec workSpec : scheduledWork) {
                if (jA >= workSpec.calculateNextRunTime() && (!workSpec.hasConstraints() || constraintsCommandHandler.c.a(workSpec))) {
                    arrayList.add(workSpec);
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                WorkSpec workSpec2 = (WorkSpec) obj;
                String str3 = workSpec2.id;
                WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workSpec2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, workGenerationalIdA);
                Logger.e().a(ConstraintsCommandHandler.d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                systemAlarmDispatcher.g.b().execute(new SystemAlarmDispatcher.AddRunnable(constraintsCommandHandler.b, intent3, systemAlarmDispatcher));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            Logger.e().a(k, "Handling reschedule " + intent + ", " + i);
            systemAlarmDispatcher.j.f();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            Logger.e().c(k, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.f;
            WorkGenerationalId workGenerationalIdC = c(intent);
            Logger loggerE = Logger.e();
            String str4 = k;
            loggerE.a(str4, "Handling schedule work for " + workGenerationalIdC);
            WorkDatabase workDatabase = systemAlarmDispatcher.j.c;
            workDatabase.c();
            try {
                WorkSpec workSpec3 = workDatabase.E().getWorkSpec(workGenerationalIdC.a);
                if (workSpec3 == null) {
                    Logger.e().h(str4, "Skipping scheduling " + workGenerationalIdC + " because it's no longer in the DB");
                    return;
                }
                if (workSpec3.state.a()) {
                    Logger.e().h(str4, "Skipping scheduling " + workGenerationalIdC + "because it is finished.");
                    return;
                }
                long jCalculateNextRunTime = workSpec3.calculateNextRunTime();
                if (workSpec3.hasConstraints()) {
                    Logger.e().a(str4, "Opportunistically setting an alarm for " + workGenerationalIdC + "at " + jCalculateNextRunTime);
                    Alarms.b(context2, workDatabase, workGenerationalIdC, jCalculateNextRunTime);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    systemAlarmDispatcher.g.b().execute(new SystemAlarmDispatcher.AddRunnable(i, intent4, systemAlarmDispatcher));
                } else {
                    Logger.e().a(str4, "Setting up Alarms for " + workGenerationalIdC + "at " + jCalculateNextRunTime);
                    Alarms.b(context2, workDatabase, workGenerationalIdC, jCalculateNextRunTime);
                }
                workDatabase.w();
                return;
            } finally {
                workDatabase.h();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.h) {
                try {
                    WorkGenerationalId workGenerationalIdC2 = c(intent);
                    Logger loggerE2 = Logger.e();
                    String str5 = k;
                    loggerE2.a(str5, "Handing delay met for " + workGenerationalIdC2);
                    if (this.g.containsKey(workGenerationalIdC2)) {
                        Logger.e().a(str5, "WorkSpec " + workGenerationalIdC2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        DelayMetCommandHandler delayMetCommandHandler = new DelayMetCommandHandler(this.f, i, systemAlarmDispatcher, this.j.b(workGenerationalIdC2));
                        this.g.put(workGenerationalIdC2, delayMetCommandHandler);
                        delayMetCommandHandler.f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                Logger.e().h(k, "Ignoring intent " + intent);
                return;
            }
            WorkGenerationalId workGenerationalIdC3 = c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            Logger.e().a(k, "Handling onExecutionCompleted " + intent + ", " + i);
            b(workGenerationalIdC3, z5);
            return;
        }
        StartStopTokens startStopTokens = this.j;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i3 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            StartStopToken startStopTokenD = startStopTokens.d(new WorkGenerationalId(string, i3));
            listRemove = arrayList2;
            if (startStopTokenD != null) {
                arrayList2.add(startStopTokenD);
                listRemove = arrayList2;
            }
        } else {
            listRemove = startStopTokens.remove(string);
        }
        for (StartStopToken startStopToken : listRemove) {
            Logger.e().a(k, "Handing stopWork work for " + string);
            systemAlarmDispatcher.p.b(startStopToken);
            Context context3 = this.f;
            WorkDatabase workDatabase2 = systemAlarmDispatcher.j.c;
            WorkGenerationalId workGenerationalId = startStopToken.a;
            String str6 = Alarms.a;
            SystemIdInfoDao systemIdInfoDaoB = workDatabase2.B();
            SystemIdInfo systemIdInfo = systemIdInfoDaoB.getSystemIdInfo(workGenerationalId);
            if (systemIdInfo != null) {
                Alarms.a(context3, workGenerationalId, systemIdInfo.systemId);
                Logger.e().a(Alarms.a, "Removing SystemIdInfo for workSpecId (" + workGenerationalId + ")");
                systemIdInfoDaoB.removeSystemIdInfo(workGenerationalId);
            }
            systemAlarmDispatcher.b(startStopToken.a, false);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void b(WorkGenerationalId workGenerationalId, boolean z) {
        synchronized (this.h) {
            try {
                DelayMetCommandHandler delayMetCommandHandler = (DelayMetCommandHandler) this.g.remove(workGenerationalId);
                this.j.d(workGenerationalId);
                if (delayMetCommandHandler != null) {
                    delayMetCommandHandler.g(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
