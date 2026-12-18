package com.motorola.budslib.kmp.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/BudsStateListener;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface BudsStateListener {
    void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo);

    void g(CommonBluetoothDevice commonBluetoothDevice);

    void j(CommonBluetoothDevice commonBluetoothDevice, int i, int i2);
}
