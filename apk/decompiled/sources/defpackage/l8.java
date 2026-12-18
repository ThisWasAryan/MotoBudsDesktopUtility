package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.card.MaterialCardView;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.ActivityLandingPageBinding;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l8 implements ActivityResultCallback, OnApplyWindowInsetsListener {
    public final /* synthetic */ LandingPageActivity f;

    public /* synthetic */ l8(LandingPageActivity landingPageActivity) {
        this.f = landingPageActivity;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void c(Object obj) {
        Map map = (Map) obj;
        String str = LandingPageActivity.c0;
        map.getClass();
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (!((Boolean) entry.getValue()).booleanValue() && !ArraysKt.h(PermissionUtils.c, str2)) {
                boolean z2 = Logger.a;
                Log.d(Logger.Companion.a(), str2 + " was not granted");
                z = false;
            }
        }
        LandingPageActivity landingPageActivity = this.f;
        if (z) {
            landingPageActivity.W();
        } else {
            if (landingPageActivity.l0()) {
                landingPageActivity.g0();
                return;
            }
            landingPageActivity.Q().g.k(LandingPageViewModel.DialogType.g);
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        String str = LandingPageActivity.c0;
        view.getClass();
        Insets insetsE = windowInsetsCompat.e(2);
        insetsE.getClass();
        int i = insetsE.d;
        LandingPageActivity landingPageActivity = this.f;
        if (i > 0 && i != landingPageActivity.b0) {
            landingPageActivity.b0 = i;
            ActivityLandingPageBinding activityLandingPageBinding = landingPageActivity.S;
            if (activityLandingPageBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ConstraintLayout constraintLayout = activityLandingPageBinding.z.B;
            constraintLayout.getClass();
            if (constraintLayout.getVisibility() == 0) {
                Set set = Utils.a;
                if (Utils.m(landingPageActivity)) {
                    landingPageActivity.M((WindowStateManager.WindowState) landingPageActivity.H().h.getValue());
                }
            }
        }
        ActivityLandingPageBinding activityLandingPageBinding2 = landingPageActivity.S;
        if (activityLandingPageBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout2 = activityLandingPageBinding2.z.B;
        constraintLayout2.getClass();
        if (constraintLayout2.getVisibility() != 0) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
            return windowInsetsCompat;
        }
        view.setPadding(0, 0, 0, 0);
        Set set2 = Utils.a;
        if (!Utils.m(landingPageActivity)) {
            ActivityLandingPageBinding activityLandingPageBinding3 = landingPageActivity.S;
            if (activityLandingPageBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = activityLandingPageBinding3.z.I;
            materialCardView.getClass();
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = landingPageActivity.getResources().getDimensionPixelSize(R.dimen.margin_24dp) + i;
                materialCardView.setLayoutParams(marginLayoutParams);
                return windowInsetsCompat;
            }
        }
        return windowInsetsCompat;
    }
}
