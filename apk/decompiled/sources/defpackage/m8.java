package defpackage;

import android.os.Build;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityLandingPageBinding;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m8 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ LandingPageActivity g;

    public /* synthetic */ m8(int i, LandingPageActivity landingPageActivity) {
        this.f = i;
        this.g = landingPageActivity;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        String[] strArr = PermissionUtils.b;
        LandingPageActivity landingPageActivity = this.g;
        switch (i) {
            case 0:
                String str = LandingPageActivity.c0;
                landingPageActivity.finishAffinity();
                return;
            case 1:
                Log.d(LandingPageActivity.c0, "showCTADialog: privacy click");
                landingPageActivity.k0();
                return;
            case 2:
                String str2 = LandingPageActivity.c0;
                landingPageActivity.getH().c();
                return;
            case 3:
                ActivityLandingPageBinding activityLandingPageBinding = landingPageActivity.S;
                if (activityLandingPageBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                String string = activityLandingPageBinding.A.B.getText().toString();
                landingPageActivity.P().f().edit().putBoolean("nps_state", true).apply();
                landingPageActivity.P().f().edit().putBoolean("force_into_launch", true).apply();
                if (string.length() > 0) {
                    Set set = Utils.a;
                    if (Patterns.EMAIL_ADDRESS.matcher(string).matches()) {
                        landingPageActivity.P().f().edit().putString("user_nps_email", string).apply();
                        landingPageActivity.P().z(true);
                        landingPageActivity.a0(true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                String str3 = LandingPageActivity.c0;
                landingPageActivity.P().z(false);
                landingPageActivity.P().f().edit().putBoolean("nps_state", true).apply();
                landingPageActivity.P().f().edit().putBoolean("force_into_launch", true).apply();
                MotoBudsPreferencesManager motoBudsPreferencesManagerP = landingPageActivity.P();
                motoBudsPreferencesManagerP.f().edit().putLong("get_Last_Skip_InTime", System.currentTimeMillis()).apply();
                landingPageActivity.a0(true);
                return;
            case 5:
                String str4 = LandingPageActivity.c0;
                if (!new PermissionUtils(landingPageActivity).a(strArr)) {
                    if (new PermissionUtils(landingPageActivity).a(strArr)) {
                        landingPageActivity.f0();
                        return;
                    } else {
                        ActivityCompat.j(landingPageActivity, strArr, 101);
                        return;
                    }
                }
                if (landingPageActivity.P().f().getBoolean("nps_state", false)) {
                    landingPageActivity.a0(false);
                    return;
                } else {
                    landingPageActivity.U();
                    landingPageActivity.P().f().edit().putBoolean("app_permission_launch_state", true).apply();
                    return;
                }
            case 6:
                String str5 = LandingPageActivity.c0;
                if (new PermissionUtils(landingPageActivity).a(strArr)) {
                    return;
                }
                if (new PermissionUtils(landingPageActivity).a(strArr)) {
                    landingPageActivity.f0();
                    return;
                } else {
                    ActivityCompat.j(landingPageActivity, strArr, 101);
                    return;
                }
            case 7:
                String str6 = LandingPageActivity.c0;
                if (new PermissionUtils(landingPageActivity).a(PermissionUtils.c)) {
                    return;
                }
                if (Build.VERSION.SDK_INT < 33 || !landingPageActivity.P().f().getBoolean("notification_permission_requested", false) || ActivityCompat.k(landingPageActivity, "android.permission.POST_NOTIFICATIONS")) {
                    landingPageActivity.f0();
                    return;
                } else {
                    landingPageActivity.c0();
                    return;
                }
            case 8:
                String str7 = LandingPageActivity.c0;
                landingPageActivity.P().f().edit().putBoolean("welcome_screen_launch_state", true).apply();
                ActivityLandingPageBinding activityLandingPageBinding2 = landingPageActivity.S;
                if (activityLandingPageBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding2.D.E.setChecked(landingPageActivity.P().f().getBoolean("help_us_switch_state", false));
                ActivityLandingPageBinding activityLandingPageBinding3 = landingPageActivity.S;
                if (activityLandingPageBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding3.D.Q.setChecked(landingPageActivity.P().f().getBoolean("terms_n_cond_switch_state", false));
                ActivityLandingPageBinding activityLandingPageBinding4 = landingPageActivity.S;
                if (activityLandingPageBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding4.D.J.setChecked(landingPageActivity.P().f().getBoolean("privacy_switch_state", false));
                ActivityLandingPageBinding activityLandingPageBinding5 = landingPageActivity.S;
                if (activityLandingPageBinding5 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityLandingPageBinding5.D.C.setChecked(landingPageActivity.P().f().getBoolean("data_collection_state", false));
                landingPageActivity.b0();
                return;
            default:
                String str8 = LandingPageActivity.c0;
                if (Intrinsics.a(landingPageActivity.P().h(), "user_stats_granted")) {
                    landingPageActivity.P().E("user_stats_granted");
                    landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                    MetricsUtils.a(landingPageActivity, true);
                    landingPageActivity.T();
                    MetricsUtils.b(landingPageActivity, true);
                } else {
                    ActivityLandingPageBinding activityLandingPageBinding6 = landingPageActivity.S;
                    if (activityLandingPageBinding6 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    if (activityLandingPageBinding6.D.E.isChecked()) {
                        landingPageActivity.P().E("user_stats_granted");
                        landingPageActivity.P().f().edit().putBoolean("user_consent_state", true).apply();
                        MetricsUtils.a(landingPageActivity, true);
                        landingPageActivity.T();
                        MetricsUtils.b(landingPageActivity, true);
                    } else {
                        landingPageActivity.V(true);
                    }
                }
                landingPageActivity.P().f().edit().putBoolean("user_notice_launch_state", true).apply();
                return;
        }
    }
}
