package com.motorola.motobuds.ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavInflater;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.google.android.material.appbar.AppBarLayout;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.ActivityHomeBinding;
import com.motorola.motobuds.layouts.ViewUtils;
import com.motorola.motobuds.metrics.MetricsUtils;
import com.motorola.motobuds.ui.BindingUtilsKt;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.a4;
import defpackage.e3;
import defpackage.j;
import defpackage.r;
import defpackage.t6;
import defpackage.u7;
import defpackage.w7;
import defpackage.y7;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/HomeActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class HomeActivity extends Hilt_HomeActivity {
    public static final String c0;
    public ActivityHomeBinding S;
    public MotoBudsPreferencesManager T;
    public OkHttpClient W;
    public boolean Y;
    public final ViewModelLazy U = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ViewModelLazy V = new ViewModelLazy(Reflection.a(HomeActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.HomeActivity$special$$inlined$viewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ArrayDeque X = new ArrayDeque();
    public final Lazy Z = LazyKt.b(new a(this, 1));
    public final t6 a0 = new t6(1, this);
    public final y7 b0 = new y7(this, 0);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/activity/HomeActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "EXTRA_AUTO_LAUNCH_DETAILS_ACTIVITY", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        c0 = Logger.Companion.a();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean C() {
        NavHostController navHostControllerQ = Q();
        return (navHostControllerQ != null && navHostControllerQ.e()) || super.C();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        HomeActivity$fetchVersion$1 homeActivity$fetchVersion$1;
        if (continuationImpl instanceof HomeActivity$fetchVersion$1) {
            homeActivity$fetchVersion$1 = (HomeActivity$fetchVersion$1) continuationImpl;
            int i = homeActivity$fetchVersion$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                homeActivity$fetchVersion$1.k = i - Integer.MIN_VALUE;
            } else {
                homeActivity$fetchVersion$1 = new HomeActivity$fetchVersion$1(this, continuationImpl);
            }
        } else {
            homeActivity$fetchVersion$1 = new HomeActivity$fetchVersion$1(this, continuationImpl);
        }
        Object objF = homeActivity$fetchVersion$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = homeActivity$fetchVersion$1.k;
        if (i2 == 0) {
            ResultKt.b(objF);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
            HomeActivity$fetchVersion$2 homeActivity$fetchVersion$2 = new HomeActivity$fetchVersion$2(str, this, str2, null);
            homeActivity$fetchVersion$1.k = 1;
            objF = BuildersKt.f(defaultIoScheduler, homeActivity$fetchVersion$2, homeActivity$fetchVersion$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objF);
        }
        return ((Result) objF).f;
    }

    public final BudsActivityViewModel N() {
        return (BudsActivityViewModel) this.U.getValue();
    }

    public final HomeActivityViewModel O() {
        return (HomeActivityViewModel) this.V.getValue();
    }

    public final MotoBudsPreferencesManager P() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.T;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final NavHostController Q() {
        Fragment fragmentG = y().G(R.id.nav_host_container);
        NavHostFragment navHostFragment = fragmentG instanceof NavHostFragment ? (NavHostFragment) fragmentG : null;
        if (navHostFragment != null) {
            return navHostFragment.m0();
        }
        return null;
    }

    public final void R() {
        Pair pair = (Pair) O().k.d();
        if (pair != null) {
            V((String) pair.f, (String) pair.g);
        }
    }

    public final void S() {
        ActivityHomeBinding activityHomeBinding = this.S;
        if (activityHomeBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CoordinatorLayout coordinatorLayout = activityHomeBinding.B;
        if (activityHomeBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        int paddingTop = coordinatorLayout.getPaddingTop();
        ActivityHomeBinding activityHomeBinding2 = this.S;
        if (activityHomeBinding2 != null) {
            coordinatorLayout.setPaddingRelative(0, paddingTop, 0, activityHomeBinding2.B.getPaddingBottom());
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void T(boolean z) {
        if (z) {
            Set set = Utils.a;
            if (!Utils.y(this)) {
                ActivityHomeBinding activityHomeBinding = this.S;
                if (activityHomeBinding != null) {
                    activityHomeBinding.z.A.setNavigationIcon(R.drawable.ic_arrow_back);
                    return;
                } else {
                    Intrinsics.f("mBinding");
                    throw null;
                }
            }
        }
        ActivityHomeBinding activityHomeBinding2 = this.S;
        if (activityHomeBinding2 != null) {
            activityHomeBinding2.z.A.setNavigationIcon((Drawable) null);
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void U(boolean z) {
        NavDestination navDestinationF;
        NavHostController navHostControllerQ = Q();
        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
        boolean z2 = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
        ActivityHomeBinding activityHomeBinding = this.S;
        if (activityHomeBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityHomeBinding.z.B.setVisibility((!z || z2) ? 8 : 0);
        O().r(z);
        N().t(z);
    }

    public final void V(String str, String str2) {
        str.getClass();
        str2.getClass();
        Set set = Utils.a;
        boolean z = Utils.y(this) && Intrinsics.a(O().i.d(), Boolean.TRUE);
        if (Utils.l(this) && z) {
            ActivityHomeBinding activityHomeBinding = this.S;
            if (activityHomeBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding.C.setBackgroundColor(0);
            ActivityHomeBinding activityHomeBinding2 = this.S;
            if (activityHomeBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            CoordinatorLayout coordinatorLayout = activityHomeBinding2.B;
            coordinatorLayout.getClass();
            Utils.G(this, coordinatorLayout, str, str2);
            X(true);
        } else {
            ActivityHomeBinding activityHomeBinding3 = this.S;
            if (activityHomeBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding3.B.setBackgroundColor(getResources().getColor(R.color.dynamic_surface, getTheme()));
            ActivityHomeBinding activityHomeBinding4 = this.S;
            if (activityHomeBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityHomeBinding4.C.setBackgroundColor(getResources().getColor(R.color.dynamic_surface, getTheme()));
            X(false);
        }
        W();
    }

    public final void W() {
        MutableLiveData mutableLiveData = O().p;
        Set set = Utils.a;
        mutableLiveData.k(Boolean.valueOf(Utils.y(this) && (Utils.v(this) || Utils.z(this))));
    }

    public final void X(final boolean z) {
        ActivityHomeBinding activityHomeBinding = this.S;
        if (activityHomeBinding != null) {
            activityHomeBinding.j.post(new Runnable() { // from class: x7
                /* JADX WARN: Code duplicated, block: B:61:0x013a  */
                @Override // java.lang.Runnable
                public final void run() {
                    int iA;
                    NavDestination navDestinationF;
                    String str = HomeActivity.c0;
                    HomeActivity homeActivity = this.f;
                    if (homeActivity.isFinishing() || homeActivity.isDestroyed()) {
                        return;
                    }
                    ActivityHomeBinding activityHomeBinding2 = homeActivity.S;
                    if (z) {
                        if (activityHomeBinding2 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding2.z.j.setBackgroundColor(0);
                        ActivityHomeBinding activityHomeBinding3 = homeActivity.S;
                        if (activityHomeBinding3 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding3.z.z.setBackgroundColor(0);
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding4.z.z.setContentScrim(new ColorDrawable(0));
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.C.setBackgroundColor(0);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setCollapsedTitleTextColor(-1);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding7.z.z.setExpandedTitleColor(-1);
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (activityHomeBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding8.z.A.setTitleTextColor(-1);
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding9.z.A.setNavigationIcon((Drawable) null);
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (activityHomeBinding10 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding10.z.B.setVisibility(8);
                        homeActivity.O().r(false);
                        homeActivity.N().t(false);
                        homeActivity.N().r(false);
                        return;
                    }
                    if (activityHomeBinding2 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding2.z.j.setBackgroundColor(homeActivity.getResources().getColor(R.color.dynamic_surface, homeActivity.getTheme()));
                    ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                    if (activityHomeBinding11 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding11.z.z.setBackgroundColor(homeActivity.getResources().getColor(R.color.dynamic_surface, homeActivity.getTheme()));
                    ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                    if (activityHomeBinding12 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding12.z.z.setContentScrim(new ColorDrawable(homeActivity.getResources().getColor(R.color.dynamic_surface, homeActivity.getTheme())));
                    ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                    if (activityHomeBinding13 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding13.C.setBackgroundColor(homeActivity.getResources().getColor(R.color.dynamic_surface, homeActivity.getTheme()));
                    Integer num = (Integer) homeActivity.N().k.d();
                    if (num == null) {
                        iA = BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                    } else {
                        if (num.intValue() == 0) {
                            num = null;
                        }
                        if (num != null) {
                            iA = num.intValue();
                        } else {
                            iA = BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        }
                    }
                    ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                    if (activityHomeBinding14 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding14.z.z.setCollapsedTitleTextColor(iA);
                    ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                    if (activityHomeBinding15 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding15.z.z.setExpandedTitleColor(iA);
                    ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                    if (activityHomeBinding16 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding16.z.A.setTitleTextColor(iA);
                    NavHostController navHostControllerQ = homeActivity.Q();
                    if (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null || navDestinationF.g.e != R.id.fragment_devices_list) {
                        return;
                    }
                    Set set = Utils.a;
                    boolean zY = Utils.y(homeActivity);
                    boolean z2 = !zY;
                    ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                    if (activityHomeBinding17 == null) {
                        Intrinsics.f("mBinding");
                        throw null;
                    }
                    activityHomeBinding17.z.B.setVisibility(zY ? 8 : 0);
                    homeActivity.O().r(z2);
                    homeActivity.N().t(z2);
                    ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                    if (zY) {
                        if (activityHomeBinding18 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding18.z.A.setNavigationIcon((Drawable) null);
                    } else {
                        if (activityHomeBinding18 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding18.z.A.setNavigationIcon(R.drawable.ic_arrow_back);
                    }
                    homeActivity.N().r(z2);
                }
            });
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        NavDestination navDestinationF;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        e3.y("onConfigurationChanged: orientation = ", configuration.orientation, c0);
        try {
            NavHostController navHostControllerQ = Q();
            if (navHostControllerQ != null && (navDestinationF = navHostControllerQ.b.f()) != null && navDestinationF.g.e == R.id.fragment_devices_list) {
                ActivityHomeBinding activityHomeBinding = this.S;
                if (activityHomeBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = activityHomeBinding.B;
                int paddingTop = coordinatorLayout.getPaddingTop();
                ActivityHomeBinding activityHomeBinding2 = this.S;
                if (activityHomeBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                coordinatorLayout.setPaddingRelative(0, paddingTop, 0, activityHomeBinding2.B.getPaddingBottom());
            }
        } catch (Exception unused) {
        }
        W();
        ActivityHomeBinding activityHomeBinding3 = this.S;
        if (activityHomeBinding3 != null) {
            activityHomeBinding3.j.post(new r(14, this));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x020b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.motorola.motobuds.ui.activity.Hilt_HomeActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        int intExtra;
        Intent intent;
        String str = c0;
        Log.d(str, "onCreate: ");
        super.onCreate(bundle);
        final int i = 0;
        BaseActivity.G(this, false);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_home);
        viewDataBindingC.getClass();
        ActivityHomeBinding activityHomeBinding = (ActivityHomeBinding) viewDataBindingC;
        this.S = activityHomeBinding;
        activityHomeBinding.w(this);
        ActivityHomeBinding activityHomeBinding2 = this.S;
        if (activityHomeBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityHomeBinding2.j.setOnApplyWindowInsetsListener(new u7(i));
        View viewFindViewById = findViewById(R.id.mb_collapsible_tbl);
        viewFindViewById.getClass();
        ActivityHomeBinding activityHomeBinding3 = this.S;
        if (activityHomeBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        D(activityHomeBinding3.z.A);
        N().j.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i2 = i;
                int i3 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i2) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i3 = 0;
                        }
                        appCompatImageView.setVisibility(i3);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i3 = 0;
                        }
                        appCompatImageView2.setVisibility(i3);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i2 = 1;
        N().k.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i3 = i2;
                int i4 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i3) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i4 = 0;
                        }
                        appCompatImageView.setVisibility(i4);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i4 = 0;
                        }
                        appCompatImageView2.setVisibility(i4);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i3 = 2;
        N().l.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i4 = i3;
                int i5 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i4) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i5 = 0;
                        }
                        appCompatImageView.setVisibility(i5);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i5 = 0;
                        }
                        appCompatImageView2.setVisibility(i5);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i4 = 3;
        N().h.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i5 = i4;
                int i6 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i5) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i6 = 0;
                        }
                        appCompatImageView.setVisibility(i6);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i6 = 0;
                        }
                        appCompatImageView2.setVisibility(i6);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i5 = 4;
        N().p.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i6 = i5;
                int i7 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i6) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i7 = 0;
                        }
                        appCompatImageView.setVisibility(i7);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i7 = 0;
                        }
                        appCompatImageView2.setVisibility(i7);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i6 = 5;
        N().w.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i7 = i6;
                int i8 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i7) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i8 = 0;
                        }
                        appCompatImageView.setVisibility(i8);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i8 = 0;
                        }
                        appCompatImageView2.setVisibility(i8);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i7 = 6;
        O().m.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i8 = i7;
                int i9 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i8) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i9 = 0;
                        }
                        appCompatImageView.setVisibility(i9);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i9 = 0;
                        }
                        appCompatImageView2.setVisibility(i9);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i8 = 7;
        N().m.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i9 = i8;
                int i10 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i9) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i10 = 0;
                        }
                        appCompatImageView.setVisibility(i10);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i10 = 0;
                        }
                        appCompatImageView2.setVisibility(i10);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i9 = 8;
        N().n.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i10 = i9;
                int i11 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i10) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding4 = homeActivity.S;
                        if (activityHomeBinding4 != null) {
                            activityHomeBinding4.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding5 = homeActivity.S;
                        if (activityHomeBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding5.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding6.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 != null) {
                            activityHomeBinding7.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding8.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding9.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding10.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding10.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding11 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding11.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ == null || (navDestinationF = navHostControllerQ.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (activityHomeBinding12 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding12.z.B;
                        if (bool2.booleanValue() && !z) {
                            i11 = 0;
                        }
                        appCompatImageView.setVisibility(i11);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ2 == null || (navDestinationF2 = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (activityHomeBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding13.z.B;
                        if (bool3.booleanValue() && !z) {
                            i11 = 0;
                        }
                        appCompatImageView2.setVisibility(i11);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                            if (activityHomeBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding15.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding14 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding14.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                                if (activityHomeBinding18 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding18.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding17 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding17.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        ActivityHomeBinding activityHomeBinding4 = this.S;
        if (activityHomeBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityHomeBinding4.z.B.setOnClickListener(new w7(this, i));
        ActivityHomeBinding activityHomeBinding5 = this.S;
        if (activityHomeBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityHomeBinding5.z.j.addOnLayoutChangeListener(new a4(i2, this));
        MetricsUtils.b(this, Intrinsics.a(P().h(), "user_stats_granted"));
        if (getIntent().hasExtra("extra_auto_launch_details_activity")) {
            getIntent().getBooleanExtra("extra_auto_launch_details_activity", true);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("extra_auto_launch_details_activity", O().r);
        NavHostController navHostControllerQ = Q();
        if (navHostControllerQ != null) {
            navHostControllerQ.b.r(((NavInflater) navHostControllerQ.h.getValue()).b(R.navigation.home_nav_graph), bundle2);
            ActivityKt.a(this, navHostControllerQ, (AppBarConfiguration) this.Z.getValue());
            navHostControllerQ.a(this.b0);
            if (I().l().isEmpty()) {
                ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.action_launch_dashboard_fragment);
                Set set = Utils.a;
                Utils.D(navHostControllerQ, actionOnlyNavDirections);
            }
        }
        Intent intent2 = getIntent();
        String action = intent2 != null ? intent2.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1243050994:
                    if (action.equals("com.motorola.motobuds.START_PAIRING")) {
                        Intent intent3 = new Intent(this, (Class<?>) PairingActivity.class);
                        intent3.setAction(intent2.getAction());
                        startActivity(intent3);
                    }
                    break;
                case -95848266:
                    if (action.equals("action_launch_from_pairing")) {
                        stringExtra = intent2.getStringExtra("macAddress");
                        intExtra = intent2.getIntExtra("extra_feature_id", -1);
                        e3.z("handleIntent:  macAddress: ", O().o, str);
                        if (stringExtra != null && !StringsKt.B(stringExtra)) {
                            Log.d(str, "launchBudsDetailedInfoActivity: ".concat(stringExtra));
                            O().o = stringExtra;
                            intent = new Intent(this, (Class<?>) BudsDetailedInfoActivity.class);
                            intent.putExtra("macAddress", stringExtra);
                            if (intExtra != -1) {
                                intent.putExtra("extra_feature_id", intExtra);
                            }
                            intent.setAction(getIntent().getAction());
                            startActivity(intent);
                            O().r = false;
                        }
                    }
                    break;
                case 602481597:
                    if (action.equals("action_launch_from_notification")) {
                        stringExtra = intent2.getStringExtra("macAddress");
                        intExtra = intent2.getIntExtra("extra_feature_id", -1);
                        e3.z("handleIntent:  macAddress: ", O().o, str);
                        if (stringExtra != null) {
                            Log.d(str, "launchBudsDetailedInfoActivity: ".concat(stringExtra));
                            O().o = stringExtra;
                            intent = new Intent(this, (Class<?>) BudsDetailedInfoActivity.class);
                            intent.putExtra("macAddress", stringExtra);
                            if (intExtra != -1) {
                                intent.putExtra("extra_feature_id", intExtra);
                            }
                            intent.setAction(getIntent().getAction());
                            startActivity(intent);
                            O().r = false;
                        }
                    }
                    break;
                case 756348886:
                    if (action.equals("action_launch_from_feature_source")) {
                        stringExtra = intent2.getStringExtra("macAddress");
                        intExtra = intent2.getIntExtra("extra_feature_id", -1);
                        e3.z("handleIntent:  macAddress: ", O().o, str);
                        if (stringExtra != null) {
                            Log.d(str, "launchBudsDetailedInfoActivity: ".concat(stringExtra));
                            O().o = stringExtra;
                            intent = new Intent(this, (Class<?>) BudsDetailedInfoActivity.class);
                            intent.putExtra("macAddress", stringExtra);
                            if (intExtra != -1) {
                                intent.putExtra("extra_feature_id", intExtra);
                            }
                            intent.setAction(getIntent().getAction());
                            startActivity(intent);
                            O().r = false;
                        }
                    }
                    break;
                case 1077157063:
                    if (action.equals("action_launch_home_embedded")) {
                        stringExtra = intent2.getStringExtra("macAddress");
                        intExtra = intent2.getIntExtra("extra_feature_id", -1);
                        e3.z("handleIntent:  macAddress: ", O().o, str);
                        if (stringExtra != null) {
                            Log.d(str, "launchBudsDetailedInfoActivity: ".concat(stringExtra));
                            O().o = stringExtra;
                            intent = new Intent(this, (Class<?>) BudsDetailedInfoActivity.class);
                            intent.putExtra("macAddress", stringExtra);
                            if (intExtra != -1) {
                                intent.putExtra("extra_feature_id", intExtra);
                            }
                            intent.setAction(getIntent().getAction());
                            startActivity(intent);
                            O().r = false;
                        }
                    }
                    break;
            }
        }
        if (P().f().getBoolean("cta_dialog_agreed", false)) {
            BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new HomeActivity$checkForUpgrade$1(this, System.currentTimeMillis(), null), 3);
        }
        O().k.e(this, this.a0);
        final int i10 = 9;
        O().i.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i11 = i10;
                int i12 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i11) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 != null) {
                            activityHomeBinding6.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding7.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (activityHomeBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding8.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 != null) {
                            activityHomeBinding9.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding10.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding10.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (activityHomeBinding11 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding11.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding12.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding12.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding13 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding13.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding13 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding13.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ2 == null || (navDestinationF = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (activityHomeBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding14.z.B;
                        if (bool2.booleanValue() && !z) {
                            i12 = 0;
                        }
                        appCompatImageView.setVisibility(i12);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ3 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ3 == null || (navDestinationF2 = navHostControllerQ3.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                        if (activityHomeBinding15 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding15.z.B;
                        if (bool3.booleanValue() && !z) {
                            i12 = 0;
                        }
                        appCompatImageView2.setVisibility(i12);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (activityHomeBinding17 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding17.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                            if (activityHomeBinding18 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding18.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding110 = homeActivity.S;
                                if (activityHomeBinding110 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding110.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding111 = homeActivity.S;
                                if (activityHomeBinding111 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding111.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        final int i11 = 10;
        O().p.e(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: v7
            public final /* synthetic */ HomeActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                boolean z;
                int iA;
                NavDestination navDestinationF;
                NavDestination navDestinationF2;
                int iA2;
                int i12 = i11;
                int i13 = 8;
                Unit unit = Unit.a;
                HomeActivity homeActivity = this.g;
                switch (i12) {
                    case 0:
                        String str2 = (String) obj;
                        ActivityHomeBinding activityHomeBinding6 = homeActivity.S;
                        if (activityHomeBinding6 != null) {
                            activityHomeBinding6.z.z.setTitle(str2);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Integer num = (Integer) obj;
                        String str3 = HomeActivity.c0;
                        z = Utils.l(homeActivity) && Intrinsics.a(homeActivity.O().i.d(), Boolean.TRUE);
                        if (num == null || num.intValue() == 0) {
                            iA = z ? -1 : BindingUtilsKt.a(homeActivity, R.attr.colorOnSurface);
                        } else {
                            iA = num.intValue();
                        }
                        ActivityHomeBinding activityHomeBinding7 = homeActivity.S;
                        if (activityHomeBinding7 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding7.z.z.setCollapsedTitleTextColor(iA);
                        ActivityHomeBinding activityHomeBinding8 = homeActivity.S;
                        if (activityHomeBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityHomeBinding8.z.z.setExpandedTitleColor(iA);
                        ActivityHomeBinding activityHomeBinding9 = homeActivity.S;
                        if (activityHomeBinding9 != null) {
                            activityHomeBinding9.z.A.setTitleTextColor(iA);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        String str4 = HomeActivity.c0;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityHomeBinding activityHomeBinding10 = homeActivity.S;
                        if (zBooleanValue) {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding10.z.z.setVisibility(8);
                        } else {
                            if (activityHomeBinding10 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding10.z.z.setVisibility(0);
                        }
                        return unit;
                    case 3:
                        Boolean bool = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding11 = homeActivity.S;
                        if (activityHomeBinding11 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityHomeBinding11.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityHomeBinding activityHomeBinding12 = homeActivity.S;
                        if (zBooleanValue2) {
                            if (activityHomeBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityHomeBinding12.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityHomeBinding12 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityHomeBinding12.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 4:
                        Integer num2 = (Integer) obj;
                        ActivityHomeBinding activityHomeBinding13 = homeActivity.S;
                        if (num2 == null) {
                            if (activityHomeBinding13 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding13.z.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityHomeBinding13 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding13.z.A.setNavigationIcon(num2.intValue());
                        }
                        return unit;
                    case 5:
                        Boolean bool2 = (Boolean) obj;
                        String str5 = HomeActivity.c0;
                        NavHostController navHostControllerQ2 = homeActivity.Q();
                        Integer numValueOf = (navHostControllerQ2 == null || (navDestinationF = navHostControllerQ2.b.f()) == null) ? null : Integer.valueOf(navDestinationF.g.e);
                        z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding14 = homeActivity.S;
                        if (activityHomeBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityHomeBinding14.z.B;
                        if (bool2.booleanValue() && !z) {
                            i13 = 0;
                        }
                        appCompatImageView.setVisibility(i13);
                        return unit;
                    case 6:
                        Boolean bool3 = (Boolean) obj;
                        String str6 = HomeActivity.c0;
                        NavHostController navHostControllerQ3 = homeActivity.Q();
                        Integer numValueOf2 = (navHostControllerQ3 == null || (navDestinationF2 = navHostControllerQ3.b.f()) == null) ? null : Integer.valueOf(navDestinationF2.g.e);
                        z = numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_pair_device;
                        ActivityHomeBinding activityHomeBinding15 = homeActivity.S;
                        if (activityHomeBinding15 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = activityHomeBinding15.z.B;
                        if (bool3.booleanValue() && !z) {
                            i13 = 0;
                        }
                        appCompatImageView2.setVisibility(i13);
                        return unit;
                    case 7:
                        Integer num3 = (Integer) obj;
                        String str7 = HomeActivity.c0;
                        boolean zL = Utils.l(homeActivity);
                        if (zL) {
                            iA2 = 0;
                        } else {
                            num3.getClass();
                            iA2 = BindingUtilsKt.a(homeActivity, num3.intValue());
                        }
                        ActivityHomeBinding activityHomeBinding16 = homeActivity.S;
                        if (zL) {
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.j.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding17 = homeActivity.S;
                            if (activityHomeBinding17 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding17.z.z.setBackgroundColor(0);
                            ActivityHomeBinding activityHomeBinding18 = homeActivity.S;
                            if (activityHomeBinding18 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding18.z.z.setContentScrim(new ColorDrawable(0));
                        } else {
                            if (activityHomeBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityHomeBinding16.z.z.setBackgroundColor(iA2);
                        }
                        num3.getClass();
                        homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(BindingUtilsKt.a(homeActivity, num3.intValue())));
                        homeActivity.getWindow().setStatusBarColor(0);
                        homeActivity.getWindow().setNavigationBarColor(0);
                        return unit;
                    case 8:
                        Integer num4 = (Integer) obj;
                        String str8 = HomeActivity.c0;
                        boolean zL2 = Utils.l(homeActivity);
                        if (num4 != null && num4.intValue() != 0) {
                            ActivityHomeBinding activityHomeBinding19 = homeActivity.S;
                            if (zL2) {
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.j.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding110 = homeActivity.S;
                                if (activityHomeBinding110 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding110.z.z.setBackgroundColor(0);
                                ActivityHomeBinding activityHomeBinding111 = homeActivity.S;
                                if (activityHomeBinding111 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding111.z.z.setContentScrim(new ColorDrawable(0));
                            } else {
                                if (activityHomeBinding19 == null) {
                                    Intrinsics.f("mBinding");
                                    throw null;
                                }
                                activityHomeBinding19.z.z.setBackgroundColor(num4.intValue());
                            }
                            homeActivity.getWindow().setBackgroundDrawable(new ColorDrawable(num4.intValue()));
                            homeActivity.getWindow().setStatusBarColor(0);
                            homeActivity.getWindow().setNavigationBarColor(0);
                        }
                        return unit;
                    case 9:
                        String str9 = HomeActivity.c0;
                        boolean zL3 = Utils.l(homeActivity);
                        if (Intrinsics.a((Boolean) obj, Boolean.TRUE) && zL3) {
                            homeActivity.X(true);
                            homeActivity.R();
                        } else {
                            homeActivity.X(false);
                        }
                        return unit;
                    default:
                        Boolean bool4 = (Boolean) obj;
                        ActivityHomeBinding activityHomeBinding20 = homeActivity.S;
                        if (activityHomeBinding20 != null) {
                            activityHomeBinding20.A.setVisibility(Intrinsics.a(bool4, Boolean.TRUE) ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                }
            }
        }));
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new HomeActivity$observePostureEvents$1(this, null), 3);
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_HomeActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Log.d(c0, "onDestroy: ");
        O().k.j(this.a0);
        super.onDestroy();
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        F();
        W();
        Set set = Utils.a;
        Log.d(c0, "isSideBySideSplit() = " + Utils.y(this) + ", onResume: " + O().p.d());
        R();
    }
}
