package defpackage;

import android.view.View;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l3 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;

    public /* synthetic */ l3(BudsDetailedInfoActivity budsDetailedInfoActivity, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                BudsActivityViewModel.u(budsDetailedInfoActivity.O(), BudsActivityViewModel.DialogType.g);
                break;
            case 1:
                String str2 = BudsDetailedInfoActivity.t0;
                view.getClass();
                budsDetailedInfoActivity.showPopUpMenu(view);
                break;
            case 2:
                String str3 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.U();
                break;
            case 3:
                String str4 = BudsDetailedInfoActivity.t0;
                view.getClass();
                budsDetailedInfoActivity.showPopUpMenu(view);
                break;
            case 4:
                String str5 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.getH().c();
                break;
            case 5:
                String str6 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.finishAndRemoveTask();
                break;
            case 6:
                String str7 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.C();
                break;
            case 7:
                String str8 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.C();
                break;
            case 8:
                String str9 = BudsDetailedInfoActivity.t0;
                BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
                view.getClass();
                budsDetailedInfoViewModelQ.P(view);
                break;
            case 9:
                String str10 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.P().z(false);
                MotoBudsPreferencesManager motoBudsPreferencesManagerP = budsDetailedInfoActivity.P();
                motoBudsPreferencesManagerP.f().edit().putLong("nps_sec_dialog_skip_time", System.currentTimeMillis()).apply();
                budsDetailedInfoActivity.O().o();
                AdaptiveAlertDialog adaptiveAlertDialog = budsDetailedInfoActivity.U;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                budsDetailedInfoActivity.U = null;
                break;
            case 10:
                String str11 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.O().o();
                AdaptiveAlertDialog adaptiveAlertDialog2 = budsDetailedInfoActivity.U;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                budsDetailedInfoActivity.U = null;
                break;
            default:
                String str12 = BudsDetailedInfoActivity.t0;
                budsDetailedInfoActivity.O().C.k(null);
                budsDetailedInfoActivity.O().o();
                AdaptiveAlertDialog adaptiveAlertDialog3 = budsDetailedInfoActivity.U;
                if (adaptiveAlertDialog3 != null) {
                    adaptiveAlertDialog3.b();
                }
                budsDetailedInfoActivity.U = null;
                break;
        }
    }
}
