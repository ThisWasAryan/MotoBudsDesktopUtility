package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.BudsDetailFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y2 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailFragment g;

    public /* synthetic */ y2(BudsDetailFragment budsDetailFragment, int i) {
        this.f = i;
        this.g = budsDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        BudsDetailFragment budsDetailFragment = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailFragment.Q0;
                budsDetailFragment.H0(false);
                FragmentActivity fragmentActivityE = budsDetailFragment.e();
                BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
                if (budsDetailedInfoActivity != null) {
                    budsDetailedInfoActivity.b0();
                }
                budsDetailFragment.B0().a0(true);
                budsDetailFragment.n0();
                break;
            case 1:
                String str2 = BudsDetailFragment.Q0;
                budsDetailFragment.B0().a0(false);
                budsDetailFragment.n0();
                break;
            case 2:
                String str3 = BudsDetailFragment.Q0;
                budsDetailFragment.n0();
                break;
            case 3:
                String str4 = BudsDetailFragment.Q0;
                budsDetailFragment.B0().a0(false);
                budsDetailFragment.I0(true);
                budsDetailFragment.n0();
                break;
            case 4:
                String str5 = BudsDetailFragment.Q0;
                budsDetailFragment.H0(false);
                budsDetailFragment.n0();
                break;
            case 5:
                String str6 = BudsDetailFragment.Q0;
                budsDetailFragment.n0();
                break;
            case 6:
                AdaptiveAlertDialog adaptiveAlertDialog = budsDetailFragment.A0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                budsDetailFragment.A0 = null;
                break;
            default:
                budsDetailFragment.A0 = null;
                break;
        }
        return unit;
    }
}
