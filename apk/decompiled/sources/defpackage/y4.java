package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.fragment.DashboardFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y4 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ DashboardFragment g;

    public /* synthetic */ y4(DashboardFragment dashboardFragment, int i) {
        this.f = i;
        this.g = dashboardFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        int i = this.f;
        DashboardFragment dashboardFragment = this.g;
        switch (i) {
            case 0:
                String str = DashboardFragment.v0;
                dashboardFragment.x0(1);
                break;
            case 1:
                String str2 = DashboardFragment.v0;
                dashboardFragment.x0(2);
                break;
            case 2:
                String str3 = DashboardFragment.v0;
                dashboardFragment.x0(3);
                break;
            case 3:
                String str4 = DashboardFragment.v0;
                FragmentKt.a(dashboardFragment).e();
                break;
            case 4:
                String str5 = DashboardFragment.v0;
                try {
                    dashboardFragment.l0(new Intent("android.intent.action.VIEW", Uri.parse(DashboardFragment.w0)));
                } catch (Exception e) {
                    Log.e(DashboardFragment.v0, "Failed to launch shopping URL", e);
                    return;
                }
                break;
            default:
                String str6 = DashboardFragment.v0;
                dashboardFragment.l0(new Intent(dashboardFragment.d0(), (Class<?>) PairingActivity.class));
                break;
        }
    }
}
