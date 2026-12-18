package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.dfulib.sdk.OTATask;
import defpackage.i6;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/firmware/FirmwareController$createInstallStatusListener$1", "Lcom/motorola/dfulib/sdk/OTATask$StatusListener;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FirmwareController$createInstallStatusListener$1 implements OTATask.StatusListener {
    public final /* synthetic */ FirmwareController a;
    public final /* synthetic */ FirmwareDevice b;

    public FirmwareController$createInstallStatusListener$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice) {
        this.a = firmwareController;
        this.b = firmwareDevice;
    }

    public final void a(int i, String str) {
        FirmwareDevice firmwareDevice = this.b;
        FirmwareController firmwareController = this.a;
        if (i > 0) {
            BudsLogger.a("FirmwareController", "FirmwareController: OTA Progress: " + i + "% for " + str);
            firmwareController.f.a("fw_installing", firmwareController.k(firmwareDevice));
        }
        BuildersKt.c(firmwareController.j, null, null, new FirmwareController$createInstallStatusListener$1$onOTAProgressChanged$1(firmwareController, firmwareDevice, i, null), 3);
        firmwareController.m(new i6(firmwareDevice, i, 1));
    }
}
