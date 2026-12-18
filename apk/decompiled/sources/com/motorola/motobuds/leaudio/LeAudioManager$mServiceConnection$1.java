package com.motorola.motobuds.leaudio;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.mobiledesktop.core.IMotoDesktopManager;
import com.motorola.motobuds.common.Logger;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/leaudio/LeAudioManager$mServiceConnection$1", "Landroid/content/ServiceConnection;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LeAudioManager$mServiceConnection$1 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        componentName.getClass();
        LeAudioManager.a = null;
        throw null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        LeAudioManager.a = IMotoDesktopManager.Stub.c(iBinder);
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "Moto Desktop service connected");
        throw null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        LeAudioManager.a = null;
        throw null;
    }
}
