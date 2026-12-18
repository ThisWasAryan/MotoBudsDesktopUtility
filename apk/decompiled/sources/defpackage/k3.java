package defpackage;

import android.graphics.drawable.Drawable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.fragment.BudsDetailFragmentDirections;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k3 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;

    public /* synthetic */ k3(BudsDetailedInfoActivity budsDetailedInfoActivity, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                Drawable drawableB = ResourcesCompat.b(budsDetailedInfoActivity.getResources(), R.drawable.ic_arrow_back, budsDetailedInfoActivity.getTheme());
                Drawable drawableMutate = drawableB != null ? drawableB.mutate() : null;
                if (drawableMutate != null) {
                    DrawableCompat.i(drawableMutate, budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface));
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding.z.C.setNavigationIcon(drawableMutate);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding2.z.C.setNavigationIconTint(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding3 != null) {
                    activityBudsDetailedInfoBinding3.z.C.setNavigationOnClickListener(new l3(budsDetailedInfoActivity, 4));
                    return;
                } else {
                    Intrinsics.f("mBinding");
                    throw null;
                }
            default:
                String str2 = BudsDetailedInfoActivity.t0;
                if (budsDetailedInfoActivity.I().l().isEmpty()) {
                    budsDetailedInfoActivity.R().d(BudsDetailFragmentDirections.Companion.b());
                } else {
                    budsDetailedInfoActivity.U();
                }
                budsDetailedInfoActivity.O().o();
                return;
        }
    }
}
