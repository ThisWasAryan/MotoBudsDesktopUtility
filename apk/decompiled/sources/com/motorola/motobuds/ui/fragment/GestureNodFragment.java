package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.PopupMenu;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.fragment.FragmentKt;
import androidx.navigation.fragment.NavHostFragment;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentGestureNodBinding;
import com.motorola.motobuds.layouts.CustomSwitchCardView;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.GestureNodFragment;
import com.motorola.motobuds.ui.fragment.GestureNodFragmentArgs;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureNodControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.h9;
import defpackage.r;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureNodFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentGestureNodBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class GestureNodFragment extends Hilt_GestureNodFragment<FragmentGestureNodBinding> {
    public final NavArgsLazy r0 = new NavArgsLazy(Reflection.a(GestureNodFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            GestureNodFragment gestureNodFragment = this.f;
            Bundle bundle = gestureNodFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(gestureNodFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(GestureNodControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy t0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final GestureNodFragment$modelIdCallback$1 u0 = new Observable.OnPropertyChangedCallback() { // from class: com.motorola.motobuds.ui.fragment.GestureNodFragment$modelIdCallback$1
        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public final void e(int i, Observable observable) {
            GestureNodFragment gestureNodFragment = this.f;
            FragmentActivity fragmentActivityE = gestureNodFragment.e();
            if (fragmentActivityE != null) {
                fragmentActivityE.runOnUiThread(new r(13, gestureNodFragment));
            }
        }
    };

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_gesture_nod, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String string = d0().getResources().getString(R.string.head_gesture_title);
        string.getClass();
        budsActivityViewModelO0.j.i(string);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureNodBinding) viewDataBinding).w(A());
        w0().m = ((GestureNodFragmentArgs) this.r0.getValue()).a;
        w0().p();
        v0().n1.a(this.u0);
        Set set = Utils.a;
        if (Utils.u()) {
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ViewGroup.LayoutParams layoutParams = ((FragmentGestureNodBinding) viewDataBinding2).D.getLayoutParams();
            layoutParams.getClass();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin += 60;
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentGestureNodBinding) viewDataBinding3).D.setLayoutParams(layoutParams2);
        }
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        View view = ((FragmentGestureNodBinding) viewDataBinding4).j;
        view.getClass();
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        NavHostController navHostControllerM0;
        NavDestination navDestinationF;
        FragmentManager fragmentManagerY;
        FragmentActivity fragmentActivityE;
        AppCompatImageView appCompatImageView;
        try {
            NavDestination navDestinationF2 = FragmentKt.a(this).b.f();
            if (navDestinationF2 == null || navDestinationF2.g.e != R.id.fragment_buds_details) {
                fragmentActivityE = e();
                if (fragmentActivityE != null && (appCompatImageView = (AppCompatImageView) fragmentActivityE.findViewById(R.id.menu)) != null) {
                    appCompatImageView.setOnClickListener(null);
                }
            } else {
                FragmentActivity fragmentActivityE2 = e();
                BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE2 instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE2 : null;
                if (budsDetailedInfoActivity != null) {
                    budsDetailedInfoActivity.N();
                }
            }
        } catch (IllegalStateException unused) {
            FragmentActivity fragmentActivityE3 = e();
            BudsDetailedInfoActivity budsDetailedInfoActivity2 = fragmentActivityE3 instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE3 : null;
            Fragment fragmentG = (budsDetailedInfoActivity2 == null || (fragmentManagerY = budsDetailedInfoActivity2.y()) == null) ? null : fragmentManagerY.G(R.id.nav_host_fragment);
            NavHostFragment navHostFragment = fragmentG instanceof NavHostFragment ? (NavHostFragment) fragmentG : null;
            if (navHostFragment == null || (navHostControllerM0 = navHostFragment.m0()) == null || (navDestinationF = navHostControllerM0.b.f()) == null || navDestinationF.g.e != R.id.fragment_buds_details) {
                fragmentActivityE = e();
                if (fragmentActivityE != null) {
                    appCompatImageView.setOnClickListener(null);
                }
            }
        }
        v0().n1.j(this.u0);
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        u0();
        BudsCore.Companion.a().a().m(((GestureNodFragmentArgs) this.r0.getValue()).a, Attributes.T0, "GestureNod");
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        final int i = 0;
        o0().r(false);
        u0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureNodBinding) viewDataBinding).C.setVisibility(0);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentGestureNodBinding) viewDataBinding2).C.setAnimation(R.raw.generic_head_gesture_nod);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentGestureNodBinding) viewDataBinding3).C.e();
        w0().n.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i2;
                int iIntValue;
                int i3 = i;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i3) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i2 = toggleUnit.b) == 5 || i2 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i4 = toggleUnit.a;
                            int i5 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i4 == iIntValue) {
                                if (i2 == 4) {
                                    if (i5 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i5 == 5 || i5 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i5));
                                    }
                                } else if (i2 == 5) {
                                    if (i5 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i5 == 5 || i5 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i5));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i2 = 1;
        w0().o.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3;
                int iIntValue;
                int i4 = i2;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i4) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i3 = toggleUnit.b) == 5 || i3 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i5 = toggleUnit.a;
                            int i6 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i5 == iIntValue) {
                                if (i3 == 4) {
                                    if (i6 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i6 == 5 || i6 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i6));
                                    }
                                } else if (i3 == 5) {
                                    if (i6 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i6 == 5 || i6 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i6));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i3 = 2;
        w0().k.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4;
                int iIntValue;
                int i5 = i3;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i5) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i4 = toggleUnit.b) == 5 || i4 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i6 = toggleUnit.a;
                            int i7 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i6 == iIntValue) {
                                if (i4 == 4) {
                                    if (i7 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i7 == 5 || i7 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i7));
                                    }
                                } else if (i4 == 5) {
                                    if (i7 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i7 == 5 || i7 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i7));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i4 = 3;
        w0().j.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i5;
                int iIntValue;
                int i6 = i4;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i6) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i5 = toggleUnit.b) == 5 || i5 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i7 = toggleUnit.a;
                            int i8 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i7 == iIntValue) {
                                if (i5 == 4) {
                                    if (i8 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i8 == 5 || i8 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i8));
                                    }
                                } else if (i5 == 5) {
                                    if (i8 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i8 == 5 || i8 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i8));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i5 = 4;
        v0().m0.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i6;
                int iIntValue;
                int i7 = i5;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i7) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i6 = toggleUnit.b) == 5 || i6 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i8 = toggleUnit.a;
                            int i9 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i8 == iIntValue) {
                                if (i6 == 4) {
                                    if (i9 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i9 == 5 || i9 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i9));
                                    }
                                } else if (i6 == 5) {
                                    if (i9 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i9 == 5 || i9 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i9));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i6 = 5;
        v0().n0.e(A(), new GestureNodFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: i7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x003c  */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i7;
                int iIntValue;
                int i8 = i6;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i8) {
                    case 0:
                        ViewDataBinding viewDataBinding4 = gestureNodFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding4).A.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 1:
                        ViewDataBinding viewDataBinding5 = gestureNodFragment.l0;
                        viewDataBinding5.getClass();
                        ((FragmentGestureNodBinding) viewDataBinding5).B.setSubText(gestureNodFragment.w0().o((Integer) obj));
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            ViewDataBinding viewDataBinding6 = gestureNodFragment.l0;
                            viewDataBinding6.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding6).B.getBinding().z.setChecked(bool.booleanValue());
                        }
                        break;
                    case 3:
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 != null) {
                            ViewDataBinding viewDataBinding7 = gestureNodFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentGestureNodBinding) viewDataBinding7).A.getBinding().z.setChecked(bool2.booleanValue());
                        }
                        break;
                    case 4:
                        gestureNodFragment.w0().p();
                        break;
                    default:
                        ToggleUnit toggleUnit = (ToggleUnit) obj;
                        if (toggleUnit != null && ((i7 = toggleUnit.b) == 5 || i7 == 4)) {
                            GestureNodControlsViewModel gestureNodControlsViewModelW0 = gestureNodFragment.w0();
                            int i9 = toggleUnit.a;
                            int i10 = toggleUnit.c;
                            MutableLiveData mutableLiveData = gestureNodControlsViewModelW0.k;
                            MutableLiveData mutableLiveData2 = gestureNodControlsViewModelW0.j;
                            String str = gestureNodControlsViewModelW0.m;
                            if (str == null) {
                                iIntValue = 0;
                            } else {
                                PrimaryEarbud primaryEarbudY = gestureNodControlsViewModelW0.h.y(str);
                                Integer numValueOf = primaryEarbudY != null ? Integer.valueOf(primaryEarbudY.a) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            }
                            if (i9 == iIntValue) {
                                if (i7 == 4) {
                                    if (i10 == 0) {
                                        mutableLiveData.i(Boolean.FALSE);
                                    } else if (i10 == 5 || i10 == 6) {
                                        mutableLiveData.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.o.i(Integer.valueOf(i10));
                                    }
                                } else if (i7 == 5) {
                                    if (i10 == 0) {
                                        mutableLiveData2.i(Boolean.FALSE);
                                    } else if (i10 == 5 || i10 == 6) {
                                        mutableLiveData2.i(Boolean.TRUE);
                                        gestureNodControlsViewModelW0.n.i(Integer.valueOf(i10));
                                    }
                                }
                            }
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentGestureNodBinding) viewDataBinding4).A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: m7
            public final /* synthetic */ GestureNodFragment b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i7 = i;
                GestureNodFragment gestureNodFragment = this.b;
                switch (i7) {
                    case 0:
                        compoundButton.getClass();
                        if (compoundButton.isPressed()) {
                            if (!z) {
                                gestureNodFragment.w0().s(5, 0);
                            } else {
                                Integer num = (Integer) gestureNodFragment.w0().n.d();
                                if (num != null) {
                                    gestureNodFragment.w0().s(5, num.intValue());
                                }
                            }
                        }
                        break;
                    default:
                        compoundButton.getClass();
                        if (compoundButton.isPressed()) {
                            if (!z) {
                                gestureNodFragment.w0().s(4, 0);
                            } else {
                                Integer num2 = (Integer) gestureNodFragment.w0().o.d();
                                if (num2 != null) {
                                    gestureNodFragment.w0().s(4, num2.intValue());
                                }
                            }
                        }
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentGestureNodBinding) viewDataBinding5).B.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: m7
            public final /* synthetic */ GestureNodFragment b;

            {
                this.b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i7 = i2;
                GestureNodFragment gestureNodFragment = this.b;
                switch (i7) {
                    case 0:
                        compoundButton.getClass();
                        if (compoundButton.isPressed()) {
                            if (!z) {
                                gestureNodFragment.w0().s(5, 0);
                            } else {
                                Integer num = (Integer) gestureNodFragment.w0().n.d();
                                if (num != null) {
                                    gestureNodFragment.w0().s(5, num.intValue());
                                }
                            }
                        }
                        break;
                    default:
                        compoundButton.getClass();
                        if (compoundButton.isPressed()) {
                            if (!z) {
                                gestureNodFragment.w0().s(4, 0);
                            } else {
                                Integer num2 = (Integer) gestureNodFragment.w0().o.d();
                                if (num2 != null) {
                                    gestureNodFragment.w0().s(4, num2.intValue());
                                }
                            }
                        }
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentGestureNodBinding) viewDataBinding6).A.setOnClickListener(new View.OnClickListener(this) { // from class: j7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i;
                final GestureNodFragment gestureNodFragment = this.g;
                switch (i7) {
                    case 0:
                        String strX = gestureNodFragment.x(R.string.side_to_side_toggle_title);
                        strX.getClass();
                        gestureNodFragment.x0(5, strX);
                        break;
                    case 1:
                        String strX2 = gestureNodFragment.x(R.string.up_and_down_toggle_title);
                        strX2.getClass();
                        gestureNodFragment.x0(4, strX2);
                        break;
                    case 2:
                        int i8 = TransparentActivity.d0;
                        Context contextD0 = gestureNodFragment.d0();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("EXTRA_GESTURE_TYPE", "nod");
                        bundle2.putString("macAddress", ((GestureNodFragmentArgs) gestureNodFragment.r0.getValue()).a);
                        gestureNodFragment.l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_TUTORIAL", bundle2));
                        break;
                    default:
                        view2.getClass();
                        PopupMenu popupMenu = new PopupMenu(gestureNodFragment.d0(), view2, 8388611);
                        popupMenu.getMenuInflater().inflate(R.menu.menu_gesture, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: k7
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                if (menuItem.getItemId() != R.id.reset) {
                                    return false;
                                }
                                boolean z = Logger.a;
                                Log.d(Logger.Companion.a(), "Gesture reset triggered");
                                gestureNodFragment.s0(BudsActivityViewModel.DialogType.r);
                                return true;
                            }
                        });
                        popupMenu.show();
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentGestureNodBinding) viewDataBinding7).B.setOnClickListener(new View.OnClickListener(this) { // from class: j7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i2;
                final GestureNodFragment gestureNodFragment = this.g;
                switch (i7) {
                    case 0:
                        String strX = gestureNodFragment.x(R.string.side_to_side_toggle_title);
                        strX.getClass();
                        gestureNodFragment.x0(5, strX);
                        break;
                    case 1:
                        String strX2 = gestureNodFragment.x(R.string.up_and_down_toggle_title);
                        strX2.getClass();
                        gestureNodFragment.x0(4, strX2);
                        break;
                    case 2:
                        int i8 = TransparentActivity.d0;
                        Context contextD0 = gestureNodFragment.d0();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("EXTRA_GESTURE_TYPE", "nod");
                        bundle2.putString("macAddress", ((GestureNodFragmentArgs) gestureNodFragment.r0.getValue()).a);
                        gestureNodFragment.l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_TUTORIAL", bundle2));
                        break;
                    default:
                        view2.getClass();
                        PopupMenu popupMenu = new PopupMenu(gestureNodFragment.d0(), view2, 8388611);
                        popupMenu.getMenuInflater().inflate(R.menu.menu_gesture, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: k7
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                if (menuItem.getItemId() != R.id.reset) {
                                    return false;
                                }
                                boolean z = Logger.a;
                                Log.d(Logger.Companion.a(), "Gesture reset triggered");
                                gestureNodFragment.s0(BudsActivityViewModel.DialogType.r);
                                return true;
                            }
                        });
                        popupMenu.show();
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ((FragmentGestureNodBinding) viewDataBinding8).z.setOnClickListener(new View.OnClickListener(this) { // from class: j7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i3;
                final GestureNodFragment gestureNodFragment = this.g;
                switch (i7) {
                    case 0:
                        String strX = gestureNodFragment.x(R.string.side_to_side_toggle_title);
                        strX.getClass();
                        gestureNodFragment.x0(5, strX);
                        break;
                    case 1:
                        String strX2 = gestureNodFragment.x(R.string.up_and_down_toggle_title);
                        strX2.getClass();
                        gestureNodFragment.x0(4, strX2);
                        break;
                    case 2:
                        int i8 = TransparentActivity.d0;
                        Context contextD0 = gestureNodFragment.d0();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("EXTRA_GESTURE_TYPE", "nod");
                        bundle2.putString("macAddress", ((GestureNodFragmentArgs) gestureNodFragment.r0.getValue()).a);
                        gestureNodFragment.l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_TUTORIAL", bundle2));
                        break;
                    default:
                        view2.getClass();
                        PopupMenu popupMenu = new PopupMenu(gestureNodFragment.d0(), view2, 8388611);
                        popupMenu.getMenuInflater().inflate(R.menu.menu_gesture, popupMenu.getMenu());
                        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: k7
                            @Override // android.widget.PopupMenu.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                if (menuItem.getItemId() != R.id.reset) {
                                    return false;
                                }
                                boolean z = Logger.a;
                                Log.d(Logger.Companion.a(), "Gesture reset triggered");
                                gestureNodFragment.s0(BudsActivityViewModel.DialogType.r);
                                return true;
                            }
                        });
                        popupMenu.show();
                        break;
                }
            }
        });
        o0().t(true);
        AppCompatImageView appCompatImageView = (AppCompatImageView) b0().findViewById(R.id.menu);
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: j7
                public final /* synthetic */ GestureNodFragment g;

                {
                    this.g = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i7 = i4;
                    final GestureNodFragment gestureNodFragment = this.g;
                    switch (i7) {
                        case 0:
                            String strX = gestureNodFragment.x(R.string.side_to_side_toggle_title);
                            strX.getClass();
                            gestureNodFragment.x0(5, strX);
                            break;
                        case 1:
                            String strX2 = gestureNodFragment.x(R.string.up_and_down_toggle_title);
                            strX2.getClass();
                            gestureNodFragment.x0(4, strX2);
                            break;
                        case 2:
                            int i8 = TransparentActivity.d0;
                            Context contextD0 = gestureNodFragment.d0();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("EXTRA_GESTURE_TYPE", "nod");
                            bundle2.putString("macAddress", ((GestureNodFragmentArgs) gestureNodFragment.r0.getValue()).a);
                            gestureNodFragment.l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_TUTORIAL", bundle2));
                            break;
                        default:
                            view2.getClass();
                            PopupMenu popupMenu = new PopupMenu(gestureNodFragment.d0(), view2, 8388611);
                            popupMenu.getMenuInflater().inflate(R.menu.menu_gesture, popupMenu.getMenu());
                            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: k7
                                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    if (menuItem.getItemId() != R.id.reset) {
                                        return false;
                                    }
                                    boolean z = Logger.a;
                                    Log.d(Logger.Companion.a(), "Gesture reset triggered");
                                    gestureNodFragment.s0(BudsActivityViewModel.DialogType.r);
                                    return true;
                                }
                            });
                            popupMenu.show();
                            break;
                    }
                }
            });
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        String strX = x(R.string.reset_gesture_title);
        strX.getClass();
        builder.b = strX;
        String strX2 = x(R.string.reset_gesture_positive);
        strX2.getClass();
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: l7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i2) {
                    case 0:
                        gestureNodFragment.w0().q();
                        gestureNodFragment.n0();
                        break;
                    case 1:
                        gestureNodFragment.n0();
                        break;
                    default:
                        gestureNodFragment.n0();
                        break;
                }
                return unit;
            }
        };
        builder.g = strX2;
        builder.k = function0;
        String strX3 = x(R.string.cancel_title);
        strX3.getClass();
        final int i2 = 1;
        Function0 function1 = new Function0(this) { // from class: l7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i3) {
                    case 0:
                        gestureNodFragment.w0().q();
                        gestureNodFragment.n0();
                        break;
                    case 1:
                        gestureNodFragment.n0();
                        break;
                    default:
                        gestureNodFragment.n0();
                        break;
                }
                return unit;
            }
        };
        builder.h = strX3;
        builder.l = function1;
        final int i3 = 2;
        builder.m = new Function0(this) { // from class: l7
            public final /* synthetic */ GestureNodFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                Unit unit = Unit.a;
                GestureNodFragment gestureNodFragment = this.g;
                switch (i4) {
                    case 0:
                        gestureNodFragment.w0().q();
                        gestureNodFragment.n0();
                        break;
                    case 1:
                        gestureNodFragment.n0();
                        break;
                    default:
                        gestureNodFragment.n0();
                        break;
                }
                return unit;
            }
        };
        builder.i = true;
        this.k0 = builder.a();
    }

    public final void u0() {
        String str;
        String str2 = (String) v0().n1.g;
        if (str2 == null || (str = (String) v0().p1.g) == null) {
            return;
        }
        int iA = BudsAccentColorManager.a(str2, str, (w().getConfiguration().uiMode & 48) == 32);
        FragmentGestureNodBinding fragmentGestureNodBinding = (FragmentGestureNodBinding) this.l0;
        if (fragmentGestureNodBinding != null) {
            CustomSwitchCardView customSwitchCardView = fragmentGestureNodBinding.z;
            CustomSwitchCardView customSwitchCardView2 = fragmentGestureNodBinding.A;
            CustomSwitchCardView customSwitchCardView3 = fragmentGestureNodBinding.B;
            customSwitchCardView3.setSubTextColor(iA);
            customSwitchCardView3.setSwitchTint(iA);
            customSwitchCardView2.setSubTextColor(iA);
            customSwitchCardView2.setSwitchTint(iA);
            customSwitchCardView.setSubTextColor(iA);
            customSwitchCardView.setSwitchTint(iA);
        }
    }

    public final BudsDetailedInfoViewModel v0() {
        return (BudsDetailedInfoViewModel) this.t0.getValue();
    }

    public final GestureNodControlsViewModel w0() {
        return (GestureNodControlsViewModel) this.s0.getValue();
    }

    public final void x0(int i, String str) {
        Integer num = i == 5 ? (Integer) w0().n.d() : (Integer) w0().o.d();
        int iIntValue = num != null ? num.intValue() : 5;
        int i2 = TransparentActivity.d0;
        Context contextD0 = d0();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_TITLE", str);
        bundle.putInt("EXTRA_GESTURE_ACTION", i);
        bundle.putInt("EXTRA_INITIAL_SELECTION", iIntValue);
        bundle.putString("macAddress", ((GestureNodFragmentArgs) this.r0.getValue()).a);
        l0(TransparentActivity.Companion.a(contextD0, "SHEET_TYPE_GESTURE_NOD", bundle));
    }
}
