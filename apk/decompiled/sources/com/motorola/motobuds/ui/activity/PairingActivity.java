package com.motorola.motobuds.ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.google.android.material.appbar.AppBarLayout;
import com.motorola.motobuds.R;
import com.motorola.motobuds.databinding.ActivityPairingBinding;
import com.motorola.motobuds.layouts.ViewUtils;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import dagger.hilt.android.AndroidEntryPoint;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/ui/activity/PairingActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class PairingActivity extends Hilt_PairingActivity {
    public static final /* synthetic */ int W = 0;
    public ActivityPairingBinding S;
    public final ViewModelLazy T = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.PairingActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.PairingActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.PairingActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final Lazy U = LazyKt.b(new a(this, 2));
    public final y7 V = new y7(this, 1);

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean C() {
        NavDestination navDestinationF = N().b.f();
        if (navDestinationF != null && navDestinationF.g.e == R.id.fragment_supported_buds && Intrinsics.a(getIntent().getAction(), "com.motorola.motobuds.START_PAIRING")) {
            finishAffinity();
            return true;
        }
        NavDestination navDestinationF2 = N().b.f();
        if (navDestinationF2 == null || navDestinationF2.g.e != R.id.fragment_add_new_device) {
            return N().e() || super.C();
        }
        finish();
        return true;
    }

    public final BudsActivityViewModel M() {
        return (BudsActivityViewModel) this.T.getValue();
    }

    public final NavHostController N() {
        Fragment fragmentG = y().G(R.id.nav_host_fragment);
        fragmentG.getClass();
        return ((NavHostFragment) fragmentG).m0();
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_PairingActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.a(this, SystemBarStyle.Companion.a(), SystemBarStyle.Companion.a());
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_pairing);
        viewDataBindingC.getClass();
        ActivityPairingBinding activityPairingBinding = (ActivityPairingBinding) viewDataBindingC;
        this.S = activityPairingBinding;
        D(activityPairingBinding.z.A);
        ActionBar actionBarB = B();
        final int i = 1;
        if (actionBarB != null) {
            actionBarB.q(true);
        }
        ActionBar actionBarB2 = B();
        if (actionBarB2 != null) {
            actionBarB2.r();
        }
        final int i2 = 0;
        M().j.e(this, new PairingActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: eb
            public final /* synthetic */ PairingActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3 = i2;
                int i4 = 8;
                Unit unit = Unit.a;
                PairingActivity pairingActivity = this.g;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                        if (activityPairingBinding2 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        activityPairingBinding2.z.z.setTitle(str);
                        ActivityPairingBinding activityPairingBinding3 = pairingActivity.S;
                        if (activityPairingBinding3 != null) {
                            activityPairingBinding3.z.z.post(new r(17, pairingActivity));
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    case 1:
                        int i5 = PairingActivity.W;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityPairingBinding activityPairingBinding4 = pairingActivity.S;
                        if (zBooleanValue) {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(8);
                        } else {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(0);
                        }
                        return unit;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        ActivityPairingBinding activityPairingBinding5 = pairingActivity.S;
                        if (activityPairingBinding5 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityPairingBinding5.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityPairingBinding activityPairingBinding6 = pairingActivity.S;
                        if (zBooleanValue2) {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityPairingBinding6.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityPairingBinding6.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 3:
                        ActivityPairingBinding activityPairingBinding7 = pairingActivity.S;
                        if (activityPairingBinding7 != null) {
                            activityPairingBinding7.z.A.setNavigationIcon((Drawable) null);
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i6 = PairingActivity.W;
                        NavDestination navDestinationF = pairingActivity.N().b.f();
                        Integer numValueOf = navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null;
                        boolean z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityPairingBinding activityPairingBinding8 = pairingActivity.S;
                        if (activityPairingBinding8 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityPairingBinding8.z.B;
                        if (bool2.booleanValue() && !z) {
                            i4 = 0;
                        }
                        appCompatImageView.setVisibility(i4);
                        return unit;
                }
            }
        }));
        M().l.e(this, new PairingActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: eb
            public final /* synthetic */ PairingActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3 = i;
                int i4 = 8;
                Unit unit = Unit.a;
                PairingActivity pairingActivity = this.g;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                        if (activityPairingBinding2 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        activityPairingBinding2.z.z.setTitle(str);
                        ActivityPairingBinding activityPairingBinding3 = pairingActivity.S;
                        if (activityPairingBinding3 != null) {
                            activityPairingBinding3.z.z.post(new r(17, pairingActivity));
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    case 1:
                        int i5 = PairingActivity.W;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityPairingBinding activityPairingBinding4 = pairingActivity.S;
                        if (zBooleanValue) {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(8);
                        } else {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(0);
                        }
                        return unit;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        ActivityPairingBinding activityPairingBinding5 = pairingActivity.S;
                        if (activityPairingBinding5 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityPairingBinding5.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityPairingBinding activityPairingBinding6 = pairingActivity.S;
                        if (zBooleanValue2) {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityPairingBinding6.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityPairingBinding6.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 3:
                        ActivityPairingBinding activityPairingBinding7 = pairingActivity.S;
                        if (activityPairingBinding7 != null) {
                            activityPairingBinding7.z.A.setNavigationIcon((Drawable) null);
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i6 = PairingActivity.W;
                        NavDestination navDestinationF = pairingActivity.N().b.f();
                        Integer numValueOf = navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null;
                        boolean z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityPairingBinding activityPairingBinding8 = pairingActivity.S;
                        if (activityPairingBinding8 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityPairingBinding8.z.B;
                        if (bool2.booleanValue() && !z) {
                            i4 = 0;
                        }
                        appCompatImageView.setVisibility(i4);
                        return unit;
                }
            }
        }));
        final int i3 = 2;
        M().h.e(this, new PairingActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: eb
            public final /* synthetic */ PairingActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4 = i3;
                int i5 = 8;
                Unit unit = Unit.a;
                PairingActivity pairingActivity = this.g;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                        if (activityPairingBinding2 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        activityPairingBinding2.z.z.setTitle(str);
                        ActivityPairingBinding activityPairingBinding3 = pairingActivity.S;
                        if (activityPairingBinding3 != null) {
                            activityPairingBinding3.z.z.post(new r(17, pairingActivity));
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    case 1:
                        int i6 = PairingActivity.W;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityPairingBinding activityPairingBinding4 = pairingActivity.S;
                        if (zBooleanValue) {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(8);
                        } else {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(0);
                        }
                        return unit;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        ActivityPairingBinding activityPairingBinding5 = pairingActivity.S;
                        if (activityPairingBinding5 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityPairingBinding5.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityPairingBinding activityPairingBinding6 = pairingActivity.S;
                        if (zBooleanValue2) {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityPairingBinding6.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityPairingBinding6.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 3:
                        ActivityPairingBinding activityPairingBinding7 = pairingActivity.S;
                        if (activityPairingBinding7 != null) {
                            activityPairingBinding7.z.A.setNavigationIcon((Drawable) null);
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i7 = PairingActivity.W;
                        NavDestination navDestinationF = pairingActivity.N().b.f();
                        Integer numValueOf = navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null;
                        boolean z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityPairingBinding activityPairingBinding8 = pairingActivity.S;
                        if (activityPairingBinding8 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityPairingBinding8.z.B;
                        if (bool2.booleanValue() && !z) {
                            i5 = 0;
                        }
                        appCompatImageView.setVisibility(i5);
                        return unit;
                }
            }
        }));
        final int i4 = 3;
        M().p.e(this, new PairingActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: eb
            public final /* synthetic */ PairingActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i5 = i4;
                int i6 = 8;
                Unit unit = Unit.a;
                PairingActivity pairingActivity = this.g;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                        if (activityPairingBinding2 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        activityPairingBinding2.z.z.setTitle(str);
                        ActivityPairingBinding activityPairingBinding3 = pairingActivity.S;
                        if (activityPairingBinding3 != null) {
                            activityPairingBinding3.z.z.post(new r(17, pairingActivity));
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    case 1:
                        int i7 = PairingActivity.W;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityPairingBinding activityPairingBinding4 = pairingActivity.S;
                        if (zBooleanValue) {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(8);
                        } else {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(0);
                        }
                        return unit;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        ActivityPairingBinding activityPairingBinding5 = pairingActivity.S;
                        if (activityPairingBinding5 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityPairingBinding5.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityPairingBinding activityPairingBinding6 = pairingActivity.S;
                        if (zBooleanValue2) {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityPairingBinding6.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityPairingBinding6.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 3:
                        ActivityPairingBinding activityPairingBinding7 = pairingActivity.S;
                        if (activityPairingBinding7 != null) {
                            activityPairingBinding7.z.A.setNavigationIcon((Drawable) null);
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i8 = PairingActivity.W;
                        NavDestination navDestinationF = pairingActivity.N().b.f();
                        Integer numValueOf = navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null;
                        boolean z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityPairingBinding activityPairingBinding8 = pairingActivity.S;
                        if (activityPairingBinding8 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityPairingBinding8.z.B;
                        if (bool2.booleanValue() && !z) {
                            i6 = 0;
                        }
                        appCompatImageView.setVisibility(i6);
                        return unit;
                }
            }
        }));
        final int i5 = 4;
        M().w.e(this, new PairingActivity$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: eb
            public final /* synthetic */ PairingActivity g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i6 = i5;
                int i7 = 8;
                Unit unit = Unit.a;
                PairingActivity pairingActivity = this.g;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                        if (activityPairingBinding2 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        activityPairingBinding2.z.z.setTitle(str);
                        ActivityPairingBinding activityPairingBinding3 = pairingActivity.S;
                        if (activityPairingBinding3 != null) {
                            activityPairingBinding3.z.z.post(new r(17, pairingActivity));
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    case 1:
                        int i8 = PairingActivity.W;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ActivityPairingBinding activityPairingBinding4 = pairingActivity.S;
                        if (zBooleanValue) {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(8);
                        } else {
                            if (activityPairingBinding4 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            activityPairingBinding4.z.z.setVisibility(0);
                        }
                        return unit;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        ActivityPairingBinding activityPairingBinding5 = pairingActivity.S;
                        if (activityPairingBinding5 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppBarLayout appBarLayout = activityPairingBinding5.z.C;
                        bool.getClass();
                        appBarLayout.e(bool.booleanValue(), false, true);
                        boolean zBooleanValue2 = bool.booleanValue();
                        ActivityPairingBinding activityPairingBinding6 = pairingActivity.S;
                        if (zBooleanValue2) {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout2 = activityPairingBinding6.z.C;
                            appBarLayout2.getClass();
                            ViewUtils.b(appBarLayout2);
                        } else {
                            if (activityPairingBinding6 == null) {
                                Intrinsics.f("binding");
                                throw null;
                            }
                            AppBarLayout appBarLayout3 = activityPairingBinding6.z.C;
                            appBarLayout3.getClass();
                            ViewUtils.a(appBarLayout3);
                        }
                        return unit;
                    case 3:
                        ActivityPairingBinding activityPairingBinding7 = pairingActivity.S;
                        if (activityPairingBinding7 != null) {
                            activityPairingBinding7.z.A.setNavigationIcon((Drawable) null);
                            return unit;
                        }
                        Intrinsics.f("binding");
                        throw null;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i9 = PairingActivity.W;
                        NavDestination navDestinationF = pairingActivity.N().b.f();
                        Integer numValueOf = navDestinationF != null ? Integer.valueOf(navDestinationF.g.e) : null;
                        boolean z = numValueOf != null && numValueOf.intValue() == R.id.fragment_pair_device;
                        ActivityPairingBinding activityPairingBinding8 = pairingActivity.S;
                        if (activityPairingBinding8 == null) {
                            Intrinsics.f("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView = activityPairingBinding8.z.B;
                        if (bool2.booleanValue() && !z) {
                            i7 = 0;
                        }
                        appCompatImageView.setVisibility(i7);
                        return unit;
                }
            }
        }));
        ActivityKt.a(this, N(), (AppBarConfiguration) this.U.getValue());
        N().a(this.V);
        ActivityPairingBinding activityPairingBinding2 = this.S;
        if (activityPairingBinding2 == null) {
            Intrinsics.f("binding");
            throw null;
        }
        activityPairingBinding2.j.setOnApplyWindowInsetsListener(new o2(this, i));
        if (Intrinsics.a(getIntent().getAction(), "com.motorola.motobuds.START_PAIRING")) {
            NavDestination navDestinationF = N().b.f();
            if (navDestinationF == null || navDestinationF.g.e != R.id.fragment_supported_buds) {
                NavHostController navHostControllerN = N();
                NavOptions.Builder builder = new NavOptions.Builder();
                builder.b(R.id.fragment_add_new_device, true, false);
                navHostControllerN.c(R.id.fragment_supported_buds, null, builder.a());
            }
        }
    }
}
