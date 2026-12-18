package com.motorola.motobuds;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsLogStateListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/DeviceClientImpl$registerBudsLogStateListener$kmpListener$1", "Lcom/motorola/budslib/kmp/sdk/BudsLogStateListener;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DeviceClientImpl$registerBudsLogStateListener$kmpListener$1 implements BudsLogStateListener {
    public final /* synthetic */ BudsLogStateListener a;

    public DeviceClientImpl$registerBudsLogStateListener$kmpListener$1(BudsLogStateListener budsLogStateListener) {
        this.a = budsLogStateListener;
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
    public final void a(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        this.a.a(commonBluetoothDevice);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
    public final void b(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        this.a.b(commonBluetoothDevice);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
    public final void c(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        this.a.c(commonBluetoothDevice);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
    public final void d(CommonBluetoothDevice commonBluetoothDevice, int i) {
        commonBluetoothDevice.getClass();
        this.a.d(commonBluetoothDevice, i);
    }
}
