package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.fragment.app.FragmentActivity;
import defpackage.r;
import java.util.TimerTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/motobuds/ui/fragment/AddNewDeviceFragment$showAvailableDevices$1$1", "Ljava/util/TimerTask;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AddNewDeviceFragment$showAvailableDevices$1$1 extends TimerTask {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ AddNewDeviceFragment f;

    public AddNewDeviceFragment$showAvailableDevices$1$1(AddNewDeviceFragment addNewDeviceFragment) {
        this.f = addNewDeviceFragment;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        AddNewDeviceFragment addNewDeviceFragment = this.f;
        FragmentActivity fragmentActivityE = addNewDeviceFragment.e();
        if (fragmentActivityE != null) {
            fragmentActivityE.runOnUiThread(new r(0, addNewDeviceFragment));
        }
    }
}
