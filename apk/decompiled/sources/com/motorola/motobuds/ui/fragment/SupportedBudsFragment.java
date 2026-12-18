package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.OnBackPressedCallback;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.SupportedBudsAdapter;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentSupportedBudsBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.SupportedBudsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.d8;
import defpackage.r;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SupportedBudsFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentSupportedBudsBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SupportedBudsFragment extends Hilt_SupportedBudsFragment<FragmentSupportedBudsBinding> {
    public final ViewModelLazy r0;
    public SupportedBudsAdapter s0;

    public SupportedBudsFragment() {
        final SupportedBudsFragment$special$$inlined$viewModels$default$1 supportedBudsFragment$special$$inlined$viewModels$default$1 = new SupportedBudsFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) supportedBudsFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.r0 = new ViewModelLazy(Reflection.a(SupportedBudsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelProvider.Factory factoryI;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazyA.getValue();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return (hasDefaultViewModelProviderFactory == null || (factoryI = hasDefaultViewModelProviderFactory.i()) == null) ? this.g.i() : factoryI;
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazyA.getValue();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.j() : CreationExtras.Empty.b;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_supported_buds, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentSupportedBudsBinding) viewDataBindingB).w(this);
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$onCreateView$callback$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void e() {
                this.d.b0().finishAffinity();
            }
        };
        if (Intrinsics.a(b0().getIntent().getAction(), "com.motorola.motobuds.START_PAIRING")) {
            b0().getH().a(this, onBackPressedCallback);
        }
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentSupportedBudsBinding) viewDataBinding).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSupportedBudsBinding) viewDataBinding).z.setAdapter(null);
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        u0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String string = d0().getString(R.string.set_up_supported_device_title);
        string.getClass();
        budsActivityViewModelO0.j.i(string);
        final Window window = b0().getWindow();
        final int navigationBarColor = window.getNavigationBarColor();
        A().getK().a(new DefaultLifecycleObserver() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$onViewCreated$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public final void F(LifecycleOwner lifecycleOwner) {
                if (this.f.b0().isChangingConfigurations()) {
                    return;
                }
                window.setNavigationBarColor(navigationBarColor);
            }
        });
        window.setNavigationBarColor(ContextCompat.c(d0(), R.color.dynamic_surface));
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ViewCompat.E(((FragmentSupportedBudsBinding) viewDataBinding).j, new defpackage.f(14, this));
        u0();
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new SupportedBudsFragment$onViewCreated$3$1(this, baseViewModelH, null), 3);
            LifecycleOwner lifecycleOwnerA2 = A();
            lifecycleOwnerA2.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new SupportedBudsFragment$onViewCreated$3$2(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new SupportedBudsFragment$onViewCreated$4(this, null), 3);
        LifecycleOwner lifecycleOwnerA4 = A();
        lifecycleOwnerA4.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA4), null, null, new SupportedBudsFragment$onViewCreated$5(this, null), 3);
        this.s0 = new SupportedBudsAdapter(new d8(25, this));
        s();
        GridLayoutManager gridLayoutManager = new GridLayoutManager();
        gridLayoutManager.K = new GridLayoutManager.SpanSizeLookup() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsFragment$setupRecyclerView$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int c(int i) {
                SupportedBudsAdapter supportedBudsAdapter = this.c.s0;
                if (supportedBudsAdapter != null) {
                    return supportedBudsAdapter.g(i) != 0 ? 1 : 2;
                }
                Intrinsics.f("adapter");
                throw null;
            }
        };
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentSupportedBudsBinding) viewDataBinding2).z.setLayoutManager(gridLayoutManager);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        RecyclerView recyclerView = ((FragmentSupportedBudsBinding) viewDataBinding3).z;
        SupportedBudsAdapter supportedBudsAdapter = this.s0;
        if (supportedBudsAdapter == null) {
            Intrinsics.f("adapter");
            throw null;
        }
        recyclerView.setAdapter(supportedBudsAdapter);
        LifecycleOwner lifecycleOwnerA5 = A();
        lifecycleOwnerA5.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA5), null, null, new SupportedBudsFragment$onViewCreated$6(this, null), 3);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSupportedBudsBinding) viewDataBinding).j.post(new r(21, this));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    public final void u0() {
        FragmentSupportedBudsBinding fragmentSupportedBudsBinding;
        WindowStateManager.WindowState windowState;
        boolean z;
        boolean z2;
        boolean z3;
        int dimensionPixelSize;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null || (fragmentSupportedBudsBinding = (FragmentSupportedBudsBinding) this.l0) == null) {
            return;
        }
        ConstraintLayout constraintLayout = fragmentSupportedBudsBinding.A;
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
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_parker_unfold_landscape);
        } else {
            dimensionPixelSize = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.padding_24dp);
        }
        if (constraintLayout.getPaddingStart() == dimensionPixelSize && constraintLayout.getPaddingEnd() == dimensionPixelSize) {
            return;
        }
        constraintLayout.setPaddingRelative(dimensionPixelSize, constraintLayout.getPaddingTop(), dimensionPixelSize, constraintLayout.getPaddingBottom());
    }
}
