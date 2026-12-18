package com.motorola.motobuds.ui.fragment.gesturetutorial;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.DoubleTapState;
import com.motorola.motobuds.adapters.GestureTutorialsPagerAdapter;
import com.motorola.motobuds.adapters.SingleTapState;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.databinding.FragmentGestureTutorialBinding;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import com.motorola.motobuds.viewmodel.TutorialState;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.c7;
import defpackage.d8;
import defpackage.ed;
import defpackage.ia;
import defpackage.zc;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/gesturetutorial/TwsGestureTutorialFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentGestureTutorialBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class TwsGestureTutorialFragment extends Hilt_TwsGestureTutorialFragment<FragmentGestureTutorialBinding> {
    public static final String v0;
    public GestureTutorialsViewModel r0;
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public MotoBudsPreferencesManager t0;
    public BudsFeatureManager u0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/gesturetutorial/TwsGestureTutorialFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "TRY_AGAIN_DIALOG_REQUEST_KEY", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        v0 = Logger.Companion.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_gesture_tutorial, viewGroup, false, null);
        this.r0 = (GestureTutorialsViewModel) new ViewModelProvider(this).a(Reflection.a(GestureTutorialsViewModel.class));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        FragmentGestureTutorialBinding fragmentGestureTutorialBinding = (FragmentGestureTutorialBinding) viewDataBinding;
        if (this.r0 == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        fragmentGestureTutorialBinding.z(u0());
        fragmentGestureTutorialBinding.w(A());
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.view_tutorials);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        View view = ((FragmentGestureTutorialBinding) viewDataBinding2).j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void M() {
        this.M = true;
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.t0;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String address = u0().B().getAddress();
        address.getClass();
        motoBudsPreferencesManager.r(address);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() throws Throwable {
        super.N();
        if (b0().isChangingConfigurations()) {
            return;
        }
        Log.d(v0, "stopDemoMode: ");
        GestureTutorialsViewModel gestureTutorialsViewModel = this.r0;
        if (gestureTutorialsViewModel == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        String address = u0().B().getAddress();
        address.getClass();
        gestureTutorialsViewModel.s(0, address);
        u0().l0.t();
        u0().o0.i(null);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        o0().r(false);
        v0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) throws Throwable {
        view.getClass();
        super.X(view, bundle);
        String str = (String) u0().n1.g;
        if (str == null) {
            str = "";
        }
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        GestureTutorialsViewModel gestureTutorialsViewModel = this.r0;
        if (gestureTutorialsViewModel == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        gestureTutorialsViewModel.j = str;
        BudsFeatureManager budsFeatureManager = this.u0;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        boolean zH = budsFeatureManager.h(str, GestureType.SingleTap.b);
        GestureTutorialsViewModel gestureTutorialsViewModel2 = this.r0;
        if (gestureTutorialsViewModel2 == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        int i = 0;
        gestureTutorialsViewModel2.q(zH ? new TutorialState.SingleTapStep(false) : new TutorialState.DoubleTapStep(false));
        Context contextD0 = d0();
        BudsFeatureManager budsFeatureManager2 = this.u0;
        if (budsFeatureManager2 == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        GestureTutorialsPagerAdapter gestureTutorialsPagerAdapter = new GestureTutorialsPagerAdapter(contextD0, str, budsFeatureManager2);
        View viewFindViewById = view.findViewById(R.id.vpMain);
        viewFindViewById.getClass();
        ViewPager viewPager = (ViewPager) viewFindViewById;
        viewPager.setAdapter(gestureTutorialsPagerAdapter);
        viewPager.setOnTouchListener(new c7(1));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureTutorialBinding) viewDataBinding).A.setOnClickListener(new ed(this, i));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentGestureTutorialBinding) viewDataBinding2).B.setOnClickListener(new ed(this, 1));
        GestureTutorialsViewModel gestureTutorialsViewModel3 = this.r0;
        if (gestureTutorialsViewModel3 == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        String address = u0().B().getAddress();
        address.getClass();
        DeviceClientImpl deviceClientImpl = gestureTutorialsViewModel3.i;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        BudsConfig budsConfigM = deviceClientImpl.m(0, address);
        Integer numValueOf = budsConfigM == null ? null : Integer.valueOf(budsConfigM.getC());
        if (numValueOf == null || numValueOf.intValue() != 1) {
            Log.d(v0, "startDemoMode: ");
            GestureTutorialsViewModel gestureTutorialsViewModel4 = this.r0;
            if (gestureTutorialsViewModel4 == null) {
                Intrinsics.f("mViewModel");
                throw null;
            }
            String address2 = u0().B().getAddress();
            address2.getClass();
            gestureTutorialsViewModel4.s(1, address2);
        }
        v0();
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new TwsGestureTutorialFragment$onViewCreated$4$1(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new TwsGestureTutorialFragment$onViewCreated$5(this, null), 3);
        String str2 = (String) u0().n1.g;
        String str3 = str2 != null ? str2 : "";
        GestureTutorialsViewModel gestureTutorialsViewModel5 = this.r0;
        if (gestureTutorialsViewModel5 == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        gestureTutorialsViewModel5.l.e(A(), new TwsGestureTutorialFragment$sam$androidx_lifecycle_Observer$0(new zc(viewPager, 1, this)));
        GestureTutorialsViewModel gestureTutorialsViewModel6 = this.r0;
        if (gestureTutorialsViewModel6 == null) {
            Intrinsics.f("mViewModel");
            throw null;
        }
        gestureTutorialsViewModel6.n.e(A(), new TwsGestureTutorialFragment$sam$androidx_lifecycle_Observer$0(new d8(27, this)));
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new TwsGestureTutorialFragment$setupObservers$3(this, str3, null), 3);
        LifecycleOwner lifecycleOwnerA4 = A();
        lifecycleOwnerA4.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA4), null, null, new TwsGestureTutorialFragment$setupObservers$4(this, str3, null), 3);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        v0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        String strX = x(R.string.try_again_gesture_tutorials);
        strX.getClass();
        final int i = 0;
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(d0(), 0);
        AlertController.AlertParams alertParams = materialAlertDialogBuilder.a;
        alertParams.d = alertParams.a.getText(R.string.try_again_title);
        materialAlertDialogBuilder.d(strX, new DialogInterface.OnClickListener(this) { // from class: fd
            public final /* synthetic */ TwsGestureTutorialFragment g;

            {
                this.g = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) throws Throwable {
                int i3 = i;
                TwsGestureTutorialFragment twsGestureTutorialFragment = this.g;
                switch (i3) {
                    case 0:
                        String str = TwsGestureTutorialFragment.v0;
                        twsGestureTutorialFragment.n0();
                        GestureTutorialsViewModel gestureTutorialsViewModel = twsGestureTutorialFragment.r0;
                        if (gestureTutorialsViewModel == null) {
                            Intrinsics.f("mViewModel");
                            throw null;
                        }
                        String address = twsGestureTutorialFragment.u0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.s(1, address);
                        twsGestureTutorialFragment.u0().l0.f(Boolean.TRUE);
                        return;
                    default:
                        String str2 = TwsGestureTutorialFragment.v0;
                        twsGestureTutorialFragment.n0();
                        twsGestureTutorialFragment.v().X();
                        return;
                }
            }
        });
        final int i2 = 1;
        materialAlertDialogBuilder.c(new DialogInterface.OnClickListener(this) { // from class: fd
            public final /* synthetic */ TwsGestureTutorialFragment g;

            {
                this.g = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) throws Throwable {
                int i4 = i2;
                TwsGestureTutorialFragment twsGestureTutorialFragment = this.g;
                switch (i4) {
                    case 0:
                        String str = TwsGestureTutorialFragment.v0;
                        twsGestureTutorialFragment.n0();
                        GestureTutorialsViewModel gestureTutorialsViewModel = twsGestureTutorialFragment.r0;
                        if (gestureTutorialsViewModel == null) {
                            Intrinsics.f("mViewModel");
                            throw null;
                        }
                        String address = twsGestureTutorialFragment.u0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.s(1, address);
                        twsGestureTutorialFragment.u0().l0.f(Boolean.TRUE);
                        return;
                    default:
                        String str2 = TwsGestureTutorialFragment.v0;
                        twsGestureTutorialFragment.n0();
                        twsGestureTutorialFragment.v().X();
                        return;
                }
            }
        });
        alertParams.m = new ia(3, this);
        AlertDialog alertDialogA = materialAlertDialogBuilder.a();
        alertDialogA.show();
        this.j0 = alertDialogA;
    }

    public final BudsDetailedInfoViewModel u0() {
        return (BudsDetailedInfoViewModel) this.s0.getValue();
    }

    public final void v0() {
        WindowStateManager.WindowState windowState;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        boolean zC = PostureState.Companion.a(contextS, windowState).c();
        int dimensionPixelSize = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_140dp);
        int dimensionPixelSize2 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_32dp);
        int dimensionPixelSize3 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_24dp);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ViewGroup.LayoutParams layoutParams = ((FragmentGestureTutorialBinding) viewDataBinding).G.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && marginLayoutParams.topMargin != dimensionPixelSize) {
            marginLayoutParams.topMargin = dimensionPixelSize;
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding2).G.setLayoutParams(marginLayoutParams);
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ViewGroup.LayoutParams layoutParams2 = ((FragmentGestureTutorialBinding) viewDataBinding3).H.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null && marginLayoutParams2.topMargin != dimensionPixelSize2) {
            marginLayoutParams2.topMargin = dimensionPixelSize2;
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding4).H.setLayoutParams(marginLayoutParams2);
        }
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ViewGroup.LayoutParams layoutParams3 = ((FragmentGestureTutorialBinding) viewDataBinding5).K.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null && marginLayoutParams3.topMargin != dimensionPixelSize3) {
            marginLayoutParams3.topMargin = dimensionPixelSize3;
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding6).K.setLayoutParams(marginLayoutParams3);
        }
        int dimensionPixelSize4 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_60dp);
        int dimensionPixelSize5 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_12dp);
        int dimensionPixelSize6 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_12dp);
        int dimensionPixelSize7 = w().getDimensionPixelSize(R.dimen.size_12dp);
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ViewGroup.LayoutParams layoutParams4 = ((FragmentGestureTutorialBinding) viewDataBinding7).F.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null && marginLayoutParams4.topMargin != dimensionPixelSize4) {
            marginLayoutParams4.topMargin = dimensionPixelSize4;
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding8).F.setLayoutParams(marginLayoutParams4);
        }
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ViewGroup.LayoutParams layoutParams5 = ((FragmentGestureTutorialBinding) viewDataBinding9).J.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (marginLayoutParams5 != null && marginLayoutParams5.topMargin != dimensionPixelSize5) {
            marginLayoutParams5.topMargin = dimensionPixelSize5;
            ViewDataBinding viewDataBinding10 = this.l0;
            viewDataBinding10.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding10).J.setLayoutParams(marginLayoutParams5);
        }
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        ViewGroup.LayoutParams layoutParams6 = ((FragmentGestureTutorialBinding) viewDataBinding11).I.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams6 != null && marginLayoutParams6.topMargin != dimensionPixelSize6) {
            marginLayoutParams6.topMargin = dimensionPixelSize6;
            ViewDataBinding viewDataBinding12 = this.l0;
            viewDataBinding12.getClass();
            ((FragmentGestureTutorialBinding) viewDataBinding12).I.setLayoutParams(marginLayoutParams6);
        }
        ViewDataBinding viewDataBinding13 = this.l0;
        viewDataBinding13.getClass();
        MaterialButton materialButton = ((FragmentGestureTutorialBinding) viewDataBinding13).A;
        ViewDataBinding viewDataBinding14 = this.l0;
        viewDataBinding14.getClass();
        for (MaterialButton materialButton2 : CollectionsKt.H(materialButton, ((FragmentGestureTutorialBinding) viewDataBinding14).B)) {
            ViewGroup.LayoutParams layoutParams7 = materialButton2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            if (marginLayoutParams7 != null && marginLayoutParams7.bottomMargin != dimensionPixelSize7) {
                marginLayoutParams7.bottomMargin = dimensionPixelSize7;
                materialButton2.setLayoutParams(marginLayoutParams7);
            }
        }
    }

    public final void w0(boolean z, boolean z2) {
        Object obj;
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        PagerAdapter adapter = ((FragmentGestureTutorialBinding) viewDataBinding).K.getAdapter();
        GestureTutorialsPagerAdapter gestureTutorialsPagerAdapter = adapter instanceof GestureTutorialsPagerAdapter ? (GestureTutorialsPagerAdapter) adapter : null;
        if (gestureTutorialsPagerAdapter == null) {
            return;
        }
        if (z) {
            SingleTapState singleTapState = new SingleTapState();
            singleTapState.a = z2;
            obj = singleTapState;
        } else {
            DoubleTapState doubleTapState = new DoubleTapState();
            doubleTapState.a = z2;
            obj = doubleTapState;
        }
        gestureTutorialsPagerAdapter.k(0, obj);
    }
}
