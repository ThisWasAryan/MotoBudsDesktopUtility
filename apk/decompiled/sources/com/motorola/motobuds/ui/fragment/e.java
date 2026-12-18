package com.motorola.motobuds.ui.fragment;

import android.util.Log;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.databinding.FragmentBudsDetailsBinding;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailFragment g;

    public /* synthetic */ e(BudsDetailFragment budsDetailFragment, int i) {
        this.f = i;
        this.g = budsDetailFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        BudsDetailFragment budsDetailFragment = this.g;
        switch (i) {
            case 0:
                String str = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding = budsDetailFragment.l0;
                viewDataBinding.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding).J, Boolean.TRUE)) {
                    BudsDetailFragmentDirections.ActionsLaunchOthersFragment actionsLaunchOthersFragment = new BudsDetailFragmentDirections.ActionsLaunchOthersFragment(budsDetailFragment.x0().a);
                    Set set = Utils.a;
                    Utils.D(FragmentKt.a(budsDetailFragment), actionsLaunchOthersFragment);
                }
                break;
            case 1:
                String str2 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding2 = budsDetailFragment.l0;
                viewDataBinding2.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding2).J, Boolean.TRUE)) {
                    BudsDetailFragmentDirections.ActionsLaunchOthersFragment actionsLaunchOthersFragment2 = new BudsDetailFragmentDirections.ActionsLaunchOthersFragment(budsDetailFragment.x0().a);
                    Set set2 = Utils.a;
                    Utils.D(FragmentKt.a(budsDetailFragment), actionsLaunchOthersFragment2);
                }
                break;
            case 2:
                String str3 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding3 = budsDetailFragment.l0;
                viewDataBinding3.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding3).J, Boolean.TRUE)) {
                    BudsDetailFragmentDirections.ActionsLaunchSoundsFragment actionsLaunchSoundsFragment = new BudsDetailFragmentDirections.ActionsLaunchSoundsFragment(budsDetailFragment.x0().a);
                    Set set3 = Utils.a;
                    Utils.D(FragmentKt.a(budsDetailFragment), actionsLaunchSoundsFragment);
                }
                break;
            case 3:
                String str4 = BudsDetailFragment.Q0;
                ViewDataBinding viewDataBinding4 = budsDetailFragment.l0;
                viewDataBinding4.getClass();
                if (Intrinsics.a(((FragmentBudsDetailsBinding) viewDataBinding4).J, Boolean.TRUE)) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelB0 = budsDetailFragment.B0();
                    String str5 = budsDetailFragment.x0().a;
                    String str6 = (String) budsDetailedInfoViewModelB0.n1.g;
                    if (str6 == null) {
                        str6 = "";
                    }
                    ToggleConfigs toggleConfigsA = budsDetailedInfoViewModelB0.E().A(str5);
                    if (budsDetailedInfoViewModelB0.j.h(str6, GestureType.HeadUpAndDown.b)) {
                        int[] iArr = toggleConfigsA.b;
                        if (iArr[4] != -1) {
                            int[] iArr2 = toggleConfigsA.c;
                            if (iArr2[4] != -1 && iArr[5] != -1 && iArr2[5] != -1) {
                                BudsDetailFragmentDirections.ActionFragmentBudsDetailsToFragmentGestureMenu actionFragmentBudsDetailsToFragmentGestureMenu = new BudsDetailFragmentDirections.ActionFragmentBudsDetailsToFragmentGestureMenu(budsDetailFragment.x0().a);
                                Set set4 = Utils.a;
                                Utils.D(FragmentKt.a(budsDetailFragment), actionFragmentBudsDetailsToFragmentGestureMenu);
                            }
                        }
                    }
                    Set set5 = Utils.a;
                    NavController navControllerA = FragmentKt.a(budsDetailFragment);
                    navControllerA.getClass();
                    try {
                        navControllerA.c(R.id.fragment_gesture, null, null);
                    } catch (IllegalArgumentException unused) {
                        Log.e(Utils.c, "Can not navigate to destination");
                        return;
                    }
                }
                break;
            case 4:
                String str7 = BudsDetailFragment.Q0;
                if (view instanceof CustomSwitchPreference) {
                    CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) view;
                    if (!customSwitchPreference.isChecked()) {
                        budsDetailFragment.B0().M(customSwitchPreference.isChecked());
                    } else {
                        customSwitchPreference.setChecked(false);
                        BudsDetailFragmentDirections.ActionFragmentBudsDetailsToFragmentDangerDetection actionFragmentBudsDetailsToFragmentDangerDetection = new BudsDetailFragmentDirections.ActionFragmentBudsDetailsToFragmentDangerDetection(budsDetailFragment.x0().a);
                        Set set6 = Utils.a;
                        Utils.D(FragmentKt.a(budsDetailFragment), actionFragmentBudsDetailsToFragmentDangerDetection);
                    }
                }
                break;
            case 5:
                String str8 = BudsDetailFragment.Q0;
                FragmentKt.a(budsDetailFragment).d(new BudsDetailFragmentDirections.ActionsLaunchFirmwareUpdateFragment(budsDetailFragment.x0().a));
                break;
            default:
                NavDestination navDestinationF = FragmentKt.a(budsDetailFragment).b.f();
                if (navDestinationF != null && navDestinationF.g.e == R.id.fragment_buds_details) {
                    String str9 = BudsDetailFragment.Q0;
                    budsDetailFragment.K0(budsDetailFragment.u0());
                    FragmentKt.a(budsDetailFragment).d(new BudsDetailFragmentDirections.ActionsLaunchGesturesFragment());
                    budsDetailFragment.A0().x(budsDetailFragment.x0().a);
                    break;
                }
                break;
        }
    }
}
