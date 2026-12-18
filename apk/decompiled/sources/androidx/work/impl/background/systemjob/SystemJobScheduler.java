package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.BackoffPolicy;
import androidx.work.Configuration;
import androidx.work.Constraints;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.IdGenerator;
import defpackage.e3;
import defpackage.f8;
import defpackage.l;
import defpackage.qa;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SystemJobScheduler implements Scheduler {
    public static final String k = Logger.g("SystemJobScheduler");
    public final Context f;
    public final JobScheduler g;
    public final SystemJobInfoConverter h;
    public final WorkDatabase i;
    public final Configuration j;

    public SystemJobScheduler(Context context, WorkDatabase workDatabase, Configuration configuration) {
        JobScheduler jobSchedulerA = JobSchedulerExtKt.a(context);
        SystemJobInfoConverter systemJobInfoConverter = new SystemJobInfoConverter(context, configuration.d, configuration.l);
        this.f = context;
        this.g = jobSchedulerA;
        this.h = systemJobInfoConverter;
        this.i = workDatabase;
        this.j = configuration;
    }

    public static void b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            Logger.e().d(k, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        String str = JobSchedulerExtKt.a;
        jobScheduler.getClass();
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
            allPendingJobs.getClass();
        } catch (Throwable th) {
            Logger.e().d(JobSchedulerExtKt.a, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static WorkGenerationalId f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void a(WorkSpec... workSpecArr) {
        int iIntValue;
        Configuration configuration = this.j;
        WorkDatabase workDatabase = this.i;
        IdGenerator idGenerator = new IdGenerator(workDatabase);
        for (WorkSpec workSpec : workSpecArr) {
            workDatabase.c();
            try {
                WorkSpec workSpec2 = workDatabase.E().getWorkSpec(workSpec.id);
                String str = k;
                if (workSpec2 == null) {
                    Logger.e().h(str, "Skipping scheduling " + workSpec.id + " because it's no longer in the DB");
                    workDatabase.w();
                } else if (workSpec2.state != WorkInfo.State.f) {
                    Logger.e().h(str, "Skipping scheduling " + workSpec.id + " because it is no longer enqueued");
                    workDatabase.w();
                } else {
                    WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workSpec);
                    SystemIdInfo systemIdInfo = workDatabase.B().getSystemIdInfo(workGenerationalIdA);
                    if (systemIdInfo != null) {
                        iIntValue = systemIdInfo.systemId;
                    } else {
                        configuration.getClass();
                        int i = configuration.i;
                        WorkDatabase workDatabase2 = idGenerator.a;
                        f8 f8Var = new f8(i, 0, idGenerator);
                        workDatabase2.getClass();
                        Object objV = workDatabase2.v(new qa(8, f8Var));
                        objV.getClass();
                        iIntValue = ((Number) objV).intValue();
                    }
                    if (systemIdInfo == null) {
                        workDatabase.B().insertSystemIdInfo(new SystemIdInfo(workGenerationalIdA.a, workGenerationalIdA.b, iIntValue));
                    }
                    g(workSpec, iIntValue);
                    workDatabase.w();
                }
                workDatabase.h();
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final boolean c() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    public final void e(String str) {
        ArrayList arrayList;
        Context context = this.f;
        JobScheduler jobScheduler = this.g;
        ArrayList arrayListD = d(context, jobScheduler);
        int i = 0;
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListD.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListD.get(i2);
                i2++;
                JobInfo jobInfo = (JobInfo) obj;
                WorkGenerationalId workGenerationalIdF = f(jobInfo);
                if (workGenerationalIdF != null && str.equals(workGenerationalIdF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            b(jobScheduler, ((Integer) obj2).intValue());
        }
        this.i.B().removeSystemIdInfo(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(WorkSpec workSpec, int i) {
        int i2;
        List<JobInfo> allPendingJobs;
        String traceTag;
        SystemJobInfoConverter systemJobInfoConverter = this.h;
        systemJobInfoConverter.getClass();
        Constraints constraints = workSpec.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", workSpec.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.isPeriodic());
        JobInfo.Builder builder = new JobInfo.Builder(i, systemJobInfoConverter.a);
        boolean z = constraints.c;
        Set<Constraints.ContentUriTrigger> set = constraints.i;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = constraints.d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        NetworkRequest networkRequestA = constraints.a();
        if (networkRequestA != null) {
            extras.getClass();
            extras.setRequiredNetwork(networkRequestA);
        } else {
            NetworkType networkType = constraints.a;
            if (networkType == NetworkType.k) {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            } else {
                int iOrdinal = networkType.ordinal();
                if (iOrdinal == 0) {
                    i2 = 0;
                } else if (iOrdinal != 1) {
                    i2 = 2;
                    if (iOrdinal != 2) {
                        i2 = 3;
                        if (iOrdinal != 3) {
                            i2 = 4;
                            if (iOrdinal != 4) {
                                Logger.e().a(SystemJobInfoConverter.d, "API version too low. Cannot convert network type value " + networkType);
                                i2 = 1;
                            }
                        }
                    }
                } else {
                    i2 = 1;
                }
                extras.setRequiredNetworkType(i2);
            }
        }
        if (!z2) {
            extras.setBackoffCriteria(workSpec.backoffDelayDuration, workSpec.backoffPolicy == BackoffPolicy.g ? 0 : 1);
        }
        long jMax = Math.max(workSpec.calculateNextRunTime() - systemJobInfoConverter.b.a(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.expedited && systemJobInfoConverter.c) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (Constraints.ContentUriTrigger contentUriTrigger : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(contentUriTrigger.a, contentUriTrigger.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(constraints.g);
            extras.setTriggerContentMaxDelay(constraints.h);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(constraints.e);
        extras.setRequiresStorageNotLow(constraints.f);
        Object[] objArr = workSpec.runAttemptCount > 0;
        Object[] objArr2 = jMax > 0;
        if (workSpec.expedited && objArr == false && objArr2 == false) {
            extras.setExpedited(true);
        }
        if (Build.VERSION.SDK_INT >= 35 && (traceTag = workSpec.getTraceTag()) != null) {
            extras.setTraceTag(traceTag);
        }
        JobInfo jobInfoBuild = extras.build();
        Logger loggerE = Logger.e();
        String str = "Scheduling work ID " + workSpec.id + "Job ID " + i;
        String str2 = k;
        loggerE.a(str2, str);
        try {
            if (this.g.schedule(jobInfoBuild) == 0) {
                Logger.e().h(str2, "Unable to schedule work ID " + workSpec.id);
                if (workSpec.expedited && workSpec.outOfQuotaPolicy == OutOfQuotaPolicy.f) {
                    workSpec.expedited = false;
                    Logger.e().a(str2, "Scheduling a non-expedited job (work ID " + workSpec.id + ")");
                    g(workSpec, i);
                }
            }
        } catch (IllegalStateException e) {
            String str3 = JobSchedulerExtKt.a;
            Context context = this.f;
            context.getClass();
            WorkDatabase workDatabase = this.i;
            workDatabase.getClass();
            Configuration configuration = this.j;
            configuration.getClass();
            int size = workDatabase.E().getScheduledWork().size();
            String strD = "<faulty JobScheduler failed to getPendingJobs>";
            if (Build.VERSION.SDK_INT >= 34) {
                JobScheduler jobSchedulerA = JobSchedulerExtKt.a(context);
                try {
                    allPendingJobs = jobSchedulerA.getAllPendingJobs();
                    allPendingJobs.getClass();
                } catch (Throwable th) {
                    Logger.e().d(JobSchedulerExtKt.a, "getAllPendingJobs() is not reliable on this device.", th);
                    allPendingJobs = null;
                }
                if (allPendingJobs != null) {
                    ArrayList arrayListD = d(context, jobSchedulerA);
                    int size2 = arrayListD != null ? allPendingJobs.size() - arrayListD.size() : 0;
                    String str4 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                    Object systemService = context.getSystemService("jobscheduler");
                    systemService.getClass();
                    ArrayList arrayListD2 = d(context, (JobScheduler) systemService);
                    int size3 = arrayListD2 != null ? arrayListD2.size() : 0;
                    strD = CollectionsKt.D(ArraysKt.x(new String[]{allPendingJobs.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str4, size3 != 0 ? size3 + " from WorkManager in the default namespace" : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListD3 = d(context, JobSchedulerExtKt.a(context));
                if (arrayListD3 != null) {
                    strD = arrayListD3.size() + " jobs from WorkManager";
                }
            }
            String strN = l.n(e3.q("JobScheduler 150 job limit exceeded.\nIn JobScheduler there are ", size, strD, ".\nThere are ", " jobs tracked by WorkManager's database;\nthe Configuration limit is "), configuration.k, '.');
            Logger.e().c(str2, strN);
            throw new IllegalStateException(strN, e);
        } catch (Throwable th2) {
            Logger.e().d(str2, "Unable to schedule " + workSpec, th2);
        }
    }
}
