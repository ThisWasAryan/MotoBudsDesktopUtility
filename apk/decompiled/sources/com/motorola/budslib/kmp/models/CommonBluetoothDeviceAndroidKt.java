package com.motorola.budslib.kmp.models;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"twslib-kmp_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CommonBluetoothDeviceAndroidKt {
    public static final BluetoothDevice a(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(commonBluetoothDevice.a);
        remoteDevice.getClass();
        return remoteDevice;
    }
}
