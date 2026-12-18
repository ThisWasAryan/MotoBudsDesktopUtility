package com.motorola.metrics.worker;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.repository.MetricsRepository;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ContextScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/AuthWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AuthWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/AuthWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(Context context) {
            String str = "Auth work enqueue() with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            PeriodicWorkRequest.Builder builder2 = (PeriodicWorkRequest.Builder) new PeriodicWorkRequest.Builder(AuthWorker.class, Long.parseLong("2419200000"), TimeUnit.MILLISECONDS).e(0L, TimeUnit.MINUTES);
            builder2.c.constraints = constraintsA;
            PeriodicWorkRequest periodicWorkRequest = (PeriodicWorkRequest) ((PeriodicWorkRequest.Builder) builder2.d(1L)).a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            workManagerImplC.b("auth_worker", ExistingPeriodicWorkPolicy.h, periodicWorkRequest);
            Utils.i(context, "auth_worker");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x018b A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0194 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01de A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01f3 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0200 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:12:0x003f, B:44:0x0113, B:47:0x011a, B:49:0x0120, B:51:0x0135, B:52:0x014c, B:54:0x0152, B:57:0x015b, B:60:0x0162, B:62:0x0166, B:63:0x0170, B:65:0x0174, B:66:0x017a, B:68:0x017f, B:70:0x0183, B:71:0x018b, B:73:0x0194, B:75:0x019a, B:77:0x01aa, B:78:0x01c1, B:82:0x01c9, B:84:0x01cf, B:86:0x01d5, B:87:0x01d9, B:89:0x01de, B:91:0x01e4, B:93:0x01f3, B:94:0x01fc, B:96:0x0200, B:18:0x004d, B:24:0x0094, B:26:0x009c, B:28:0x00a7, B:29:0x00b0, B:31:0x00b4, B:32:0x00ba, B:34:0x00c0, B:36:0x00c4, B:39:0x00cd, B:41:0x00d1, B:97:0x0209, B:99:0x0214, B:100:0x021d, B:102:0x0221, B:103:0x0227, B:21:0x0054), top: B:113:0x0039 }] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0110, code lost:
    
        if (r0 == r9) goto L43;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01aa, please report this as an issue */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.metrics.worker.AuthWorker.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
