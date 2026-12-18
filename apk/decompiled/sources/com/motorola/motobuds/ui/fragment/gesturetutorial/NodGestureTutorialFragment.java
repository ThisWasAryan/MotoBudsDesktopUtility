package com.motorola.motobuds.ui.fragment.gesturetutorial;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.google.android.material.button.MaterialButton;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentNodGestureTutorialBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.BaseFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import defpackage.d8;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/gesturetutorial/NodGestureTutorialFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentNodGestureTutorialBinding;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NodGestureTutorialFragment extends BaseFragment<FragmentNodGestureTutorialBinding> {
    public final ViewModelLazy m0 = new ViewModelLazy(Reflection.a(GestureTutorialsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy n0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public boolean o0;

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        WindowStateManager.WindowState windowState;
        StateFlow stateFlow;
        layoutInflater.getClass();
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_nod_gesture_tutorial, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBindingB).w(A());
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String string = d0().getResources().getString(R.string.view_tutorial_title);
        string.getClass();
        budsActivityViewModelO0.j.i(string);
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        Context contextD0 = d0();
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        boolean zC = PostureState.Companion.a(contextD0, windowState).c();
        Set set = Utils.a;
        if (Utils.u() && !zC) {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ViewGroup.LayoutParams layoutParams = ((FragmentNodGestureTutorialBinding) viewDataBinding).I.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin += 60;
                ViewDataBinding viewDataBinding2 = this.l0;
                viewDataBinding2.getClass();
                ((FragmentNodGestureTutorialBinding) viewDataBinding2).I.setLayoutParams(layoutParams2);
            }
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        View view = ((FragmentNodGestureTutorialBinding) viewDataBinding3).j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void M() throws Throwable {
        this.M = true;
        GestureTutorialsViewModel gestureTutorialsViewModel = (GestureTutorialsViewModel) this.m0.getValue();
        String address = t0().B().getAddress();
        address.getClass();
        gestureTutorialsViewModel.s(0, address);
        t0().l0.f(Boolean.FALSE);
        t0().l0.t();
        t0().o0.i(null);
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
        final int i = 0;
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        u0();
        FragmentActivity fragmentActivityE2 = e();
        BaseActivity baseActivity = fragmentActivityE2 instanceof BaseActivity ? (BaseActivity) fragmentActivityE2 : null;
        if (baseActivity != null) {
            BaseViewModel baseViewModelH = baseActivity.H();
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new NodGestureTutorialFragment$onViewCreated$1$1(this, baseViewModelH, null), 3);
        }
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new NodGestureTutorialFragment$onViewCreated$2(this, null), 3);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBinding).J.setVisibility(8);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBinding2).H.setVisibility(0);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBinding3).H.setAnimation(R.raw.generic_head_gesture_nod);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBinding4).H.e();
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new NodGestureTutorialFragment$onViewCreated$3(this, null), 3);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentNodGestureTutorialBinding) viewDataBinding5).A.setOnClickListener(new View.OnClickListener(this) { // from class: pa
            public final /* synthetic */ NodGestureTutorialFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                NodGestureTutorialFragment nodGestureTutorialFragment = this.g;
                switch (i2) {
                    case 0:
                        ViewDataBinding viewDataBinding6 = nodGestureTutorialFragment.l0;
                        viewDataBinding6.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding6).A.setVisibility(8);
                        ViewDataBinding viewDataBinding7 = nodGestureTutorialFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding7).E.setVisibility(0);
                        ViewDataBinding viewDataBinding8 = nodGestureTutorialFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding8).D.setText(nodGestureTutorialFragment.d0().getResources().getString(R.string.nod_gesture_tutorial_title_shake_your_head));
                        ViewDataBinding viewDataBinding9 = nodGestureTutorialFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding9).J.setVisibility(8);
                        ViewDataBinding viewDataBinding10 = nodGestureTutorialFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding10).H.setVisibility(0);
                        ViewDataBinding viewDataBinding11 = nodGestureTutorialFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding11).H.setAnimation(R.raw.generic_head_gesture_shake);
                        ViewDataBinding viewDataBinding12 = nodGestureTutorialFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding12).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        GestureTutorialsViewModel gestureTutorialsViewModel = (GestureTutorialsViewModel) nodGestureTutorialFragment.m0.getValue();
                        String address = nodGestureTutorialFragment.t0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.r(address, 5, 6);
                        break;
                    case 1:
                        FragmentKt.a(nodGestureTutorialFragment).f(R.id.fragment_gesture_nod, false);
                        break;
                    default:
                        BudsActivityViewModel budsActivityViewModelO1 = nodGestureTutorialFragment.o0();
                        String string = nodGestureTutorialFragment.w().getString(R.string.nod_gesture_tutorial_exit_title);
                        string.getClass();
                        budsActivityViewModelO1.j.i(string);
                        ViewDataBinding viewDataBinding13 = nodGestureTutorialFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding13).z.setVisibility(8);
                        ViewDataBinding viewDataBinding14 = nodGestureTutorialFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding14).L.setVisibility(8);
                        ViewDataBinding viewDataBinding15 = nodGestureTutorialFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding15).K.setVisibility(8);
                        ViewDataBinding viewDataBinding16 = nodGestureTutorialFragment.l0;
                        viewDataBinding16.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding16).G.setVisibility(0);
                        ViewDataBinding viewDataBinding17 = nodGestureTutorialFragment.l0;
                        viewDataBinding17.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding17).J.setVisibility(8);
                        ViewDataBinding viewDataBinding18 = nodGestureTutorialFragment.l0;
                        viewDataBinding18.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding18).H.setVisibility(0);
                        ViewDataBinding viewDataBinding19 = nodGestureTutorialFragment.l0;
                        viewDataBinding19.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding19).H.setAnimation(R.raw.generic_head_gesture_nod);
                        ViewDataBinding viewDataBinding20 = nodGestureTutorialFragment.l0;
                        viewDataBinding20.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding20).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        ViewDataBinding viewDataBinding21 = nodGestureTutorialFragment.l0;
                        viewDataBinding21.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding21).A.setVisibility(0);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        final int i2 = 1;
        ((FragmentNodGestureTutorialBinding) viewDataBinding6).E.setOnClickListener(new View.OnClickListener(this) { // from class: pa
            public final /* synthetic */ NodGestureTutorialFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                NodGestureTutorialFragment nodGestureTutorialFragment = this.g;
                switch (i3) {
                    case 0:
                        ViewDataBinding viewDataBinding7 = nodGestureTutorialFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding7).A.setVisibility(8);
                        ViewDataBinding viewDataBinding8 = nodGestureTutorialFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding8).E.setVisibility(0);
                        ViewDataBinding viewDataBinding9 = nodGestureTutorialFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding9).D.setText(nodGestureTutorialFragment.d0().getResources().getString(R.string.nod_gesture_tutorial_title_shake_your_head));
                        ViewDataBinding viewDataBinding10 = nodGestureTutorialFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding10).J.setVisibility(8);
                        ViewDataBinding viewDataBinding11 = nodGestureTutorialFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding11).H.setVisibility(0);
                        ViewDataBinding viewDataBinding12 = nodGestureTutorialFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding12).H.setAnimation(R.raw.generic_head_gesture_shake);
                        ViewDataBinding viewDataBinding13 = nodGestureTutorialFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding13).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        GestureTutorialsViewModel gestureTutorialsViewModel = (GestureTutorialsViewModel) nodGestureTutorialFragment.m0.getValue();
                        String address = nodGestureTutorialFragment.t0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.r(address, 5, 6);
                        break;
                    case 1:
                        FragmentKt.a(nodGestureTutorialFragment).f(R.id.fragment_gesture_nod, false);
                        break;
                    default:
                        BudsActivityViewModel budsActivityViewModelO1 = nodGestureTutorialFragment.o0();
                        String string = nodGestureTutorialFragment.w().getString(R.string.nod_gesture_tutorial_exit_title);
                        string.getClass();
                        budsActivityViewModelO1.j.i(string);
                        ViewDataBinding viewDataBinding14 = nodGestureTutorialFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding14).z.setVisibility(8);
                        ViewDataBinding viewDataBinding15 = nodGestureTutorialFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding15).L.setVisibility(8);
                        ViewDataBinding viewDataBinding16 = nodGestureTutorialFragment.l0;
                        viewDataBinding16.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding16).K.setVisibility(8);
                        ViewDataBinding viewDataBinding17 = nodGestureTutorialFragment.l0;
                        viewDataBinding17.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding17).G.setVisibility(0);
                        ViewDataBinding viewDataBinding18 = nodGestureTutorialFragment.l0;
                        viewDataBinding18.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding18).J.setVisibility(8);
                        ViewDataBinding viewDataBinding19 = nodGestureTutorialFragment.l0;
                        viewDataBinding19.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding19).H.setVisibility(0);
                        ViewDataBinding viewDataBinding110 = nodGestureTutorialFragment.l0;
                        viewDataBinding110.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding110).H.setAnimation(R.raw.generic_head_gesture_nod);
                        ViewDataBinding viewDataBinding20 = nodGestureTutorialFragment.l0;
                        viewDataBinding20.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding20).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        ViewDataBinding viewDataBinding21 = nodGestureTutorialFragment.l0;
                        viewDataBinding21.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding21).A.setVisibility(0);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        final int i3 = 2;
        ((FragmentNodGestureTutorialBinding) viewDataBinding7).z.setOnClickListener(new View.OnClickListener(this) { // from class: pa
            public final /* synthetic */ NodGestureTutorialFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                NodGestureTutorialFragment nodGestureTutorialFragment = this.g;
                switch (i4) {
                    case 0:
                        ViewDataBinding viewDataBinding8 = nodGestureTutorialFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding8).A.setVisibility(8);
                        ViewDataBinding viewDataBinding9 = nodGestureTutorialFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding9).E.setVisibility(0);
                        ViewDataBinding viewDataBinding10 = nodGestureTutorialFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding10).D.setText(nodGestureTutorialFragment.d0().getResources().getString(R.string.nod_gesture_tutorial_title_shake_your_head));
                        ViewDataBinding viewDataBinding11 = nodGestureTutorialFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding11).J.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = nodGestureTutorialFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding12).H.setVisibility(0);
                        ViewDataBinding viewDataBinding13 = nodGestureTutorialFragment.l0;
                        viewDataBinding13.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding13).H.setAnimation(R.raw.generic_head_gesture_shake);
                        ViewDataBinding viewDataBinding14 = nodGestureTutorialFragment.l0;
                        viewDataBinding14.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding14).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        GestureTutorialsViewModel gestureTutorialsViewModel = (GestureTutorialsViewModel) nodGestureTutorialFragment.m0.getValue();
                        String address = nodGestureTutorialFragment.t0().B().getAddress();
                        address.getClass();
                        gestureTutorialsViewModel.r(address, 5, 6);
                        break;
                    case 1:
                        FragmentKt.a(nodGestureTutorialFragment).f(R.id.fragment_gesture_nod, false);
                        break;
                    default:
                        BudsActivityViewModel budsActivityViewModelO1 = nodGestureTutorialFragment.o0();
                        String string = nodGestureTutorialFragment.w().getString(R.string.nod_gesture_tutorial_exit_title);
                        string.getClass();
                        budsActivityViewModelO1.j.i(string);
                        ViewDataBinding viewDataBinding15 = nodGestureTutorialFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding15).z.setVisibility(8);
                        ViewDataBinding viewDataBinding16 = nodGestureTutorialFragment.l0;
                        viewDataBinding16.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding16).L.setVisibility(8);
                        ViewDataBinding viewDataBinding17 = nodGestureTutorialFragment.l0;
                        viewDataBinding17.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding17).K.setVisibility(8);
                        ViewDataBinding viewDataBinding18 = nodGestureTutorialFragment.l0;
                        viewDataBinding18.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding18).G.setVisibility(0);
                        ViewDataBinding viewDataBinding19 = nodGestureTutorialFragment.l0;
                        viewDataBinding19.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding19).J.setVisibility(8);
                        ViewDataBinding viewDataBinding110 = nodGestureTutorialFragment.l0;
                        viewDataBinding110.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding110).H.setVisibility(0);
                        ViewDataBinding viewDataBinding111 = nodGestureTutorialFragment.l0;
                        viewDataBinding111.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding111).H.setAnimation(R.raw.generic_head_gesture_nod);
                        ViewDataBinding viewDataBinding20 = nodGestureTutorialFragment.l0;
                        viewDataBinding20.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding20).H.e();
                        nodGestureTutorialFragment.o0 = true;
                        ViewDataBinding viewDataBinding21 = nodGestureTutorialFragment.l0;
                        viewDataBinding21.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding21).A.setVisibility(0);
                        break;
                }
            }
        });
        t0().o0.e(A(), new NodGestureTutorialFragment$sam$androidx_lifecycle_Observer$0(new d8(11, this)));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        u0();
    }

    public final BudsDetailedInfoViewModel t0() {
        return (BudsDetailedInfoViewModel) this.n0.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0169  */
    public final void u0() {
        WindowStateManager.WindowState windowState;
        int i;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        boolean zC = PostureState.Companion.a(contextS, windowState).c();
        int dimensionPixelSize = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_82dp);
        int dimensionPixelSize2 = zC ? 0 : w().getDimensionPixelSize(R.dimen.size_34dp);
        int dimensionPixelSize3 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_12dp);
        int dimensionPixelSize4 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_24dp);
        int dimensionPixelSize5 = w().getDimensionPixelSize(R.dimen.size_12dp);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ViewGroup.LayoutParams layoutParams = ((FragmentNodGestureTutorialBinding) viewDataBinding).F.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && marginLayoutParams.topMargin != dimensionPixelSize) {
            marginLayoutParams.topMargin = dimensionPixelSize;
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentNodGestureTutorialBinding) viewDataBinding2).F.setLayoutParams(marginLayoutParams);
        }
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ViewGroup.LayoutParams layoutParams2 = ((FragmentNodGestureTutorialBinding) viewDataBinding3).L.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null && marginLayoutParams2.topMargin != dimensionPixelSize2) {
            marginLayoutParams2.topMargin = dimensionPixelSize2;
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentNodGestureTutorialBinding) viewDataBinding4).L.setLayoutParams(marginLayoutParams2);
        }
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ViewGroup.LayoutParams layoutParams3 = ((FragmentNodGestureTutorialBinding) viewDataBinding5).K.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null && marginLayoutParams3.topMargin != dimensionPixelSize3) {
            marginLayoutParams3.topMargin = dimensionPixelSize3;
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentNodGestureTutorialBinding) viewDataBinding6).K.setLayoutParams(marginLayoutParams3);
        }
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ViewGroup.LayoutParams layoutParams4 = ((FragmentNodGestureTutorialBinding) viewDataBinding7).G.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null && marginLayoutParams4.topMargin != 0) {
            marginLayoutParams4.topMargin = 0;
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentNodGestureTutorialBinding) viewDataBinding8).G.setLayoutParams(marginLayoutParams4);
        }
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ViewGroup.LayoutParams layoutParams5 = ((FragmentNodGestureTutorialBinding) viewDataBinding9).B.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (marginLayoutParams5 != null && marginLayoutParams5.topMargin != dimensionPixelSize4) {
            marginLayoutParams5.topMargin = dimensionPixelSize4;
            ViewDataBinding viewDataBinding10 = this.l0;
            viewDataBinding10.getClass();
            ((FragmentNodGestureTutorialBinding) viewDataBinding10).B.setLayoutParams(marginLayoutParams5);
        }
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        ViewGroup.LayoutParams layoutParams6 = ((FragmentNodGestureTutorialBinding) viewDataBinding11).I.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams6 != null) {
            if (zC) {
                i = 0;
            } else {
                Set set = Utils.a;
                if (Utils.u()) {
                    i = 60;
                } else {
                    i = 0;
                }
            }
            if (marginLayoutParams6.bottomMargin != i) {
                marginLayoutParams6.bottomMargin = i;
                ViewDataBinding viewDataBinding12 = this.l0;
                viewDataBinding12.getClass();
                ((FragmentNodGestureTutorialBinding) viewDataBinding12).I.setLayoutParams(marginLayoutParams6);
            }
        }
        int dimensionPixelSize6 = zC ? 0 : w().getDimensionPixelSize(R.dimen.size_12dp);
        ViewDataBinding viewDataBinding13 = this.l0;
        viewDataBinding13.getClass();
        if (((FragmentNodGestureTutorialBinding) viewDataBinding13).C.getPaddingBottom() != dimensionPixelSize6) {
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            NestedScrollView nestedScrollView = ((FragmentNodGestureTutorialBinding) viewDataBinding14).C;
            ViewDataBinding viewDataBinding15 = this.l0;
            viewDataBinding15.getClass();
            int paddingLeft = ((FragmentNodGestureTutorialBinding) viewDataBinding15).C.getPaddingLeft();
            ViewDataBinding viewDataBinding16 = this.l0;
            viewDataBinding16.getClass();
            int paddingTop = ((FragmentNodGestureTutorialBinding) viewDataBinding16).C.getPaddingTop();
            ViewDataBinding viewDataBinding17 = this.l0;
            viewDataBinding17.getClass();
            nestedScrollView.setPadding(paddingLeft, paddingTop, ((FragmentNodGestureTutorialBinding) viewDataBinding17).C.getPaddingRight(), dimensionPixelSize6);
        }
        ViewDataBinding viewDataBinding18 = this.l0;
        viewDataBinding18.getClass();
        MaterialButton materialButton = ((FragmentNodGestureTutorialBinding) viewDataBinding18).z;
        ViewDataBinding viewDataBinding19 = this.l0;
        viewDataBinding19.getClass();
        MaterialButton materialButton2 = ((FragmentNodGestureTutorialBinding) viewDataBinding19).A;
        ViewDataBinding viewDataBinding20 = this.l0;
        viewDataBinding20.getClass();
        for (MaterialButton materialButton3 : CollectionsKt.H(materialButton, materialButton2, ((FragmentNodGestureTutorialBinding) viewDataBinding20).E)) {
            ViewGroup.LayoutParams layoutParams7 = materialButton3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            if (marginLayoutParams7 != null && marginLayoutParams7.bottomMargin != dimensionPixelSize5) {
                marginLayoutParams7.bottomMargin = dimensionPixelSize5;
                materialButton3.setLayoutParams(marginLayoutParams7);
            }
        }
    }
}
