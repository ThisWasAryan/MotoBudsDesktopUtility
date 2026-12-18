package com.motorola.motobuds.metrics;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.BudsCore;
import com.motorola.motobuds.common.Logger;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/metrics/MetricsUtils;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsUtils {
    public static final String a;

    static {
        boolean z = Logger.a;
        a = Logger.Companion.a();
    }

    public static void a(Context context, boolean z) {
        Log.d(a, "changeUserConsent metrics delegate: " + z);
        BudsCore.Companion.a().a().n(z);
    }

    public static void b(Context context, boolean z) {
        String str = a;
        Log.i(str, "scheduleMetricsJobService metrics delegate, userConsent: " + z);
        if (z) {
            Object systemService = context.getApplicationContext().getSystemService("jobscheduler");
            systemService.getClass();
            JobScheduler jobScheduler = (JobScheduler) systemService;
            boolean z2 = false;
            JobInfo jobInfoBuild = new JobInfo.Builder(503, new ComponentName(context, (Class<?>) MetricsJobService.class)).setPeriodic(28800000L).setPersisted(false).build();
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            allPendingJobs.getClass();
            if (!allPendingJobs.isEmpty()) {
                Iterator<T> it = allPendingJobs.iterator();
                while (it.hasNext()) {
                    if (((JobInfo) it.next()).getId() == 503) {
                        z2 = true;
                        break;
                    }
                }
            }
            Log.i(str, "contain job = " + z2);
            if (z2) {
                return;
            }
            Log.i(str, "Scheduling job, status = " + jobScheduler.schedule(jobInfoBuild));
        }
    }

    public static void c(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        BudsCore.Companion.a().a().k(str4, str3, str2, str6, i, str);
        Log.d(a, "NPS data delegated to BudsCore.metricsManager");
    }
}
