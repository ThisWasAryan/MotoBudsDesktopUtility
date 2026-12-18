package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.os.UserManagerCompat;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabasePathHelper;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.JobSchedulerExtKt;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.Preference;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ForceStopRunnable implements Runnable {
    public static final String j = Logger.g("ForceStopRunnable");
    public static final long k = 315360000000L;
    public final Context f;
    public final WorkManagerImpl g;
    public final PreferenceUtils h;
    public int i = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        public static final String a = Logger.g("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            if (((Logger.LogcatLogger) Logger.e()).c <= 2) {
                Log.v(a, "Rescheduling alarm that keeps track of force-stops.");
            }
            String str = ForceStopRunnable.j;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
            intent2.setAction("ACTION_FORCE_STOP_RESCHEDULE");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent2, 167772160);
            long jCurrentTimeMillis = System.currentTimeMillis() + ForceStopRunnable.k;
            if (alarmManager != null) {
                alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
            }
        }
    }

    public ForceStopRunnable(Context context, WorkManagerImpl workManagerImpl) {
        this.f = context.getApplicationContext();
        this.g = workManagerImpl;
        this.h = workManagerImpl.g;
    }

    public final void a() {
        boolean z;
        PreferenceUtils preferenceUtils = this.h;
        WorkManagerImpl workManagerImpl = this.g;
        WorkDatabase workDatabase = workManagerImpl.c;
        Configuration configuration = workManagerImpl.b;
        PreferenceUtils preferenceUtils2 = workManagerImpl.g;
        WorkDatabase workDatabase2 = workManagerImpl.c;
        String str = SystemJobScheduler.k;
        Context context = this.f;
        JobScheduler jobSchedulerA = JobSchedulerExtKt.a(context);
        ArrayList arrayListD = SystemJobScheduler.d(context, jobSchedulerA);
        List<String> workSpecIds = workDatabase.B().getWorkSpecIds();
        HashSet hashSet = new HashSet(arrayListD != null ? arrayListD.size() : 0);
        if (arrayListD != null && !arrayListD.isEmpty()) {
            int size = arrayListD.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListD.get(i);
                i++;
                JobInfo jobInfo = (JobInfo) obj;
                WorkGenerationalId workGenerationalIdF = SystemJobScheduler.f(jobInfo);
                if (workGenerationalIdF != null) {
                    hashSet.add(workGenerationalIdF.a);
                } else {
                    SystemJobScheduler.b(jobSchedulerA, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = workSpecIds.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next())) {
                    Logger.e().a(SystemJobScheduler.k, "Reconciling jobs");
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            workDatabase.c();
            try {
                WorkSpecDao workSpecDaoE = workDatabase.E();
                Iterator<String> it2 = workSpecIds.iterator();
                while (it2.hasNext()) {
                    workSpecDaoE.markWorkSpecScheduled(it2.next(), -1L);
                }
                workDatabase.w();
                workDatabase.h();
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        }
        WorkSpecDao workSpecDaoE2 = workDatabase2.E();
        WorkProgressDao workProgressDaoD = workDatabase2.D();
        workDatabase2.c();
        try {
            List<WorkSpec> runningWork = workSpecDaoE2.getRunningWork();
            boolean z2 = (runningWork == null || runningWork.isEmpty()) ? false : true;
            if (z2) {
                for (WorkSpec workSpec : runningWork) {
                    workSpecDaoE2.setState(WorkInfo.State.f, workSpec.id);
                    workSpecDaoE2.setStopReason(workSpec.id, -512);
                    workSpecDaoE2.markWorkSpecScheduled(workSpec.id, -1L);
                }
            }
            workProgressDaoD.deleteAll();
            workDatabase2.w();
            workDatabase2.h();
            boolean z3 = z2 || z;
            Long longValue = preferenceUtils2.a.z().getLongValue("reschedule_needed");
            String str2 = j;
            if (longValue != null && longValue.longValue() == 1) {
                Logger.e().a(str2, "Rescheduling Workers.");
                workManagerImpl.f();
                preferenceUtils2.getClass();
                preferenceUtils2.a.z().insertPreference(new Preference("reschedule_needed", false));
                return;
            }
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, 570425344);
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long longValue2 = preferenceUtils.a.z().getLongValue("last_force_stop_ms");
                    long jLongValue = longValue2 != null ? longValue2.longValue() : 0L;
                    for (int i2 = 0; i2 < historicalProcessExitReasons.size(); i2++) {
                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i2);
                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= jLongValue) {
                            Logger.e().a(str2, "Application was force-stopped, rescheduling.");
                            workManagerImpl.f();
                            configuration.d.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            preferenceUtils.getClass();
                            preferenceUtils.a.z().insertPreference(new Preference("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                            return;
                        }
                    }
                }
                if (z3) {
                    Logger.e().a(str2, "Found unfinished work, scheduling it.");
                    Schedulers.b(configuration, workDatabase2, workManagerImpl.e);
                }
            } catch (IllegalArgumentException | SecurityException e) {
                Logger.e().i(str2, "Ignoring exception", e);
            }
        } catch (Throwable th2) {
            workDatabase2.h();
            throw th2;
        }
    }

    public final boolean b() {
        Configuration configuration = this.g.b;
        configuration.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = j;
        if (zIsEmpty) {
            Logger.e().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = ProcessUtils.a(this.f, configuration);
        Logger.e().a(str, "Is default app process = " + zA);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f;
        String str = j;
        WorkManagerImpl workManagerImpl = this.g;
        try {
            if (!b()) {
                workManagerImpl.e();
                return;
            }
            while (true) {
                try {
                    WorkDatabasePathHelper.a(context);
                    Logger.e().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        workManagerImpl.e();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e) {
                        int i = this.i + 1;
                        this.i = i;
                        if (i >= 3) {
                            String str2 = UserManagerCompat.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            Logger.e().d(str, str2, e);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e);
                            workManagerImpl.b.getClass();
                            throw illegalStateException;
                        }
                        Logger.e().b(str, "Retrying after " + (((long) i) * 300), e);
                        try {
                            Thread.sleep(((long) this.i) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    Logger.e().c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    workManagerImpl.b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            workManagerImpl.e();
            throw th;
        }
    }
}
