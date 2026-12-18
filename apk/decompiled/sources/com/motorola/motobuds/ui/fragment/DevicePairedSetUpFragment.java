package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBinding;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MotoBudsAnimationView;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.h9;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicePairedSetUpFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentDevicePairedSetUpBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class DevicePairedSetUpFragment extends Hilt_DevicePairedSetUpFragment<FragmentDevicePairedSetUpBinding> {
    public static final String t0;
    public final NavArgsLazy r0 = new NavArgsLazy(Reflection.a(DevicePairedSetUpFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            DevicePairedSetUpFragment devicePairedSetUpFragment = this.f;
            Bundle bundle = devicePairedSetUpFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(devicePairedSetUpFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public MotoBudsPreferencesManager s0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicePairedSetUpFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "SCREENS", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicePairedSetUpFragment$Companion$SCREENS;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class SCREENS {
            public static final SCREENS f;
            public static final SCREENS g;
            public static final SCREENS h;
            public static final /* synthetic */ SCREENS[] i;
            public static final /* synthetic */ EnumEntries j;

            static {
                SCREENS screens = new SCREENS("CONNECT_SUCCESS", 0);
                f = screens;
                SCREENS screens2 = new SCREENS("WEARING_INSTRUCTION", 1);
                g = screens2;
                SCREENS screens3 = new SCREENS("WELCOME_SCREEN", 2);
                h = screens3;
                SCREENS[] screensArr = {screens, screens2, screens3};
                i = screensArr;
                j = EnumEntriesKt.a(screensArr);
            }

            public static SCREENS valueOf(String str) {
                return (SCREENS) Enum.valueOf(SCREENS.class, str);
            }

            public static SCREENS[] values() {
                return (SCREENS[]) i.clone();
            }
        }
    }

    static {
        boolean z = Logger.a;
        t0 = Logger.Companion.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_device_paired_set_up, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentDevicePairedSetUpBinding) viewDataBindingB).w(A());
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        budsActivityViewModelO0.t.k(Companion.SCREENS.f);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentDevicePairedSetUpBinding) viewDataBinding).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        o0().s(false);
        MutableLiveData mutableLiveData = o0().r;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.i(bool);
        o0().s.k(bool);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        budsActivityViewModelO0.t.k(Companion.SCREENS.f);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        BudsCore.Companion.a().a().m(((DevicePairedSetUpFragmentArgs) this.r0.getValue()).a.h, Attributes.T0, "JoinCommunity");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        u0();
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new DevicePairedSetUpFragment$onViewCreated$1(this, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new DevicePairedSetUpFragment$onViewCreated$2(this, null), 3);
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA3 = A();
            lifecycleOwnerA3.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new DevicePairedSetUpFragment$onViewCreated$3$1(this, baseViewModelH, null), 3);
        }
        BTDeviceDetails bTDeviceDetails = ((DevicePairedSetUpFragmentArgs) this.r0.getValue()).a;
        o0().r(false);
        o0().j.i("");
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE2 = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE2 != null ? fragmentActivityE2.getTheme() : null));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        AutoScaleTextView autoScaleTextView = ((FragmentDevicePairedSetUpBinding) viewDataBinding).z.A;
        Context contextS = s();
        autoScaleTextView.setText(contextS != null ? contextS.getString(R.string.device_paired_screen_title, bTDeviceDetails.g) : null);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentDevicePairedSetUpBinding) viewDataBinding2).z.z(bTDeviceDetails.j);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentDevicePairedSetUpBinding) viewDataBinding3).z.A(bTDeviceDetails.i);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentDevicePairedSetUpBinding) viewDataBinding4).z.C.setOnClickListener(new f(bTDeviceDetails, 1, this));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        u0();
    }

    public final void u0() {
        WindowStateManager.WindowState windowState;
        WindowStateManager.WindowState windowState2;
        int dimensionPixelSize;
        float f;
        StateFlow stateFlow;
        WindowStateManager.WindowState windowState3;
        StateFlow stateFlow2;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow2 = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow2.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextS, windowState);
        Set set = Utils.a;
        boolean zA = DisplayUtil.a(contextS);
        boolean z = true;
        boolean z2 = postureStateA.a || (Utils.m(contextS) && !zA);
        boolean zD = postureStateA.d();
        boolean zE = postureStateA.e();
        boolean zF = postureStateA.f();
        boolean z3 = !(baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState3 = (WindowStateManager.WindowState) stateFlow.getValue()) == null || !windowState3.o) || ((windowState2 = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue()) != null && windowState2.o) || contextS.getResources().getConfiguration().smallestScreenWidthDp >= 600 || (zA && DisplayUtil.b(contextS));
        boolean z4 = zA && z3;
        boolean z5 = zD || ((postureStateA.c && (!postureStateA.b || z3)) && !z4);
        int i = R.dimen.size_348dp;
        if (!z4 && (zD || zE)) {
            i = R.dimen.size_260dp;
        }
        int dimensionPixelSize2 = w().getDimensionPixelSize(i);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        MotoBudsAnimationView motoBudsAnimationView = ((FragmentDevicePairedSetUpBinding) viewDataBinding).z.z;
        ViewGroup.LayoutParams layoutParams = motoBudsAnimationView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = dimensionPixelSize2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = dimensionPixelSize2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (!zD && z5) ? w().getDimensionPixelSize(R.dimen.margin_24dp) : 0;
            if (zD) {
                f = 0.0f;
            } else {
                f = z5 ? 0.4f : 0.5f;
            }
            layoutParams2.F = f;
            motoBudsAnimationView.setLayoutParams(layoutParams2);
        }
        boolean z6 = z2 || zA;
        if (!zD && (!zA || z3)) {
            z = false;
        }
        if (z4 || zE || zF) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.size_64dp);
        } else {
            dimensionPixelSize = (z6 && z) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.size_32dp);
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ConstraintLayout constraintLayout = ((FragmentDevicePairedSetUpBinding) viewDataBinding2).z.B;
        if (constraintLayout != null) {
            constraintLayout.setPadding(dimensionPixelSize, zD ? 0 : w().getDimensionPixelSize(R.dimen.size_0dp), dimensionPixelSize, constraintLayout.getPaddingBottom());
        }
    }

    public final void v0(BTDeviceDetails bTDeviceDetails) {
        Log.d(t0, "launchBudsDetailedActivity: device: " + bTDeviceDetails + " first launch: null");
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.s0;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String str = bTDeviceDetails.h;
        if (!motoBudsPreferencesManager.j(str) && D()) {
            String str2 = bTDeviceDetails.i;
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            if (!Intrinsics.a(str2, "XT2545-1")) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.bluetooth.device.extra.DEVICE", bTDeviceDetails.f);
                bundle.putString("extra_model", bTDeviceDetails.i);
                bundle.putString("extra_color", bTDeviceDetails.j);
                FragmentKt.a(this).c(R.id.fragment_setup, bundle, null);
                return;
            }
        }
        if (D()) {
            if (Intrinsics.a(b0().getIntent().getAction(), "action_launch_from_pairing")) {
                Intent intent = new Intent(d0(), (Class<?>) HomeActivity.class);
                intent.putExtra("macAddress", str);
                intent.setAction("action_launch_from_pairing");
                l0(intent);
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("macAddress", str);
                b0().setResult(-1, intent2);
            }
            b0().finish();
        }
    }
}
