package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityHomeBinding;
import com.motorola.motobuds.ui.activity.HomeActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a4 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                    return;
                }
                view.post(new r(6, carouselLayoutManager));
                return;
            default:
                HomeActivity homeActivity = (HomeActivity) obj;
                String str = HomeActivity.c0;
                if (Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE)) {
                    ActivityHomeBinding activityHomeBinding = homeActivity.S;
                    if (activityHomeBinding == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding.z.j.setBackgroundColor(0);
                    ActivityHomeBinding activityHomeBinding2 = homeActivity.S;
                    if (activityHomeBinding2 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding2.z.z.setBackgroundColor(0);
                    ActivityHomeBinding activityHomeBinding3 = homeActivity.S;
                    if (activityHomeBinding3 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding3.z.z.setContentScrim(new ColorDrawable(0));
                    ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                    if (activityHomeBinding4 != null) {
                        activityHomeBinding4.C.setBackgroundColor(0);
                        return;
                    } else {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                }
                return;
        }
    }
}
