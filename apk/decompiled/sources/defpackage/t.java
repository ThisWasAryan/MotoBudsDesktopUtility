package defpackage;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int f = 0;

    public /* synthetic */ t() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                break;
            default:
                int i2 = AudioShareClient$mCallback$1.l;
                break;
        }
    }

    public /* synthetic */ t(AudioShareClient audioShareClient, int i, int i2) {
    }
}
