package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.utils.CommonFlow;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/analytics/FirmwareAnalyticsDeviceClient;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface FirmwareAnalyticsDeviceClient {
    void a(CommonBluetoothDevice commonBluetoothDevice);

    CommonFlow b(CommonBluetoothDevice commonBluetoothDevice);

    void c(CommonBluetoothDevice commonBluetoothDevice);

    void d(CommonBluetoothDevice commonBluetoothDevice);
}
