package com.motorola.budslib.kmp.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/BudsConfigListener;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface BudsConfigListener {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit);

    void c(CommonBluetoothDevice commonBluetoothDevice, int i, EqualiserConfig equaliserConfig);

    void d(CommonBluetoothDevice commonBluetoothDevice, int i, int i2, int i3);

    default void e(CommonBluetoothDevice commonBluetoothDevice, BudsConfig budsConfig) {
        commonBluetoothDevice.getClass();
        budsConfig.getClass();
    }

    void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig);

    void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs);

    void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig);
}
