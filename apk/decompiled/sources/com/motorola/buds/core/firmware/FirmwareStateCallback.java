package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareStateCallback;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface FirmwareStateCallback {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    default void a(FirmwareDevice firmwareDevice, int i) {
        firmwareDevice.getClass();
    }

    default void b(FirmwareDevice firmwareDevice) {
        firmwareDevice.getClass();
    }

    default void c(FirmwareDevice firmwareDevice, boolean z) {
        firmwareDevice.getClass();
    }

    default void d(FirmwareDevice firmwareDevice) {
        firmwareDevice.getClass();
    }

    default void e(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
        firmwareDevice.getClass();
    }

    default void f(FirmwareDevice firmwareDevice) {
        firmwareDevice.getClass();
    }

    default void h(FirmwareDevice firmwareDevice, int i) {
        firmwareDevice.getClass();
    }

    default void i(FirmwareDevice firmwareDevice) {
        firmwareDevice.getClass();
    }

    default void g(FirmwareDevice firmwareDevice) {
    }
}
