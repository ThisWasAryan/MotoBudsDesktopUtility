package com.motorola.motobuds.ui.fragment;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentFindMyDeviceBinding;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.c4;
import defpackage.e2;
import defpackage.h9;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FindMyDeviceFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentFindMyDeviceBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class FindMyDeviceFragment extends Hilt_FindMyDeviceFragment<FragmentFindMyDeviceBinding> {
    public MotoBudsPreferencesManager s0;
    public BudsStats t0;
    public boolean r0 = true;
    public final NavArgsLazy u0 = new NavArgsLazy(Reflection.a(FindMyDeviceFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.FindMyDeviceFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FindMyDeviceFragment findMyDeviceFragment = this.f;
            Bundle bundle = findMyDeviceFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(findMyDeviceFragment, " has null arguments", "Fragment ");
            return null;
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = FragmentFindMyDeviceBinding.C;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        FragmentFindMyDeviceBinding fragmentFindMyDeviceBinding = (FragmentFindMyDeviceBinding) ViewDataBinding.m(layoutInflater, R.layout.fragment_find_my_device, viewGroup, false, null);
        this.l0 = fragmentFindMyDeviceBinding;
        fragmentFindMyDeviceBinding.getClass();
        fragmentFindMyDeviceBinding.w(A());
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentFindMyDeviceBinding) viewDataBinding).j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        Intent launchIntentForPackage;
        this.M = true;
        Set set = Utils.a;
        try {
            launchIntentForPackage = b0().getApplicationContext().getPackageManager().getLaunchIntentForPackage("com.google.android.apps.adm");
        } catch (Exception unused) {
            launchIntentForPackage = null;
        }
        this.r0 = launchIntentForPackage != null;
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        MaterialSwitch materialSwitch = ((FragmentFindMyDeviceBinding) viewDataBinding).B;
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.s0;
        if (motoBudsPreferencesManager != null) {
            materialSwitch.setChecked(((Boolean) motoBudsPreferencesManager.b().getOrDefault(((FindMyDeviceFragmentArgs) this.u0.getValue()).a, Boolean.FALSE)).booleanValue());
        } else {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        int i = 1;
        o0().r(true);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.fmd_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFindMyDeviceBinding) viewDataBinding).A.setOnClickListener(new g(0, this));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFindMyDeviceBinding) viewDataBinding2).z.setOnClickListener(new e2(8, this));
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFindMyDeviceBinding) viewDataBinding3).B.setOnCheckedChangeListener(new c4(i, this));
    }
}
