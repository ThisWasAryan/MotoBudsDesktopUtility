package com.motorola.motobuds.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.QuantumUtils;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.databinding.DialogGestureSettingsBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.g7;
import defpackage.n7;
import defpackage.o7;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureSettingsDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class GestureSettingsDialog extends Hilt_GestureSettingsDialog {
    public String C0 = "";
    public String D0 = "";
    public String E0 = "";
    public boolean F0;
    public boolean G0;
    public final ViewModelLazy H0;
    public final ViewModelLazy I0;
    public BudsFeatureManager J0;
    public GestureRepositoryImpl K0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/GestureSettingsDialog$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public GestureSettingsDialog() {
        final n7 n7Var = new n7(this, 0);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) n7Var.invoke();
            }
        });
        this.H0 = new ViewModelLazy(Reflection.a(GestureControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$viewModels$default$4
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$viewModels$default$3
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
        this.I0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().i();
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.GestureSettingsDialog$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().j();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        boolean zI;
        layoutInflater.getClass();
        Bundle bundle2 = this.l;
        this.C0 = String.valueOf(bundle2 != null ? bundle2.getString("title") : null);
        if (bundle2 == null || (string = bundle2.getString("subTitle")) == null) {
            string = "";
        }
        this.D0 = string;
        this.E0 = String.valueOf(bundle2 != null ? bundle2.getString("modelId") : null);
        this.F0 = bundle2 != null ? bundle2.getBoolean("isMotoAiSupported", false) : false;
        this.G0 = bundle2 != null ? bundle2.getBoolean("isDeviceCDMAssociated", false) : false;
        LayoutInflater layoutInflaterT = t();
        int i = DialogGestureSettingsBinding.g0;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        DialogGestureSettingsBinding dialogGestureSettingsBinding = (DialogGestureSettingsBinding) ViewDataBinding.m(layoutInflaterT, R.layout.dialog_gesture_settings, null, false, null);
        dialogGestureSettingsBinding.getClass();
        TextView textView = dialogGestureSettingsBinding.c0;
        dialogGestureSettingsBinding.z(u0());
        dialogGestureSettingsBinding.w(A());
        dialogGestureSettingsBinding.d0.setText(this.C0);
        textView.setText(this.D0);
        CharSequence text = textView.getText();
        textView.setVisibility((text == null || StringsKt.B(text)) ? 8 : 0);
        Context contextS = s();
        if (contextS != null) {
            Set set = Utils.a;
            zI = Utils.i(contextS, "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App");
        } else {
            zI = false;
        }
        Context contextS2 = s();
        boolean z = contextS2 != null ? QuantumUtils.c(contextS2).a : false;
        if (this.C == null) {
            String string2 = bundle2 != null ? bundle2.getString("macAddress") : null;
            if (string2 != null) {
                u0().p = string2;
            }
            Integer numValueOf = (bundle2 == null || !bundle2.containsKey("budsUnit")) ? null : Integer.valueOf(bundle2.getInt("budsUnit"));
            Integer numValueOf2 = (bundle2 == null || !bundle2.containsKey("configIndex")) ? null : Integer.valueOf(bundle2.getInt("configIndex"));
            if (numValueOf != null && numValueOf2 != null) {
                u0().s(numValueOf.intValue(), this.E0, Boolean.valueOf(zI));
                GestureControlsViewModel gestureControlsViewModelU0 = u0();
                gestureControlsViewModelU0.s.k(numValueOf);
                gestureControlsViewModelU0.t.k(numValueOf2);
                u0().x(numValueOf.intValue(), numValueOf2.intValue());
            }
        }
        Log.d("GestureSettingsDialog", "isMotoAiSupported : " + this.F0 + " \tisDeviceCDMAssociated  : " + this.G0 + " \t isIotServiceSupported :" + zI);
        u0().t.e(A(), new GestureSettingsDialog$sam$androidx_lifecycle_Observer$0(new o7(new Ref.BooleanRef(), this, zI, z)));
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new GestureSettingsDialog$onCreateView$2(this, dialogGestureSettingsBinding, null), 3);
        dialogGestureSettingsBinding.A.setOnClickListener(new g(3, this));
        dialogGestureSettingsBinding.z.setOnClickListener(new e2(11, this));
        return dialogGestureSettingsBinding.j;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        Dialog dialog = this.s0;
        BottomSheetDialog bottomSheetDialog = dialog instanceof BottomSheetDialog ? (BottomSheetDialog) dialog : null;
        if (bottomSheetDialog != null) {
            Utils.a(bottomSheetDialog, false);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog p0(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.p0(bundle);
        Utils.a(bottomSheetDialog, false);
        bottomSheetDialog.setOnShowListener(new g7(1));
        return bottomSheetDialog;
    }

    public final GestureControlsViewModel u0() {
        return (GestureControlsViewModel) this.H0.getValue();
    }

    public final void v0() {
        FragmentActivity fragmentActivityE = e();
        BudsDetailedInfoActivity budsDetailedInfoActivity = fragmentActivityE instanceof BudsDetailedInfoActivity ? (BudsDetailedInfoActivity) fragmentActivityE : null;
        if (budsDetailedInfoActivity != null) {
            budsDetailedInfoActivity.X();
        }
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new GestureSettingsDialog$handleMotoAIFeatureWithCDMPermission$1(this, null), 3);
    }

    public final void w0() {
        Integer num;
        Log.d("GestureSettingsDialog", "GestureSettingDialog: Updating gesture settings.");
        Bundle bundle = this.l;
        int i = 1;
        boolean z = (bundle != null && bundle.getBoolean("isDualConnectionSelected", false)) || Intrinsics.a(((BudsDetailedInfoViewModel) this.I0.getValue()).e0.d(), Boolean.TRUE);
        Integer num2 = (Integer) u0().t.d();
        if (num2 != null && num2.intValue() == 3) {
            BudsFeatureManager budsFeatureManager = this.J0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            if (budsFeatureManager.f(this.E0, BudsFeature.AI, null)) {
                if (!z || (num = (Integer) u0().o.d()) == null || num.intValue() != 15) {
                    x0();
                    return;
                }
                String str = QuantumUtils.a;
                GestureRepositoryImpl gestureRepositoryImpl = this.K0;
                if (gestureRepositoryImpl == null) {
                    Intrinsics.f("gestureRepository");
                    throw null;
                }
                String strX = x(QuantumUtils.a(gestureRepositoryImpl));
                strX.getClass();
                String strY = y(R.string.title_moto_ai_enable_dialog, strX);
                strY.getClass();
                String strY2 = y(R.string.desc_moto_ai_enable_dialog, strX);
                strY2.getClass();
                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
                builder.b = strY;
                builder.c = strY2;
                builder.d = true;
                String strX2 = x(R.string.continue_text);
                strX2.getClass();
                n7 n7Var = new n7(this, i);
                builder.g = strX2;
                builder.k = n7Var;
                String strX3 = x(R.string.cancel_title);
                strX3.getClass();
                n7 n7Var2 = new n7(this, 2);
                builder.h = strX3;
                builder.l = n7Var2;
                builder.i = false;
                builder.a();
                return;
            }
        }
        Integer num3 = (Integer) u0().s.d();
        Integer num4 = (Integer) u0().t.d();
        Integer num5 = (Integer) u0().o.d();
        if (num3 == null || num4 == null || num5 == null) {
            return;
        }
        u0().y(num3, num4, num5);
        u0().z();
        u0().q(num4, num3, u0().p);
    }

    public final void x0() {
        Integer num = (Integer) u0().o.d();
        if (num != null && num.intValue() == 15) {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new GestureSettingsDialog$registerMotoAiTriggerBroadCast$1(2, null), 2);
        }
        Integer num2 = (Integer) u0().s.d();
        Integer num3 = (Integer) u0().t.d();
        Integer num4 = (Integer) u0().o.d();
        GestureControlsViewModel gestureControlsViewModelU0 = u0();
        gestureControlsViewModelU0.y(num2, num3, num4);
        gestureControlsViewModelU0.z();
        gestureControlsViewModelU0.q(num3, num2, gestureControlsViewModelU0.p);
    }
}
