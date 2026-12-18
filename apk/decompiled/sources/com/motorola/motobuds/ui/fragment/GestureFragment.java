package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.GestureControlsAdapter;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.databinding.FragmentGestureBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentGestureBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class GestureFragment extends Hilt_GestureFragment<FragmentGestureBinding> {
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(GestureControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public TabLayoutMediator t0;
    public BudsFeatureManager u0;

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_gesture, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentGestureBinding) viewDataBindingB).z((GestureControlsViewModel) this.r0.getValue());
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.gestures_title);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureBinding) viewDataBinding).w(A());
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        return ((FragmentGestureBinding) viewDataBinding2).j;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureBinding) viewDataBinding).C.setAdapter(null);
        TabLayoutMediator tabLayoutMediator = this.t0;
        if (tabLayoutMediator != null) {
            RecyclerView.Adapter adapter = tabLayoutMediator.d;
            if (adapter != null) {
                adapter.v(tabLayoutMediator.h);
                tabLayoutMediator.h = null;
            }
            TabLayout tabLayout = tabLayoutMediator.a;
            tabLayout.P.remove(tabLayoutMediator.g);
            tabLayoutMediator.b.f(tabLayoutMediator.f);
            tabLayoutMediator.g = null;
            tabLayoutMediator.f = null;
            tabLayoutMediator.d = null;
            tabLayoutMediator.e = false;
        }
        this.t0 = null;
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = ((BudsDetailedInfoViewModel) this.s0.getValue()).B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "GestureTabs");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        boolean z;
        view.getClass();
        super.X(view, bundle);
        ViewModelLazy viewModelLazy = this.s0;
        String strValueOf = String.valueOf(((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.g);
        BudsFeatureManager budsFeatureManager = this.u0;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        boolean zI = budsFeatureManager.i(strValueOf);
        BudsFeatureManager budsFeatureManager2 = this.u0;
        if (budsFeatureManager2 == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        if (budsFeatureManager2.h(strValueOf, GestureType.BothLongTap.b)) {
            if (!zI) {
                BudsFeatureManager budsFeatureManager3 = this.u0;
                if (budsFeatureManager3 == null) {
                    Intrinsics.f("budsFeatureManager");
                    throw null;
                }
                if (!budsFeatureManager3.f(strValueOf, BudsFeature.AUDIO_SHARING, null)) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        TabLayout tabLayout = ((FragmentGestureBinding) viewDataBinding).B;
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        TabLayout.Tab tabI = ((FragmentGestureBinding) viewDataBinding2).B.i();
        tabI.a(R.string.left_gesture_text);
        tabLayout.b(tabI, tabLayout.g.isEmpty());
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        TabLayout tabLayout2 = ((FragmentGestureBinding) viewDataBinding3).B;
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        TabLayout.Tab tabI2 = ((FragmentGestureBinding) viewDataBinding4).B.i();
        tabI2.a(R.string.right_gesture_text);
        tabLayout2.b(tabI2, tabLayout2.g.isEmpty());
        if (z) {
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            TabLayout tabLayout3 = ((FragmentGestureBinding) viewDataBinding5).B;
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            TabLayout.Tab tabI3 = ((FragmentGestureBinding) viewDataBinding6).B.i();
            tabI3.a(R.string.both_text);
            tabLayout3.b(tabI3, tabLayout3.g.isEmpty());
        }
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentGestureBinding) viewDataBinding7).B.setTabGravity(0);
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ViewPager2 viewPager2 = ((FragmentGestureBinding) viewDataBinding8).C;
        viewPager2.getClass();
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        final TabLayout tabLayout4 = ((FragmentGestureBinding) viewDataBinding9).B;
        tabLayout4.getClass();
        FragmentManager fragmentManagerR = r();
        fragmentManagerR.getClass();
        LifecycleRegistry lifecycleRegistry = this.Y;
        lifecycleRegistry.getClass();
        viewPager2.setAdapter(new GestureControlsAdapter(fragmentManagerR, lifecycleRegistry, z));
        Bundle bundle2 = this.l;
        int i = bundle2 != null ? bundle2.getInt("page_index", 0) : 0;
        if (i >= 0 && i < 3) {
            viewPager2.d(i, false);
        }
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        ((FragmentGestureBinding) viewDataBinding10).A.z.setModelId(String.valueOf(((BudsDetailedInfoViewModel) viewModelLazy.getValue()).n1.g));
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        ((FragmentGestureBinding) viewDataBinding11).A.z.setColorId(String.valueOf(((BudsDetailedInfoViewModel) viewModelLazy.getValue()).p1.g));
        ViewDataBinding viewDataBinding12 = this.l0;
        viewDataBinding12.getClass();
        ((FragmentGestureBinding) viewDataBinding12).A.z.setAnimationSrc(AssetManagerUtil.ANIMATION.GESTURE_LEFT);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout4, viewPager2, new defpackage.f(8, z ? new String[]{w().getString(R.string.left_gesture_text), w().getString(R.string.right_gesture_text), w().getString(R.string.both_text)} : new String[]{w().getString(R.string.left_gesture_text), w().getString(R.string.right_gesture_text)}));
        this.t0 = tabLayoutMediator;
        tabLayoutMediator.a();
        tabLayout4.a(new TabLayout.OnTabSelectedListener() { // from class: com.motorola.motobuds.ui.fragment.GestureFragment$onViewCreated$2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void a(TabLayout.Tab tab) {
                tab.getClass();
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void b(TabLayout.Tab tab) {
                tab.getClass();
                int selectedTabPosition = tabLayout4.getSelectedTabPosition();
                GestureFragment gestureFragment = this;
                if (selectedTabPosition == 0) {
                    ViewDataBinding viewDataBinding13 = gestureFragment.l0;
                    viewDataBinding13.getClass();
                    ((FragmentGestureBinding) viewDataBinding13).A.z.setAnimationSrc(AssetManagerUtil.ANIMATION.GESTURE_LEFT);
                } else if (selectedTabPosition == 1) {
                    ViewDataBinding viewDataBinding14 = gestureFragment.l0;
                    viewDataBinding14.getClass();
                    ((FragmentGestureBinding) viewDataBinding14).A.z.setAnimationSrc(AssetManagerUtil.ANIMATION.GESTURE_RIGHT);
                } else {
                    if (selectedTabPosition != 2) {
                        return;
                    }
                    ViewDataBinding viewDataBinding15 = gestureFragment.l0;
                    viewDataBinding15.getClass();
                    ((FragmentGestureBinding) viewDataBinding15).A.z.setAnimationSrc(AssetManagerUtil.ANIMATION.GESTURE_BOTH);
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void c(TabLayout.Tab tab) {
                tab.getClass();
            }
        });
    }
}
