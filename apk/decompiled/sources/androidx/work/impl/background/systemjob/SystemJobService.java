package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkGenerationalId;
import defpackage.j;
import defpackage.l;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SystemJobService extends JobService implements ExecutionListener {
    public static final String j = Logger.g("SystemJobService");
    public WorkManagerImpl f;
    public final HashMap g = new HashMap();
    public final StartStopTokens h = StartStopTokens.Companion.a(false);
    public WorkLauncherImpl i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api24Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api28Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class Api31Impl {
    }

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        j.m(l.k("Cannot invoke ", str, " on a background thread"));
    }

    public static WorkGenerationalId c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void b(WorkGenerationalId workGenerationalId, boolean z) {
        a("onExecuted");
        Logger.e().a(j, workGenerationalId.a + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.g.remove(workGenerationalId);
        this.h.d(workGenerationalId);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(getApplicationContext());
            this.f = workManagerImplC;
            Processor processor = workManagerImplC.f;
            this.i = new WorkLauncherImpl(processor, workManagerImplC.d);
            processor.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            Logger.e().h(j, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        WorkManagerImpl workManagerImpl = this.f;
        if (workManagerImpl != null) {
            workManagerImpl.f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        WorkManagerImpl workManagerImpl = this.f;
        String str = j;
        if (workManagerImpl == null) {
            Logger.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            Logger.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.g;
        if (map.containsKey(workGenerationalIdC)) {
            Logger.e().a(str, "Job is already being executed by SystemJobService: " + workGenerationalIdC);
            return false;
        }
        Logger.e().a(str, "onStartJob for " + workGenerationalIdC);
        map.put(workGenerationalIdC, jobParameters);
        WorkerParameters.RuntimeExtras runtimeExtras = new WorkerParameters.RuntimeExtras();
        if (jobParameters.getTriggeredContentUris() != null) {
            runtimeExtras.b = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            runtimeExtras.a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        jobParameters.getNetwork();
        this.i.c(this.h.b(workGenerationalIdC), runtimeExtras);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.f == null) {
            Logger.e().a(j, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdC = c(jobParameters);
        if (workGenerationalIdC == null) {
            Logger.e().c(j, "WorkSpec id not found!");
            return false;
        }
        Logger.e().a(j, "onStopJob for " + workGenerationalIdC);
        this.g.remove(workGenerationalIdC);
        StartStopToken startStopTokenD = this.h.d(workGenerationalIdC);
        if (startStopTokenD != null) {
            int stopReason = jobParameters.getStopReason();
            switch (stopReason) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    break;
                default:
                    stopReason = -512;
                    break;
            }
            WorkLauncherImpl workLauncherImpl = this.i;
            workLauncherImpl.getClass();
            workLauncherImpl.a(startStopTokenD, stopReason);
        }
        Processor processor = this.f.f;
        String str = workGenerationalIdC.a;
        synchronized (processor.k) {
            zContains = processor.i.contains(str);
        }
        return !zContains;
    }
}
