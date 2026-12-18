package defpackage;

import android.companion.CompanionDeviceManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.ImageViewCompat;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding;
import com.motorola.motobuds.layouts.DisableDragBehavior;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g3 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;

    public /* synthetic */ g3(BudsDetailedInfoActivity budsDetailedInfoActivity, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                Set set = Utils.a;
                if (Utils.y(budsDetailedInfoActivity)) {
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding.z.C.setNavigationIcon((Drawable) null);
                } else {
                    Drawable drawableB = ResourcesCompat.b(budsDetailedInfoActivity.getResources(), R.drawable.ic_icon, budsDetailedInfoActivity.getTheme());
                    Drawable drawableMutate = drawableB != null ? drawableB.mutate() : null;
                    if (drawableMutate != null) {
                        DrawableCompat.i(drawableMutate, budsDetailedInfoActivity.getColor(android.R.color.white));
                    }
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding2 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding2.z.C.setNavigationIcon(drawableMutate);
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding3 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding3.z.C.setNavigationIconTint(budsDetailedInfoActivity.getColor(android.R.color.white));
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding4.z.F, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(android.R.color.white)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding5 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding5.z.D, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(android.R.color.white)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding6 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding6.z.D.setVisibility(0);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding7 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding7.z.D.setOnClickListener(new l3(budsDetailedInfoActivity, 3));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding8 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding8.z.B.setMinimumHeight(0);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding9 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding9 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = activityBudsDetailedInfoBinding9.z.B.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null && marginLayoutParams.height != -2) {
                    marginLayoutParams.height = -2;
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding10 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding10 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding10.z.B.setLayoutParams(marginLayoutParams);
                }
                TypedValue typedValue = new TypedValue();
                int iComplexToDimensionPixelSize = budsDetailedInfoActivity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, budsDetailedInfoActivity.getResources().getDisplayMetrics()) : budsDetailedInfoActivity.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_default_height_material);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding11 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding11 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding11.z.C.setMinimumHeight(iComplexToDimensionPixelSize);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding12 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding12 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = activityBudsDetailedInfoBinding12.z.C.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null && (marginLayoutParams2.height != iComplexToDimensionPixelSize || marginLayoutParams2.topMargin != 0)) {
                    marginLayoutParams2.height = iComplexToDimensionPixelSize;
                    marginLayoutParams2.topMargin = 0;
                    ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding13 = budsDetailedInfoActivity.S;
                    if (activityBudsDetailedInfoBinding13 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityBudsDetailedInfoBinding13.z.C.setLayoutParams(marginLayoutParams2);
                }
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding14 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding14 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = activityBudsDetailedInfoBinding14.z.z.getLayoutParams();
                layoutParams3.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.topMargin = 0;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding15 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding15 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding15.z.z.setLayoutParams(marginLayoutParams3);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding16 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding16 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding16.z.z.setGravity(16);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding17 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding17 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams4 = activityBudsDetailedInfoBinding17.z.E.getLayoutParams();
                layoutParams4.getClass();
                CoordinatorLayout.LayoutParams layoutParams5 = (CoordinatorLayout.LayoutParams) layoutParams4;
                CoordinatorLayout.Behavior behavior = layoutParams5.a;
                DisableDragBehavior disableDragBehavior = behavior instanceof DisableDragBehavior ? (DisableDragBehavior) behavior : null;
                if (disableDragBehavior == null) {
                    disableDragBehavior = new DisableDragBehavior(budsDetailedInfoActivity, null);
                    layoutParams5.b(disableDragBehavior);
                }
                disableDragBehavior.u = false;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding18 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding18 != null) {
                    activityBudsDetailedInfoBinding18.z.E.e(true, false, true);
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 1:
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding19 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding19 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding19.z.C.setNavigationIconTint(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding20 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding20 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding20.z.F, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding21 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding21 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ImageViewCompat.a(activityBudsDetailedInfoBinding21.z.D, ColorStateList.valueOf(budsDetailedInfoActivity.getColor(R.color.dynamic_on_surface)));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding22 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding22 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding22.z.C.setNavigationIcon(R.drawable.ic_arrow_back);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding23 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding23 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding23.z.D.setVisibility(8);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding24 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding24 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding24.z.F.setVisibility(8);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding25 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding25 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding25.z.D.setOnClickListener(null);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding26 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding26 != null) {
                    activityBudsDetailedInfoBinding26.z.C.setNavigationOnClickListener(new l3(budsDetailedInfoActivity, 5));
                    return unit;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 2:
                budsDetailedInfoActivity.U = null;
                budsDetailedInfoActivity.O().o();
                return unit;
            default:
                String str2 = BudsDetailedInfoActivity.t0;
                Object systemService = budsDetailedInfoActivity.getSystemService("companiondevice");
                systemService.getClass();
                return (CompanionDeviceManager) systemService;
        }
    }
}
