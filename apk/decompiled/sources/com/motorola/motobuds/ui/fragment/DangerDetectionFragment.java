package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.databinding.FragmentDangerDetectionBinding;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DangerDetectionFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentDangerDetectionBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class DangerDetectionFragment extends Hilt_DangerDetectionFragment<FragmentDangerDetectionBinding> {
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.DangerDetectionFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.DangerDetectionFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.DangerDetectionFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_danger_detection, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        View view = ((FragmentDangerDetectionBinding) viewDataBindingB).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        o0().p(0);
        FragmentActivity fragmentActivityE = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.d0();
        }
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = ((BudsDetailedInfoViewModel) this.r0.getValue()).B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "DangerDetection");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        final FragmentActivity fragmentActivityB0 = b0();
        final Window window = fragmentActivityB0.getWindow();
        final View viewFindViewById = fragmentActivityB0.findViewById(R.id.mb_parent_cl);
        final int statusBarColor = window.getStatusBarColor();
        final int navigationBarColor = window.getNavigationBarColor();
        final Drawable background = viewFindViewById != null ? viewFindViewById.getBackground() : null;
        A().getK().a(new DefaultLifecycleObserver() { // from class: com.motorola.motobuds.ui.fragment.DangerDetectionFragment$onViewCreated$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public final void F(LifecycleOwner lifecycleOwner) {
                if (fragmentActivityB0.isChangingConfigurations()) {
                    return;
                }
                int i = statusBarColor;
                Window window2 = window;
                window2.setStatusBarColor(i);
                window2.setNavigationBarColor(navigationBarColor);
                View view2 = viewFindViewById;
                if (view2 != null) {
                    view2.setBackground(background);
                }
            }
        });
        int iC = ContextCompat.c(d0(), R.color.dynamic_surface);
        o0().p(iC);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(iC);
        }
        window.setStatusBarColor(iC);
        window.setNavigationBarColor(iC);
        o0().r(true);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.danger_detection_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ((BudsDetailedInfoViewModel) this.r0.getValue()).z0.e(A(), new DangerDetectionFragment$sam$androidx_lifecycle_Observer$0(new defpackage.c(15, this)));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentDangerDetectionBinding) viewDataBinding).z.setOnClickListener(new e2(4, this));
    }

    public final void u0(boolean z) {
        Context contextD0 = d0();
        boolean z2 = (w().getConfiguration().uiMode & 48) == 32;
        ViewModelLazy viewModelLazy = this.r0;
        String str = (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.g;
        String str2 = (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).p1.g;
        if (z) {
            int iC = ContextCompat.c(contextD0, R.color.dynamic_surface_container);
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentDangerDetectionBinding) viewDataBinding).A.setTextColor(iC);
            int iA = BudsAccentColorManager.a(str, str2, z2);
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentDangerDetectionBinding) viewDataBinding2).z.setCardBackgroundColor(iA);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentDangerDetectionBinding) viewDataBinding3).A.setThumbTintList(ColorStateList.valueOf(iA));
            int iA2 = BudsAccentColorManager.a(str, str2, !z2);
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentDangerDetectionBinding) viewDataBinding4).A.setTrackTintList(ColorStateList.valueOf(iA2));
            return;
        }
        int iC2 = ContextCompat.c(contextD0, R.color.dynamic_on_surface);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentDangerDetectionBinding) viewDataBinding5).A.setTextColor(iC2);
        int iC3 = ContextCompat.c(contextD0, R.color.dynamic_surface_container_high);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentDangerDetectionBinding) viewDataBinding6).z.setCardBackgroundColor(iC3);
        int iC4 = ContextCompat.c(contextD0, R.color.dynamic_on_surface_variant);
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentDangerDetectionBinding) viewDataBinding7).A.setThumbTintList(ColorStateList.valueOf(iC4));
        int iC5 = ContextCompat.c(contextD0, R.color.dynamic_surface_container_high);
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ((FragmentDangerDetectionBinding) viewDataBinding8).A.setTrackTintList(ColorStateList.valueOf(iC5));
    }
}
