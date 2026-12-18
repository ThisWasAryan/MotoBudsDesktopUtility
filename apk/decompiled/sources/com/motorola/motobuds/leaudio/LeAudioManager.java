package com.motorola.motobuds.leaudio;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.mobiledesktop.core.IMotoDesktopManager;
import com.motorola.motobuds.common.Logger;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/leaudio/LeAudioManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LeAudioManager {
    public static IMotoDesktopManager a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/leaudio/LeAudioManager$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public static void a(BluetoothDevice bluetoothDevice) {
        IMotoDesktopManager iMotoDesktopManager = a;
        if (iMotoDesktopManager != null) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "requsting for bond for " + bluetoothDevice.getAddress());
            iMotoDesktopManager.o2(bluetoothDevice);
        }
    }
}
