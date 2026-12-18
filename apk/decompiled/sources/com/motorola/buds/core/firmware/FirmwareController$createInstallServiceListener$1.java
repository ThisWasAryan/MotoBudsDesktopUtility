package com.motorola.buds.core.firmware;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.dfulib.server.OTAServiceListener;
import com.motorola.otalib.main.InstallStatusInfo;
import com.motorola.otalib.main.PublicUtilityMethods;
import defpackage.h6;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/buds/core/firmware/FirmwareController$createInstallServiceListener$1", "Lcom/motorola/dfulib/server/OTAServiceListener;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FirmwareController$createInstallServiceListener$1 implements OTAServiceListener {
    public final /* synthetic */ FirmwareController a;
    public final /* synthetic */ FirmwareDevice b;
    public final /* synthetic */ String c;

    public FirmwareController$createInstallServiceListener$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice, String str) {
        this.a = firmwareController;
        this.b = firmwareDevice;
        this.c = str;
    }

    public final void a(String str) {
        String str2;
        Long lE0;
        Log.i("FirmwareController", "onOTACompleted: Update completed for " + str);
        FirmwareController firmwareController = this.a;
        ContextScope contextScope = firmwareController.j;
        FirmwareDevice firmwareDevice = this.b;
        BuildersKt.c(contextScope, null, null, new FirmwareController$createInstallServiceListener$1$onOTACompleted$1(firmwareController, firmwareDevice, null), 3);
        firmwareController.m(new h6(firmwareDevice, 16));
        firmwareDevice.getClass();
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) firmwareController.p.get(firmwareDevice.a.a);
        long jLongValue = (firmwareUpgradeData == null || (str2 = firmwareUpgradeData.a) == null || (lE0 = StringsKt.e0(str2)) == null) ? -1L : lE0.longValue();
        InstallStatusInfo installStatusInfo = new InstallStatusInfo();
        installStatusInfo.x((long) firmwareDevice.g);
        installStatusInfo.C(jLongValue);
        installStatusInfo.s(firmwareDevice.a());
        installStatusInfo.u();
        installStatusInfo.A("Notifying OTA lib, device rebooting");
        installStatusInfo.z(200);
        installStatusInfo.y(PublicUtilityMethods.OtaState.Rebooting);
        firmwareController.r(firmwareDevice, installStatusInfo.D(), true);
        firmwareController.p(firmwareDevice, true, null);
        firmwareController.v(this.c, FirmwareController.OTAFirmwareState.n);
        BuildersKt.c(contextScope, null, null, new FirmwareController$updateLastUpdatedTime$1(firmwareController, firmwareDevice, null), 3);
        firmwareController.m(new h6(firmwareDevice, 17));
        firmwareController.g(firmwareDevice, false);
        firmwareController.f.c("fw_update_complete", "fw_updated_msg");
        firmwareController.e.c();
    }
}
