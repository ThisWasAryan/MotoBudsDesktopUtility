package defpackage;

import android.content.DialogInterface;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import com.motorola.motobuds.databinding.ActivityLandingPageBinding;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o8 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ LandingPageActivity g;

    public /* synthetic */ o8(int i, LandingPageActivity landingPageActivity) {
        this.f = i;
        this.g = landingPageActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f;
        LandingPageActivity landingPageActivity = this.g;
        switch (i2) {
            case 0:
                String str = LandingPageActivity.c0;
                dialogInterface.dismiss();
                landingPageActivity.finish();
                return;
            case 1:
                if (i != -102) {
                    String str2 = LandingPageActivity.c0;
                    return;
                }
                ActivityLandingPageBinding activityLandingPageBinding = landingPageActivity.S;
                if (activityLandingPageBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding.z.B.setVisibility(0);
                EdgeToEdge.a(landingPageActivity, SystemBarStyle.Companion.b(), SystemBarStyle.Companion.b());
                landingPageActivity.P().f().edit().putBoolean("cta_dialog_agreed", true).apply();
                return;
            default:
                String str3 = LandingPageActivity.c0;
                landingPageActivity.c0();
                landingPageActivity.Q().g.k(LandingPageViewModel.DialogType.f);
                return;
        }
    }
}
