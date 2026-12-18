package com.motorola.motobuds.ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavHostController;
import androidx.navigation.NavInflater;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.google.android.material.appbar.AppBarLayout;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.ActivityTutorialBinding;
import com.motorola.motobuds.layouts.ViewUtils;
import com.motorola.motobuds.ui.BindingUtilsKt;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.cd;
import defpackage.o2;
import defpackage.y7;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/TutorialActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class TutorialActivity extends Hilt_TutorialActivity {
    public static final /* synthetic */ int V = 0;
    public ActivityTutorialBinding S;
    public final ViewModelLazy T = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.TutorialActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.TutorialActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.TutorialActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final Lazy U = LazyKt.b(new a(this, 3));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/TutorialActivity$Companion;", "", "", "EXTRA_PAIRED_DEVICE_DETAILS", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean C() {
        Fragment fragmentG = y().G(R.id.nav_host_fragment);
        fragmentG.getClass();
        return ((NavHostFragment) fragmentG).m0().e() || super.C();
    }

    public final BudsActivityViewModel M() {
        return (BudsActivityViewModel) this.T.getValue();
    }

    public final void N(WindowInsetsCompat windowInsetsCompat) {
        int paddingBottom;
        Insets insetsE;
        int dimensionPixelSize = ((M().t.d() == DevicePairedSetUpFragment.Companion.SCREENS.h) || Intrinsics.a(M().o.d(), Boolean.TRUE) || (M().t.d() == DevicePairedSetUpFragment.Companion.SCREENS.f)) ? 0 : getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin);
        if (windowInsetsCompat == null) {
            ActivityTutorialBinding activityTutorialBinding = this.S;
            if (activityTutorialBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            windowInsetsCompat = ViewCompat.k(activityTutorialBinding.j);
        }
        if (windowInsetsCompat == null || (insetsE = windowInsetsCompat.e(7)) == null) {
            ActivityTutorialBinding activityTutorialBinding2 = this.S;
            if (activityTutorialBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            paddingBottom = activityTutorialBinding2.j.getPaddingBottom();
        } else {
            paddingBottom = insetsE.d;
        }
        ActivityTutorialBinding activityTutorialBinding3 = this.S;
        if (activityTutorialBinding3 != null) {
            activityTutorialBinding3.j.setPadding(dimensionPixelSize, 0, dimensionPixelSize, paddingBottom);
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_TutorialActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_tutorial);
        viewDataBindingC.getClass();
        ActivityTutorialBinding activityTutorialBinding = (ActivityTutorialBinding) viewDataBindingC;
        this.S = activityTutorialBinding;
        activityTutorialBinding.w(this);
        ActivityTutorialBinding activityTutorialBinding2 = this.S;
        if (activityTutorialBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        D(activityTutorialBinding2.A.A);
        ActionBar actionBarB = B();
        final int i = 1;
        if (actionBarB != null) {
            actionBarB.q(true);
        }
        ActionBar actionBarB2 = B();
        if (actionBarB2 != null) {
            actionBarB2.r();
        }
        final int i2 = 7;
        M().j.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3 = i2;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i3) {
                    case 0:
                        int i4 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i5 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i6 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i7 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i3 = 8;
        M().l.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4 = i3;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i4) {
                    case 0:
                        int i5 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i6 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i7 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i8 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i4 = 9;
        M().p.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i5 = i4;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i5) {
                    case 0:
                        int i6 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i7 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i8 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i9 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        M().w.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i5 = i;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i5) {
                    case 0:
                        int i6 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i7 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i8 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i9 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i5 = 2;
        M().m.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i6 = i5;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i6) {
                    case 0:
                        int i7 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i8 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i9 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i10 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i6 = 3;
        M().n.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i7 = i6;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i7) {
                    case 0:
                        int i8 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i9 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i10 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i11 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i7 = 4;
        M().h.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i8 = i7;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i8) {
                    case 0:
                        int i9 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i10 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i11 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i12 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i8 = 5;
        M().r.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i9 = i8;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i9) {
                    case 0:
                        int i10 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i11 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i12 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i13 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        Fragment fragmentG = y().G(R.id.nav_host_fragment);
        fragmentG.getClass();
        ActivityKt.a(this, ((NavHostFragment) fragmentG).m0(), (AppBarConfiguration) this.U.getValue());
        final int i9 = 0;
        M().t.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i10 = i9;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i10) {
                    case 0:
                        int i11 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i12 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i13 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i14 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        final int i10 = 6;
        M().o.e(this, new TutorialActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: bd
            public final /* synthetic */ TutorialActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i11 = i10;
                Unit unit = Unit.a;
                TutorialActivity tutorialActivity = this.g;
                switch (i11) {
                    case 0:
                        int i12 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding3 = tutorialActivity.S;
                        if (activityTutorialBinding3 != null) {
                            ViewCompat.v(activityTutorialBinding3.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 1:
                        Boolean bool = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding4 = tutorialActivity.S;
                        if (activityTutorialBinding4 != null) {
                            activityTutorialBinding4.A.B.setVisibility(bool.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 2:
                        Integer num = (Integer) obj;
                        int i13 = TutorialActivity.V;
                        num.getClass();
                        int iA = BindingUtilsKt.a(tutorialActivity, num.intValue());
                        ActivityTutorialBinding activityTutorialBinding5 = tutorialActivity.S;
                        if (activityTutorialBinding5 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        activityTutorialBinding5.A.z.setBackgroundColor(iA);
                        tutorialActivity.getWindow().setStatusBarColor(0);
                        return unit;
                    case 3:
                        Integer num2 = (Integer) obj;
                        int i14 = TutorialActivity.V;
                        if (num2 != null && num2.intValue() != 0) {
                            ActivityTutorialBinding activityTutorialBinding6 = tutorialActivity.S;
                            if (activityTutorialBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding6.A.z.setBackgroundColor(num2.intValue());
                            ActivityTutorialBinding activityTutorialBinding7 = tutorialActivity.S;
                            if (activityTutorialBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding7.A.C.setBackgroundColor(num2.intValue());
                            tutorialActivity.getWindow().setStatusBarColor(num2.intValue());
                        }
                        return unit;
                    case 4:
                        Boolean bool2 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding8 = tutorialActivity.S;
                        if (activityTutorialBinding8 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityTutorialBinding8.A.C;
                        bool2.getClass();
                        appBarLayout.e(bool2.booleanValue(), false, true);
                        boolean zBooleanValue = bool2.booleanValue();
                        ActivityTutorialBinding activityTutorialBinding9 = tutorialActivity.S;
                        if (zBooleanValue) {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityTutorialBinding9.A.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityTutorialBinding9 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityTutorialBinding9.A.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 5:
                        Boolean bool3 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding10 = tutorialActivity.S;
                        if (activityTutorialBinding10 != null) {
                            activityTutorialBinding10.z.setVisibility(bool3.booleanValue() ? 0 : 8);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 6:
                        int i15 = TutorialActivity.V;
                        tutorialActivity.N(null);
                        ActivityTutorialBinding activityTutorialBinding11 = tutorialActivity.S;
                        if (activityTutorialBinding11 != null) {
                            ViewCompat.v(activityTutorialBinding11.j);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 7:
                        String str = (String) obj;
                        ActivityTutorialBinding activityTutorialBinding12 = tutorialActivity.S;
                        if (activityTutorialBinding12 != null) {
                            activityTutorialBinding12.A.z.setTitle(str);
                            return unit;
                        }
                        Intrinsics.f("mBinding");
                        throw null;
                    case 8:
                        Boolean bool4 = (Boolean) obj;
                        ActivityTutorialBinding activityTutorialBinding13 = tutorialActivity.S;
                        if (activityTutorialBinding13 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        AppBarLayout appBarLayout4 = activityTutorialBinding13.A.C;
                        appBarLayout4.getClass();
                        ActivityTutorialBinding activityTutorialBinding14 = tutorialActivity.S;
                        if (activityTutorialBinding14 == null) {
                            Intrinsics.f("mBinding");
                            throw null;
                        }
                        FragmentContainerView fragmentContainerView = activityTutorialBinding14.B;
                        fragmentContainerView.getClass();
                        ViewGroup.LayoutParams layoutParams = fragmentContainerView.getLayoutParams();
                        layoutParams.getClass();
                        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                        if (bool4.booleanValue()) {
                            appBarLayout4.setVisibility(8);
                            layoutParams2.b(null);
                        } else {
                            appBarLayout4.setVisibility(0);
                            ActivityTutorialBinding activityTutorialBinding15 = tutorialActivity.S;
                            if (activityTutorialBinding15 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding15.A.z.setVisibility(0);
                            layoutParams2.b(new AppBarLayout.ScrollingViewBehavior());
                        }
                        fragmentContainerView.setLayoutParams(layoutParams2);
                        return unit;
                    default:
                        Integer num3 = (Integer) obj;
                        ActivityTutorialBinding activityTutorialBinding16 = tutorialActivity.S;
                        if (num3 == null) {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon((Drawable) null);
                        } else {
                            if (activityTutorialBinding16 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityTutorialBinding16.A.A.setNavigationIcon(num3.intValue());
                        }
                        return unit;
                }
            }
        }));
        ActivityTutorialBinding activityTutorialBinding3 = this.S;
        if (activityTutorialBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityTutorialBinding3.z.setOnClickListener(new cd(this, 0));
        ActivityTutorialBinding activityTutorialBinding4 = this.S;
        if (activityTutorialBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityTutorialBinding4.j.setOnApplyWindowInsetsListener(new o2(this, i5));
        Fragment fragmentG2 = y().G(R.id.nav_host_fragment);
        fragmentG2.getClass();
        NavHostController navHostControllerM0 = ((NavHostFragment) fragmentG2).m0();
        BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) IntentCompat.a(getIntent(), "paired_device_details", BTDeviceDetails.class);
        if (bTDeviceDetails == null) {
            finish();
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("paired_device_details", bTDeviceDetails);
        navHostControllerM0.b.r(((NavInflater) navHostControllerM0.h.getValue()).b(R.navigation.tutorial_nav_graph), bundle2);
        navHostControllerM0.a(new y7(this, i5));
    }
}
