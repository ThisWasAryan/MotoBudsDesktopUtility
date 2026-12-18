package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.profileinstaller.DeviceProfileWriter;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p1 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ p1(int i, int i2, Object obj, Object obj2) {
        this.f = i2;
        this.h = obj;
        this.g = i;
        this.i = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.i;
        int i2 = this.g;
        Object obj2 = this.h;
        switch (i) {
            case 0:
                BroadcastMetadataCompat broadcastMetadataCompat = (BroadcastMetadataCompat) obj;
                int i3 = AudioShareClient$mCallback$1.l;
                AudioShareClient.Listener listener = ((AudioShareClient) obj2).a;
                if (listener != null) {
                    listener.b(i2, broadcastMetadataCompat);
                }
                break;
            case 1:
                ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = (ComponentActivity$activityResultRegistry$1) obj2;
                componentActivity$activityResultRegistry$1.getClass();
                componentActivity$activityResultRegistry$1.a(i2, ((ActivityResultContract.SynchronousResult) obj).a);
                break;
            case 2:
                ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$2 = (ComponentActivity$activityResultRegistry$1) obj2;
                componentActivity$activityResultRegistry$2.getClass();
                componentActivity$activityResultRegistry$2.b(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            default:
                ((DeviceProfileWriter) obj2).b.b(i2, obj);
                break;
        }
    }
}
