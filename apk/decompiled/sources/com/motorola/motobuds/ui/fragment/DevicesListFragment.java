package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.layout.WindowMetricsCalculatorCompat;
import androidx.window.layout.util.WindowMetricsCompatHelperApi30Impl;
import androidx.window.layout.util.WindowMetricsCompatHelperApi34Impl;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.BondedDevicesAdapter;
import com.motorola.motobuds.cloudcmf.DailyFeatureSyncWorker;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.ActivityHomeBinding;
import com.motorola.motobuds.databinding.FragmentDevicesListBinding;
import com.motorola.motobuds.ui.BindingUtilsKt;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.h5;
import defpackage.i5;
import defpackage.j;
import defpackage.o;
import defpackage.q;
import defpackage.z;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicesListFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentDevicesListBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class DevicesListFragment extends Hilt_DevicesListFragment<FragmentDevicesListBinding> {
    public static final String E0;
    public final LinkedHashSet A0;
    public final ActivityResultLauncher B0;
    public boolean C0;
    public final h5 D0;
    public final ViewModelLazy r0;
    public int s0;
    public final HashSet t0;
    public final HashSet u0;
    public MotoBudsPreferencesManager v0;
    public BondedDevicesAdapter w0;
    public BluetoothUtils x0;
    public MotoBudsConnectivityManager y0;
    public final Handler z0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicesListFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "WAIT_DEVICES_CHECK", "J", "", "REQUEST_CODE_NOTIFICATION_PERMISSION", "I", "REQUEST_BLUETOOTH_PERMISSIONS", "IS_FMD_LAUNCH", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        E0 = Logger.Companion.a();
    }

    public DevicesListFragment() {
        final DevicesListFragment$special$$inlined$viewModels$default$1 devicesListFragment$special$$inlined$viewModels$default$1 = new DevicesListFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.DevicesListFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) devicesListFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.r0 = new ViewModelLazy(Reflection.a(HomeActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.DevicesListFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.DevicesListFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.DevicesListFragment$special$$inlined$viewModels$default$4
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
        this.t0 = new HashSet();
        this.u0 = new HashSet();
        this.z0 = new Handler(Looper.getMainLooper());
        this.A0 = new LinkedHashSet();
        this.B0 = a0(new defpackage.f(4, this), new ActivityResultContracts.StartActivityForResult());
        this.D0 = new h5(this, 0);
    }

    public static final void u0(DevicesListFragment devicesListFragment) {
        Log.d(E0, "startObservingConnection: ");
        if (devicesListFragment.D() && new PermissionUtils(devicesListFragment.d0()).a(new String[]{"android.permission.BLUETOOTH_CONNECT"})) {
            devicesListFragment.x0().p();
            if (devicesListFragment.O != null) {
                Transformations.a(devicesListFragment.x0().l).e(devicesListFragment.A(), new DevicesListFragment$sam$androidx_lifecycle_Observer$0(new i5(devicesListFragment, 2)));
            }
            MotoBudsConnectivityManager motoBudsConnectivityManager = devicesListFragment.y0;
            if (motoBudsConnectivityManager == null) {
                Intrinsics.f("motoBudsConnectivityManager");
                throw null;
            }
            z zVar = new z(3, devicesListFragment);
            motoBudsConnectivityManager.v = zVar;
            ((Handler) motoBudsConnectivityManager.i.getValue()).post(new q(zVar, 15, motoBudsConnectivityManager));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    public final void A0(Configuration configuration) {
        PostureState postureStateB;
        boolean z;
        Rect rectC;
        boolean zA;
        boolean zY;
        int dimensionPixelSize;
        RecyclerView recyclerView;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        if (configuration == null) {
            configuration = w().getConfiguration();
        }
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE == null) {
            return;
        }
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        if (postureStateB.a) {
            z = true;
        } else {
            Set set = Utils.a;
            if (Utils.v(contextS)) {
                z = true;
            } else {
                z = false;
            }
        }
        Set set2 = Utils.a;
        boolean zA2 = DisplayUtil.a(contextS);
        boolean zO = Utils.o(contextS);
        boolean z2 = configuration.smallestScreenWidthDp >= 600 || postureStateB.d;
        boolean z3 = (z || zA2 || z2) && !zO;
        try {
            WindowMetricsCalculator.a.getClass();
            WindowMetricsCalculatorCompat windowMetricsCalculatorCompat = WindowMetricsCalculator.Companion.c;
            windowMetricsCalculatorCompat.getClass();
            rectC = (Build.VERSION.SDK_INT >= 34 ? WindowMetricsCompatHelperApi34Impl.a : WindowMetricsCompatHelperApi30Impl.a).b(fragmentActivityE, windowMetricsCalculatorCompat.b).a.c();
        } catch (Exception unused) {
            rectC = null;
        }
        boolean z4 = !zO && ((z && (rectC != null && rectC.width() > rectC.height())) || configuration.orientation == 2 || postureStateB.c);
        if (zO) {
            zA = false;
        } else {
            MutableStateFlow mutableStateFlow2 = ParkerPostureRepository.a;
            if (ParkerPostureRepository.a() != null) {
                zA = Intrinsics.a(ParkerPostureRepository.a(), Boolean.TRUE);
            } else if (zA2 && z2) {
                zA = false;
            } else {
                zA = postureStateB.b;
            }
        }
        boolean z5 = !zA;
        try {
            Set set3 = Utils.a;
            zY = Utils.y(fragmentActivityE);
        } catch (Exception unused2) {
            zY = false;
        }
        boolean zA3 = Intrinsics.a(p0().i.d(), Boolean.TRUE);
        boolean z6 = zY || zA3 || this.C0;
        boolean zL = Utils.l(contextS);
        BondedDevicesAdapter bondedDevicesAdapterV0 = v0();
        boolean z7 = zL && zA3;
        if (bondedDevicesAdapterV0.k != z7) {
            bondedDevicesAdapterV0.k = z7;
            bondedDevicesAdapterV0.h();
        }
        if (zA2 && !zA && z6) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_landscape_split);
        } else if (z3 && z4 && z6) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_landscape_split);
        } else if (!z3 || zA || !z4 || z6) {
            dimensionPixelSize = (!z3 || zA || z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_parker_unfold);
        } else {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_parker_unfold_landscape);
        }
        boolean z8 = this.C0;
        StringBuilder sb = new StringBuilder("updateDevicesListPadding: isLargeScreen ");
        sb.append(z2);
        sb.append(" isLandscape ");
        sb.append(z4);
        sb.append(" isDeviceUnfolded ");
        e3.C(sb, z5, " isSplitActive ", z6, " (sideBySide=");
        e3.C(sb, zY, ", detailVisible=", zA3, ", splitRuleActive=");
        sb.append(z8);
        sb.append(") horizontalPadding ");
        sb.append(dimensionPixelSize);
        sb.append(" toolbarTitlePadding ");
        sb.append(dimensionPixelSize);
        Log.d(E0, sb.toString());
        FragmentDevicesListBinding fragmentDevicesListBinding = (FragmentDevicesListBinding) this.l0;
        if (fragmentDevicesListBinding != null && (recyclerView = fragmentDevicesListBinding.z) != null) {
            recyclerView.setPaddingRelative(dimensionPixelSize, recyclerView.getPaddingTop(), dimensionPixelSize, recyclerView.getPaddingBottom());
            recyclerView.O();
            recyclerView.requestLayout();
        }
        FragmentActivity fragmentActivityE3 = e();
        HomeActivity homeActivity = fragmentActivityE3 instanceof HomeActivity ? (HomeActivity) fragmentActivityE3 : null;
        if (homeActivity != null) {
            ActivityHomeBinding activityHomeBinding = homeActivity.S;
            if (activityHomeBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            CoordinatorLayout coordinatorLayout = activityHomeBinding.B;
            int paddingTop = coordinatorLayout.getPaddingTop();
            ActivityHomeBinding activityHomeBinding2 = homeActivity.S;
            if (activityHomeBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            coordinatorLayout.setPaddingRelative(0, paddingTop, 0, activityHomeBinding2.B.getPaddingBottom());
            ActivityHomeBinding activityHomeBinding3 = homeActivity.S;
            if (activityHomeBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding3.z.z.setExpandedTitleMarginStart(dimensionPixelSize);
            ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
            if (activityHomeBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding4.z.z.setExpandedTitleMarginEnd(dimensionPixelSize);
            ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
            if (activityHomeBinding5 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding5.z.C.e(true, false, true);
            ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
            if (activityHomeBinding6 != null) {
                activityHomeBinding6.z.z.requestLayout();
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
    }

    public final void B0() {
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        boolean zA = Intrinsics.a(p0().i.d(), Boolean.TRUE);
        boolean zL = Utils.l(contextS);
        boolean zY = false;
        boolean z = zL && zA;
        Log.d(E0, "updateToolbarStyle: applySvgBackgroundStyle=" + z + " (isDetailVisible=" + zA + ", isDynamicBg=" + zL + ")");
        if (z) {
            o0().k.i(-1);
            o0().p.i(null);
            o0().t(false);
            p0().r(false);
            o0().r(false);
            FragmentActivity fragmentActivityE = e();
            HomeActivity homeActivity = fragmentActivityE instanceof HomeActivity ? (HomeActivity) fragmentActivityE : null;
            if (homeActivity != null) {
                ActivityHomeBinding activityHomeBinding = homeActivity.S;
                if (activityHomeBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityHomeBinding.z.z.setCollapsedTitleTextColor(-1);
                ActivityHomeBinding activityHomeBinding2 = homeActivity.S;
                if (activityHomeBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityHomeBinding2.z.z.setExpandedTitleColor(-1);
                ActivityHomeBinding activityHomeBinding3 = homeActivity.S;
                if (activityHomeBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityHomeBinding3.z.A.setTitleTextColor(-1);
                homeActivity.T(false);
                homeActivity.U(false);
                return;
            }
            return;
        }
        o0().k.i(0);
        try {
            Set set = Utils.a;
            zY = Utils.y(b0());
        } catch (Exception unused) {
        }
        MutableLiveData mutableLiveData = o0().p;
        if (zY) {
            mutableLiveData.i(null);
        } else {
            mutableLiveData.i(Integer.valueOf(R.drawable.ic_arrow_back));
        }
        boolean z2 = true ^ zY;
        o0().t(z2);
        p0().r(z2);
        o0().r(z2);
        FragmentActivity fragmentActivityE2 = e();
        HomeActivity homeActivity2 = fragmentActivityE2 instanceof HomeActivity ? (HomeActivity) fragmentActivityE2 : null;
        if (homeActivity2 != null) {
            int iA = BindingUtilsKt.a(homeActivity2, R.attr.colorOnSurface);
            ActivityHomeBinding activityHomeBinding4 = homeActivity2.S;
            if (activityHomeBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding4.z.z.setCollapsedTitleTextColor(iA);
            ActivityHomeBinding activityHomeBinding5 = homeActivity2.S;
            if (activityHomeBinding5 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding5.z.z.setExpandedTitleColor(iA);
            ActivityHomeBinding activityHomeBinding6 = homeActivity2.S;
            if (activityHomeBinding6 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding6.z.A.setTitleTextColor(iA);
            homeActivity2.T(z2);
            homeActivity2.U(z2);
        }
    }

    public final void C0() {
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.y0;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("motoBudsConnectivityManager");
            throw null;
        }
        if (motoBudsConnectivityManager.g().getAdapter().isEnabled()) {
            int i = this.s0;
            h5 h5Var = this.D0;
            Handler handler = this.z0;
            if (i > 1) {
                handler.removeCallbacks(h5Var);
                z0(CollectionsKt.k0(x0().n));
            } else if (i != 1 || p0().q || this.f < 7 || !p0().s) {
                int i2 = this.s0;
                if (i2 == 1 || i2 == 0) {
                    z0(CollectionsKt.k0(x0().n));
                }
            } else {
                handler.removeCallbacks(h5Var);
                handler.postDelayed(h5Var, 2000L);
            }
            if (this.t0.isEmpty() && this.u0.isEmpty()) {
                Log.d(E0, "updateUI: no device found; navigateToDashboard");
                if (!D() || this.O == null) {
                    return;
                }
                Set set = Utils.a;
                Utils.D(FragmentKt.a(this), new ActionOnlyNavDirections(R.id.action_launch_dashboard_fragment));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Log.d(E0, "onCreateView: ");
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_devices_list, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentDevicesListBinding) viewDataBindingB).w(this);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentDevicesListBinding) viewDataBinding).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        Handler handler = this.z0;
        handler.removeCallbacksAndMessages(null);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        RecyclerView.Adapter adapter = ((FragmentDevicesListBinding) viewDataBinding).z.getAdapter();
        BondedDevicesAdapter bondedDevicesAdapter = adapter instanceof BondedDevicesAdapter ? (BondedDevicesAdapter) adapter : null;
        if (bondedDevicesAdapter != null) {
            bondedDevicesAdapter.g = null;
        }
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentDevicesListBinding) viewDataBinding2).z.setAdapter(null);
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.y0;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("motoBudsConnectivityManager");
            throw null;
        }
        motoBudsConnectivityManager.v = null;
        handler.removeCallbacksAndMessages(null);
        super.N();
        this.l0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        this.M = true;
        this.z0.removeCallbacksAndMessages(null);
        this.s0 = 0;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        A0(null);
        B0();
        Set set = Utils.a;
        if (!Utils.y(b0())) {
            p0().o = null;
        }
        v0().x(p0().o);
        new PermissionUtils(d0()).a(PermissionUtils.b);
        try {
            long j = w0().f().getLong("last_my_devices_sync_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j < 86400000 || !d0().getResources().getBoolean(R.bool.IS_FEATURE_NEW_MODEL_CLOUD_SUPPORT)) {
                return;
            }
            Log.d("DevicesListFragment", "onResume: triggering passive background feature sync (daily My Devices visit)");
            DailyFeatureSyncWorker.Companion.a(d0());
            MotoBudsPreferencesManager motoBudsPreferencesManagerW0 = w0();
            Log.d(MotoBudsPreferencesManager.d, "setLastMyDevicesSyncTime: " + jCurrentTimeMillis);
            motoBudsPreferencesManagerW0.f().edit().putLong("last_my_devices_sync_time", jCurrentTimeMillis).apply();
        } catch (Exception e) {
            Log.e("DevicesListFragment", "Failed to trigger sync in onResume", e);
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().q(0);
        o0().p(w().getColor(R.color.dynamic_surface, b0().getTheme()));
        int i = 1;
        o0().r(true);
        o0().s(false);
        A0(null);
        B0();
        FragmentDevicesListBinding fragmentDevicesListBinding = (FragmentDevicesListBinding) this.l0;
        RecyclerView recyclerView = fragmentDevicesListBinding != null ? fragmentDevicesListBinding.z : null;
        if (recyclerView != null) {
            ViewCompat.E(recyclerView, new j(27));
        }
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new DevicesListFragment$onViewCreated$2(this, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new DevicesListFragment$onViewCreated$3(this, null), 3);
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new DevicesListFragment$onViewCreated$4(this, null), 3);
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null) {
            LifecycleOwner lifecycleOwnerA4 = A();
            lifecycleOwnerA4.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA4), null, null, new DevicesListFragment$onViewCreated$5(this, fragmentActivityE, null), 3);
        }
        p0().i.e(A(), new DevicesListFragment$sam$androidx_lifecycle_Observer$0(new i5(this, i)));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        View view = this.O;
        if (view != null) {
            view.post(new q(this, 7, configuration));
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void q0() {
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.y0;
        if (motoBudsConnectivityManager == null) {
            Intrinsics.f("motoBudsConnectivityManager");
            throw null;
        }
        if (motoBudsConnectivityManager.g().getAdapter().isEnabled()) {
            Log.d(E0, "initialise: ");
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            RecyclerView recyclerView = ((FragmentDevicesListBinding) viewDataBinding).z;
            recyclerView.getClass();
            d0();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            z0(CollectionsKt.k0(x0().n));
            if (D()) {
                LifecycleOwner lifecycleOwnerA = A();
                lifecycleOwnerA.getClass();
                LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(lifecycleOwnerA);
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new DevicesListFragment$prefetchDeviceList$1(this, null), 2);
            }
            recyclerView.setAdapter(v0());
            v0().f = new i5(this, 0);
            v0().g = new defpackage.c(18, recyclerView);
            v0().h = new o(14, this);
        }
    }

    public final BondedDevicesAdapter v0() {
        BondedDevicesAdapter bondedDevicesAdapter = this.w0;
        if (bondedDevicesAdapter != null) {
            return bondedDevicesAdapter;
        }
        Intrinsics.f("mBondedDevicesAdapter");
        throw null;
    }

    public final MotoBudsPreferencesManager w0() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.v0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final HomeActivityViewModel x0() {
        return (HomeActivityViewModel) this.r0.getValue();
    }

    public final void y0(BTDeviceDetails bTDeviceDetails) {
        if (D()) {
            Intent intent = new Intent(d0(), (Class<?>) BudsDetailedInfoActivity.class);
            intent.putExtra("macAddress", bTDeviceDetails.f.getAddress());
            l0(intent);
        }
    }

    public final void z0(List list) {
        HashSet hashSet;
        HashSet hashSet2;
        LinkedHashSet linkedHashSet;
        Set<Pair> setO0;
        Object next;
        String str = E0;
        Log.d(str, "updateConnectedDevices: " + list);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.u0;
            Object obj = null;
            hashSet2 = this.t0;
            if (!zHasNext) {
                break;
            }
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) it.next();
            Iterator it2 = hashSet2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.a(((BTDeviceDetails) next).f.getAddress(), scanBudsEntity.getPublicAddress()));
            BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) next;
            if (bTDeviceDetails != null) {
                String modelId = scanBudsEntity.getModelId();
                modelId.getClass();
                bTDeviceDetails.i = modelId;
                String colourCode = scanBudsEntity.getColourCode();
                colourCode.getClass();
                bTDeviceDetails.j = colourCode;
                if (!StringsKt.B(scanBudsEntity.getDeviceName())) {
                    String deviceName = scanBudsEntity.getDeviceName();
                    deviceName.getClass();
                    bTDeviceDetails.g = deviceName;
                }
                String modelId2 = scanBudsEntity.getModelId();
                Integer numD0 = StringsKt.d0(scanBudsEntity.getColourCode());
                linkedHashSet2.add(new Pair(modelId2, Integer.valueOf(numD0 != null ? numD0.intValue() : 0)));
            }
            for (Object obj2 : hashSet) {
                if (Intrinsics.a(((BTDeviceDetails) obj2).f.getAddress(), scanBudsEntity.getPublicAddress())) {
                    obj = obj2;
                    break;
                }
            }
            BTDeviceDetails bTDeviceDetails2 = (BTDeviceDetails) obj;
            if (bTDeviceDetails2 != null) {
                String modelId3 = scanBudsEntity.getModelId();
                modelId3.getClass();
                bTDeviceDetails2.i = modelId3;
                String colourCode2 = scanBudsEntity.getColourCode();
                colourCode2.getClass();
                bTDeviceDetails2.j = colourCode2;
                if (!StringsKt.B(scanBudsEntity.getDeviceName())) {
                    String deviceName2 = scanBudsEntity.getDeviceName();
                    deviceName2.getClass();
                    bTDeviceDetails2.g = deviceName2;
                }
                Log.d(str, "updateConnectedDevices: updating " + bTDeviceDetails2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.A0;
        linkedHashSet3.getClass();
        Collection<?> collectionQ = CollectionsKt.q(linkedHashSet3);
        if (collectionQ.isEmpty()) {
            setO0 = CollectionsKt.o0(linkedHashSet2);
        } else {
            if (collectionQ instanceof Set) {
                linkedHashSet = new LinkedHashSet();
                for (Object obj3 : linkedHashSet2) {
                    if (!((Set) collectionQ).contains(obj3)) {
                        linkedHashSet.add(obj3);
                    }
                }
            } else {
                linkedHashSet = new LinkedHashSet(linkedHashSet2);
                linkedHashSet.removeAll(collectionQ);
            }
            setO0 = linkedHashSet;
        }
        for (Pair pair : setO0) {
            AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
            Context contextD0 = d0();
            Set set = Utils.a;
            String str2 = (String) pair.f;
            str2.getClass();
            AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
            assetManagerUtil.k(contextD0, AssetManagerUtil.MODEL.Companion.b(str2, 6, null), ((Number) pair.g).intValue());
        }
        linkedHashSet3.clear();
        linkedHashSet3.addAll(linkedHashSet2);
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            next2.getClass();
            BTDeviceDetails bTDeviceDetails3 = (BTDeviceDetails) next2;
            if (bTDeviceDetails3.i.length() != 0 && !StringsKt.B(bTDeviceDetails3.j)) {
                hashSet3.add(bTDeviceDetails3);
            }
        }
        Iterator it4 = hashSet.iterator();
        it4.getClass();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            next3.getClass();
            BTDeviceDetails bTDeviceDetails4 = (BTDeviceDetails) next3;
            if (bTDeviceDetails4.i.length() != 0 && !StringsKt.B(bTDeviceDetails4.j)) {
                hashSet4.add(bTDeviceDetails4);
            }
        }
        v0().w(hashSet3, hashSet4);
    }
}
