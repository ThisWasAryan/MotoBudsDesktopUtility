package com.motorola.motobuds.ui.fragment;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.databinding.FragmentEqualizerBinding;
import com.motorola.motobuds.event.EQEventBus;
import com.motorola.motobuds.layouts.GeqView;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.EqualizerFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.h9;
import defpackage.q1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/EqualizerFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentEqualizerBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class EqualizerFragment extends Hilt_EqualizerFragment<FragmentEqualizerBinding> {
    public EqualizerViewModel r0;
    public int s0 = 4;
    public final ViewModelLazy t0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final NavArgsLazy u0 = new NavArgsLazy(Reflection.a(EqualizerFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.EqualizerFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            EqualizerFragment equalizerFragment = this.f;
            Bundle bundle = equalizerFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(equalizerFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public EQEventBus v0;

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        this.r0 = (EqualizerViewModel) new ViewModelProvider(this).a(Reflection.a(EqualizerViewModel.class));
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_equalizer, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.equalizer);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        o0().t(true);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        FragmentEqualizerBinding fragmentEqualizerBinding = (FragmentEqualizerBinding) viewDataBinding;
        EqualizerViewModel equalizerViewModel = this.r0;
        if (equalizerViewModel == null) {
            Intrinsics.f("viewModel");
            throw null;
        }
        fragmentEqualizerBinding.z(equalizerViewModel);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        GeqView geqView = ((FragmentEqualizerBinding) viewDataBinding2).A;
        EqualizerViewModel equalizerViewModel2 = this.r0;
        if (equalizerViewModel2 == null) {
            Intrinsics.f("viewModel");
            throw null;
        }
        geqView.setViewModel(equalizerViewModel2);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentEqualizerBinding) viewDataBinding3).w(this);
        String str = (String) u0().n1.g;
        EqualizerViewModel equalizerViewModel3 = this.r0;
        if (equalizerViewModel3 == null) {
            Intrinsics.f("viewModel");
            throw null;
        }
        MutableLiveData mutableLiveData = equalizerViewModel3.r;
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        mutableLiveData.k(Boolean.valueOf(Intrinsics.a(str, "XT2645-1")));
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentEqualizerBinding) viewDataBinding4).A.setViolin(Intrinsics.a(str, "XT2645-1"));
        u0().Z.e(A(), new EqualizerFragment$sam$androidx_lifecycle_Observer$0(new q1(this, 14, str)));
        EqualizerViewModel equalizerViewModel4 = this.r0;
        if (equalizerViewModel4 == null) {
            Intrinsics.f("viewModel");
            throw null;
        }
        equalizerViewModel4.q(this.s0, ((EqualizerFragmentArgs) this.u0.getValue()).a, false);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        View view = ((FragmentEqualizerBinding) viewDataBinding5).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        o0().t(false);
        u0().E0.k(Boolean.FALSE);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = u0().B().getAddress();
        if (address != null) {
            BudsCore.Companion.a().a().m(address, Attributes.T0, "Equalizer");
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        boolean z = (w().getConfiguration().uiMode & 48) == 32;
        ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
        int iA = BudsAccentColorManager.a((String) u0().n1.g, (String) u0().p1.g, z);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ViewParent parent = ((FragmentEqualizerBinding) viewDataBinding).z.A.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
            frameLayout.setBackground(AssetManagerUtil.a(d0(), iA));
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ViewParent parent2 = ((FragmentEqualizerBinding) viewDataBinding2).z.z.getParent();
        FrameLayout frameLayout2 = parent2 instanceof FrameLayout ? (FrameLayout) parent2 : null;
        if (frameLayout2 != null) {
            AssetManagerUtil assetManagerUtil2 = AssetManagerUtil.a;
            frameLayout2.setBackground(AssetManagerUtil.a(d0(), iA));
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ViewParent parent3 = ((FragmentEqualizerBinding) viewDataBinding3).z.D.getParent();
        FrameLayout frameLayout3 = parent3 instanceof FrameLayout ? (FrameLayout) parent3 : null;
        if (frameLayout3 != null) {
            AssetManagerUtil assetManagerUtil3 = AssetManagerUtil.a;
            frameLayout3.setBackground(AssetManagerUtil.a(d0(), iA));
        }
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ViewParent parent4 = ((FragmentEqualizerBinding) viewDataBinding4).z.B.getParent();
        FrameLayout frameLayout4 = parent4 instanceof FrameLayout ? (FrameLayout) parent4 : null;
        if (frameLayout4 != null) {
            AssetManagerUtil assetManagerUtil4 = AssetManagerUtil.a;
            frameLayout4.setBackground(AssetManagerUtil.a(d0(), iA));
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[]{-16842912}}, new int[]{iA, z ? Color.parseColor("#FFFFFF") : Color.parseColor("#5E5E5E")});
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentEqualizerBinding) viewDataBinding5).z.C.setButtonTintList(colorStateList);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentEqualizerBinding) viewDataBinding6).A.setCurveColor(iA);
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentEqualizerBinding) viewDataBinding7).A.getLabelResetView().setOnClickListener(new e2(7, this));
        u0().E0.k(Boolean.TRUE);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new EqualizerFragment$onViewCreated$2(this, null), 3);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new EqualizerFragment$onViewCreated$3(this, null), 3);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        String strX = x(R.string.menu_reset_equalizer_message);
        strX.getClass();
        builder.b = strX;
        String strX2 = x(R.string.menu_reset_equalizer);
        strX2.getClass();
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: w5
            public final /* synthetic */ EqualizerFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                Unit unit = Unit.a;
                EqualizerFragment equalizerFragment = this.g;
                switch (i2) {
                    case 0:
                        EqualizerViewModel equalizerViewModel = equalizerFragment.r0;
                        if (equalizerViewModel == null) {
                            Intrinsics.f("viewModel");
                            throw null;
                        }
                        equalizerViewModel.s(equalizerFragment.s0);
                        equalizerFragment.n0();
                        return unit;
                    case 1:
                        equalizerFragment.n0();
                        return unit;
                    default:
                        equalizerFragment.n0();
                        return unit;
                }
            }
        };
        builder.g = strX2;
        builder.k = function0;
        String strX3 = x(R.string.cancel_title);
        strX3.getClass();
        final int i2 = 1;
        Function0 function1 = new Function0(this) { // from class: w5
            public final /* synthetic */ EqualizerFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                Unit unit = Unit.a;
                EqualizerFragment equalizerFragment = this.g;
                switch (i3) {
                    case 0:
                        EqualizerViewModel equalizerViewModel = equalizerFragment.r0;
                        if (equalizerViewModel == null) {
                            Intrinsics.f("viewModel");
                            throw null;
                        }
                        equalizerViewModel.s(equalizerFragment.s0);
                        equalizerFragment.n0();
                        return unit;
                    case 1:
                        equalizerFragment.n0();
                        return unit;
                    default:
                        equalizerFragment.n0();
                        return unit;
                }
            }
        };
        builder.h = strX3;
        builder.l = function1;
        final int i3 = 2;
        builder.m = new Function0(this) { // from class: w5
            public final /* synthetic */ EqualizerFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                Unit unit = Unit.a;
                EqualizerFragment equalizerFragment = this.g;
                switch (i4) {
                    case 0:
                        EqualizerViewModel equalizerViewModel = equalizerFragment.r0;
                        if (equalizerViewModel == null) {
                            Intrinsics.f("viewModel");
                            throw null;
                        }
                        equalizerViewModel.s(equalizerFragment.s0);
                        equalizerFragment.n0();
                        return unit;
                    case 1:
                        equalizerFragment.n0();
                        return unit;
                    default:
                        equalizerFragment.n0();
                        return unit;
                }
            }
        };
        builder.i = false;
        this.k0 = builder.a();
    }

    public final BudsDetailedInfoViewModel u0() {
        return (BudsDetailedInfoViewModel) this.t0.getValue();
    }
}
