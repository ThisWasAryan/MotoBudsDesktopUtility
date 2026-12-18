package com.motorola.motobuds.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager2.widget.ViewPager2;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BaseCoreFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class BaseCoreFragment extends Fragment {
    public final ViewModelLazy h0 = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy i0 = new ViewModelLazy(Reflection.a(HomeActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.BaseCoreFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public AlertDialog j0;
    public AdaptiveAlertDialog k0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr[5] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType2 = BudsActivityViewModel.DialogType.f;
                iArr[6] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType3 = BudsActivityViewModel.DialogType.f;
                iArr[7] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType4 = BudsActivityViewModel.DialogType.f;
                iArr[8] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType5 = BudsActivityViewModel.DialogType.f;
                iArr[9] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType6 = BudsActivityViewModel.DialogType.f;
                iArr[10] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType7 = BudsActivityViewModel.DialogType.f;
                iArr[11] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType8 = BudsActivityViewModel.DialogType.f;
                iArr[12] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType9 = BudsActivityViewModel.DialogType.f;
                iArr[13] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType10 = BudsActivityViewModel.DialogType.f;
                iArr[14] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType11 = BudsActivityViewModel.DialogType.f;
                iArr[15] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType12 = BudsActivityViewModel.DialogType.f;
                iArr[16] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType13 = BudsActivityViewModel.DialogType.f;
                iArr[0] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            a = iArr;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void N() {
        AlertDialog alertDialog = this.j0;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AdaptiveAlertDialog adaptiveAlertDialog = this.k0;
        if (adaptiveAlertDialog != null) {
            adaptiveAlertDialog.a();
        }
        AdaptiveAlertDialog adaptiveAlertDialog2 = this.k0;
        if (adaptiveAlertDialog2 != null) {
            adaptiveAlertDialog2.b();
        }
        this.k0 = null;
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void T() {
        this.M = true;
        if (new PermissionUtils(d0()).a(PermissionUtils.b)) {
            q0();
        } else {
            Intent intent = new Intent(b0(), (Class<?>) LandingPageActivity.class);
            b0().finishAndRemoveTask();
            l0(intent);
        }
        View view = this.O;
        if (view != null) {
            m0(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void X(View view, Bundle bundle) {
        view.getClass();
        o0().q(R.attr.colorSurface);
        o0().r(true);
        FragmentActivity fragmentActivityB0 = b0();
        m0(view);
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new BaseCoreFragment$onViewCreated$1(this, view, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new BaseCoreFragment$onViewCreated$2(this, view, null), 3);
        BaseCoreFragment$onViewCreated$3 baseCoreFragment$onViewCreated$3 = new BaseCoreFragment$onViewCreated$3();
        LifecycleOwner lifecycleOwnerA3 = A();
        Lifecycle.State state = Lifecycle.State.j;
        lifecycleOwnerA3.getClass();
        fragmentActivityB0.h.a(baseCoreFragment$onViewCreated$3, lifecycleOwnerA3, state);
        o0().z.e(A(), new BaseCoreFragment$sam$androidx_lifecycle_Observer$0(new defpackage.c(6, this)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    public final void m0(View view) {
        Context contextS;
        PostureState postureStateB;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        StateFlow stateFlow;
        if (view == null || (contextS = s()) == null || !(e() instanceof BudsDetailedInfoActivity)) {
            return;
        }
        FragmentActivity fragmentActivityE = e();
        ViewGroup viewGroup = null;
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().j) == null || (postureStateB = (PostureState) stateFlow.getValue()) == null) {
            MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
            postureStateB = ParkerPostureRepository.b();
        }
        if (postureStateB.e) {
            z = true;
        } else {
            Set set = Utils.a;
            if (DisplayUtil.a(contextS)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (postureStateB.a) {
            z2 = true;
        } else {
            Set set2 = Utils.a;
            if (Utils.v(contextS) || z) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!postureStateB.b()) {
            if (z) {
                Set set3 = Utils.a;
                z3 = DisplayUtil.b(contextS);
            }
        }
        Set set4 = Utils.a;
        if (baseActivity != null) {
            try {
                z4 = Utils.y(baseActivity);
            } catch (Exception unused) {
            }
        }
        int iMax = (z2 && z3 && !z4) ? Math.max(0, w().getDimensionPixelSize(R.dimen.margin_64dp) - w().getDimensionPixelSize(R.dimen.buds_detail_content_horizontal_margin)) : 0;
        if ((view instanceof NestedScrollView) || (view instanceof ScrollView) || (view instanceof ViewPager2)) {
            viewGroup = (ViewGroup) view;
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount = viewGroup2.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    int childCount2 = viewGroup2.getChildCount();
                    loop1: for (int i2 = 0; i2 < childCount2; i2++) {
                        View childAt = viewGroup2.getChildAt(i2);
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup3 = (ViewGroup) childAt;
                            int childCount3 = viewGroup3.getChildCount();
                            int i3 = 0;
                            while (true) {
                                if (i3 < childCount3) {
                                    View childAt2 = viewGroup3.getChildAt(i3);
                                    if ((childAt2 instanceof NestedScrollView) || (childAt2 instanceof ScrollView) || (childAt2 instanceof ViewPager2)) {
                                        viewGroup = (ViewGroup) childAt2;
                                        break;
                                    }
                                    i3++;
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    break;
                }
                View childAt3 = viewGroup2.getChildAt(i);
                if ((childAt3 instanceof NestedScrollView) || (childAt3 instanceof ScrollView) || (childAt3 instanceof ViewPager2)) {
                    viewGroup = (ViewGroup) childAt3;
                    break;
                }
                i++;
            }
        }
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
            viewGroup.setPaddingRelative(iMax, viewGroup.getPaddingTop(), iMax, viewGroup.getPaddingBottom());
        }
    }

    public final void n0() {
        o0().o();
    }

    public final BudsActivityViewModel o0() {
        return (BudsActivityViewModel) this.h0.getValue();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.M = true;
        View view = this.O;
        if (view != null) {
            m0(view);
        }
    }

    public final HomeActivityViewModel p0() {
        return (HomeActivityViewModel) this.i0.getValue();
    }

    public void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
    }

    public final void s0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        BudsActivityViewModel.u(o0(), dialogType);
    }

    public void q0() {
    }
}
