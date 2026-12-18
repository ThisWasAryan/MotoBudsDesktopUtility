package com.motorola.metrics.worker;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.metrics.common.FileLogger;
import com.motorola.metrics.common.Logger;
import com.motorola.metrics.common.Utils;
import com.motorola.metrics.repository.MetricsRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ContextScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/metrics/worker/UserConsentWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UserConsentWorker extends CoroutineWorker {
    public final Context g;
    public MetricsRepository h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/worker/UserConsentWorker$Companion;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(Context context) {
            String str = "User consent work enqueue() with package: " + context.getPackageName();
            String strA = Logger.a();
            Log.d(strA, str);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + str);
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(UserConsentWorker.class);
            builder2.c.constraints = constraintsA;
            OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) builder2.d(2L)).a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            workManagerImplC.a("user_consent_worker", ExistingWorkPolicy.f, oneTimeWorkRequest);
            Utils.i(context, "user_consent_worker");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserConsentWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0115 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:44:0x00d3, B:47:0x00d9, B:49:0x00df, B:51:0x00ea, B:52:0x00f3, B:54:0x00f7, B:55:0x0100, B:57:0x0104, B:58:0x0109, B:60:0x010e, B:62:0x0115, B:64:0x011b, B:66:0x012b, B:67:0x0144, B:71:0x014c, B:72:0x0150, B:74:0x0159, B:76:0x015f, B:78:0x016a, B:79:0x0173, B:81:0x0177, B:18:0x0047, B:24:0x008f, B:26:0x0097, B:28:0x00a2, B:29:0x00ab, B:31:0x00af, B:32:0x00b4, B:34:0x00ba, B:36:0x00be, B:39:0x00c6, B:41:0x00ca, B:82:0x0188, B:84:0x0193, B:85:0x019c, B:87:0x01a0, B:21:0x004e), top: B:97:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:44:0x00d3, B:47:0x00d9, B:49:0x00df, B:51:0x00ea, B:52:0x00f3, B:54:0x00f7, B:55:0x0100, B:57:0x0104, B:58:0x0109, B:60:0x010e, B:62:0x0115, B:64:0x011b, B:66:0x012b, B:67:0x0144, B:71:0x014c, B:72:0x0150, B:74:0x0159, B:76:0x015f, B:78:0x016a, B:79:0x0173, B:81:0x0177, B:18:0x0047, B:24:0x008f, B:26:0x0097, B:28:0x00a2, B:29:0x00ab, B:31:0x00af, B:32:0x00b4, B:34:0x00ba, B:36:0x00be, B:39:0x00c6, B:41:0x00ca, B:82:0x0188, B:84:0x0193, B:85:0x019c, B:87:0x01a0, B:21:0x004e), top: B:97:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:44:0x00d3, B:47:0x00d9, B:49:0x00df, B:51:0x00ea, B:52:0x00f3, B:54:0x00f7, B:55:0x0100, B:57:0x0104, B:58:0x0109, B:60:0x010e, B:62:0x0115, B:64:0x011b, B:66:0x012b, B:67:0x0144, B:71:0x014c, B:72:0x0150, B:74:0x0159, B:76:0x015f, B:78:0x016a, B:79:0x0173, B:81:0x0177, B:18:0x0047, B:24:0x008f, B:26:0x0097, B:28:0x00a2, B:29:0x00ab, B:31:0x00af, B:32:0x00b4, B:34:0x00ba, B:36:0x00be, B:39:0x00c6, B:41:0x00ca, B:82:0x0188, B:84:0x0193, B:85:0x019c, B:87:0x01a0, B:21:0x004e), top: B:97:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x016a A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:44:0x00d3, B:47:0x00d9, B:49:0x00df, B:51:0x00ea, B:52:0x00f3, B:54:0x00f7, B:55:0x0100, B:57:0x0104, B:58:0x0109, B:60:0x010e, B:62:0x0115, B:64:0x011b, B:66:0x012b, B:67:0x0144, B:71:0x014c, B:72:0x0150, B:74:0x0159, B:76:0x015f, B:78:0x016a, B:79:0x0173, B:81:0x0177, B:18:0x0047, B:24:0x008f, B:26:0x0097, B:28:0x00a2, B:29:0x00ab, B:31:0x00af, B:32:0x00b4, B:34:0x00ba, B:36:0x00be, B:39:0x00c6, B:41:0x00ca, B:82:0x0188, B:84:0x0193, B:85:0x019c, B:87:0x01a0, B:21:0x004e), top: B:97:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:44:0x00d3, B:47:0x00d9, B:49:0x00df, B:51:0x00ea, B:52:0x00f3, B:54:0x00f7, B:55:0x0100, B:57:0x0104, B:58:0x0109, B:60:0x010e, B:62:0x0115, B:64:0x011b, B:66:0x012b, B:67:0x0144, B:71:0x014c, B:72:0x0150, B:74:0x0159, B:76:0x015f, B:78:0x016a, B:79:0x0173, B:81:0x0177, B:18:0x0047, B:24:0x008f, B:26:0x0097, B:28:0x00a2, B:29:0x00ab, B:31:0x00af, B:32:0x00b4, B:34:0x00ba, B:36:0x00be, B:39:0x00c6, B:41:0x00ca, B:82:0x0188, B:84:0x0193, B:85:0x019c, B:87:0x01a0, B:21:0x004e), top: B:97:0x0033 }] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if (r15 == r7) goto L43;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x012b, please report this as an issue */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.metrics.worker.UserConsentWorker.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
