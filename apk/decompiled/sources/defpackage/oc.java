package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.motorola.motobuds.dolby.DolbyUtil;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oc implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ SoundsFragment g;

    public /* synthetic */ oc(SoundsFragment soundsFragment, int i) {
        this.f = i;
        this.g = soundsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        SoundsFragment soundsFragment = this.g;
        switch (i) {
            case 0:
                String str = SoundsFragment.y0;
                soundsFragment.y0();
                Context contextD0 = soundsFragment.d0();
                String strA = DolbyUtil.a(contextD0);
                if (strA == null) {
                    strA = "com.motorola.dolby.dolbyui";
                }
                Intent launchIntentForPackage = contextD0.getPackageManager().getLaunchIntentForPackage(strA);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(268435456);
                }
                if ((strA.equals("com.motorola.motoboaudioeffects") || strA.equals("com.motorola.motoaudioeffects")) && launchIntentForPackage != null) {
                    launchIntentForPackage.putExtra("extra_entry_point", "connected_devices");
                }
                if (launchIntentForPackage != null) {
                    contextD0.startActivity(launchIntentForPackage);
                }
                AdaptiveAlertDialog adaptiveAlertDialog = soundsFragment.k0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                soundsFragment.k0 = null;
                break;
            case 1:
                String str2 = SoundsFragment.y0;
                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment.k0;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                soundsFragment.k0 = null;
                break;
            case 2:
                String str3 = SoundsFragment.y0;
                Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
                FragmentActivity fragmentActivityE = soundsFragment.e();
                if (fragmentActivityE != null) {
                    fragmentActivityE.startActivity(intent);
                }
                soundsFragment.o0().o();
                break;
            case 3:
                String str4 = SoundsFragment.y0;
                soundsFragment.n0();
                break;
            case 4:
                String str5 = SoundsFragment.y0;
                soundsFragment.n0();
                break;
            default:
                String str6 = SoundsFragment.y0;
                AdaptiveAlertDialog adaptiveAlertDialog3 = soundsFragment.k0;
                if (adaptiveAlertDialog3 != null) {
                    adaptiveAlertDialog3.b();
                }
                soundsFragment.k0 = null;
                break;
        }
        return unit;
    }
}
