package com.motorola.motobuds.ui.fragment.gesturetutorial;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.ColorUtils;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.FragmentTutorialBottomSheetBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureTutorialsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.g7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/gesturetutorial/TutorialBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class TutorialBottomSheetFragment extends Hilt_TutorialBottomSheetFragment {
    public static final String O0;
    public FragmentTutorialBottomSheetBinding C0;
    public GestureTutorialsViewModel D0;
    public final ViewModelLazy E0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public DeviceClientImpl F0;
    public BudsFeatureManager G0;
    public MotoBudsPreferencesManager H0;
    public boolean I0;
    public BudsStats J0;
    public String K0;
    public final String L0;
    public final String M0;
    public final TutorialBottomSheetFragment$mBudsConfigListener$1 N0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/gesturetutorial/TutorialBottomSheetFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        O0 = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$mBudsConfigListener$1] */
    public TutorialBottomSheetFragment() {
        Reflection.a(BudsDetailedInfoViewModel.class);
        this.K0 = "";
        this.L0 = "nod";
        this.M0 = "tap";
        this.N0 = new BudsConfigListener() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.TutorialBottomSheetFragment$mBudsConfigListener$1
            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void c(CommonBluetoothDevice commonBluetoothDevice, int i, EqualiserConfig equaliserConfig) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void d(CommonBluetoothDevice commonBluetoothDevice, int i, int i2, int i3) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void e(CommonBluetoothDevice commonBluetoothDevice, BudsConfig budsConfig) {
                String strV0;
                commonBluetoothDevice.getClass();
                budsConfig.getClass();
                String str = commonBluetoothDevice.a;
                if (str == null) {
                    return;
                }
                String str2 = TutorialBottomSheetFragment.O0;
                TutorialBottomSheetFragment tutorialBottomSheetFragment = this.a;
                String strV1 = tutorialBottomSheetFragment.v0();
                if (strV1 != null && str.equalsIgnoreCase(strV1)) {
                    String str3 = TutorialBottomSheetFragment.O0;
                    int e = budsConfig.getE();
                    if (e != 5) {
                        if (e != 6) {
                            return;
                        }
                        InEarStatusConfig inEarStatusConfigW = budsConfig instanceof InEarStatusConfig ? (InEarStatusConfig) budsConfig : null;
                        if (inEarStatusConfigW == null) {
                            String strV2 = tutorialBottomSheetFragment.v0();
                            inEarStatusConfigW = strV2 != null ? tutorialBottomSheetFragment.w0().w(strV2) : null;
                        }
                        Log.d(str3, "Live inEarStatus update: left=" + (inEarStatusConfigW != null ? Integer.valueOf(inEarStatusConfigW.b) : null) + ", right=" + (inEarStatusConfigW != null ? Integer.valueOf(inEarStatusConfigW.c) : null));
                        LifecycleOwner lifecycleOwnerA = tutorialBottomSheetFragment.A();
                        lifecycleOwnerA.getClass();
                        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(lifecycleOwnerA);
                        DefaultScheduler defaultScheduler = Dispatchers.a;
                        BuildersKt.c(lifecycleCoroutineScopeImplA, MainDispatcherLoader.a, null, new TutorialBottomSheetFragment$handleLiveConfigUpdate$1(tutorialBottomSheetFragment, inEarStatusConfigW, null), 2);
                        return;
                    }
                    InEarDetectionConfig inEarDetectionConfigV = budsConfig instanceof InEarDetectionConfig ? (InEarDetectionConfig) budsConfig : null;
                    if (inEarDetectionConfigV == null) {
                        String strV3 = tutorialBottomSheetFragment.v0();
                        inEarDetectionConfigV = strV3 != null ? tutorialBottomSheetFragment.w0().v(strV3) : null;
                    }
                    Log.d(str3, "Live inEarDetection update: state=" + (inEarDetectionConfigV != null ? Integer.valueOf(inEarDetectionConfigV.b) : null));
                    if (inEarDetectionConfigV != null && inEarDetectionConfigV.b == 0 && (strV0 = tutorialBottomSheetFragment.v0()) != null) {
                        tutorialBottomSheetFragment.w0().D(strV0, 5, 1);
                    }
                    String strV4 = tutorialBottomSheetFragment.v0();
                    if (strV4 != null) {
                        InEarStatusConfig inEarStatusConfigW2 = tutorialBottomSheetFragment.w0().w(strV4);
                        LifecycleOwner lifecycleOwnerA2 = tutorialBottomSheetFragment.A();
                        lifecycleOwnerA2.getClass();
                        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA2 = LifecycleOwnerKt.a(lifecycleOwnerA2);
                        DefaultScheduler defaultScheduler2 = Dispatchers.a;
                        BuildersKt.c(lifecycleCoroutineScopeImplA2, MainDispatcherLoader.a, null, new TutorialBottomSheetFragment$handleLiveConfigUpdate$3$1(tutorialBottomSheetFragment, inEarStatusConfigW2, null), 2);
                    }
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig) {
                commonBluetoothDevice.getClass();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.C0 = (FragmentTutorialBottomSheetBinding) DataBindingUtil.b(layoutInflater, R.layout.fragment_tutorial_bottom_sheet, viewGroup, false, null);
        this.D0 = (GestureTutorialsViewModel) new ViewModelProvider(this).a(Reflection.a(GestureTutorialsViewModel.class));
        String strV0 = v0();
        if (strV0 != null) {
            BudsCore.Companion.a().a().l(strV0, Attributes.S0, 4);
            BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
            BudsConfigListenerClient.b(strV0, this.N0);
        }
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding = this.C0;
        fragmentTutorialBottomSheetBinding.getClass();
        ViewModelLazy viewModelLazy = this.E0;
        fragmentTutorialBottomSheetBinding.z((BudsDetailedInfoViewModel) viewModelLazy.getValue());
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding2 = this.C0;
        fragmentTutorialBottomSheetBinding2.getClass();
        fragmentTutorialBottomSheetBinding2.w(A());
        boolean z = (w().getConfiguration().uiMode & 48) == 32;
        ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
        int iA = BudsAccentColorManager.a(u0(), (String) ((BudsDetailedInfoViewModel) viewModelLazy.getValue()).p1.g, z);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[0]}, new int[]{iA, ColorUtils.f(iA, 31)});
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding3 = this.C0;
        fragmentTutorialBottomSheetBinding3.getClass();
        fragmentTutorialBottomSheetBinding3.z.setBackgroundTintList(colorStateList);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding4 = this.C0;
        fragmentTutorialBottomSheetBinding4.getClass();
        fragmentTutorialBottomSheetBinding4.A.setBackgroundTintList(colorStateList);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding5 = this.C0;
        fragmentTutorialBottomSheetBinding5.getClass();
        fragmentTutorialBottomSheetBinding5.G.setText(w().getString(x0() ? R.string.put_your_both_buds_oboe : R.string.put_your_both_buds));
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding6 = this.C0;
        fragmentTutorialBottomSheetBinding6.getClass();
        fragmentTutorialBottomSheetBinding6.D.setOnClickListener(new e2(16, this));
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding7 = this.C0;
        fragmentTutorialBottomSheetBinding7.getClass();
        fragmentTutorialBottomSheetBinding7.B.setOnClickListener(new View.OnClickListener() { // from class: com.motorola.motobuds.ui.fragment.gesturetutorial.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialBottomSheetFragment tutorialBottomSheetFragment = this.f;
                FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding8 = tutorialBottomSheetFragment.C0;
                fragmentTutorialBottomSheetBinding8.getClass();
                fragmentTutorialBottomSheetBinding8.B.setEnabled(false);
                FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding9 = tutorialBottomSheetFragment.C0;
                fragmentTutorialBottomSheetBinding9.getClass();
                fragmentTutorialBottomSheetBinding9.F.setVisibility(0);
                String strV1 = tutorialBottomSheetFragment.v0();
                if (strV1 != null) {
                    BudsCore.Companion.a().a().l(strV1, Attributes.S0, 5);
                }
                DefaultScheduler defaultScheduler = Dispatchers.a;
                BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new TutorialBottomSheetFragment$onCreateView$4$2(strV1, tutorialBottomSheetFragment, null), 3);
            }
        });
        y0();
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding8 = this.C0;
        fragmentTutorialBottomSheetBinding8.getClass();
        View view = fragmentTutorialBottomSheetBinding8.j;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void N() {
        String strV0;
        String strV1 = v0();
        if (strV1 != null) {
            BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
            BudsConfigListenerClient.g(strV1, this.N0);
        }
        super.N();
        if (!this.I0 && (strV0 = v0()) != null) {
            MotoBudsPreferencesManager motoBudsPreferencesManager = this.H0;
            if (motoBudsPreferencesManager == null) {
                Intrinsics.f("mMotoBudsPreferencesManager");
                throw null;
            }
            motoBudsPreferencesManager.r(strV0);
        }
        this.C0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        y0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void V() {
        Window window;
        int dimensionPixelSize;
        super.V();
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, false);
        }
        Dialog dialog2 = this.s0;
        if (dialog2 == null || (window = dialog2.getWindow()) == null || (dimensionPixelSize = w().getDimensionPixelSize(R.dimen.activity_horizontal_margin)) <= 0) {
            return;
        }
        window.setLayout(b0().getResources().getDisplayMetrics().widthPixels - (dimensionPixelSize * 2), -2);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        String strV0 = v0();
        if (strV0 != null) {
            BudsCore.Companion.a().a().l(strV0, Attributes.K0, 1);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(4));
        return bottomSheetDialog;
    }

    public final String u0() {
        String string;
        Bundle bundle = this.l;
        if (bundle != null && (string = bundle.getString("EXTRA_MODEL_ID")) != null) {
            return string;
        }
        String str = (String) ((BudsDetailedInfoViewModel) this.E0.getValue()).n1.g;
        return str == null ? "" : str;
    }

    public final String v0() {
        Object failure;
        String string;
        Bundle bundle = this.l;
        if (bundle != null && (string = bundle.getString("macAddress")) != null) {
            return string;
        }
        try {
            failure = ((BudsDetailedInfoViewModel) this.E0.getValue()).B().getAddress();
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (String) failure;
    }

    public final DeviceClientImpl w0() {
        DeviceClientImpl deviceClientImpl = this.F0;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mTwsBudsManager");
        throw null;
    }

    public final boolean x0() {
        AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
        return Intrinsics.a(this.K0, this.L0) || AssetManagerUtil.MODEL.Companion.b(u0(), 6, null).c == AssetManagerUtil.ProductType.f;
    }

    public final void y0() {
        String strV0 = v0();
        if (strV0 == null) {
            return;
        }
        InEarDetectionConfig inEarDetectionConfigV = w0().v(strV0);
        Log.d(O0, "refreshInEarState: inEarDetectionConfig state=" + (inEarDetectionConfigV != null ? Integer.valueOf(inEarDetectionConfigV.b) : null));
        if (inEarDetectionConfigV != null && inEarDetectionConfigV.b == 0) {
            w0().D(strV0, 5, 1);
        }
        z0(w0().w(strV0));
    }

    public final void z0(InEarStatusConfig inEarStatusConfig) {
        boolean zF;
        String strU0 = u0();
        if (strU0.length() > 0) {
            BudsFeatureManager budsFeatureManager = this.G0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            zF = budsFeatureManager.f(strU0, BudsFeature.IN_EAR, null);
        } else {
            zF = true;
        }
        if (!zF) {
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding = this.C0;
            fragmentTutorialBottomSheetBinding.getClass();
            fragmentTutorialBottomSheetBinding.B.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding2 = this.C0;
            fragmentTutorialBottomSheetBinding2.getClass();
            fragmentTutorialBottomSheetBinding2.z.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding3 = this.C0;
            fragmentTutorialBottomSheetBinding3.getClass();
            fragmentTutorialBottomSheetBinding3.A.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding4 = this.C0;
            fragmentTutorialBottomSheetBinding4.getClass();
            fragmentTutorialBottomSheetBinding4.G.setVisibility(8);
            return;
        }
        boolean z = inEarStatusConfig != null && inEarStatusConfig.b == 1;
        boolean z2 = inEarStatusConfig != null && inEarStatusConfig.c == 1;
        boolean z3 = z && z2;
        Log.d(O0, "updateInEarUi: left=" + z + ", right=" + z2 + ", both=" + z3);
        if (z3) {
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding5 = this.C0;
            fragmentTutorialBottomSheetBinding5.getClass();
            fragmentTutorialBottomSheetBinding5.B.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding6 = this.C0;
            fragmentTutorialBottomSheetBinding6.getClass();
            fragmentTutorialBottomSheetBinding6.z.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding7 = this.C0;
            fragmentTutorialBottomSheetBinding7.getClass();
            fragmentTutorialBottomSheetBinding7.A.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding8 = this.C0;
            fragmentTutorialBottomSheetBinding8.getClass();
            fragmentTutorialBottomSheetBinding8.G.setVisibility(8);
            return;
        }
        if (z2) {
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding9 = this.C0;
            fragmentTutorialBottomSheetBinding9.getClass();
            fragmentTutorialBottomSheetBinding9.B.setEnabled(false);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding10 = this.C0;
            fragmentTutorialBottomSheetBinding10.getClass();
            fragmentTutorialBottomSheetBinding10.z.setEnabled(false);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding11 = this.C0;
            fragmentTutorialBottomSheetBinding11.getClass();
            fragmentTutorialBottomSheetBinding11.A.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding12 = this.C0;
            fragmentTutorialBottomSheetBinding12.getClass();
            fragmentTutorialBottomSheetBinding12.G.setVisibility(0);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding13 = this.C0;
            fragmentTutorialBottomSheetBinding13.getClass();
            fragmentTutorialBottomSheetBinding13.G.setText(w().getString(x0() ? R.string.put_your_left_bud_oboe : R.string.put_your_left_bud));
            return;
        }
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding14 = this.C0;
        if (z) {
            fragmentTutorialBottomSheetBinding14.getClass();
            fragmentTutorialBottomSheetBinding14.B.setEnabled(false);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding15 = this.C0;
            fragmentTutorialBottomSheetBinding15.getClass();
            fragmentTutorialBottomSheetBinding15.z.setEnabled(true);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding16 = this.C0;
            fragmentTutorialBottomSheetBinding16.getClass();
            fragmentTutorialBottomSheetBinding16.A.setEnabled(false);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding17 = this.C0;
            fragmentTutorialBottomSheetBinding17.getClass();
            fragmentTutorialBottomSheetBinding17.G.setVisibility(0);
            FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding18 = this.C0;
            fragmentTutorialBottomSheetBinding18.getClass();
            fragmentTutorialBottomSheetBinding18.G.setText(w().getString(x0() ? R.string.put_your_right_bud_oboe : R.string.put_your_right_bud));
            return;
        }
        fragmentTutorialBottomSheetBinding14.getClass();
        fragmentTutorialBottomSheetBinding14.B.setEnabled(false);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding19 = this.C0;
        fragmentTutorialBottomSheetBinding19.getClass();
        fragmentTutorialBottomSheetBinding19.z.setEnabled(false);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding20 = this.C0;
        fragmentTutorialBottomSheetBinding20.getClass();
        fragmentTutorialBottomSheetBinding20.A.setEnabled(false);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding21 = this.C0;
        fragmentTutorialBottomSheetBinding21.getClass();
        fragmentTutorialBottomSheetBinding21.G.setVisibility(0);
        FragmentTutorialBottomSheetBinding fragmentTutorialBottomSheetBinding22 = this.C0;
        fragmentTutorialBottomSheetBinding22.getClass();
        fragmentTutorialBottomSheetBinding22.G.setText(w().getString(x0() ? R.string.put_your_both_buds_oboe : R.string.put_your_both_buds));
    }
}
