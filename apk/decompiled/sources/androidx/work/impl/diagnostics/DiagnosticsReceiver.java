package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = Logger.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Logger loggerE = Logger.e();
        String str = a;
        loggerE.a(str, "Requesting diagnostics");
        try {
            context.getClass();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            List listG = CollectionsKt.G((OneTimeWorkRequest) new OneTimeWorkRequest.Builder(DiagnosticsWorker.class).a());
            if (listG.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new WorkContinuationImpl(workManagerImplC, null, ExistingWorkPolicy.g, listG, 0).a();
        } catch (IllegalStateException e) {
            Logger.e().d(str, "WorkManager is not initialized", e);
        }
    }
}
