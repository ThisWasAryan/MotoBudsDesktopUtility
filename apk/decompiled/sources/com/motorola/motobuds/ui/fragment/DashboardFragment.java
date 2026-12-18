package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.DashboardAdapter;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentDashboardBinding;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.layouts.SquareMaterialCardView;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.l;
import defpackage.y4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DashboardFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentDashboardBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class DashboardFragment extends Hilt_DashboardFragment<FragmentDashboardBinding> {
    public static final String v0;
    public static final String w0;
    public BudsFeatureManager r0;
    public final ViewModelLazy s0;
    public DashboardFragmentArgs t0;
    public final ArrayList u0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DashboardFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "DASHBOARD_SHOPPING_URL", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        v0 = Logger.Companion.a();
        w0 = "http://www.motorola.com/headphones";
    }

    public DashboardFragment() {
        final DashboardFragment$special$$inlined$viewModels$default$1 dashboardFragment$special$$inlined$viewModels$default$1 = new DashboardFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.DashboardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) dashboardFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.s0 = new ViewModelLazy(Reflection.a(HomeActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.DashboardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.DashboardFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.DashboardFragment$special$$inlined$viewModels$default$4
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
        this.u0 = new ArrayList();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_dashboard, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentDashboardBinding) viewDataBindingB).w(A());
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        return ((FragmentDashboardBinding) viewDataBinding).j;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        View view;
        FragmentDashboardBinding fragmentDashboardBinding = (FragmentDashboardBinding) this.l0;
        if (fragmentDashboardBinding != null && (view = fragmentDashboardBinding.j) != null) {
            ViewCompat.E(view, null);
        }
        this.l0 = null;
        super.N();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z) throws IOException {
        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
        PostureState postureStateA = PostureState.a(ParkerPostureRepository.b(), false, false, false, z, 63);
        ParkerPostureRepository.d(postureStateA);
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity != null) {
            baseActivity.H().i.setValue(postureStateA);
        }
        if (this.l0 == null || !D()) {
            return;
        }
        z0(postureStateA);
        y0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        ArrayList arrayListL = baseActivity != null ? baseActivity.I().l() : null;
        if (arrayListL == null || !(!arrayListL.isEmpty())) {
            return;
        }
        Set set = Utils.a;
        Utils.D(FragmentKt.a(this), new DashboardFragmentDirections.ActionLaunchDeviceList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) throws IOException {
        ?? arrayList;
        PostureState postureStateB;
        StateFlow stateFlow;
        int i;
        view.getClass();
        super.X(view, bundle);
        FragmentActivity fragmentActivityE = e();
        HomeActivity homeActivity = fragmentActivityE instanceof HomeActivity ? (HomeActivity) fragmentActivityE : null;
        if (homeActivity != null) {
            homeActivity.S();
        }
        int i2 = 0;
        o0().r(false);
        o0().s(true);
        p0().r(false);
        this.t0 = DashboardFragmentArgs.Companion.a(c0());
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        int i3 = 3;
        ((FragmentDashboardBinding) viewDataBinding).A.setOnClickListener(new y4(this, i3));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentDashboardBinding) viewDataBinding2).B.setOnClickListener(new y4(this, 4));
        BudsFeatureManager budsFeatureManager = this.r0;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        ArrayList arrayListC = budsFeatureManager.c();
        if (arrayListC != null) {
            arrayList = new ArrayList();
            int size = arrayListC.size();
            while (i2 < size) {
                Object obj = arrayListC.get(i2);
                i2++;
                if (((DeviceVariation) obj).isVisibleInSupportedList()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = EmptyList.f;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
        for (DeviceVariation deviceVariation : arrayList) {
            String modelId = deviceVariation.getModelId();
            BudsFeatureManager budsFeatureManager2 = this.r0;
            if (budsFeatureManager2 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            String modelId2 = deviceVariation.getModelId();
            String defaultColorId = deviceVariation.getDefaultColorId();
            String str = "0";
            if (defaultColorId == null) {
                defaultColorId = "0";
            }
            String strA = budsFeatureManager2.a(modelId2, defaultColorId);
            if (this.r0 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            String modelId3 = deviceVariation.getModelId();
            modelId3.getClass();
            MotoBudsModel.Companion companion = MotoBudsModel.i;
            if (modelId3.equals("XT2645-1")) {
                i = R.string.market_desc_violin;
            } else if (modelId3.equals("XT2641-1")) {
                i = R.string.market_desc_bass;
            } else if (modelId3.equals("XT2643-1") || modelId3.equals("XT2643-2") || modelId3.equals("RA8001-1")) {
                i = R.string.market_desc_uke;
            } else {
                i = modelId3.equals("XT2545-1") ? R.string.market_desc_oboe : R.string.dashboard_item_desc;
            }
            String defaultColorId2 = deviceVariation.getDefaultColorId();
            if (defaultColorId2 != null) {
                str = defaultColorId2;
            }
            arrayList2.add(new DashboardAdapter.DashboardItem(i, modelId, strA, str));
        }
        ArrayList arrayList3 = this.u0;
        arrayList3.clear();
        arrayList3.addAll(CollectionsKt.c0(4, arrayList2));
        y0();
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        z0(postureStateB);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentDashboardBinding) viewDataBinding3).z.setOnClickListener(new y4(this, 5));
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new DashboardFragment$onViewCreated$4(this, null), 3);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ViewCompat.E(((FragmentDashboardBinding) viewDataBinding4).j, new defpackage.f(i3, this));
        DashboardFragmentArgs dashboardFragmentArgs = this.t0;
        if (dashboardFragmentArgs == null || !dashboardFragmentArgs.a) {
            ViewModelLazy viewModelLazy = this.s0;
            ((HomeActivityViewModel) viewModelLazy.getValue()).p();
            ((HomeActivityViewModel) viewModelLazy.getValue()).l.e(A(), new DashboardFragment$sam$androidx_lifecycle_Observer$0(new d(this, 2)));
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IOException {
        PostureState postureStateB;
        StateFlow stateFlow;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        FragmentActivity fragmentActivityE = e();
        HomeActivity homeActivity = fragmentActivityE instanceof HomeActivity ? (HomeActivity) fragmentActivityE : null;
        if (homeActivity != null) {
            homeActivity.S();
        }
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        if (this.l0 == null || !D()) {
            return;
        }
        z0(postureStateB);
        y0();
    }

    public final int u0(int i) {
        return (int) (i * w().getDisplayMetrics().density);
    }

    public final int v0(int i) {
        int iU0;
        View view;
        Insets insetsE;
        float f = w().getDisplayMetrics().density;
        FragmentDashboardBinding fragmentDashboardBinding = (FragmentDashboardBinding) this.l0;
        if (fragmentDashboardBinding == null || (view = fragmentDashboardBinding.j) == null) {
            iU0 = u0(24);
        } else {
            WindowInsetsCompat windowInsetsCompatK = ViewCompat.k(view);
            iU0 = (windowInsetsCompatK == null || (insetsE = windowInsetsCompatK.e(1)) == null) ? 0 : insetsE.b;
            if (iU0 <= 0) {
                int identifier = w().getIdentifier("status_bar_height", "dimen", "android");
                iU0 = identifier > 0 ? w().getDimensionPixelSize(identifier) : u0(24);
            }
        }
        return Math.max(iU0 + ((int) (i * f)), (int) (54.0f * f));
    }

    public final void w0(int i, int i2, boolean z) {
        float f = w().getDisplayMetrics().density;
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        SquareMaterialCardView squareMaterialCardView = ((FragmentDashboardBinding) viewDataBinding).C;
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        SquareMaterialCardView squareMaterialCardView2 = ((FragmentDashboardBinding) viewDataBinding2).D;
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        List listH = CollectionsKt.H(squareMaterialCardView, squareMaterialCardView2, ((FragmentDashboardBinding) viewDataBinding3).E);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        MotoBudsImageView motoBudsImageView = ((FragmentDashboardBinding) viewDataBinding4).G;
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        MotoBudsImageView motoBudsImageView2 = ((FragmentDashboardBinding) viewDataBinding5).H;
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        List listH2 = CollectionsKt.H(motoBudsImageView, motoBudsImageView2, ((FragmentDashboardBinding) viewDataBinding6).I);
        int size = listH.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = listH.get(i3);
            obj.getClass();
            SquareMaterialCardView squareMaterialCardView3 = (SquareMaterialCardView) obj;
            Object obj2 = listH2.get(i3);
            obj2.getClass();
            MotoBudsImageView motoBudsImageView3 = (MotoBudsImageView) obj2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (z) {
                layoutParams.setMarginStart(i3 > 0 ? (int) (6.0f * f) : 0);
                layoutParams.setMarginEnd(i3 < listH.size() + (-1) ? (int) (6.0f * f) : 0);
            } else {
                layoutParams.setMarginStart(i3 > 0 ? (int) (6.0f * f) : 0);
                layoutParams.setMarginEnd(i3 < listH.size() + (-1) ? (int) (6.0f * f) : 0);
            }
            squareMaterialCardView3.setLayoutParams(layoutParams);
            squareMaterialCardView3.setRadius((int) (i * f));
            int i4 = (int) (i2 * f);
            motoBudsImageView3.setPadding(i4, i4, i4, i4);
            i3++;
        }
    }

    public final void x0(int i) {
        if (1 <= i) {
            ArrayList arrayList = this.u0;
            if (i < arrayList.size()) {
                DashboardAdapter.DashboardItem dashboardItem = (DashboardAdapter.DashboardItem) arrayList.get(0);
                arrayList.set(0, arrayList.get(i));
                arrayList.set(i, dashboardItem);
                y0();
            }
        }
    }

    public final void y0() throws IOException {
        if (this.l0 != null) {
            ArrayList arrayList = this.u0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i = 0;
            DashboardAdapter.DashboardItem dashboardItem = (DashboardAdapter.DashboardItem) arrayList.get(0);
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            MotoBudsImageView motoBudsImageView = ((FragmentDashboardBinding) viewDataBinding).J;
            String str = dashboardItem.a;
            String str2 = dashboardItem.d;
            motoBudsImageView.d(str, str2);
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            AppCompatTextView appCompatTextView = ((FragmentDashboardBinding) viewDataBinding2).R;
            String string = StringsKt.f0(dashboardItem.b).toString();
            int i2 = 1;
            if (!StringsKt.m(string, "\n", false) && StringsKt.S(string, "moto ", true)) {
                string = l.j("moto\n", StringsKt.f0(string.substring(5)).toString());
            }
            appCompatTextView.setText(string);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentDashboardBinding) viewDataBinding3).R.setTextColor(-1);
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentDashboardBinding) viewDataBinding4).Q.setText(dashboardItem.c);
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentDashboardBinding) viewDataBinding5).Q.setTextColor(-1);
            boolean z = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(dashboardItem.a, str2, z);
            int iC = ContextCompat.c(d0(), R.color.dashboard_gradient_end);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iA, ColorUtils.b(0.65f, iA, iC), iC});
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentDashboardBinding) viewDataBinding6).j.setBackground(gradientDrawable);
            DashboardAdapter.DashboardItem dashboardItem2 = (DashboardAdapter.DashboardItem) CollectionsKt.B(1, arrayList);
            ViewDataBinding viewDataBinding7 = this.l0;
            if (dashboardItem2 != null) {
                viewDataBinding7.getClass();
                ((FragmentDashboardBinding) viewDataBinding7).C.setVisibility(0);
                ViewDataBinding viewDataBinding8 = this.l0;
                viewDataBinding8.getClass();
                ((FragmentDashboardBinding) viewDataBinding8).G.d(dashboardItem2.a, dashboardItem2.d);
                y4 y4Var = new y4(this, i);
                ViewDataBinding viewDataBinding9 = this.l0;
                viewDataBinding9.getClass();
                ((FragmentDashboardBinding) viewDataBinding9).C.setOnClickListener(y4Var);
                ViewDataBinding viewDataBinding10 = this.l0;
                viewDataBinding10.getClass();
                ((FragmentDashboardBinding) viewDataBinding10).G.setOnClickListener(y4Var);
            } else {
                viewDataBinding7.getClass();
                ((FragmentDashboardBinding) viewDataBinding7).C.setVisibility(8);
            }
            int i3 = 2;
            DashboardAdapter.DashboardItem dashboardItem3 = (DashboardAdapter.DashboardItem) CollectionsKt.B(2, arrayList);
            ViewDataBinding viewDataBinding11 = this.l0;
            if (dashboardItem3 != null) {
                viewDataBinding11.getClass();
                ((FragmentDashboardBinding) viewDataBinding11).D.setVisibility(0);
                ViewDataBinding viewDataBinding12 = this.l0;
                viewDataBinding12.getClass();
                ((FragmentDashboardBinding) viewDataBinding12).H.d(dashboardItem3.a, dashboardItem3.d);
                y4 y4Var2 = new y4(this, i2);
                ViewDataBinding viewDataBinding13 = this.l0;
                viewDataBinding13.getClass();
                ((FragmentDashboardBinding) viewDataBinding13).D.setOnClickListener(y4Var2);
                ViewDataBinding viewDataBinding14 = this.l0;
                viewDataBinding14.getClass();
                ((FragmentDashboardBinding) viewDataBinding14).H.setOnClickListener(y4Var2);
            } else {
                viewDataBinding11.getClass();
                ((FragmentDashboardBinding) viewDataBinding11).D.setVisibility(8);
            }
            DashboardAdapter.DashboardItem dashboardItem4 = (DashboardAdapter.DashboardItem) CollectionsKt.B(3, arrayList);
            ViewDataBinding viewDataBinding15 = this.l0;
            if (dashboardItem4 == null) {
                viewDataBinding15.getClass();
                ((FragmentDashboardBinding) viewDataBinding15).E.setVisibility(8);
                return;
            }
            viewDataBinding15.getClass();
            ((FragmentDashboardBinding) viewDataBinding15).E.setVisibility(0);
            ViewDataBinding viewDataBinding16 = this.l0;
            viewDataBinding16.getClass();
            ((FragmentDashboardBinding) viewDataBinding16).I.d(dashboardItem4.a, dashboardItem4.d);
            y4 y4Var3 = new y4(this, i3);
            ViewDataBinding viewDataBinding17 = this.l0;
            viewDataBinding17.getClass();
            ((FragmentDashboardBinding) viewDataBinding17).E.setOnClickListener(y4Var3);
            ViewDataBinding viewDataBinding18 = this.l0;
            viewDataBinding18.getClass();
            ((FragmentDashboardBinding) viewDataBinding18).I.setOnClickListener(y4Var3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    public final void z0(PostureState postureState) {
        Context contextS;
        boolean z;
        if (this.l0 == null || (contextS = s()) == null) {
            return;
        }
        boolean z2 = postureState.a;
        boolean z3 = postureState.b;
        boolean z4 = postureState.g;
        if (z2) {
            z = true;
        } else {
            Set set = Utils.a;
            if (Utils.v(contextS) || (Utils.m(contextS) && !DisplayUtil.a(contextS))) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            int iV0 = v0(20);
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ((FragmentDashboardBinding) viewDataBinding).O.setPadding(0, iV0, 0, u0(16));
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentDashboardBinding) viewDataBinding2).R.setTextSize(2, 32.0f);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentDashboardBinding) viewDataBinding3).R.setLineSpacing(u0(12), 1.0f);
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ViewGroup.LayoutParams layoutParams = ((FragmentDashboardBinding) viewDataBinding4).Q.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = u0(14);
            }
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentDashboardBinding) viewDataBinding5).Q.setTextSize(2, 14.0f);
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentDashboardBinding) viewDataBinding6).L.setOrientation(1);
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            ((FragmentDashboardBinding) viewDataBinding7).L.setGravity(1);
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ViewGroup.LayoutParams layoutParams2 = ((FragmentDashboardBinding) viewDataBinding8).L.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = 0;
            }
            ViewDataBinding viewDataBinding9 = this.l0;
            viewDataBinding9.getClass();
            ((FragmentDashboardBinding) viewDataBinding9).K.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            ViewDataBinding viewDataBinding10 = this.l0;
            viewDataBinding10.getClass();
            ((FragmentDashboardBinding) viewDataBinding10).K.setPadding(u0(24), 0, u0(24), 0);
            ViewDataBinding viewDataBinding11 = this.l0;
            viewDataBinding11.getClass();
            ViewGroup.LayoutParams layoutParams3 = ((FragmentDashboardBinding) viewDataBinding11).J.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.width = u0(250);
                marginLayoutParams3.height = u0(195);
                marginLayoutParams3.topMargin = u0(16);
            }
            ViewDataBinding viewDataBinding12 = this.l0;
            viewDataBinding12.getClass();
            ViewGroup.LayoutParams layoutParams4 = ((FragmentDashboardBinding) viewDataBinding12).B.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.topMargin = u0(16);
            }
            ViewDataBinding viewDataBinding13 = this.l0;
            viewDataBinding13.getClass();
            ((FragmentDashboardBinding) viewDataBinding13).M.setOrientation(0);
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            ((FragmentDashboardBinding) viewDataBinding14).M.setGravity(1);
            ViewDataBinding viewDataBinding15 = this.l0;
            viewDataBinding15.getClass();
            ((FragmentDashboardBinding) viewDataBinding15).M.setWeightSum(3.0f);
            ViewDataBinding viewDataBinding16 = this.l0;
            viewDataBinding16.getClass();
            LinearLayout linearLayout = ((FragmentDashboardBinding) viewDataBinding16).M;
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.topMargin = u0(24);
            linearLayout.setLayoutParams(layoutParams5);
            ViewDataBinding viewDataBinding17 = this.l0;
            viewDataBinding17.getClass();
            ((FragmentDashboardBinding) viewDataBinding17).M.setPadding(u0(24), 0, u0(24), 0);
            w0(20, 10, false);
            ViewDataBinding viewDataBinding18 = this.l0;
            viewDataBinding18.getClass();
            ((FragmentDashboardBinding) viewDataBinding18).T.setVisibility(0);
            ViewDataBinding viewDataBinding19 = this.l0;
            viewDataBinding19.getClass();
            ((FragmentDashboardBinding) viewDataBinding19).N.setPadding(u0(24), u0(16), u0(24), u0(8));
            ViewDataBinding viewDataBinding20 = this.l0;
            viewDataBinding20.getClass();
            ((FragmentDashboardBinding) viewDataBinding20).S.setTextSize(2, 36.0f);
            ViewDataBinding viewDataBinding21 = this.l0;
            viewDataBinding21.getClass();
            ((FragmentDashboardBinding) viewDataBinding21).P.setTextSize(2, 15.0f);
            ViewDataBinding viewDataBinding22 = this.l0;
            viewDataBinding22.getClass();
            ((FragmentDashboardBinding) viewDataBinding22).z.setVisibility(0);
            ViewDataBinding viewDataBinding23 = this.l0;
            viewDataBinding23.getClass();
            ViewGroup.LayoutParams layoutParams6 = ((FragmentDashboardBinding) viewDataBinding23).z.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.setMarginStart(u0(24));
                marginLayoutParams5.setMarginEnd(u0(24));
                marginLayoutParams5.bottomMargin = u0(16);
                return;
            }
            return;
        }
        boolean z5 = postureState.a;
        if ((z5 && (z3 || z4)) || (z && (z3 || z4))) {
            int iV1 = v0(18);
            ViewDataBinding viewDataBinding24 = this.l0;
            viewDataBinding24.getClass();
            ((FragmentDashboardBinding) viewDataBinding24).O.setPadding(0, iV1, 0, u0(16));
            ViewDataBinding viewDataBinding25 = this.l0;
            viewDataBinding25.getClass();
            ((FragmentDashboardBinding) viewDataBinding25).R.setTextSize(2, 28.0f);
            ViewDataBinding viewDataBinding26 = this.l0;
            viewDataBinding26.getClass();
            ((FragmentDashboardBinding) viewDataBinding26).R.setLineSpacing(u0(10), 1.0f);
            ViewDataBinding viewDataBinding27 = this.l0;
            viewDataBinding27.getClass();
            ViewGroup.LayoutParams layoutParams7 = ((FragmentDashboardBinding) viewDataBinding27).Q.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            if (marginLayoutParams6 != null) {
                marginLayoutParams6.topMargin = u0(12);
            }
            ViewDataBinding viewDataBinding28 = this.l0;
            viewDataBinding28.getClass();
            ((FragmentDashboardBinding) viewDataBinding28).Q.setTextSize(2, 12.0f);
            ViewDataBinding viewDataBinding29 = this.l0;
            viewDataBinding29.getClass();
            ((FragmentDashboardBinding) viewDataBinding29).L.setOrientation(1);
            ViewDataBinding viewDataBinding30 = this.l0;
            viewDataBinding30.getClass();
            ((FragmentDashboardBinding) viewDataBinding30).L.setGravity(1);
            ViewDataBinding viewDataBinding31 = this.l0;
            viewDataBinding31.getClass();
            ViewGroup.LayoutParams layoutParams8 = ((FragmentDashboardBinding) viewDataBinding31).L.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
            if (marginLayoutParams7 != null) {
                marginLayoutParams7.topMargin = 0;
            }
            ViewDataBinding viewDataBinding32 = this.l0;
            viewDataBinding32.getClass();
            ((FragmentDashboardBinding) viewDataBinding32).K.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            ViewDataBinding viewDataBinding33 = this.l0;
            viewDataBinding33.getClass();
            ((FragmentDashboardBinding) viewDataBinding33).K.setPadding(u0(16), 0, u0(16), 0);
            ViewDataBinding viewDataBinding34 = this.l0;
            viewDataBinding34.getClass();
            ViewGroup.LayoutParams layoutParams9 = ((FragmentDashboardBinding) viewDataBinding34).J.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
            if (marginLayoutParams8 != null) {
                marginLayoutParams8.width = u0(185);
                marginLayoutParams8.height = u0(135);
                marginLayoutParams8.topMargin = u0(8);
            }
            ViewDataBinding viewDataBinding35 = this.l0;
            viewDataBinding35.getClass();
            ViewGroup.LayoutParams layoutParams10 = ((FragmentDashboardBinding) viewDataBinding35).B.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
            if (marginLayoutParams9 != null) {
                marginLayoutParams9.topMargin = u0(8);
            }
            ViewDataBinding viewDataBinding36 = this.l0;
            viewDataBinding36.getClass();
            ((FragmentDashboardBinding) viewDataBinding36).M.setOrientation(0);
            ViewDataBinding viewDataBinding37 = this.l0;
            viewDataBinding37.getClass();
            ((FragmentDashboardBinding) viewDataBinding37).M.setGravity(1);
            ViewDataBinding viewDataBinding38 = this.l0;
            viewDataBinding38.getClass();
            ((FragmentDashboardBinding) viewDataBinding38).M.setWeightSum(3.0f);
            ViewDataBinding viewDataBinding39 = this.l0;
            viewDataBinding39.getClass();
            LinearLayout linearLayout2 = ((FragmentDashboardBinding) viewDataBinding39).M;
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams11.topMargin = u0(14);
            linearLayout2.setLayoutParams(layoutParams11);
            ViewDataBinding viewDataBinding40 = this.l0;
            viewDataBinding40.getClass();
            ((FragmentDashboardBinding) viewDataBinding40).M.setPadding(u0(16), 0, u0(16), 0);
            w0(16, 6, false);
            ViewDataBinding viewDataBinding41 = this.l0;
            viewDataBinding41.getClass();
            ((FragmentDashboardBinding) viewDataBinding41).T.setVisibility(0);
            ViewDataBinding viewDataBinding42 = this.l0;
            viewDataBinding42.getClass();
            ((FragmentDashboardBinding) viewDataBinding42).N.setPadding(u0(20), u0(16), u0(20), u0(8));
            ViewDataBinding viewDataBinding43 = this.l0;
            viewDataBinding43.getClass();
            ((FragmentDashboardBinding) viewDataBinding43).S.setTextSize(2, 28.0f);
            ViewDataBinding viewDataBinding44 = this.l0;
            viewDataBinding44.getClass();
            ((FragmentDashboardBinding) viewDataBinding44).P.setTextSize(2, 13.0f);
            ViewDataBinding viewDataBinding45 = this.l0;
            viewDataBinding45.getClass();
            ((FragmentDashboardBinding) viewDataBinding45).z.setVisibility(0);
            ViewDataBinding viewDataBinding46 = this.l0;
            viewDataBinding46.getClass();
            ViewGroup.LayoutParams layoutParams12 = ((FragmentDashboardBinding) viewDataBinding46).z.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams10 = layoutParams12 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams12 : null;
            if (marginLayoutParams10 != null) {
                marginLayoutParams10.setMarginStart(u0(20));
                marginLayoutParams10.setMarginEnd(u0(20));
                marginLayoutParams10.bottomMargin = u0(16);
                return;
            }
            return;
        }
        if (!z5 || !postureState.c || z4) {
            int iV2 = v0(20);
            ViewDataBinding viewDataBinding47 = this.l0;
            viewDataBinding47.getClass();
            ((FragmentDashboardBinding) viewDataBinding47).O.setPadding(0, iV2, 0, u0(16));
            ViewDataBinding viewDataBinding48 = this.l0;
            viewDataBinding48.getClass();
            ((FragmentDashboardBinding) viewDataBinding48).R.setTextSize(2, 36.0f);
            ViewDataBinding viewDataBinding49 = this.l0;
            viewDataBinding49.getClass();
            ((FragmentDashboardBinding) viewDataBinding49).R.setLineSpacing(u0(14), 1.0f);
            ViewDataBinding viewDataBinding50 = this.l0;
            viewDataBinding50.getClass();
            ViewGroup.LayoutParams layoutParams13 = ((FragmentDashboardBinding) viewDataBinding50).Q.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams11 = layoutParams13 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams13 : null;
            if (marginLayoutParams11 != null) {
                marginLayoutParams11.topMargin = u0(16);
            }
            ViewDataBinding viewDataBinding51 = this.l0;
            viewDataBinding51.getClass();
            ((FragmentDashboardBinding) viewDataBinding51).Q.setTextSize(2, 14.0f);
            ViewDataBinding viewDataBinding52 = this.l0;
            viewDataBinding52.getClass();
            ((FragmentDashboardBinding) viewDataBinding52).L.setOrientation(1);
            ViewDataBinding viewDataBinding53 = this.l0;
            viewDataBinding53.getClass();
            ((FragmentDashboardBinding) viewDataBinding53).L.setGravity(1);
            ViewDataBinding viewDataBinding54 = this.l0;
            viewDataBinding54.getClass();
            ViewGroup.LayoutParams layoutParams14 = ((FragmentDashboardBinding) viewDataBinding54).L.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams12 = layoutParams14 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams14 : null;
            if (marginLayoutParams12 != null) {
                marginLayoutParams12.topMargin = 0;
            }
            ViewDataBinding viewDataBinding55 = this.l0;
            viewDataBinding55.getClass();
            ((FragmentDashboardBinding) viewDataBinding55).K.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            ViewDataBinding viewDataBinding56 = this.l0;
            viewDataBinding56.getClass();
            ((FragmentDashboardBinding) viewDataBinding56).K.setPadding(u0(24), 0, u0(24), 0);
            ViewDataBinding viewDataBinding57 = this.l0;
            viewDataBinding57.getClass();
            ViewGroup.LayoutParams layoutParams15 = ((FragmentDashboardBinding) viewDataBinding57).J.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams13 = layoutParams15 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams15 : null;
            if (marginLayoutParams13 != null) {
                marginLayoutParams13.width = u0(250);
                marginLayoutParams13.height = u0(195);
                marginLayoutParams13.topMargin = u0(16);
            }
            ViewDataBinding viewDataBinding58 = this.l0;
            viewDataBinding58.getClass();
            ViewGroup.LayoutParams layoutParams16 = ((FragmentDashboardBinding) viewDataBinding58).B.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams14 = layoutParams16 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams16 : null;
            if (marginLayoutParams14 != null) {
                marginLayoutParams14.topMargin = u0(16);
            }
            int dimensionPixelSize = w().getConfiguration().smallestScreenWidthDp >= 550 ? w().getDimensionPixelSize(R.dimen.size_72dp) : u0(24);
            ViewDataBinding viewDataBinding59 = this.l0;
            viewDataBinding59.getClass();
            ((FragmentDashboardBinding) viewDataBinding59).M.setOrientation(0);
            ViewDataBinding viewDataBinding60 = this.l0;
            viewDataBinding60.getClass();
            ((FragmentDashboardBinding) viewDataBinding60).M.setGravity(1);
            ViewDataBinding viewDataBinding61 = this.l0;
            viewDataBinding61.getClass();
            ((FragmentDashboardBinding) viewDataBinding61).M.setWeightSum(3.0f);
            ViewDataBinding viewDataBinding62 = this.l0;
            viewDataBinding62.getClass();
            LinearLayout linearLayout3 = ((FragmentDashboardBinding) viewDataBinding62).M;
            LinearLayout.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams17.topMargin = u0(24);
            linearLayout3.setLayoutParams(layoutParams17);
            ViewDataBinding viewDataBinding63 = this.l0;
            viewDataBinding63.getClass();
            ((FragmentDashboardBinding) viewDataBinding63).M.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            w0(20, 10, false);
            ViewDataBinding viewDataBinding64 = this.l0;
            viewDataBinding64.getClass();
            ((FragmentDashboardBinding) viewDataBinding64).T.setVisibility(0);
            ViewDataBinding viewDataBinding65 = this.l0;
            viewDataBinding65.getClass();
            ((FragmentDashboardBinding) viewDataBinding65).N.setPadding(dimensionPixelSize, u0(16), dimensionPixelSize, u0(8));
            ViewDataBinding viewDataBinding66 = this.l0;
            viewDataBinding66.getClass();
            ((FragmentDashboardBinding) viewDataBinding66).S.setTextSize(2, 36.0f);
            ViewDataBinding viewDataBinding67 = this.l0;
            viewDataBinding67.getClass();
            ((FragmentDashboardBinding) viewDataBinding67).P.setTextSize(2, 15.0f);
            ViewDataBinding viewDataBinding68 = this.l0;
            viewDataBinding68.getClass();
            ((FragmentDashboardBinding) viewDataBinding68).z.setVisibility(0);
            ViewDataBinding viewDataBinding69 = this.l0;
            viewDataBinding69.getClass();
            ViewGroup.LayoutParams layoutParams18 = ((FragmentDashboardBinding) viewDataBinding69).z.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams15 = layoutParams18 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams18 : null;
            if (marginLayoutParams15 != null) {
                marginLayoutParams15.setMarginStart(dimensionPixelSize);
                marginLayoutParams15.setMarginEnd(dimensionPixelSize);
                marginLayoutParams15.bottomMargin = u0(16);
                return;
            }
            return;
        }
        int iV3 = v0(16);
        ViewDataBinding viewDataBinding70 = this.l0;
        viewDataBinding70.getClass();
        ((FragmentDashboardBinding) viewDataBinding70).O.setPadding(0, iV3, 0, u0(16));
        ViewDataBinding viewDataBinding71 = this.l0;
        viewDataBinding71.getClass();
        ((FragmentDashboardBinding) viewDataBinding71).R.setTextSize(2, 30.0f);
        ViewDataBinding viewDataBinding72 = this.l0;
        viewDataBinding72.getClass();
        ((FragmentDashboardBinding) viewDataBinding72).R.setLineSpacing(u0(12), 1.0f);
        ViewDataBinding viewDataBinding73 = this.l0;
        viewDataBinding73.getClass();
        ViewGroup.LayoutParams layoutParams19 = ((FragmentDashboardBinding) viewDataBinding73).Q.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams16 = layoutParams19 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams19 : null;
        if (marginLayoutParams16 != null) {
            marginLayoutParams16.topMargin = u0(14);
        }
        ViewDataBinding viewDataBinding74 = this.l0;
        viewDataBinding74.getClass();
        ((FragmentDashboardBinding) viewDataBinding74).Q.setTextSize(2, 13.0f);
        ViewDataBinding viewDataBinding75 = this.l0;
        viewDataBinding75.getClass();
        ((FragmentDashboardBinding) viewDataBinding75).L.setOrientation(0);
        ViewDataBinding viewDataBinding76 = this.l0;
        viewDataBinding76.getClass();
        ((FragmentDashboardBinding) viewDataBinding76).L.setGravity(17);
        ViewDataBinding viewDataBinding77 = this.l0;
        viewDataBinding77.getClass();
        ViewGroup.LayoutParams layoutParams20 = ((FragmentDashboardBinding) viewDataBinding77).L.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams17 = layoutParams20 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams20 : null;
        if (marginLayoutParams17 != null) {
            marginLayoutParams17.width = -1;
            marginLayoutParams17.height = -2;
            marginLayoutParams17.topMargin = u0(8);
            marginLayoutParams17.setMarginStart(0);
            marginLayoutParams17.setMarginEnd(0);
        }
        ViewDataBinding viewDataBinding78 = this.l0;
        viewDataBinding78.getClass();
        ((FragmentDashboardBinding) viewDataBinding78).K.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewDataBinding viewDataBinding79 = this.l0;
        viewDataBinding79.getClass();
        ((FragmentDashboardBinding) viewDataBinding79).K.setPadding(0, 0, 0, 0);
        ViewDataBinding viewDataBinding80 = this.l0;
        viewDataBinding80.getClass();
        ViewGroup.LayoutParams layoutParams21 = ((FragmentDashboardBinding) viewDataBinding80).J.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams18 = layoutParams21 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams21 : null;
        if (marginLayoutParams18 != null) {
            marginLayoutParams18.width = u0(210);
            marginLayoutParams18.height = u0(140);
            marginLayoutParams18.topMargin = u0(4);
        }
        ViewDataBinding viewDataBinding81 = this.l0;
        viewDataBinding81.getClass();
        ViewGroup.LayoutParams layoutParams22 = ((FragmentDashboardBinding) viewDataBinding81).B.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams19 = layoutParams22 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams22 : null;
        if (marginLayoutParams19 != null) {
            marginLayoutParams19.topMargin = u0(8);
        }
        int dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.parker_landscape_column_width);
        ViewDataBinding viewDataBinding82 = this.l0;
        viewDataBinding82.getClass();
        ((FragmentDashboardBinding) viewDataBinding82).M.setOrientation(0);
        ViewDataBinding viewDataBinding83 = this.l0;
        viewDataBinding83.getClass();
        ((FragmentDashboardBinding) viewDataBinding83).M.setGravity(16);
        ViewDataBinding viewDataBinding84 = this.l0;
        viewDataBinding84.getClass();
        ((FragmentDashboardBinding) viewDataBinding84).M.setWeightSum(3.0f);
        ViewDataBinding viewDataBinding85 = this.l0;
        viewDataBinding85.getClass();
        LinearLayout linearLayout4 = ((FragmentDashboardBinding) viewDataBinding85).M;
        LinearLayout.LayoutParams layoutParams23 = new LinearLayout.LayoutParams(dimensionPixelSize2, -2);
        layoutParams23.topMargin = 0;
        layoutParams23.setMarginStart(u0(36));
        layoutParams23.setMarginEnd(0);
        linearLayout4.setLayoutParams(layoutParams23);
        ViewDataBinding viewDataBinding86 = this.l0;
        viewDataBinding86.getClass();
        ((FragmentDashboardBinding) viewDataBinding86).M.setPadding(0, 0, 0, 0);
        w0(18, 8, true);
        ViewDataBinding viewDataBinding87 = this.l0;
        viewDataBinding87.getClass();
        ((FragmentDashboardBinding) viewDataBinding87).T.setVisibility(8);
        int dimensionPixelSize3 = w().getDimensionPixelSize(R.dimen.parker_landscape_start_margin);
        ViewDataBinding viewDataBinding88 = this.l0;
        viewDataBinding88.getClass();
        ((FragmentDashboardBinding) viewDataBinding88).N.setPadding(dimensionPixelSize3, u0(12), dimensionPixelSize3, u0(4));
        ViewDataBinding viewDataBinding89 = this.l0;
        viewDataBinding89.getClass();
        ((FragmentDashboardBinding) viewDataBinding89).S.setTextSize(2, 28.0f);
        ViewDataBinding viewDataBinding90 = this.l0;
        viewDataBinding90.getClass();
        ((FragmentDashboardBinding) viewDataBinding90).P.setTextSize(2, 14.0f);
        ViewDataBinding viewDataBinding91 = this.l0;
        viewDataBinding91.getClass();
        ((FragmentDashboardBinding) viewDataBinding91).z.setVisibility(0);
        ViewDataBinding viewDataBinding92 = this.l0;
        viewDataBinding92.getClass();
        ViewGroup.LayoutParams layoutParams24 = ((FragmentDashboardBinding) viewDataBinding92).z.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams20 = layoutParams24 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams24 : null;
        if (marginLayoutParams20 != null) {
            marginLayoutParams20.setMarginStart(dimensionPixelSize3);
            marginLayoutParams20.setMarginEnd(dimensionPixelSize3);
            marginLayoutParams20.bottomMargin = u0(16);
        }
    }
}
