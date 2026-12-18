package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.NavArgsLazy;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.FragmentTutorialContainerBinding;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.dd;
import defpackage.e3;
import defpackage.h9;
import defpackage.p2;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/TutorialContainerFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentTutorialContainerBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class TutorialContainerFragment extends Hilt_TutorialContainerFragment<FragmentTutorialContainerBinding> {
    public final NavArgsLazy r0 = new NavArgsLazy(Reflection.a(TutorialContainerFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.TutorialContainerFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TutorialContainerFragment tutorialContainerFragment = this.f;
            Bundle bundle = tutorialContainerFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(tutorialContainerFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public MotoBudsPreferencesManager s0;

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_tutorial_container, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentTutorialContainerBinding) viewDataBindingB).w(this);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentTutorialContainerBinding) viewDataBinding).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        u0();
        BudsCore.Companion.a().a().m(((TutorialContainerFragmentArgs) this.r0.getValue()).a.h, Attributes.T0, "WelcomeTutorial");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().s(false);
        BTDeviceDetails bTDeviceDetails = ((TutorialContainerFragmentArgs) this.r0.getValue()).a;
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String str = bTDeviceDetails.g;
        if (str == null) {
            str = "";
        }
        String strY = y(R.string.tutorial_toolbar_txt, str);
        strY.getClass();
        budsActivityViewModelO0.j.i(strY);
        int i = 1;
        o0().r(true);
        u0();
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new TutorialContainerFragment$onViewCreated$1$1(this, baseViewModelH, null), 3);
            LifecycleOwner lifecycleOwnerA2 = A();
            lifecycleOwnerA2.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new TutorialContainerFragment$onViewCreated$1$2(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new TutorialContainerFragment$onViewCreated$2(this, null), 3);
        LifecycleOwner lifecycleOwnerA4 = A();
        lifecycleOwnerA4.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA4), null, null, new TutorialContainerFragment$onViewCreated$3(this, null), 3);
        Button button = (Button) view.findViewById(R.id.next_button);
        button.setSelected(DisplayUtil.c(d0()));
        ViewCompat.E(button, new defpackage.f(15, this));
        view.post(new dd(this, i));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentTutorialContainerBinding) viewDataBinding).A.setOnClickListener(new p2(this, 6, bTDeviceDetails));
        String str2 = bTDeviceDetails.i;
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        boolean zA = Intrinsics.a(str2, "XT2545-1");
        ViewDataBinding viewDataBinding2 = this.l0;
        if (!zA) {
            viewDataBinding2.getClass();
            ((FragmentTutorialContainerBinding) viewDataBinding2).z.setVisibility(0);
            return;
        }
        viewDataBinding2.getClass();
        ((FragmentTutorialContainerBinding) viewDataBinding2).z.setVisibility(8);
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.s0;
        if (motoBudsPreferencesManager != null) {
            e3.x(motoBudsPreferencesManager, "show_moto_ai_dialog", false);
        } else {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentTutorialContainerBinding) viewDataBinding).j.post(new dd(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    public final void u0() {
        FragmentTutorialContainerBinding fragmentTutorialContainerBinding;
        WindowStateManager.WindowState windowState;
        boolean z;
        boolean z2;
        boolean z3;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null || (fragmentTutorialContainerBinding = (FragmentTutorialContainerBinding) this.l0) == null) {
            return;
        }
        MarqueeMaterialButton marqueeMaterialButton = fragmentTutorialContainerBinding.A;
        LinearLayoutCompat linearLayoutCompat = fragmentTutorialContainerBinding.B;
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextS, windowState);
        boolean z4 = true;
        if (postureStateA.e) {
            z = true;
        } else {
            Set set = Utils.a;
            if (DisplayUtil.a(contextS)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (postureStateA.a) {
            z2 = true;
        } else {
            Set set2 = Utils.a;
            if (Utils.v(contextS) || z) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (postureStateA.b()) {
            z3 = true;
        } else {
            if (z) {
                Set set3 = Utils.a;
                if (DisplayUtil.b(contextS)) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (!postureStateA.b) {
            if (z) {
                Set set4 = Utils.a;
                if (DisplayUtil.b(contextS)) {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
        }
        if (z2 && z3) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_24dp);
        }
        if (z2 && z3) {
            dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize2 = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        if (linearLayoutCompat.getPaddingStart() != dimensionPixelSize || linearLayoutCompat.getPaddingEnd() != dimensionPixelSize) {
            linearLayoutCompat.setPaddingRelative(dimensionPixelSize, linearLayoutCompat.getPaddingTop(), dimensionPixelSize, linearLayoutCompat.getPaddingBottom());
        }
        ViewGroup.LayoutParams layoutParams = marqueeMaterialButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (marginLayoutParams.getMarginStart() == dimensionPixelSize2 && marginLayoutParams.getMarginEnd() == dimensionPixelSize2) {
                return;
            }
            marginLayoutParams.setMarginStart(dimensionPixelSize2);
            marginLayoutParams.setMarginEnd(dimensionPixelSize2);
            marqueeMaterialButton.setLayoutParams(marginLayoutParams);
        }
    }
}
