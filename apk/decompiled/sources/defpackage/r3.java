package defpackage;

import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r3 implements View.OnClickListener {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ BudsDetailedInfoActivity g;
    public final /* synthetic */ EditText h;

    public /* synthetic */ r3(EditText editText, BudsDetailedInfoActivity budsDetailedInfoActivity) {
        this.h = editText;
        this.g = budsDetailedInfoActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        EditText editText = this.h;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                String string = editText.getText().toString();
                if (string.length() > 0) {
                    Set set = Utils.a;
                    if (Patterns.EMAIL_ADDRESS.matcher(string).matches()) {
                        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
                        budsDetailedInfoActivity.P().f().edit().putString("user_nps_email", string).apply();
                        budsDetailedInfoActivity.P().z(true);
                        String str2 = budsDetailedInfoActivity.e0;
                        Map mapQ = budsDetailedInfoActivity.P().q();
                        HardwareDetails hardwareDetails = budsDetailedInfoActivity.Q().e1;
                        String leftSerialNum = hardwareDetails != null ? hardwareDetails.getLeftSerialNum() : null;
                        String str3 = (leftSerialNum == null || leftSerialNum.length() == 0) ? null : leftSerialNum;
                        String str4 = (String) budsDetailedInfoActivity.Q().n1.g;
                        String str5 = str4 == null ? "" : str4;
                        String str6 = (String) budsDetailedInfoActivity.Q().p1.g;
                        String str7 = str6 == null ? "" : str6;
                        BudsFeatureManager budsFeatureManager = budsDetailedInfoActivity.d0;
                        if (budsFeatureManager == null) {
                            Intrinsics.f("budsFeatureManager");
                            throw null;
                        }
                        if (budsFeatureManager.j(str5, str7) && str3 != null && !StringsKt.B(str3) && budsDetailedInfoActivity.P().f().getBoolean("nps_survey_allowed", false) && !Intrinsics.a(mapQ.get(str2), Boolean.TRUE)) {
                            String string2 = budsDetailedInfoActivity.P().f().getString("user_nps_email", "");
                            if (string2 != null) {
                                BudsFeatureManager budsFeatureManager2 = budsDetailedInfoActivity.d0;
                                if (budsFeatureManager2 == null) {
                                    Intrinsics.f("budsFeatureManager");
                                    throw null;
                                }
                                String strA = budsFeatureManager2.a(str5, str7);
                                String str8 = MetricsUtils.a;
                                MetricsUtils.c(budsDetailedInfoActivity, strA, string2, str5, str3, budsDetailedInfoActivity.e0, str7, budsDetailedInfoActivity.Q().f1);
                            }
                            budsDetailedInfoActivity.P().A(str2);
                            Log.d(BudsDetailedInfoActivity.t0, "sending metrics data in BudsDetailedInfoActivity");
                        }
                        budsDetailedInfoActivity.O().o();
                        AdaptiveAlertDialog adaptiveAlertDialog = budsDetailedInfoActivity.U;
                        if (adaptiveAlertDialog != null) {
                            adaptiveAlertDialog.b();
                        }
                        budsDetailedInfoActivity.U = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                String str9 = BudsDetailedInfoActivity.t0;
                BudsDetailedInfoActivity budsDetailedInfoActivity2 = this.g;
                budsDetailedInfoActivity2.Q().Z(editText.getText().toString());
                budsDetailedInfoActivity2.O().C.k(null);
                budsDetailedInfoActivity2.O().o();
                AdaptiveAlertDialog adaptiveAlertDialog2 = budsDetailedInfoActivity2.U;
                if (adaptiveAlertDialog2 != null) {
                    adaptiveAlertDialog2.b();
                }
                budsDetailedInfoActivity2.U = null;
                return;
        }
    }

    public /* synthetic */ r3(BudsDetailedInfoActivity budsDetailedInfoActivity, EditText editText) {
        this.g = budsDetailedInfoActivity;
        this.h = editText;
    }
}
