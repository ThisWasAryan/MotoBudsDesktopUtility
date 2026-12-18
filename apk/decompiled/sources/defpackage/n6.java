package defpackage;

import android.widget.Toast;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n6 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ FirmwareUpdateFragment g;

    public /* synthetic */ n6(FirmwareUpdateFragment firmwareUpdateFragment, int i) {
        this.f = i;
        this.g = firmwareUpdateFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        FirmwareUpdateFragment firmwareUpdateFragment = this.g;
        switch (i) {
            case 0:
                String str = FirmwareUpdateFragment.C0;
                Toast.makeText(firmwareUpdateFragment.d0(), firmwareUpdateFragment.x(R.string.prc_apk_flvor_mismatch_text), 0).show();
                return;
            case 1:
                String str2 = FirmwareUpdateFragment.C0;
                firmwareUpdateFragment.v0();
                MotoBudsPreferencesManager motoBudsPreferencesManager = firmwareUpdateFragment.w0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                motoBudsPreferencesManager.f().edit().putBoolean("firmware_update_complete", true).apply();
                FirmwareUpdateViewModel firmwareUpdateViewModelA0 = firmwareUpdateFragment.A0();
                String str3 = FirmwareUpdateViewModel.t;
                firmwareUpdateViewModelA0.p(true, false);
                return;
            case 2:
                String str4 = FirmwareUpdateFragment.C0;
                firmwareUpdateFragment.v0();
                firmwareUpdateFragment.z0 = false;
                return;
            default:
                String str5 = FirmwareUpdateFragment.C0;
                firmwareUpdateFragment.v0();
                firmwareUpdateFragment.z0 = false;
                return;
        }
    }
}
