package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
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
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.SupportedBudsAdapter;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentSupportedBudsBottomSheetBinding;
import com.motorola.motobuds.viewmodel.SupportedBudsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.d8;
import defpackage.e2;
import defpackage.g7;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SupportedBudsBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SupportedBudsBottomSheetFragment extends Hilt_SupportedBudsBottomSheetFragment {
    public static final /* synthetic */ int F0 = 0;
    public FragmentSupportedBudsBottomSheetBinding C0;
    public final ViewModelLazy D0;
    public SupportedBudsAdapter E0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SupportedBudsBottomSheetFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        Logger.Companion.a();
    }

    public SupportedBudsBottomSheetFragment() {
        final SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$1 supportedBudsBottomSheetFragment$special$$inlined$viewModels$default$1 = new SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) supportedBudsBottomSheetFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.D0 = new ViewModelLazy(Reflection.a(SupportedBudsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment$special$$inlined$viewModels$default$4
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
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding = (FragmentSupportedBudsBottomSheetBinding) DataBindingUtil.b(layoutInflater, R.layout.fragment_supported_buds_bottom_sheet, viewGroup, false, null);
        this.C0 = fragmentSupportedBudsBottomSheetBinding;
        fragmentSupportedBudsBottomSheetBinding.getClass();
        fragmentSupportedBudsBottomSheetBinding.w(A());
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding2 = this.C0;
        fragmentSupportedBudsBottomSheetBinding2.getClass();
        View view = fragmentSupportedBudsBottomSheetBinding2.j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        RecyclerView recyclerView;
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding = this.C0;
        if (fragmentSupportedBudsBottomSheetBinding != null && (recyclerView = fragmentSupportedBudsBottomSheetBinding.A) != null) {
            recyclerView.setAdapter(null);
        }
        super.N();
        this.C0 = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        TypedValue typedValue = new TypedValue();
        d0().getTheme().resolveAttribute(R.attr.colorSurfaceBright, typedValue, true);
        int i = typedValue.data;
        Window window = q0().getWindow();
        if (window != null) {
            window.setNavigationBarColor(i);
        }
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding = this.C0;
        fragmentSupportedBudsBottomSheetBinding.getClass();
        fragmentSupportedBudsBottomSheetBinding.z.setOnClickListener(new e2(15, this));
        this.E0 = new SupportedBudsAdapter(new d8(24, this));
        s();
        GridLayoutManager gridLayoutManager = new GridLayoutManager();
        gridLayoutManager.K = new GridLayoutManager.SpanSizeLookup() { // from class: com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment$setupRecyclerView$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int c(int i2) {
                SupportedBudsAdapter supportedBudsAdapter = this.c.E0;
                if (supportedBudsAdapter != null) {
                    return supportedBudsAdapter.g(i2) != 0 ? 1 : 2;
                }
                Intrinsics.f("adapter");
                throw null;
            }
        };
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding2 = this.C0;
        fragmentSupportedBudsBottomSheetBinding2.getClass();
        fragmentSupportedBudsBottomSheetBinding2.A.setLayoutManager(gridLayoutManager);
        FragmentSupportedBudsBottomSheetBinding fragmentSupportedBudsBottomSheetBinding3 = this.C0;
        fragmentSupportedBudsBottomSheetBinding3.getClass();
        RecyclerView recyclerView = fragmentSupportedBudsBottomSheetBinding3.A;
        SupportedBudsAdapter supportedBudsAdapter = this.E0;
        if (supportedBudsAdapter == null) {
            Intrinsics.f("adapter");
            throw null;
        }
        recyclerView.setAdapter(supportedBudsAdapter);
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new SupportedBudsBottomSheetFragment$onViewCreated$2(this, null), 3);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.M = true;
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, true);
        bottomSheetDialog.setOnShowListener(new g7(3));
        return bottomSheetDialog;
    }
}
