package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.internal.NavDestinationImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityHomeBinding;
import com.motorola.motobuds.databinding.ActivityPairingBinding;
import com.motorola.motobuds.databinding.ActivityTutorialBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y7 implements NavController.OnDestinationChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseActivity b;

    public /* synthetic */ y7(BaseActivity baseActivity, int i) {
        this.a = i;
        this.b = baseActivity;
    }

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public final void a(NavController navController, NavDestination navDestination, Bundle bundle) {
        int i = this.a;
        boolean z = false;
        BaseActivity baseActivity = this.b;
        int i2 = 1;
        switch (i) {
            case 0:
                HomeActivity homeActivity = (HomeActivity) baseActivity;
                String str = HomeActivity.c0;
                navDestination.getClass();
                boolean z2 = Logger.a;
                String strA = Logger.Companion.a();
                NavDestinationImpl navDestinationImpl = navDestination.g;
                e3.y("OnDestinationChangedListener: id = ", navDestinationImpl.e, strA);
                ActivityHomeBinding activityHomeBinding = homeActivity.S;
                if (activityHomeBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityHomeBinding.z.A.setNavigationIcon(R.drawable.ic_arrow_back);
                ActivityHomeBinding activityHomeBinding2 = homeActivity.S;
                if (activityHomeBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityHomeBinding2.z.A.setNavigationOnClickListener(new w7(homeActivity, i2));
                int i3 = navDestinationImpl.e;
                if (i3 != R.id.fragment_devices_list) {
                    if (i3 != R.id.fragment_dashboard) {
                        int dimensionPixelSize = homeActivity.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin);
                        ActivityHomeBinding activityHomeBinding3 = homeActivity.S;
                        if (activityHomeBinding3 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        CoordinatorLayout coordinatorLayout = activityHomeBinding3.B;
                        int paddingTop = coordinatorLayout.getPaddingTop();
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            coordinatorLayout.setPaddingRelative(dimensionPixelSize, paddingTop, dimensionPixelSize, activityHomeBinding4.B.getPaddingBottom());
                            return;
                        } else {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                    }
                    ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                    if (activityHomeBinding5 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    CoordinatorLayout coordinatorLayout2 = activityHomeBinding5.B;
                    int paddingTop2 = coordinatorLayout2.getPaddingTop();
                    ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                    if (activityHomeBinding6 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    coordinatorLayout2.setPaddingRelative(0, paddingTop2, 0, activityHomeBinding6.B.getPaddingBottom());
                    ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                    if (activityHomeBinding7 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding7.z.A.setNavigationIcon((Drawable) null);
                    homeActivity.N().j.i(" ");
                    homeActivity.N().r(false);
                    return;
                }
                ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                if (activityHomeBinding8 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout3 = activityHomeBinding8.B;
                int paddingTop3 = coordinatorLayout3.getPaddingTop();
                ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                if (activityHomeBinding9 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                coordinatorLayout3.setPaddingRelative(0, paddingTop3, 0, activityHomeBinding9.B.getPaddingBottom());
                Set set = Utils.a;
                boolean zY = Utils.y(homeActivity);
                boolean z3 = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                if (zY || z3) {
                    ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                    if (activityHomeBinding10 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding10.z.A.setNavigationIcon((Drawable) null);
                }
                homeActivity.N().q(0);
                BudsActivityViewModel budsActivityViewModelN = homeActivity.N();
                String string = homeActivity.getString(R.string.my_devices);
                string.getClass();
                budsActivityViewModelN.j.i(string);
                homeActivity.N().r((zY || z3) ? false : true);
                homeActivity.N().s(false);
                if (!zY && !z3) {
                    z = true;
                }
                homeActivity.O().r(z);
                homeActivity.N().t(z);
                ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                if (activityHomeBinding11 != null) {
                    activityHomeBinding11.z.A.setNavigationOnClickListener(new w7(homeActivity, 2));
                    return;
                } else {
                    Intrinsics.f("mBinding");
                    throw null;
                }
            case 1:
                PairingActivity pairingActivity = (PairingActivity) baseActivity;
                int i4 = PairingActivity.W;
                navDestination.getClass();
                int i5 = navDestination.g.e;
                if (i5 == R.id.fragment_add_new_device) {
                    BudsActivityViewModel budsActivityViewModelM = pairingActivity.M();
                    String string2 = pairingActivity.getString(R.string.pair_your_device_txt);
                    string2.getClass();
                    budsActivityViewModelM.j.i(string2);
                    pairingActivity.M().r(false);
                    return;
                }
                if (i5 != R.id.fragment_supported_buds) {
                    if (i5 == R.id.fragment_pair_device) {
                        BudsActivityViewModel budsActivityViewModelM2 = pairingActivity.M();
                        String string3 = pairingActivity.getString(R.string.pair_your_device_toolbar_txt);
                        string3.getClass();
                        budsActivityViewModelM2.j.i(string3);
                        pairingActivity.M().r(false);
                        return;
                    }
                    return;
                }
                BudsActivityViewModel budsActivityViewModelM3 = pairingActivity.M();
                String string4 = pairingActivity.getString(R.string.title_supported_buds);
                string4.getClass();
                budsActivityViewModelM3.j.i(string4);
                pairingActivity.M().r(true);
                ActivityPairingBinding activityPairingBinding = pairingActivity.S;
                if (activityPairingBinding != null) {
                    activityPairingBinding.z.B.setVisibility(8);
                    return;
                } else {
                    Intrinsics.f("binding");
                    throw null;
                }
            default:
                TutorialActivity tutorialActivity = (TutorialActivity) baseActivity;
                int i6 = TutorialActivity.V;
                navDestination.getClass();
                int i7 = navDestination.g.e;
                if (i7 == R.id.fragment_setup) {
                    tutorialActivity.M().j.i(" ");
                    tutorialActivity.M().q(0);
                    tutorialActivity.M().p(tutorialActivity.getResources().getColor(R.color.dynamic_surface, tutorialActivity.getTheme()));
                    tutorialActivity.M().p.i(null);
                    tutorialActivity.M().r(false);
                    tutorialActivity.M().s(true);
                    return;
                }
                if (i7 != R.id.fragment_device_paired_set_up) {
                    if (i7 == R.id.fragment_tutorial_container) {
                        tutorialActivity.M().s(false);
                        return;
                    }
                    return;
                } else {
                    ActivityTutorialBinding activityTutorialBinding = tutorialActivity.S;
                    if (activityTutorialBinding == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityTutorialBinding.A.A.setNavigationOnClickListener(new cd(tutorialActivity, 1));
                    tutorialActivity.M().s(false);
                    return;
                }
        }
    }
}
