package com.motorola.motobuds.ui.fragment;

import android.content.res.Resources;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import defpackage.q1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ f(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                BudsDetailFragment budsDetailFragment = (BudsDetailFragment) obj2;
                boolean z = ((BudsDetailFragment.BannerAdapter) obj).d;
                String str = BudsDetailFragment.Q0;
                FragmentActivity fragmentActivityE = budsDetailFragment.e();
                BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
                if (budsDetailedInfoActivity != null) {
                    budsDetailedInfoActivity.X();
                }
                BudsDetailedInfoViewModel budsDetailedInfoViewModelB0 = budsDetailFragment.B0();
                budsDetailedInfoViewModelB0.w1.setValue(Boolean.FALSE);
                budsDetailedInfoViewModelB0.y1.setValue(Boolean.valueOf(z));
                break;
            default:
                BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) obj2;
                DevicePairedSetUpFragment devicePairedSetUpFragment = (DevicePairedSetUpFragment) obj;
                String str2 = DevicePairedSetUpFragment.t0;
                BudsCore.Companion.a().a().l(bTDeviceDetails.h, Attributes.S0, 1);
                ViewDataBinding viewDataBinding = devicePairedSetUpFragment.l0;
                viewDataBinding.getClass();
                if (((FragmentDevicePairedSetUpBinding) viewDataBinding).z.E != null) {
                    ViewDataBinding viewDataBinding2 = devicePairedSetUpFragment.l0;
                    viewDataBinding2.getClass();
                    String str3 = ((FragmentDevicePairedSetUpBinding) viewDataBinding2).z.E;
                    MotoBudsModel.Companion companion = MotoBudsModel.i;
                    if (Intrinsics.a(str3, "XT2545-1")) {
                        ViewDataBinding viewDataBinding3 = devicePairedSetUpFragment.l0;
                        viewDataBinding3.getClass();
                        ((FragmentDevicePairedSetUpBinding) viewDataBinding3).z.B.setVisibility(8);
                        devicePairedSetUpFragment.o0().t.k(DevicePairedSetUpFragment.Companion.SCREENS.g);
                        ViewDataBinding viewDataBinding4 = devicePairedSetUpFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentDevicePairedSetUpBinding) viewDataBinding4).A.z.setVisibility(0);
                        BudsActivityViewModel budsActivityViewModelO0 = devicePairedSetUpFragment.o0();
                        String strX = devicePairedSetUpFragment.x(R.string.wearing_instruction_title);
                        strX.getClass();
                        budsActivityViewModelO0.j.i(strX);
                        BudsActivityViewModel budsActivityViewModelO1 = devicePairedSetUpFragment.o0();
                        Resources resourcesW = devicePairedSetUpFragment.w();
                        FragmentActivity fragmentActivityE2 = devicePairedSetUpFragment.e();
                        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE2 != null ? fragmentActivityE2.getTheme() : null));
                        devicePairedSetUpFragment.o0().r(true);
                        devicePairedSetUpFragment.o0().r.i(Boolean.TRUE);
                        devicePairedSetUpFragment.o0().s.e(devicePairedSetUpFragment.A(), new DevicePairedSetUpFragment$sam$androidx_lifecycle_Observer$0(new q1(devicePairedSetUpFragment, 13, bTDeviceDetails)));
                    }
                }
                devicePairedSetUpFragment.v0(bTDeviceDetails);
                break;
        }
    }
}
