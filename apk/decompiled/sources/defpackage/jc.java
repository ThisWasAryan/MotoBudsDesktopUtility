package defpackage;

import android.os.IBinder;
import com.lenovo.quantum.sdk.ServiceManager$serviceConnection$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jc implements IBinder.DeathRecipient {
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ServiceManager$serviceConnection$1.onServiceConnected$lambda$1();
    }
}
