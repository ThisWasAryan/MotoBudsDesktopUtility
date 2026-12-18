package com.motorola.motobuds.ui.fragment;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.databinding.FragmentOthersBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.layouts.CustomPreference;
import com.motorola.motobuds.layouts.CustomSwitchPreference;
import com.motorola.motobuds.ui.fragment.MoreFragment;
import com.motorola.motobuds.ui.fragment.MoreFragmentArgs;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.h9;
import java.util.concurrent.ConcurrentHashMap;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/MoreFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentOthersBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class MoreFragment extends Hilt_MoreFragment<FragmentOthersBinding> {
    public static final String u0;
    public BudsFeatureManager r0;
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.MoreFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.MoreFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.MoreFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final NavArgsLazy t0 = new NavArgsLazy(Reflection.a(MoreFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.MoreFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MoreFragment moreFragment = this.f;
            Bundle bundle = moreFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(moreFragment, " has null arguments", "Fragment ");
            return null;
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/MoreFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        u0 = Logger.Companion.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_others, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.more);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        o0().t(false);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentOthersBinding) viewDataBinding).A.setOnClickListener(new g(4, this));
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        CustomPreference customPreference = ((FragmentOthersBinding) viewDataBinding2).z;
        final Object[] objArr = 0 == true ? 1 : 0;
        customPreference.setOnClickListener(new View.OnClickListener(this) { // from class: r9
            public final /* synthetic */ MoreFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = objArr;
                MoreFragment moreFragment = this.g;
                switch (i) {
                    case 0:
                        String str = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_find_my_earbuds, null, null);
                        break;
                    case 1:
                        String str2 = MoreFragment.u0;
                        if (view instanceof CustomSwitchPreference) {
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelU0 = moreFragment.u0();
                            boolean zIsChecked = ((CustomSwitchPreference) view).isChecked();
                            MutableLiveData mutableLiveData = budsDetailedInfoViewModelU0.B;
                            String str3 = BudsDetailedInfoViewModel.D1;
                            e3.A("value is ", str3, zIsChecked);
                            if (!zIsChecked) {
                                if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 0) != 0) {
                                    Log.d(str3, "failed to set onInEarDetectionToggled");
                                    mutableLiveData.i(Boolean.TRUE);
                                } else {
                                    Log.d(str3, "onInEarDetectionToggled turned off successfully");
                                    mutableLiveData.i(Boolean.FALSE);
                                }
                            } else if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 1) != 0) {
                                Log.d(str3, "failed to set onInEarDetectionToggled");
                                mutableLiveData.i(Boolean.FALSE);
                            } else {
                                Log.d(str3, "onInEarDetectionToggled turned on successfully");
                                mutableLiveData.i(Boolean.TRUE);
                            }
                        }
                        break;
                    default:
                        String str4 = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_fit_test, null, null);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        u0();
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentOthersBinding) viewDataBinding4).w(A());
        MutableLiveData mutableLiveData = o0().i;
        LifecycleOwner lifecycleOwnerA = A();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        mutableLiveData.e(lifecycleOwnerA, new MoreFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: s9
            public final /* synthetic */ MoreFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i = objArr2;
                Unit unit = Unit.a;
                MoreFragment moreFragment = this.g;
                Boolean bool = (Boolean) obj;
                switch (i) {
                    case 0:
                        String str = MoreFragment.u0;
                        if (!bool.booleanValue()) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("macAddress", ((MoreFragmentArgs) moreFragment.t0.getValue()).a);
                            FragmentKt.a(moreFragment).f(FragmentKt.a(moreFragment).b.g().l.c, false);
                            FragmentKt.a(moreFragment).c(FragmentKt.a(moreFragment).b.g().l.c, bundle2, null);
                        }
                        break;
                    default:
                        String str2 = MoreFragment.u0;
                        ViewDataBinding viewDataBinding5 = moreFragment.l0;
                        viewDataBinding5.getClass();
                        CustomSwitchPreference customSwitchPreference = ((FragmentOthersBinding) viewDataBinding5).C;
                        bool.getClass();
                        customSwitchPreference.setChecked(bool.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        String str = (String) u0().n1.g;
        final int i = 1;
        if (str != null) {
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            CustomPreference customPreference2 = ((FragmentOthersBinding) viewDataBinding5).B;
            BudsFeatureManager budsFeatureManager = this.r0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            customPreference2.setVisibility(budsFeatureManager.f(str, BudsFeature.FIT_TEST, null) ? 0 : 8);
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            CustomSwitchPreference customSwitchPreference = ((FragmentOthersBinding) viewDataBinding6).C;
            BudsFeatureManager budsFeatureManager2 = this.r0;
            if (budsFeatureManager2 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            customSwitchPreference.setVisibility(budsFeatureManager2.f(str, BudsFeature.IN_EAR, null) ? 0 : 8);
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            CustomPreference customPreference3 = ((FragmentOthersBinding) viewDataBinding7).z;
            BudsFeatureManager budsFeatureManager3 = this.r0;
            if (budsFeatureManager3 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            customPreference3.setVisibility(budsFeatureManager3.f(str, BudsFeature.RING_BUDS, null) ? 0 : 8);
            boolean z = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(str, (String) u0().p1.g, z);
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentOthersBinding) viewDataBinding8).C.setSwitchTint(iA);
        }
        u0().B.e(A(), new MoreFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: s9
            public final /* synthetic */ MoreFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i2 = i;
                Unit unit = Unit.a;
                MoreFragment moreFragment = this.g;
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        String str2 = MoreFragment.u0;
                        if (!bool.booleanValue()) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("macAddress", ((MoreFragmentArgs) moreFragment.t0.getValue()).a);
                            FragmentKt.a(moreFragment).f(FragmentKt.a(moreFragment).b.g().l.c, false);
                            FragmentKt.a(moreFragment).c(FragmentKt.a(moreFragment).b.g().l.c, bundle2, null);
                        }
                        break;
                    default:
                        String str3 = MoreFragment.u0;
                        ViewDataBinding viewDataBinding9 = moreFragment.l0;
                        viewDataBinding9.getClass();
                        CustomSwitchPreference customSwitchPreference2 = ((FragmentOthersBinding) viewDataBinding9).C;
                        bool.getClass();
                        customSwitchPreference2.setChecked(bool.booleanValue());
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ((FragmentOthersBinding) viewDataBinding9).C.setOnClickListener(new View.OnClickListener(this) { // from class: r9
            public final /* synthetic */ MoreFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                MoreFragment moreFragment = this.g;
                switch (i2) {
                    case 0:
                        String str2 = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_find_my_earbuds, null, null);
                        break;
                    case 1:
                        String str3 = MoreFragment.u0;
                        if (view instanceof CustomSwitchPreference) {
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelU0 = moreFragment.u0();
                            boolean zIsChecked = ((CustomSwitchPreference) view).isChecked();
                            MutableLiveData mutableLiveData2 = budsDetailedInfoViewModelU0.B;
                            String str4 = BudsDetailedInfoViewModel.D1;
                            e3.A("value is ", str4, zIsChecked);
                            if (!zIsChecked) {
                                if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 0) != 0) {
                                    Log.d(str4, "failed to set onInEarDetectionToggled");
                                    mutableLiveData2.i(Boolean.TRUE);
                                } else {
                                    Log.d(str4, "onInEarDetectionToggled turned off successfully");
                                    mutableLiveData2.i(Boolean.FALSE);
                                }
                            } else if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 1) != 0) {
                                Log.d(str4, "failed to set onInEarDetectionToggled");
                                mutableLiveData2.i(Boolean.FALSE);
                            } else {
                                Log.d(str4, "onInEarDetectionToggled turned on successfully");
                                mutableLiveData2.i(Boolean.TRUE);
                            }
                        }
                        break;
                    default:
                        String str5 = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_fit_test, null, null);
                        break;
                }
            }
        });
        Log.d(u0, "setupFitTest: ");
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        final int i2 = 2;
        ((FragmentOthersBinding) viewDataBinding10).B.setOnClickListener(new View.OnClickListener(this) { // from class: r9
            public final /* synthetic */ MoreFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                MoreFragment moreFragment = this.g;
                switch (i3) {
                    case 0:
                        String str2 = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_find_my_earbuds, null, null);
                        break;
                    case 1:
                        String str3 = MoreFragment.u0;
                        if (view instanceof CustomSwitchPreference) {
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelU0 = moreFragment.u0();
                            boolean zIsChecked = ((CustomSwitchPreference) view).isChecked();
                            MutableLiveData mutableLiveData2 = budsDetailedInfoViewModelU0.B;
                            String str4 = BudsDetailedInfoViewModel.D1;
                            e3.A("value is ", str4, zIsChecked);
                            if (!zIsChecked) {
                                if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 0) != 0) {
                                    Log.d(str4, "failed to set onInEarDetectionToggled");
                                    mutableLiveData2.i(Boolean.TRUE);
                                } else {
                                    Log.d(str4, "onInEarDetectionToggled turned off successfully");
                                    mutableLiveData2.i(Boolean.FALSE);
                                }
                            } else if (e3.c(budsDetailedInfoViewModelU0, budsDetailedInfoViewModelU0.E(), 5, 1) != 0) {
                                Log.d(str4, "failed to set onInEarDetectionToggled");
                                mutableLiveData2.i(Boolean.FALSE);
                            } else {
                                Log.d(str4, "onInEarDetectionToggled turned on successfully");
                                mutableLiveData2.i(Boolean.TRUE);
                            }
                        }
                        break;
                    default:
                        String str5 = MoreFragment.u0;
                        FragmentKt.a(moreFragment).c(R.id.fragment_fit_test, null, null);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        View view = ((FragmentOthersBinding) viewDataBinding11).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = u0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "More");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        o0().t(false);
        o0().r(false);
        e3.A("onViewCreated: isFirmwareAvailable: ", u0, u0().R0);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentOthersBinding) viewDataBinding).A.setVisibility(Boolean.valueOf(u0().R0));
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.more);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        if (u0().T0 && u0().Q0) {
            FragmentKt.a(this).d(new MoreFragmentDirections.ActionsLaunchFirmwareUpdateFragment(((MoreFragmentArgs) this.t0.getValue()).a));
            u0().Q0 = false;
        }
        BudsActivityViewModel budsActivityViewModelO1 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO1.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
    }

    public final BudsDetailedInfoViewModel u0() {
        return (BudsDetailedInfoViewModel) this.s0.getValue();
    }
}
