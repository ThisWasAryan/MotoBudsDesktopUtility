package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = Logger.g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Logger.e().a(a, "Received intent " + intent);
        try {
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            workManagerImplC.getClass();
            synchronized (WorkManagerImpl.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = workManagerImplC.i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    workManagerImplC.i = pendingResultGoAsync;
                    if (workManagerImplC.h) {
                        pendingResultGoAsync.finish();
                        workManagerImplC.i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            Logger.e().d(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
