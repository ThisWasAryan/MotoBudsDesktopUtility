package defpackage;

import android.content.res.ColorStateList;
import androidx.core.widget.ImageViewCompat;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j3 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;
    public final /* synthetic */ Integer h;

    public /* synthetic */ j3(BudsDetailedInfoActivity budsDetailedInfoActivity, Integer num, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
        this.h = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        Integer num = this.h;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        switch (i) {
            case 0:
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding.z.C.setNavigationIconTint(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding2.z.F, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding3.z.D, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding4.z.C.setNavigationIcon(R.drawable.ic_arrow_back);
                boolean zT = BudsDetailedInfoActivity.T(num);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding5 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding5.z.D.setVisibility((zT && Intrinsics.a(budsDetailedInfoActivity.O().w.d(), Boolean.TRUE)) ? 0 : 8);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding6 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding6.z.F.setVisibility(8);
                if (!zT) {
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding7 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding7.z.D.setOnClickListener(null);
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding8 != null) {
                    activityBudsDetailedInfoBinding8.z.C.setNavigationOnClickListener(new l3(budsDetailedInfoActivity, 7));
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            default:
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding9 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding9 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding9.z.C.setNavigationIconTint(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding10 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding10 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding10.z.F, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding11 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding11 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding11.z.D, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding12 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding12 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding12.z.C.setNavigationIcon(R.drawable.ic_arrow_back);
                boolean zT2 = BudsDetailedInfoActivity.T(num);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding13 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding13 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding13.z.D.setVisibility((zT2 && Intrinsics.a(budsDetailedInfoActivity.O().w.d(), Boolean.TRUE)) ? 0 : 8);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding14 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding14 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding14.z.F.setVisibility(8);
                if (!zT2) {
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding15 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding15 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding15.z.D.setOnClickListener(null);
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding16 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding16 != null) {
                    activityBudsDetailedInfoBinding16.z.C.setNavigationOnClickListener(new l3(budsDetailedInfoActivity, 6));
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
        }
    }
}
