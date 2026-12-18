package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.ActivityLandingPageBinding;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u8 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ LandingPageActivity g;

    public /* synthetic */ u8(int i, LandingPageActivity landingPageActivity) {
        this.f = i;
        this.g = landingPageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        LandingPageActivity landingPageActivity = this.g;
        switch (i) {
            case 0:
                ActivityLandingPageBinding activityLandingPageBinding = landingPageActivity.S;
                if (activityLandingPageBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                int top = activityLandingPageBinding.A.z.getTop();
                ActivityLandingPageBinding activityLandingPageBinding2 = landingPageActivity.S;
                if (activityLandingPageBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                NestedScrollView nestedScrollView = activityLandingPageBinding2.A.I;
                if (nestedScrollView != null) {
                    nestedScrollView.u(0 - nestedScrollView.getScrollX(), top - nestedScrollView.getScrollY(), false);
                    return;
                }
                return;
            case 1:
                ActivityLandingPageBinding activityLandingPageBinding3 = landingPageActivity.S;
                if (activityLandingPageBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                NestedScrollView nestedScrollView2 = activityLandingPageBinding3.A.I;
                if (nestedScrollView2 != null) {
                    nestedScrollView2.u(0 - nestedScrollView2.getScrollX(), 0 - nestedScrollView2.getScrollY(), false);
                    return;
                }
                return;
            case 2:
                ActivityLandingPageBinding activityLandingPageBinding4 = landingPageActivity.S;
                if (activityLandingPageBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                int top2 = activityLandingPageBinding4.A.z.getTop();
                ActivityLandingPageBinding activityLandingPageBinding5 = landingPageActivity.S;
                if (activityLandingPageBinding5 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                NestedScrollView nestedScrollView3 = activityLandingPageBinding5.A.I;
                if (nestedScrollView3 != null) {
                    nestedScrollView3.u(0 - nestedScrollView3.getScrollX(), top2 - nestedScrollView3.getScrollY(), false);
                    return;
                }
                return;
            default:
                ActivityLandingPageBinding activityLandingPageBinding6 = landingPageActivity.S;
                if (activityLandingPageBinding6 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ConstraintLayout constraintLayout = activityLandingPageBinding6.z.B;
                constraintLayout.getClass();
                if (constraintLayout.getVisibility() == 0) {
                    landingPageActivity.M((WindowStateManager.WindowState) landingPageActivity.H().h.getValue());
                    return;
                } else {
                    landingPageActivity.n0((WindowStateManager.WindowState) landingPageActivity.H().h.getValue());
                    return;
                }
        }
    }
}
