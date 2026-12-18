package com.motorola.motobuds.ui.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.fragment.FragmentKt;
import androidx.navigation.fragment.NavHostFragment;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.metrics.MetricsManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.GestureAction;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.data.model.GestureUiModel;
import com.motorola.motobuds.databinding.FragmentGestureControlsBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.GestureConfig;
import com.motorola.motobuds.layouts.CustomSwitchCardView;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.d2;
import defpackage.d7;
import defpackage.e2;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentGestureControlsBinding;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Companion", "GestureTitleStrategy", "TapGestureTitleStrategy", "PressGestureTitleStrategy", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class GestureControlsFragment extends Hilt_GestureControlsFragment<FragmentGestureControlsBinding> implements View.OnClickListener {
    public final Lazy A0;
    public final String B0;
    public GestureTitleStrategy C0;
    public boolean D0;
    public final GestureControlsFragment$aiPackageChangeReceiver$1 E0;
    public final ViewModelLazy r0;
    public final ViewModelLazy s0;
    public MotoBudsPreferencesManager t0;
    public BudsFeatureManager u0;
    public GestureRepositoryImpl v0;
    public int w0;
    public final Integer x0;
    public final Lazy y0;
    public final Lazy z0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$Companion;", "", "", "BUD_TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bb\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$GestureTitleStrategy;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface GestureTitleStrategy {
        int a(boolean z);

        int b(boolean z);

        int c(boolean z);

        int d(boolean z);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$PressGestureTitleStrategy;", "Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$GestureTitleStrategy;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class PressGestureTitleStrategy implements GestureTitleStrategy {
        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int a(boolean z) {
            return z ? R.string.double_press_on_left : R.string.double_press_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int b(boolean z) {
            return z ? R.string.long_tap_on_left : R.string.long_tap_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int c(boolean z) {
            return z ? R.string.single_press_on_left : R.string.single_press_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int d(boolean z) {
            return z ? R.string.triple_press_on_left : R.string.triple_press_on_right;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$TapGestureTitleStrategy;", "Lcom/motorola/motobuds/ui/fragment/GestureControlsFragment$GestureTitleStrategy;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class TapGestureTitleStrategy implements GestureTitleStrategy {
        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int a(boolean z) {
            return z ? R.string.double_tap_on_left : R.string.double_tap_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int b(boolean z) {
            return z ? R.string.long_tap_on_left : R.string.long_tap_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int c(boolean z) {
            return z ? R.string.single_tap_on_left : R.string.single_tap_on_right;
        }

        @Override // com.motorola.motobuds.ui.fragment.GestureControlsFragment.GestureTitleStrategy
        public final int d(boolean z) {
            return z ? R.string.triple_tap_on_left : R.string.triple_tap_on_right;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                iArr[8] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr[6] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.motorola.motobuds.ui.fragment.GestureControlsFragment$aiPackageChangeReceiver$1] */
    public GestureControlsFragment() {
        final GestureControlsFragment$special$$inlined$viewModels$default$1 gestureControlsFragment$special$$inlined$viewModels$default$1 = new GestureControlsFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) gestureControlsFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.r0 = new ViewModelLazy(Reflection.a(GestureControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$viewModels$default$4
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
        this.s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().i();
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().j();
            }
        });
        this.x0 = 5;
        this.y0 = LazyKt.b(new d7(this, 0));
        this.z0 = LazyKt.b(new d7(this, 4));
        this.A0 = LazyKt.b(new d7(this, 5));
        boolean z = Logger.a;
        this.B0 = Logger.Companion.a();
        this.E0 = new BroadcastReceiver() { // from class: com.motorola.motobuds.ui.fragment.GestureControlsFragment$aiPackageChangeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                context.getClass();
                intent.getClass();
                GestureControlsFragment gestureControlsFragment = this.a;
                String str = gestureControlsFragment.B0;
                Log.i(str, "Moto AI package change");
                Uri data = intent.getData();
                String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
                if (Intrinsics.a(schemeSpecificPart, "com.motorola.uxcore") || Intrinsics.a(schemeSpecificPart, "com.lenovo.qira")) {
                    boolean z2 = false;
                    if (Intrinsics.a(schemeSpecificPart, "com.motorola.uxcore")) {
                        try {
                            z2 = context.getPackageManager().getApplicationInfo("com.motorola.uxcore", 0).enabled;
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        gestureControlsFragment.x0().k(z2);
                        Log.i(str, "Moto AI package changed. Enabled: " + z2);
                    } else if (!gestureControlsFragment.x0().n()) {
                        try {
                            context.getPackageManager().getApplicationInfo("com.lenovo.qira", 0);
                            gestureControlsFragment.x0().C();
                            Log.i(str, "QT AI package installed for the first time.");
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                    gestureControlsFragment.z0();
                }
            }
        };
    }

    @Override // com.motorola.motobuds.ui.fragment.Hilt_GestureControlsFragment, androidx.fragment.app.Fragment
    public final void J(Context context) {
        context.getClass();
        super.J(context);
        Bundle bundle = this.l;
        this.w0 = bundle != null ? bundle.getInt("bud_tag") : 0;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01a3  */
    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        List<Integer> callControlActions;
        Integer variant;
        Integer variant2;
        layoutInflater.getClass();
        boolean zI = false;
        Integer numValueOf = null;
        ViewDataBinding viewDataBindingB = DataBindingUtil.b(layoutInflater, R.layout.fragment_gesture_controls, viewGroup, false, null);
        this.l0 = viewDataBindingB;
        viewDataBindingB.getClass();
        y0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding).w(A());
        y0().p = w0().B().getAddress();
        String str = (String) w0().n1.g;
        if (str == null) {
            str = "";
        }
        BudsFeatureManager budsFeatureManagerU0 = u0();
        final GestureType.SingleTap singleTap = GestureType.SingleTap.b;
        boolean zH = budsFeatureManagerU0.h(str, singleTap);
        ViewDataBinding viewDataBinding2 = this.l0;
        if (zH) {
            viewDataBinding2.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding2).D.setVisibility(0);
        } else {
            viewDataBinding2.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding2).D.setVisibility(8);
        }
        GestureConfig gestureConfigC = u0().b.c(str);
        boolean z = (gestureConfigC == null || (variant2 = gestureConfigC.getVariant()) == null || variant2.intValue() != 0) ? false : true;
        GestureConfig gestureConfigC2 = u0().b.c(str);
        boolean z2 = (gestureConfigC2 == null || (variant = gestureConfigC2.getVariant()) == null || variant.intValue() != 1) ? false : true;
        this.C0 = z2 ? new PressGestureTitleStrategy() : new TapGestureTitleStrategy();
        if (z) {
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding3).A.setTitleText(x(R.string.double_tap_title));
            ViewDataBinding viewDataBinding4 = this.l0;
            viewDataBinding4.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding4).E.setTitleText(x(R.string.triple_tap_title));
        } else if (z2) {
            ViewDataBinding viewDataBinding5 = this.l0;
            viewDataBinding5.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding5).D.setTitleText(x(R.string.single_press_title));
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding6).A.setTitleText(x(R.string.double_press_title));
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding7).E.setTitleText(x(R.string.triple_press_title));
        }
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        Pair pair = new Pair(singleTap, ((FragmentGestureControlsBinding) viewDataBinding8).D);
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        CustomSwitchCardView customSwitchCardView = ((FragmentGestureControlsBinding) viewDataBinding9).A;
        final GestureType.DoubleTap doubleTap = GestureType.DoubleTap.b;
        Pair pair2 = new Pair(doubleTap, customSwitchCardView);
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        CustomSwitchCardView customSwitchCardView2 = ((FragmentGestureControlsBinding) viewDataBinding10).E;
        final GestureType.TripleTap tripleTap = GestureType.TripleTap.b;
        Pair pair3 = new Pair(tripleTap, customSwitchCardView2);
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        CustomSwitchCardView customSwitchCardView3 = ((FragmentGestureControlsBinding) viewDataBinding11).C;
        final GestureType.LongPress longPress = GestureType.LongPress.b;
        for (Pair pair4 : CollectionsKt.H(pair, pair2, pair3, new Pair(longPress, customSwitchCardView3))) {
            GestureType gestureType = (GestureType) pair4.f;
            Object obj = pair4.g;
            obj.getClass();
            CustomSwitchCardView customSwitchCardView4 = (CustomSwitchCardView) obj;
            BudsFeatureManager budsFeatureManagerU1 = u0();
            Context context = budsFeatureManagerU1.a;
            gestureType.getClass();
            int i = gestureType.a;
            GestureConfig gestureConfigC3 = budsFeatureManagerU1.b.c(str);
            if (gestureConfigC3 != null && (callControlActions = gestureConfigC3.getCallControlActions()) != null) {
                if (callControlActions.contains(Integer.valueOf(i))) {
                    Map<String, String> callControlSummaries = gestureConfigC3.getCallControlSummaries();
                    String str2 = callControlSummaries != null ? callControlSummaries.get(String.valueOf(i)) : null;
                    if (str2 == null || str2.length() == 0) {
                        Integer variant3 = gestureConfigC3.getVariant();
                        boolean z3 = variant3 != null && variant3.intValue() == 1;
                        if (gestureType.equals(singleTap)) {
                            numValueOf = Integer.valueOf((z3 && callControlActions.contains(1)) ? R.string.single_press_answer_call_text : z3 ? R.string.single_press_decline_text : R.string.single_tap_decline_text);
                        } else if (gestureType.equals(doubleTap)) {
                            numValueOf = Integer.valueOf((z3 && callControlActions.contains(0)) ? R.string.double_press_decline_call_text : R.string.double_tap_decline_text);
                        } else if (gestureType.equals(tripleTap)) {
                            numValueOf = Integer.valueOf(R.string.triple_tap_end_waiting_call);
                        } else if (gestureType.equals(longPress)) {
                            numValueOf = Integer.valueOf(R.string.long_tap_decline_text);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        int identifier = context.getResources().getIdentifier(str2, "string", context.getPackageName());
                        if (identifier != 0) {
                            numValueOf = Integer.valueOf(identifier);
                        } else {
                            numValueOf = null;
                        }
                    }
                } else {
                    numValueOf = null;
                }
            }
            boolean z4 = numValueOf != null;
            if (gestureType.equals(longPress)) {
                customSwitchCardView4.setSummaryTextVisibility(false);
            } else {
                customSwitchCardView4.setSummaryTextVisibility(z4);
            }
            if (numValueOf != null) {
                customSwitchCardView4.setSummaryText(x(numValueOf.intValue()));
            }
            numValueOf = null;
        }
        Context contextS = s();
        if (contextS != null) {
            Set set = Utils.a;
            zI = Utils.i(contextS, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App");
        }
        y0().s(this.w0, str, Boolean.valueOf(zI));
        ViewDataBinding viewDataBinding12 = this.l0;
        viewDataBinding12.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding12).D.setOnClickListener(this);
        ViewDataBinding viewDataBinding13 = this.l0;
        viewDataBinding13.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding13).A.setOnClickListener(this);
        ViewDataBinding viewDataBinding14 = this.l0;
        viewDataBinding14.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding14).E.setOnClickListener(this);
        ViewDataBinding viewDataBinding15 = this.l0;
        viewDataBinding15.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding15).C.setOnClickListener(this);
        ViewDataBinding viewDataBinding16 = this.l0;
        viewDataBinding16.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding16).z.setOnClickListener(this);
        ViewDataBinding viewDataBinding17 = this.l0;
        viewDataBinding17.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding17).B.setOnClickListener(this);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new GestureControlsFragment$onCreateView$2(this, null), 3);
        ViewDataBinding viewDataBinding18 = this.l0;
        viewDataBinding18.getClass();
        CustomSwitchCardView customSwitchCardView5 = ((FragmentGestureControlsBinding) viewDataBinding18).D;
        customSwitchCardView5.getClass();
        customSwitchCardView5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                GestureUiModel gestureUiModel;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    GestureControlsFragment gestureControlsFragment = this.a;
                    GestureType gestureType2 = singleTap;
                    if (!z5) {
                        GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, false, false, false, null, 28);
                        return;
                    }
                    Map map = (Map) CollectionsKt.y(gestureControlsFragment.y0().n.a());
                    GestureType.LongPress longPress2 = GestureType.LongPress.b;
                    GestureAction gestureAction = (map == null || (gestureUiModel = (GestureUiModel) map.get(longPress2)) == null) ? null : gestureUiModel.b;
                    if (((Boolean) gestureControlsFragment.z0.getValue()).booleanValue() && Intrinsics.a(gestureControlsFragment.w0().e0.d(), Boolean.TRUE) && gestureType2.equals(longPress2) && gestureAction != null && gestureAction.a == 15) {
                        gestureControlsFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    }
                    boolean zI2 = gestureControlsFragment.u0().i(gestureControlsFragment.v0());
                    BudsFeatureManager budsFeatureManagerU2 = gestureControlsFragment.u0();
                    String strV0 = gestureControlsFragment.v0();
                    strV0.getClass();
                    GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, true, zI2, budsFeatureManagerU2.f(strV0, BudsFeature.AUDIO_SHARING, null), null, 16);
                }
            }
        });
        ViewDataBinding viewDataBinding19 = this.l0;
        viewDataBinding19.getClass();
        CustomSwitchCardView customSwitchCardView6 = ((FragmentGestureControlsBinding) viewDataBinding19).A;
        customSwitchCardView6.getClass();
        customSwitchCardView6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                GestureUiModel gestureUiModel;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    GestureControlsFragment gestureControlsFragment = this.a;
                    GestureType gestureType2 = doubleTap;
                    if (!z5) {
                        GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, false, false, false, null, 28);
                        return;
                    }
                    Map map = (Map) CollectionsKt.y(gestureControlsFragment.y0().n.a());
                    GestureType.LongPress longPress2 = GestureType.LongPress.b;
                    GestureAction gestureAction = (map == null || (gestureUiModel = (GestureUiModel) map.get(longPress2)) == null) ? null : gestureUiModel.b;
                    if (((Boolean) gestureControlsFragment.z0.getValue()).booleanValue() && Intrinsics.a(gestureControlsFragment.w0().e0.d(), Boolean.TRUE) && gestureType2.equals(longPress2) && gestureAction != null && gestureAction.a == 15) {
                        gestureControlsFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    }
                    boolean zI2 = gestureControlsFragment.u0().i(gestureControlsFragment.v0());
                    BudsFeatureManager budsFeatureManagerU2 = gestureControlsFragment.u0();
                    String strV0 = gestureControlsFragment.v0();
                    strV0.getClass();
                    GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, true, zI2, budsFeatureManagerU2.f(strV0, BudsFeature.AUDIO_SHARING, null), null, 16);
                }
            }
        });
        ViewDataBinding viewDataBinding20 = this.l0;
        viewDataBinding20.getClass();
        CustomSwitchCardView customSwitchCardView7 = ((FragmentGestureControlsBinding) viewDataBinding20).E;
        customSwitchCardView7.getClass();
        customSwitchCardView7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                GestureUiModel gestureUiModel;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    GestureControlsFragment gestureControlsFragment = this.a;
                    GestureType gestureType2 = tripleTap;
                    if (!z5) {
                        GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, false, false, false, null, 28);
                        return;
                    }
                    Map map = (Map) CollectionsKt.y(gestureControlsFragment.y0().n.a());
                    GestureType.LongPress longPress2 = GestureType.LongPress.b;
                    GestureAction gestureAction = (map == null || (gestureUiModel = (GestureUiModel) map.get(longPress2)) == null) ? null : gestureUiModel.b;
                    if (((Boolean) gestureControlsFragment.z0.getValue()).booleanValue() && Intrinsics.a(gestureControlsFragment.w0().e0.d(), Boolean.TRUE) && gestureType2.equals(longPress2) && gestureAction != null && gestureAction.a == 15) {
                        gestureControlsFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    }
                    boolean zI2 = gestureControlsFragment.u0().i(gestureControlsFragment.v0());
                    BudsFeatureManager budsFeatureManagerU2 = gestureControlsFragment.u0();
                    String strV0 = gestureControlsFragment.v0();
                    strV0.getClass();
                    GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, true, zI2, budsFeatureManagerU2.f(strV0, BudsFeature.AUDIO_SHARING, null), null, 16);
                }
            }
        });
        ViewDataBinding viewDataBinding21 = this.l0;
        viewDataBinding21.getClass();
        CustomSwitchCardView customSwitchCardView8 = ((FragmentGestureControlsBinding) viewDataBinding21).C;
        customSwitchCardView8.getClass();
        customSwitchCardView8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                GestureUiModel gestureUiModel;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    GestureControlsFragment gestureControlsFragment = this.a;
                    GestureType gestureType2 = longPress;
                    if (!z5) {
                        GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, false, false, false, null, 28);
                        return;
                    }
                    Map map = (Map) CollectionsKt.y(gestureControlsFragment.y0().n.a());
                    GestureType.LongPress longPress2 = GestureType.LongPress.b;
                    GestureAction gestureAction = (map == null || (gestureUiModel = (GestureUiModel) map.get(longPress2)) == null) ? null : gestureUiModel.b;
                    if (((Boolean) gestureControlsFragment.z0.getValue()).booleanValue() && Intrinsics.a(gestureControlsFragment.w0().e0.d(), Boolean.TRUE) && gestureType2.equals(longPress2) && gestureAction != null && gestureAction.a == 15) {
                        gestureControlsFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    }
                    boolean zI2 = gestureControlsFragment.u0().i(gestureControlsFragment.v0());
                    BudsFeatureManager budsFeatureManagerU2 = gestureControlsFragment.u0();
                    String strV0 = gestureControlsFragment.v0();
                    strV0.getClass();
                    GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, true, zI2, budsFeatureManagerU2.f(strV0, BudsFeature.AUDIO_SHARING, null), null, 16);
                }
            }
        });
        ViewDataBinding viewDataBinding22 = this.l0;
        viewDataBinding22.getClass();
        CustomSwitchCardView customSwitchCardView9 = ((FragmentGestureControlsBinding) viewDataBinding22).z;
        customSwitchCardView9.getClass();
        final GestureType.BothLongTap bothLongTap = GestureType.BothLongTap.b;
        customSwitchCardView9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                GestureUiModel gestureUiModel;
                compoundButton.getClass();
                if (compoundButton.isPressed()) {
                    GestureControlsFragment gestureControlsFragment = this.a;
                    GestureType gestureType2 = bothLongTap;
                    if (!z5) {
                        GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, false, false, false, null, 28);
                        return;
                    }
                    Map map = (Map) CollectionsKt.y(gestureControlsFragment.y0().n.a());
                    GestureType.LongPress longPress2 = GestureType.LongPress.b;
                    GestureAction gestureAction = (map == null || (gestureUiModel = (GestureUiModel) map.get(longPress2)) == null) ? null : gestureUiModel.b;
                    if (((Boolean) gestureControlsFragment.z0.getValue()).booleanValue() && Intrinsics.a(gestureControlsFragment.w0().e0.d(), Boolean.TRUE) && gestureType2.equals(longPress2) && gestureAction != null && gestureAction.a == 15) {
                        gestureControlsFragment.s0(BudsActivityViewModel.DialogType.l);
                        return;
                    }
                    boolean zI2 = gestureControlsFragment.u0().i(gestureControlsFragment.v0());
                    BudsFeatureManager budsFeatureManagerU2 = gestureControlsFragment.u0();
                    String strV0 = gestureControlsFragment.v0();
                    strV0.getClass();
                    GestureControlsViewModel.u(gestureControlsFragment.y0(), gestureType2, true, zI2, budsFeatureManagerU2.f(strV0, BudsFeature.AUDIO_SHARING, null), null, 16);
                }
            }
        });
        w0().m0.e(A(), new GestureControlsFragment$sam$androidx_lifecycle_Observer$0(new d2(2, this, zI)));
        w0().n0.e(A(), new GestureControlsFragment$sam$androidx_lifecycle_Observer$0(new defpackage.c(23, this)));
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new GestureControlsFragment$onCreateView$5(this, null), 3);
        ViewDataBinding viewDataBinding23 = this.l0;
        viewDataBinding23.getClass();
        View view = ((FragmentGestureControlsBinding) viewDataBinding23).j;
        view.getClass();
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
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
        super.N();
        this.l0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        boolean z;
        super.T();
        Context contextS = s();
        boolean z2 = false;
        if (contextS != null) {
            z = QuantumUtils.c(contextS).a;
        }
        if (z) {
            if (!x0().n()) {
                x0().C();
            }
            if (this.D0 != z) {
                z0();
            }
        } else {
            try {
                z2 = d0().getPackageManager().getApplicationInfo("com.motorola.uxcore", 0).enabled;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (x0().l() != z2) {
                Log.i(this.B0, "Moto AI state updated in onResume. Enabled: " + z2);
                x0().k(z2);
                z0();
            }
        }
        this.D0 = z;
        z0();
        String address = w0().B().getAddress();
        MetricsManager metricsManagerA = BudsCore.Companion.a().a();
        address.getClass();
        metricsManagerA.m(address, Attributes.T0, "GestureControls");
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart("com.motorola.uxcore", 0);
        intentFilter.addDataSchemeSpecificPart("com.lenovo.qira", 0);
        d0().registerReceiver(this.E0, intentFilter);
    }

    @Override // androidx.fragment.app.Fragment
    public final void W() {
        this.M = true;
        try {
            d0().unregisterReceiver(this.E0);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        boolean zI;
        Context applicationContext;
        view.getClass();
        super.X(view, bundle);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        o0().r(false);
        String str = (String) w0().n1.g;
        boolean z = (w().getConfiguration().uiMode & 48) == 32;
        ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
        int iA = BudsAccentColorManager.a(str, (String) w0().p1.g, z);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding).D.setSubTextColor(iA);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding2).D.setSwitchTint(iA);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding3).A.setSubTextColor(iA);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding4).A.setSwitchTint(iA);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding5).E.setSubTextColor(iA);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding6).E.setSwitchTint(iA);
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding7).C.setSubTextColor(iA);
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding8).C.setSwitchTint(iA);
        ViewDataBinding viewDataBinding9 = this.l0;
        viewDataBinding9.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding9).z.setSubTextColor(iA);
        ViewDataBinding viewDataBinding10 = this.l0;
        viewDataBinding10.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding10).z.setSwitchTint(iA);
        ViewDataBinding viewDataBinding11 = this.l0;
        viewDataBinding11.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding11).B.setSubTextColor(iA);
        ViewDataBinding viewDataBinding12 = this.l0;
        viewDataBinding12.getClass();
        ((FragmentGestureControlsBinding) viewDataBinding12).B.setSwitchTint(iA);
        MotoBudsModel.Companion companion = MotoBudsModel.i;
        if (Intrinsics.a(str, "XT2441-1")) {
            o0().t(false);
        } else {
            o0().t(true);
            AppCompatImageView appCompatImageView = (AppCompatImageView) b0().findViewById(R.id.menu);
            if (appCompatImageView != null) {
                appCompatImageView.setOnClickListener(new e2(9, this));
            }
        }
        Context contextS = s();
        if (contextS != null) {
            Set set = Utils.a;
            zI = Utils.i(contextS, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App");
        } else {
            zI = false;
        }
        String str2 = (String) w0().n1.g;
        if (str2 != null) {
            u0().f(str2, BudsFeature.ACTIVE_NOISE_CANCELLATION, null);
        }
        Context contextS2 = s();
        boolean z2 = (contextS2 == null || (applicationContext = contextS2.getApplicationContext()) == null) ? false : QuantumUtils.c(applicationContext).a;
        String str3 = (String) w0().n1.g;
        boolean zF = str3 != null ? u0().f(str3, BudsFeature.AI, null) : false;
        if (this.w0 == 2) {
            ViewDataBinding viewDataBinding13 = this.l0;
            viewDataBinding13.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding13).D.setVisibility(8);
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding14).A.setVisibility(8);
            ViewDataBinding viewDataBinding15 = this.l0;
            viewDataBinding15.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding15).E.setVisibility(8);
            ViewDataBinding viewDataBinding16 = this.l0;
            viewDataBinding16.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding16).C.setVisibility(8);
            ViewDataBinding viewDataBinding17 = this.l0;
            viewDataBinding17.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding17).B.setVisibility(8);
            ViewDataBinding viewDataBinding18 = this.l0;
            viewDataBinding18.getClass();
            ((FragmentGestureControlsBinding) viewDataBinding18).z.setVisibility(0);
        }
        Set set2 = Utils.a;
        Log.i(this.B0, "setUIEnabled: isMotoAISupportedOnDevice: " + Utils.s(d0()) + " and isMotoAiSupportedBuds: " + zF + " \t isIotServiceSupported : " + zI + " \t isQuantumSupportedOnDevice : " + z2);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new GestureControlsFragment$onViewCreated$2(this, null), 3);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_single_tap) {
            GestureControlsViewModel.t(y0(), GestureType.SingleTap.b, false, false, 14);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_double_tap) {
            GestureControlsViewModel.t(y0(), GestureType.DoubleTap.b, false, false, 14);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_triple_tap) {
            GestureControlsViewModel.t(y0(), GestureType.TripleTap.b, false, false, 14);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_long_tap) {
            Set set = Utils.a;
            Context contextD0 = d0();
            String address = w0().B().getAddress();
            address.getClass();
            boolean zK = Utils.k(contextD0, address);
            if (!w0().J() && this.w0 != 0) {
                GestureControlsViewModel.t(y0(), GestureType.LongPress.b, false, false, 14);
                return;
            } else {
                if (zK) {
                    return;
                }
                ((BudsDetailedInfoActivity) this.A0.getValue()).X();
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_both_long_tap) {
            boolean zI = u0().i(v0());
            BudsFeatureManager budsFeatureManagerU0 = u0();
            String strV0 = v0();
            strV0.getClass();
            GestureControlsViewModel.t(y0(), GestureType.BothLongTap.b, zI, budsFeatureManagerU0.f(strV0, BudsFeature.AUDIO_SHARING, null), 8);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_gesture_tutorial) {
            int i = TransparentActivity.d0;
            Context contextD1 = d0();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_GESTURE_TYPE", "tap");
            bundle.putString("macAddress", w0().B().getAddress());
            bundle.putString("EXTRA_MODEL_ID", (String) w0().n1.g);
            l0(TransparentActivity.Companion.a(contextD1, "SHEET_TYPE_TUTORIAL", bundle));
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        int iOrdinal = dialogType.ordinal();
        int i = 1;
        int i2 = 6;
        if (iOrdinal != 6) {
            int i3 = 8;
            if (iOrdinal != 8) {
                return;
            }
            AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
            String strX = x(R.string.reset_gesture_title);
            strX.getClass();
            builder.b = strX;
            String strX2 = x(R.string.reset_gesture_positive);
            strX2.getClass();
            d7 d7Var = new d7(this, i2);
            builder.g = strX2;
            builder.k = d7Var;
            String strX3 = x(R.string.cancel_title);
            strX3.getClass();
            d7 d7Var2 = new d7(this, 7);
            builder.h = strX3;
            builder.l = d7Var2;
            builder.m = new d7(this, i3);
            builder.i = true;
            this.k0 = builder.a();
            return;
        }
        if (this.k0 != null) {
            return;
        }
        String str = QuantumUtils.a;
        GestureRepositoryImpl gestureRepositoryImpl = this.v0;
        if (gestureRepositoryImpl == null) {
            Intrinsics.f("gestureRepository");
            throw null;
        }
        String strX4 = x(QuantumUtils.a(gestureRepositoryImpl));
        strX4.getClass();
        String strY = y(R.string.title_moto_ai_enable_dialog, strX4);
        strY.getClass();
        String strY2 = y(R.string.desc_moto_ai_enable_dialog, strX4);
        strY2.getClass();
        AdaptiveAlertDialog.Builder builder2 = new AdaptiveAlertDialog.Builder(d0());
        builder2.b = strY;
        builder2.c = strY2;
        builder2.d = true;
        String strX5 = x(R.string.continue_text);
        strX5.getClass();
        d7 d7Var3 = new d7(this, i);
        builder2.g = strX5;
        builder2.k = d7Var3;
        String strX6 = x(R.string.cancel_title);
        strX6.getClass();
        d7 d7Var4 = new d7(this, 2);
        builder2.h = strX6;
        builder2.l = d7Var4;
        builder2.i = false;
        builder2.m = new d7(this, 3);
        this.k0 = builder2.a();
    }

    public final BudsFeatureManager u0() {
        BudsFeatureManager budsFeatureManager = this.u0;
        if (budsFeatureManager != null) {
            return budsFeatureManager;
        }
        Intrinsics.f("budsFeatureManager");
        throw null;
    }

    public final String v0() {
        return (String) this.y0.getValue();
    }

    public final BudsDetailedInfoViewModel w0() {
        return (BudsDetailedInfoViewModel) this.s0.getValue();
    }

    public final MotoBudsPreferencesManager x0() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.t0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final GestureControlsViewModel y0() {
        return (GestureControlsViewModel) this.r0.getValue();
    }

    public final void z0() {
        boolean zI;
        Context applicationContext;
        FragmentGestureControlsBinding fragmentGestureControlsBinding = (FragmentGestureControlsBinding) this.l0;
        if (fragmentGestureControlsBinding != null) {
            CustomSwitchCardView customSwitchCardView = fragmentGestureControlsBinding.B;
            CustomSwitchCardView customSwitchCardView2 = fragmentGestureControlsBinding.z;
            CustomSwitchCardView customSwitchCardView3 = fragmentGestureControlsBinding.C;
            CustomSwitchCardView customSwitchCardView4 = fragmentGestureControlsBinding.E;
            CustomSwitchCardView customSwitchCardView5 = fragmentGestureControlsBinding.A;
            CustomSwitchCardView customSwitchCardView6 = fragmentGestureControlsBinding.D;
            boolean z = (w().getConfiguration().uiMode & 48) == 32;
            ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
            int iA = BudsAccentColorManager.a(v0(), (String) w0().p1.g, z);
            customSwitchCardView6.setSubTextColor(iA);
            customSwitchCardView6.setSwitchTint(iA);
            customSwitchCardView5.setSubTextColor(iA);
            customSwitchCardView5.setSwitchTint(iA);
            customSwitchCardView4.setSubTextColor(iA);
            customSwitchCardView4.setSwitchTint(iA);
            customSwitchCardView3.setSubTextColor(iA);
            customSwitchCardView3.setSwitchTint(iA);
            customSwitchCardView2.setSubTextColor(iA);
            customSwitchCardView2.setSwitchTint(iA);
            customSwitchCardView.setSubTextColor(iA);
            customSwitchCardView.setSwitchTint(iA);
        }
        Context contextS = s();
        if (contextS != null) {
            Set set = Utils.a;
            zI = Utils.i(contextS, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App");
        } else {
            zI = false;
        }
        y0().s(this.w0, v0(), Boolean.valueOf(zI));
        Context contextS2 = s();
        boolean z2 = (contextS2 == null || (applicationContext = contextS2.getApplicationContext()) == null) ? false : QuantumUtils.c(applicationContext).a;
        String str = (String) w0().n1.g;
        boolean zF = str != null ? u0().f(str, BudsFeature.AI, null) : false;
        GestureControlsViewModel gestureControlsViewModelY0 = y0();
        String strV0 = v0();
        BudsFeatureManager budsFeatureManager = gestureControlsViewModelY0.i;
        strV0.getClass();
        Integer num = (Integer) gestureControlsViewModelY0.t.d();
        if (num != null) {
            gestureControlsViewModelY0.A(Integer.valueOf(num.intValue()), strV0, zI, z2, zF, budsFeatureManager.i(strV0), budsFeatureManager.f(strV0, BudsFeature.AUDIO_SHARING, null));
        }
    }
}
