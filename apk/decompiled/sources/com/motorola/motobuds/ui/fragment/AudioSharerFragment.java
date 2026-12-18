package com.motorola.motobuds.ui.fragment;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioJoinerContentKt;
import com.motorola.motobuds.ui.fragment.AudioSharerContentKt;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.b2;
import defpackage.c2;
import defpackage.d2;
import defpackage.o;
import defpackage.u0;
import defpackage.z1;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/AudioSharerFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseComposeFragment;", "<init>", "()V", "Companion", "", "selectedTabIndex", "", "isSwitchChecked", "showStopSharingDialog", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class AudioSharerFragment extends Hilt_AudioSharerFragment {
    public static final /* synthetic */ int x0 = 0;
    public final ViewModelLazy q0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(AudioShareViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy s0;
    public MotoBudsPreferencesManager t0;
    public AdaptiveAlertDialog u0;
    public AdaptiveAlertDialog v0;
    public AudioSharerFragment$showTutorialDialog$1$1$onPageSelected$2 w0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/AudioSharerFragment$Companion;", "", "", "AUDIO_SHARE_FINISH_BEACON", "B", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        Logger.Companion.a();
    }

    public AudioSharerFragment() {
        final AudioSharerFragment$special$$inlined$viewModels$default$1 audioSharerFragment$special$$inlined$viewModels$default$1 = new AudioSharerFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) audioSharerFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.s0 = new ViewModelLazy(Reflection.a(GestureControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$special$$inlined$viewModels$default$4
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
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(d0(), R.style.Theme_MotoBuds_Compose);
        boolean zX0 = x0();
        ComposeView composeView = new ComposeView(contextThemeWrapper);
        composeView.setContent(new ComposableLambdaImpl(-743352571, new b2(this, zX0, 1, (byte) 0), true));
        return composeView;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        FragmentActivity fragmentActivityE = e();
        if (fragmentActivityE != null && !fragmentActivityE.isChangingConfigurations()) {
            AdaptiveAlertDialog adaptiveAlertDialog = this.u0;
            if (adaptiveAlertDialog != null) {
                adaptiveAlertDialog.a();
            }
            AdaptiveAlertDialog adaptiveAlertDialog2 = this.v0;
            if (adaptiveAlertDialog2 != null) {
                adaptiveAlertDialog2.a();
            }
            AdaptiveAlertDialog adaptiveAlertDialog3 = this.u0;
            if (adaptiveAlertDialog3 != null) {
                adaptiveAlertDialog3.b();
            }
            this.u0 = null;
            AdaptiveAlertDialog adaptiveAlertDialog4 = this.v0;
            if (adaptiveAlertDialog4 != null) {
                adaptiveAlertDialog4.b();
            }
            this.v0 = null;
            v0().n = false;
        }
        AudioShareViewModel audioShareViewModelV0 = v0();
        String str = AudioShareViewModel.z;
        if (audioShareViewModelV0.k.length() > 0) {
            Set set = Utils.a;
            if (Utils.k(audioShareViewModelV0.g, audioShareViewModelV0.k)) {
                Log.d(str, "Device is associated or address is empty. Keeping client bound.");
            } else {
                Log.d(str, "Device not associated. Unbinding AudioShareClient.");
                audioShareViewModelV0.j.i();
            }
        } else {
            Log.d(str, "Device is associated or address is empty. Keeping client bound.");
        }
        this.w0 = null;
        super.N();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        String address = w0().B().getAddress();
        if (address != null) {
            BudsCore.Companion.a().a().m(address, Attributes.T0, "AudioSharer");
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        boolean z = false;
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.audio_share_gesture);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        boolean zX0 = x0();
        if (new PermissionUtils(d0()).a(new String[]{"android.permission.BLUETOOTH_CONNECT"})) {
            Set set = Utils.a;
            Context contextD0 = d0();
            String address = w0().B().getAddress();
            address.getClass();
            if (!Utils.k(contextD0, address)) {
                z = true;
            }
        }
        if (zX0) {
            AudioShareViewModel audioShareViewModelV0 = v0();
            String address2 = w0().B().getAddress();
            address2.getClass();
            audioShareViewModelV0.p(address2, z);
        }
        v0().m.e(A(), new AudioSharerFragmentKt$sam$androidx_lifecycle_Observer$0(new d2(zX0, this)));
    }

    public final void u0(final boolean z, Composer composer, int i) {
        boolean z2;
        ComposerImpl composerImplO = composer.o(8991864);
        int i2 = 4;
        int i3 = (composerImplO.c(z) ? 4 : 2) | i | (composerImplO.k(this) ? 32 : 16);
        if ((i3 & 19) == 18 && composerImplO.r()) {
            composerImplO.v();
            z2 = z;
        } else {
            int i4 = 0;
            Object[] objArr = new Object[0];
            composerImplO.e(1849434622);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            Object obj = objF;
            if (objF == composer$Companion$Empty$1) {
                defpackage.g gVar = new defpackage.g(7);
                composerImplO.C(gVar);
                obj = gVar;
            }
            composerImplO.T(false);
            int i5 = 6;
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.b(objArr, null, (Function0) obj, composerImplO, 6);
            final MutableState mutableStateA = SnapshotStateKt.a(v0().t, composerImplO);
            Object[] objArr2 = new Object[0];
            composerImplO.e(1849434622);
            Object objF2 = composerImplO.f();
            Object obj2 = objF2;
            if (objF2 == composer$Companion$Empty$1) {
                defpackage.g gVar2 = new defpackage.g(i5);
                composerImplO.C(gVar2);
                obj2 = gVar2;
            }
            composerImplO.T(false);
            MutableState mutableState = (MutableState) RememberSaveableKt.b(objArr2, null, (Function0) obj2, composerImplO, 6);
            int i6 = 1;
            if (((Boolean) mutableState.getF()).booleanValue()) {
                composerImplO.e(1588987307);
                composerImplO.e(5004770);
                boolean zI = composerImplO.I(mutableIntState);
                Object objF3 = composerImplO.f();
                Object obj3 = objF3;
                if (zI || objF3 == composer$Companion$Empty$1) {
                    o oVar = new o(5, mutableIntState);
                    composerImplO.C(oVar);
                    obj3 = oVar;
                }
                composerImplO.T(false);
                String strX = x(R.string.stop_sharing);
                strX.getClass();
                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
                String strX2 = x(R.string.stop_sharing_message);
                strX2.getClass();
                builder.b = strX2;
                builder.d = true;
                u0 u0Var = new u0(this, i2, (Function0) obj3);
                builder.g = strX;
                builder.k = u0Var;
                String strX3 = x(R.string.cancel_title);
                strX3.getClass();
                c2 c2Var = new c2(this, i4);
                builder.h = strX3;
                builder.l = c2Var;
                builder.i = false;
                builder.m = new c2(this, i6);
                this.v0 = builder.a();
                mutableState.setValue(Boolean.FALSE);
                composerImplO.T(false);
            } else {
                composerImplO.e(1589170858);
                composerImplO.T(false);
            }
            int iF = mutableIntState.f();
            composerImplO.e(-1224400529);
            boolean z3 = ((((composerImplO.I(mutableStateA) ? 1 : 0) | ((i3 & 14) != 4 ? 0 : 1)) | (composerImplO.I(mutableState) ? 1 : 0)) == true ? 1 : 0) | (composerImplO.I(mutableIntState) ? 1 : 0);
            Object objF4 = composerImplO.f();
            Object obj4 = objF4;
            if (z3 != 0 || objF4 == composer$Companion$Empty$1) {
                z1 z1Var = new z1(z, mutableStateA, mutableState, mutableIntState);
                composerImplO.C(z1Var);
                obj4 = z1Var;
            }
            composerImplO.T(false);
            z2 = z;
            AudioSharerFragmentKt.a(iF, z2, (Function1) obj4, ComposableLambdaKt.b(composerImplO, -1902630435, new Function2() { // from class: a2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    Composer composer2 = (Composer) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    int i7 = AudioSharerFragment.x0;
                    int i8 = 2;
                    if ((iIntValue & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        int i9 = 1;
                        int iF2 = z ? mutableIntState.f() : 1;
                        AudioSharerFragment audioSharerFragment = this;
                        Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                        if (iF2 == 0) {
                            composer2.e(1228225318);
                            boolean zBooleanValue = ((Boolean) mutableStateA.getF()).booleanValue();
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelW0 = audioSharerFragment.w0();
                            AudioShareViewModel audioShareViewModelV0 = audioSharerFragment.v0();
                            composer2.e(5004770);
                            boolean zK = composer2.k(audioSharerFragment);
                            Object objF5 = composer2.f();
                            if (zK || objF5 == composer$Companion$Empty$2) {
                                objF5 = new c(4, audioSharerFragment);
                                composer2.C(objF5);
                            }
                            Function1 function1 = (Function1) objF5;
                            composer2.G();
                            composer2.e(5004770);
                            boolean zK2 = composer2.k(audioSharerFragment);
                            Object objF6 = composer2.f();
                            if (zK2 || objF6 == composer$Companion$Empty$2) {
                                objF6 = new c2(audioSharerFragment, i8);
                                composer2.C(objF6);
                            }
                            composer2.G();
                            AudioSharerContentKt.a(zBooleanValue, budsDetailedInfoViewModelW0, audioShareViewModelV0, function1, (Function0) objF6, composer2, 0);
                            composer2.G();
                        } else if (iF2 != 1) {
                            composer2.e(-578242011);
                            composer2.G();
                        } else {
                            composer2.e(-578900730);
                            Set set = Utils.a;
                            boolean zI2 = Utils.i(audioSharerFragment.d0(), "com.motorola.iotservice", "com.motorola.iotservice.supports_moto_gestures", "Iot Service App");
                            BudsDetailedInfoViewModel budsDetailedInfoViewModelW1 = audioSharerFragment.w0();
                            composer2.e(-1633490746);
                            boolean zK3 = composer2.k(audioSharerFragment) | composer2.c(zI2);
                            Object objF7 = composer2.f();
                            if (zK3 || objF7 == composer$Companion$Empty$2) {
                                objF7 = new r1(i9, audioSharerFragment, zI2);
                                composer2.C(objF7);
                            }
                            composer2.G();
                            AudioJoinerContentKt.a(budsDetailedInfoViewModelW1, (Function0) objF7, composer2, 0);
                            composer2.G();
                        }
                    }
                    return Unit.a;
                }
            }), composerImplO, ((i3 << 3) & 112) | 3072);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new b2(this, z2, i);
        }
    }

    public final AudioShareViewModel v0() {
        return (AudioShareViewModel) this.r0.getValue();
    }

    public final BudsDetailedInfoViewModel w0() {
        return (BudsDetailedInfoViewModel) this.q0.getValue();
    }

    public final boolean x0() {
        PackageManager packageManager;
        List<ResolveInfo> listQueryIntentServices;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.bluetooth.aptxmode", "com.motorola.bluetooth.services.MotoBluetoothService"));
        FragmentActivity fragmentActivityE = e();
        return (fragmentActivityE == null || (packageManager = fragmentActivityE.getPackageManager()) == null || (listQueryIntentServices = packageManager.queryIntentServices(intent, 0)) == null || !(listQueryIntentServices.isEmpty() ^ true)) ? false : true;
    }
}
