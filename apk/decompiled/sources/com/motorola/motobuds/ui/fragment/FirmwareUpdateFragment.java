package com.motorola.motobuds.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.firmware.FirmwareUtils;
import com.motorola.buds.core.firmware.FirmwareUtilsKt;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentFirmwareUpdateBinding;
import com.motorola.motobuds.databinding.LayoutFirmwareInstallingBinding;
import com.motorola.motobuds.layouts.MarqueeMaterialButton;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.dialog.AdaptiveDialogManager;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.h9;
import defpackage.l;
import defpackage.m6;
import defpackage.o6;
import defpackage.wa;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FirmwareUpdateFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentFirmwareUpdateBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class FirmwareUpdateFragment extends Hilt_FirmwareUpdateFragment<FragmentFirmwareUpdateBinding> {
    public static final String C0;
    public final ActivityResultLauncher A0;
    public final ActivityResultLauncher B0;
    public final ViewModelLazy r0;
    public final ViewModelLazy s0;
    public final NavArgsLazy t0;
    public Uri u0;
    public boolean v0;
    public MotoBudsPreferencesManager w0;
    public BluetoothUtils x0;
    public final Handler y0;
    public boolean z0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/FirmwareUpdateFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "AUTO_DISMISS_DIALOG_TIMER", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FirmwareUpdateViewModel.FirmwareState.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FirmwareUpdateViewModel.FirmwareState firmwareState = FirmwareUpdateViewModel.FirmwareState.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FirmwareUpdateViewModel.FirmwareState firmwareState2 = FirmwareUpdateViewModel.FirmwareState.f;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FirmwareUpdateViewModel.FirmwareState firmwareState3 = FirmwareUpdateViewModel.FirmwareState.f;
                iArr[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FirmwareUpdateViewModel.FirmwareState firmwareState4 = FirmwareUpdateViewModel.FirmwareState.f;
                iArr[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FirmwareUpdateViewModel.FirmwareState firmwareState5 = FirmwareUpdateViewModel.FirmwareState.f;
                iArr[8] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                iArr2[14] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr2[15] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType2 = BudsActivityViewModel.DialogType.f;
                iArr2[16] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        boolean z = Logger.a;
        C0 = Logger.Companion.a();
    }

    public FirmwareUpdateFragment() {
        final FirmwareUpdateFragment$special$$inlined$viewModels$default$1 firmwareUpdateFragment$special$$inlined$viewModels$default$1 = new FirmwareUpdateFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazyA = LazyKt.a(LazyThreadSafetyMode.g, new Function0<ViewModelStoreOwner>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) firmwareUpdateFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.r0 = new ViewModelLazy(Reflection.a(FirmwareUpdateViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazyA.getValue()).n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$viewModels$default$5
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
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$viewModels$default$4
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
        this.s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().n();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().i();
            }
        }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.b0().j();
            }
        });
        this.t0 = new NavArgsLazy(Reflection.a(FirmwareUpdateFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment$special$$inlined$navArgs$1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FirmwareUpdateFragment firmwareUpdateFragment = this.f;
                Bundle bundle = firmwareUpdateFragment.l;
                if (bundle != null) {
                    return bundle;
                }
                h9.v(firmwareUpdateFragment, " has null arguments", "Fragment ");
                return null;
            }
        });
        this.y0 = new Handler(Looper.getMainLooper());
        final int i = 0;
        this.A0 = a0(new ActivityResultCallback(this) { // from class: j6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // androidx.activity.result.ActivityResultCallback
            public final void c(Object obj) {
                int i2 = i;
                int i3 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i2) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        String str = FirmwareUpdateFragment.C0;
                        if (activityResult.f == -1) {
                            Intent intent = activityResult.g;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                firmwareUpdateFragment.d0().getContentResolver().takePersistableUriPermission(data, 1);
                                ViewDataBinding viewDataBinding = firmwareUpdateFragment.l0;
                                viewDataBinding.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding).A.setVisibility(8);
                                ViewDataBinding viewDataBinding2 = firmwareUpdateFragment.l0;
                                viewDataBinding2.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding2).L.setVisibility(0);
                                firmwareUpdateFragment.u0 = data;
                                firmwareUpdateFragment.b0().invalidateOptionsMenu();
                                firmwareUpdateFragment.v0 = false;
                            }
                        }
                        break;
                    default:
                        String str2 = FirmwareUpdateFragment.C0;
                        if (!((Boolean) obj).booleanValue() && Build.VERSION.SDK_INT >= 33) {
                            AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                            String strX = firmwareUpdateFragment.x(R.string.notification_permission_request);
                            strX.getClass();
                            builder.b = strX;
                            String strX2 = firmwareUpdateFragment.x(R.string.notification_permission_dialog_title);
                            strX2.getClass();
                            builder.c = strX2;
                            String strX3 = firmwareUpdateFragment.x(R.string.permission_settings_button);
                            strX3.getClass();
                            m6 m6Var = new m6(firmwareUpdateFragment, i3);
                            builder.g = strX3;
                            builder.k = m6Var;
                            builder.a();
                            break;
                        }
                        break;
                }
            }
        }, new ActivityResultContracts.StartActivityForResult());
        final int i2 = 1;
        this.B0 = a0(new ActivityResultCallback(this) { // from class: j6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // androidx.activity.result.ActivityResultCallback
            public final void c(Object obj) {
                int i3 = i2;
                int i4 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i3) {
                    case 0:
                        ActivityResult activityResult = (ActivityResult) obj;
                        String str = FirmwareUpdateFragment.C0;
                        if (activityResult.f == -1) {
                            Intent intent = activityResult.g;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                firmwareUpdateFragment.d0().getContentResolver().takePersistableUriPermission(data, 1);
                                ViewDataBinding viewDataBinding = firmwareUpdateFragment.l0;
                                viewDataBinding.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding).A.setVisibility(8);
                                ViewDataBinding viewDataBinding2 = firmwareUpdateFragment.l0;
                                viewDataBinding2.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding2).L.setVisibility(0);
                                firmwareUpdateFragment.u0 = data;
                                firmwareUpdateFragment.b0().invalidateOptionsMenu();
                                firmwareUpdateFragment.v0 = false;
                            }
                        }
                        break;
                    default:
                        String str2 = FirmwareUpdateFragment.C0;
                        if (!((Boolean) obj).booleanValue() && Build.VERSION.SDK_INT >= 33) {
                            AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                            String strX = firmwareUpdateFragment.x(R.string.notification_permission_request);
                            strX.getClass();
                            builder.b = strX;
                            String strX2 = firmwareUpdateFragment.x(R.string.notification_permission_dialog_title);
                            strX2.getClass();
                            builder.c = strX2;
                            String strX3 = firmwareUpdateFragment.x(R.string.permission_settings_button);
                            strX3.getClass();
                            m6 m6Var = new m6(firmwareUpdateFragment, i4);
                            builder.g = strX3;
                            builder.k = m6Var;
                            builder.a();
                            break;
                        }
                        break;
                }
            }
        }, new ActivityResultContracts.RequestPermission());
    }

    public final FirmwareUpdateViewModel A0() {
        return (FirmwareUpdateViewModel) this.r0.getValue();
    }

    public final void B0() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding).B;
        lottieAnimationView.getClass();
        lottieAnimationView.setVisibility(8);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding2).K.j;
        view.getClass();
        view.setVisibility(8);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding3).F.j;
        view2.getClass();
        view2.setVisibility(8);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding4).G.j;
        view3.getClass();
        view3.setVisibility(8);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).D.j;
        view4.getClass();
        view4.setVisibility(8);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding6).E.j;
        view5.getClass();
        view5.setVisibility(8);
    }

    public final void C0(MarqueeMaterialButton marqueeMaterialButton, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        boolean zC = DisplayUtil.c(d0());
        int dimensionPixelSize = zC ? w().getDimensionPixelSize(R.dimen.padding_8dp) : w().getDimensionPixelSize(R.dimen.padding_16dp);
        int dimensionPixelSize2 = w().getDimensionPixelSize(R.dimen.size_0dp);
        if (zC && (layoutParams = marqueeMaterialButton.getLayoutParams()) != null) {
            layoutParams.height = -2;
            marqueeMaterialButton.setLayoutParams(layoutParams);
        }
        ViewDataBinding viewDataBinding = this.l0;
        if (z) {
            viewDataBinding.getClass();
            int paddingLeft = ((FragmentFirmwareUpdateBinding) viewDataBinding).A.getPaddingLeft();
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            marqueeMaterialButton.setPadding(paddingLeft, dimensionPixelSize, ((FragmentFirmwareUpdateBinding) viewDataBinding2).A.getPaddingRight(), dimensionPixelSize);
            return;
        }
        viewDataBinding.getClass();
        int paddingLeft2 = ((FragmentFirmwareUpdateBinding) viewDataBinding).A.getPaddingLeft();
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        marqueeMaterialButton.setPadding(paddingLeft2, dimensionPixelSize2, ((FragmentFirmwareUpdateBinding) viewDataBinding3).A.getPaddingRight(), dimensionPixelSize2);
    }

    public final void D0(String str, String str2) {
        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(d0());
        if (str != null && !StringsKt.B(str)) {
            builder.b = str;
        }
        if (str2 != null && !StringsKt.B(str2)) {
            builder.c = str2;
        }
        String strX = x(R.string.ok);
        strX.getClass();
        m6 m6Var = new m6(this, 1);
        builder.g = strX;
        builder.k = m6Var;
        builder.m = new m6(this, 2);
        builder.i = false;
        this.k0 = builder.a();
    }

    public final void E0(boolean z) {
        ViewDataBinding viewDataBinding = this.l0;
        if (!z) {
            viewDataBinding.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding).C.setVisibility(8);
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding2).N.setVisibility(8);
            return;
        }
        viewDataBinding.getClass();
        MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding).C;
        marqueeMaterialButton.getClass();
        C0(marqueeMaterialButton, false);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding3).A.setVisibility(8);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding4).C.setVisibility(0);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding5).N.setVisibility(0);
    }

    public final void F0() throws IOException {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.w0;
        if (motoBudsPreferencesManager == null) {
            Intrinsics.f("mMotoBudsPreferencesManager");
            throw null;
        }
        String strConcat = y0().a.concat("_progress");
        Log.d(MotoBudsPreferencesManager.d, "setFirmwareUpdateProgress: " + strConcat + " progress: 0");
        SharedPreferences.Editor editorEdit = motoBudsPreferencesManager.f().edit();
        editorEdit.getClass();
        editorEdit.putInt(strConcat, 0);
        editorEdit.apply();
        if (Intrinsics.a(z0().i0.d(), Boolean.FALSE)) {
            s0(BudsActivityViewModel.DialogType.u);
            return;
        }
        Integer num = (Integer) z0().G.d();
        Integer num2 = (Integer) z0().H.d();
        Integer num3 = (Integer) z0().F.d();
        if (num == null || num2 == null || num3 == null || num.intValue() < 50 || num2.intValue() < 50 || num3.intValue() < 50) {
            s0(BudsActivityViewModel.DialogType.t);
            return;
        }
        H0();
        Uri uri = this.u0;
        if (uri == null) {
            FirmwareUpdateViewModel firmwareUpdateViewModelA0 = A0();
            Log.d(FirmwareUpdateViewModel.t, "downloadAndInstallFirmware: ");
            FirmwareDevice firmwareDevice = firmwareUpdateViewModelA0.m;
            if (firmwareDevice != null) {
                firmwareUpdateViewModelA0.g.l(firmwareDevice, null);
                return;
            }
            return;
        }
        Context contextD0 = d0();
        BudsLogger.a("AndroidFirmwareUtils", "copyToFilesInstallFirmware");
        File file = new File(contextD0.getCacheDir(), wa.f(System.currentTimeMillis(), "temp_", ".bin"));
        InputStream inputStreamOpenInputStream = contextD0.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    ByteStreamsKt.a(inputStreamOpenInputStream, fileOutputStream);
                    fileOutputStream.close();
                    inputStreamOpenInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.a(inputStreamOpenInputStream, th3);
                    throw th4;
                }
            }
        }
        String path = file.getPath();
        path.getClass();
        FirmwareUpdateViewModel firmwareUpdateViewModelA1 = A0();
        Log.d(FirmwareUpdateViewModel.t, "downloadAndInstallFirmware: ");
        FirmwareDevice firmwareDevice2 = firmwareUpdateViewModelA1.m;
        if (firmwareDevice2 != null) {
            firmwareUpdateViewModelA1.g.l(firmwareDevice2, path);
        }
    }

    public final void G0() {
        Log.d(C0, "updateDownloadFailedUI: ");
        B0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding).F.j;
        view.getClass();
        view.setVisibility(0);
        String strX = x(R.string.firmware_update);
        strX.getClass();
        String strX2 = x(R.string.fw_try_again_desc);
        strX2.getClass();
        I0(strX, strX2);
        FirmwareUpgradeData firmwareUpgradeData = A0().k;
        if (firmwareUpgradeData != null) {
            double dA = firmwareUpgradeData.b;
            if (dA > 1024.0d) {
                dA = FirmwareUtils.a(dA);
            }
            ViewDataBinding viewDataBinding2 = this.l0;
            viewDataBinding2.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding2).F.z.setText(firmwareUpgradeData.a);
            ViewDataBinding viewDataBinding3 = this.l0;
            viewDataBinding3.getClass();
            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding3).F.A;
            Context contextS = s();
            textView.setText(contextS != null ? contextS.getString(R.string.downloaded_size, Double.valueOf(dA)) : null);
        }
        E0(true);
    }

    public final void H0() {
        Log.d(C0, "updateDownloadingUI: ");
        B0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding).G.j;
        view.getClass();
        view.setVisibility(0);
        u0();
        String str = (String) A0().i.d();
        if (str == null) {
            str = "";
        }
        String strX = x(R.string.installing);
        strX.getClass();
        String strY = y(R.string.fw_current_version, str);
        strY.getClass();
        I0(strX, strY);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding2).C;
        marqueeMaterialButton.getClass();
        marqueeMaterialButton.setVisibility(8);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding3).N;
        marqueeMaterialButton2.getClass();
        marqueeMaterialButton2.setVisibility(8);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding4).A.setEnabled(false);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).A;
        Context contextS = s();
        marqueeMaterialButton3.setText(contextS != null ? contextS.getString(R.string.installing) : null);
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding6).A.setTextColor(ContextCompat.c(d0(), R.color.surfaces_on_surface));
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding7).A.setVisibility(0);
        ViewDataBinding viewDataBinding8 = this.l0;
        viewDataBinding8.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding8).L.setVisibility(8);
        Object objD = A0().o.d();
        FirmwareUpdateViewModel.FirmwareState firmwareState = FirmwareUpdateViewModel.FirmwareState.m;
        ViewDataBinding viewDataBinding9 = this.l0;
        if (objD == firmwareState) {
            viewDataBinding9.getClass();
            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.A;
            Set set = Utils.a;
            textView.setText(Utils.f(100));
            ViewDataBinding viewDataBinding10 = this.l0;
            viewDataBinding10.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding10).G.B.setProgress(100);
        } else {
            viewDataBinding9.getClass();
            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.A;
            Set set2 = Utils.a;
            textView2.setText(Utils.f(0));
            ViewDataBinding viewDataBinding11 = this.l0;
            viewDataBinding11.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding11).G.B.setProgress(0);
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new FirmwareUpdateFragment$updateDownloadingUI$1(this, null), 3);
        }
        FirmwareUpgradeData firmwareUpgradeData = A0().k;
        if (firmwareUpgradeData != null) {
            Map map = firmwareUpgradeData.g;
            double dA = firmwareUpgradeData.b;
            if (dA > 1024.0d) {
                dA = FirmwareUtils.a(dA);
            }
            ViewDataBinding viewDataBinding12 = this.l0;
            viewDataBinding12.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding12).G.C.setText(firmwareUpgradeData.a);
            ViewDataBinding viewDataBinding13 = this.l0;
            viewDataBinding13.getClass();
            TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding13).G.E;
            Context contextS2 = s();
            textView3.setText(contextS2 != null ? contextS2.getString(R.string.downloaded_size, Double.valueOf(dA)) : null);
            ViewDataBinding viewDataBinding14 = this.l0;
            viewDataBinding14.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding14).G.D.setText(Html.fromHtml(firmwareUpgradeData.c, 63));
            Locale locale = Locale.getDefault();
            String strL = e3.l(locale.getLanguage(), "-r", locale.getCountry());
            String str2 = this.F;
            String country = locale.getCountry();
            String language = locale.getLanguage();
            StringBuilder sbT = l.t("current localization ", country, " ", strL, " country ");
            sbT.append(language);
            Log.d(str2, sbT.toString());
            if (map != null && !map.isEmpty()) {
                if (map.containsKey(strL)) {
                    ViewDataBinding viewDataBinding15 = this.l0;
                    viewDataBinding15.getClass();
                    ((FragmentFirmwareUpdateBinding) viewDataBinding15).G.D.setText((String) map.get(strL));
                } else if (map.containsKey(locale.getLanguage())) {
                    ViewDataBinding viewDataBinding16 = this.l0;
                    viewDataBinding16.getClass();
                    ((FragmentFirmwareUpdateBinding) viewDataBinding16).G.D.setText((String) map.get(locale.getLanguage()));
                } else {
                    Set set3 = Utils.a;
                    if (Utils.w()) {
                        ViewDataBinding viewDataBinding17 = this.l0;
                        viewDataBinding17.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding17).G.D.setText((String) map.get("zh-rCN"));
                    }
                }
            }
        }
        E0(false);
    }

    public final void I0(String str, String str2) {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding).I.setText(str);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding2).J.setText(str2);
    }

    public final void J0() {
        Log.d(C0, "updateInitialUI: ");
        B0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding).K.j;
        view.getClass();
        view.setVisibility(0);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding2).K.A;
        textView.getClass();
        textView.setVisibility(0);
        String strX = x(R.string.version_up_to_date);
        strX.getClass();
        String strX2 = x(R.string.fw_auto_continue);
        strX2.getClass();
        I0(strX, strX2);
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding3).A;
        Context contextS = s();
        marqueeMaterialButton.setText(contextS != null ? contextS.getString(R.string.check_for_updates) : null);
        x0();
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding4).C;
        marqueeMaterialButton2.getClass();
        marqueeMaterialButton2.setVisibility(8);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).N;
        marqueeMaterialButton3.getClass();
        marqueeMaterialButton3.setVisibility(8);
        E0(false);
        if (z0().R0) {
            A0().p(false, false);
            K0();
        }
    }

    public final void K0() {
        Log.d(C0, "updateLatestFirmwareFoundUI: ");
        B0();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding).D.j;
        view.getClass();
        view.setVisibility(0);
        String str = (String) A0().i.d();
        if (str == null) {
            str = "";
        }
        String strX = x(R.string.fw_new_available);
        strX.getClass();
        String strY = y(R.string.fw_current_version, str);
        strY.getClass();
        I0(strX, strY);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding2).A;
        Context contextS = s();
        marqueeMaterialButton.setText(contextS != null ? contextS.getString(R.string.download_and_install) : null);
        x0();
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding3).A;
        Boolean bool = (Boolean) z0().t0.d();
        marqueeMaterialButton2.setEnabled(bool != null ? bool.booleanValue() : false);
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding4).C;
        marqueeMaterialButton3.getClass();
        marqueeMaterialButton3.setVisibility(8);
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).N;
        marqueeMaterialButton4.getClass();
        marqueeMaterialButton4.setVisibility(8);
        FirmwareUpgradeData firmwareUpgradeData = A0().k;
        if (firmwareUpgradeData != null) {
            Map map = firmwareUpgradeData.g;
            double dA = firmwareUpgradeData.b;
            if (dA > 1024.0d) {
                dA = FirmwareUtils.a(dA);
            }
            ViewDataBinding viewDataBinding6 = this.l0;
            viewDataBinding6.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding6).D.A.setText(firmwareUpgradeData.a);
            ViewDataBinding viewDataBinding7 = this.l0;
            viewDataBinding7.getClass();
            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding7).D.C;
            Context contextS2 = s();
            textView.setText(contextS2 != null ? contextS2.getString(R.string.downloaded_size, Double.valueOf(dA)) : null);
            ViewDataBinding viewDataBinding8 = this.l0;
            viewDataBinding8.getClass();
            ((FragmentFirmwareUpdateBinding) viewDataBinding8).D.B.setText(Html.fromHtml(firmwareUpgradeData.c, 63));
            Locale locale = Locale.getDefault();
            String strL = e3.l(locale.getLanguage(), "-r", locale.getCountry());
            String str2 = this.F;
            String country = locale.getCountry();
            String language = locale.getLanguage();
            StringBuilder sbT = l.t("current localization ", country, " ", strL, " country ");
            sbT.append(language);
            Log.d(str2, sbT.toString());
            if (map != null && !map.isEmpty()) {
                if (map.containsKey(strL)) {
                    ViewDataBinding viewDataBinding9 = this.l0;
                    viewDataBinding9.getClass();
                    ((FragmentFirmwareUpdateBinding) viewDataBinding9).D.B.setText((String) map.get(strL));
                } else if (map.containsKey(locale.getLanguage())) {
                    ViewDataBinding viewDataBinding10 = this.l0;
                    viewDataBinding10.getClass();
                    ((FragmentFirmwareUpdateBinding) viewDataBinding10).D.B.setText((String) map.get(locale.getLanguage()));
                } else {
                    Set set = Utils.a;
                    if (Utils.w()) {
                        ViewDataBinding viewDataBinding11 = this.l0;
                        viewDataBinding11.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding11).D.B.setText((String) map.get("zh-rCN"));
                    }
                }
            }
        }
        E0(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_firmware_update, viewGroup, false, null);
        o0().j.i("");
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        budsActivityViewModelO0.x.i(Integer.valueOf(R.drawable.ic_system_update));
        o0().y.i(Boolean.TRUE);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding).z(A0());
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding2).w(A());
        FirmwareUpdateViewModel firmwareUpdateViewModelA0 = A0();
        BluetoothUtils bluetoothUtils = this.x0;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        firmwareUpdateViewModelA0.l = bluetoothUtils.b(y0().a);
        z0().T(y0().a);
        if (Intrinsics.a(b0().getIntent().getAction(), "action_launch_from_notification")) {
            z0().A();
        }
        final int i2 = 3;
        z0().I.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i3 = i2;
                int i4 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i3) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding3 = firmwareUpdateFragment.l0;
                            viewDataBinding3.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding3).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding4 = firmwareUpdateFragment.l0;
                                viewDataBinding4.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding4).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i4), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding5 = firmwareUpdateFragment.l0;
                            viewDataBinding5.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding6 = firmwareUpdateFragment.l0;
                            viewDataBinding6.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding6).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding7).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding8).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding10).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                                viewDataBinding11.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding11).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding12).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                                viewDataBinding13.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding13).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding14).A.setEnabled(false);
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding15).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding18).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding19).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i3 = 5;
        A0().o.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i4 = i3;
                int i5 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding3 = firmwareUpdateFragment.l0;
                            viewDataBinding3.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding3).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding4 = firmwareUpdateFragment.l0;
                                viewDataBinding4.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding4).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i5), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding5 = firmwareUpdateFragment.l0;
                            viewDataBinding5.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding6 = firmwareUpdateFragment.l0;
                            viewDataBinding6.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding6).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding7).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding8).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding10).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                                viewDataBinding11.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding11).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding12).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                                viewDataBinding13.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding13).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding14).A.setEnabled(false);
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding15).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding18).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding19).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i4 = 6;
        A0().i.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i5 = i4;
                int i6 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding3 = firmwareUpdateFragment.l0;
                            viewDataBinding3.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding3).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding4 = firmwareUpdateFragment.l0;
                                viewDataBinding4.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding4).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i6), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding5 = firmwareUpdateFragment.l0;
                            viewDataBinding5.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding5).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding6 = firmwareUpdateFragment.l0;
                            viewDataBinding6.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding6).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding7).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding8).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding10).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                                viewDataBinding11.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding11).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding12).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                                viewDataBinding13.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding13).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                                viewDataBinding14.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding14).A.setEnabled(false);
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding15).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding18).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding19).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        final int i5 = 1;
        ((FragmentFirmwareUpdateBinding) viewDataBinding3).A.setOnClickListener(new View.OnClickListener(this) { // from class: k6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                int i6 = i5;
                int i7 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i6) {
                    case 0:
                        String str = FirmwareUpdateFragment.C0;
                        FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                        String str2 = FirmwareUpdateViewModel.t;
                        firmwareUpdateViewModelA1.p(true, true);
                        break;
                    case 1:
                        String str3 = FirmwareUpdateFragment.C0;
                        if (view instanceof MaterialButton) {
                            if (!Logger.a) {
                                Json json = FirmwareUtils.a;
                                if (FirmwareUtilsKt.a) {
                                    Set set = Utils.a;
                                    if (!Utils.w()) {
                                        firmwareUpdateFragment.y0.post(new n6(firmwareUpdateFragment, i7));
                                    }
                                }
                            }
                            MaterialButton materialButton = (MaterialButton) view;
                            if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.check_for_updates))) {
                                FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                                String str4 = FirmwareUpdateViewModel.t;
                                firmwareUpdateViewModelA2.p(true, true);
                            } else if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.download_and_install))) {
                                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(firmwareUpdateFragment.d0(), "android.permission.POST_NOTIFICATIONS") != 0) {
                                    firmwareUpdateFragment.B0.a("android.permission.POST_NOTIFICATIONS");
                                } else {
                                    firmwareUpdateFragment.F0();
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        String str5 = FirmwareUpdateFragment.C0;
                        firmwareUpdateFragment.F0();
                        break;
                    default:
                        String str6 = FirmwareUpdateFragment.C0;
                        BundleKt.a(new Pair("macAddress", firmwareUpdateFragment.y0().a));
                        FragmentKt.a(firmwareUpdateFragment).f(R.id.fragment_buds_details, false);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding4 = this.l0;
        viewDataBinding4.getClass();
        final int i6 = 2;
        ((FragmentFirmwareUpdateBinding) viewDataBinding4).L.setOnClickListener(new View.OnClickListener(this) { // from class: k6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                int i7 = i6;
                int i8 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        String str = FirmwareUpdateFragment.C0;
                        FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                        String str2 = FirmwareUpdateViewModel.t;
                        firmwareUpdateViewModelA1.p(true, true);
                        break;
                    case 1:
                        String str3 = FirmwareUpdateFragment.C0;
                        if (view instanceof MaterialButton) {
                            if (!Logger.a) {
                                Json json = FirmwareUtils.a;
                                if (FirmwareUtilsKt.a) {
                                    Set set = Utils.a;
                                    if (!Utils.w()) {
                                        firmwareUpdateFragment.y0.post(new n6(firmwareUpdateFragment, i8));
                                    }
                                }
                            }
                            MaterialButton materialButton = (MaterialButton) view;
                            if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.check_for_updates))) {
                                FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                                String str4 = FirmwareUpdateViewModel.t;
                                firmwareUpdateViewModelA2.p(true, true);
                            } else if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.download_and_install))) {
                                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(firmwareUpdateFragment.d0(), "android.permission.POST_NOTIFICATIONS") != 0) {
                                    firmwareUpdateFragment.B0.a("android.permission.POST_NOTIFICATIONS");
                                } else {
                                    firmwareUpdateFragment.F0();
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        String str5 = FirmwareUpdateFragment.C0;
                        firmwareUpdateFragment.F0();
                        break;
                    default:
                        String str6 = FirmwareUpdateFragment.C0;
                        BundleKt.a(new Pair("macAddress", firmwareUpdateFragment.y0().a));
                        FragmentKt.a(firmwareUpdateFragment).f(R.id.fragment_buds_details, false);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding5 = this.l0;
        viewDataBinding5.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding5).C.setOnClickListener(new View.OnClickListener(this) { // from class: k6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                int i7 = i2;
                int i8 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        String str = FirmwareUpdateFragment.C0;
                        FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                        String str2 = FirmwareUpdateViewModel.t;
                        firmwareUpdateViewModelA1.p(true, true);
                        break;
                    case 1:
                        String str3 = FirmwareUpdateFragment.C0;
                        if (view instanceof MaterialButton) {
                            if (!Logger.a) {
                                Json json = FirmwareUtils.a;
                                if (FirmwareUtilsKt.a) {
                                    Set set = Utils.a;
                                    if (!Utils.w()) {
                                        firmwareUpdateFragment.y0.post(new n6(firmwareUpdateFragment, i8));
                                    }
                                }
                            }
                            MaterialButton materialButton = (MaterialButton) view;
                            if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.check_for_updates))) {
                                FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                                String str4 = FirmwareUpdateViewModel.t;
                                firmwareUpdateViewModelA2.p(true, true);
                            } else if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.download_and_install))) {
                                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(firmwareUpdateFragment.d0(), "android.permission.POST_NOTIFICATIONS") != 0) {
                                    firmwareUpdateFragment.B0.a("android.permission.POST_NOTIFICATIONS");
                                } else {
                                    firmwareUpdateFragment.F0();
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        String str5 = FirmwareUpdateFragment.C0;
                        firmwareUpdateFragment.F0();
                        break;
                    default:
                        String str6 = FirmwareUpdateFragment.C0;
                        BundleKt.a(new Pair("macAddress", firmwareUpdateFragment.y0().a));
                        FragmentKt.a(firmwareUpdateFragment).f(R.id.fragment_buds_details, false);
                        break;
                }
            }
        });
        ViewDataBinding viewDataBinding6 = this.l0;
        viewDataBinding6.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding6).N.setOnClickListener(new View.OnClickListener(this) { // from class: k6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                int i7 = i;
                int i8 = 0;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        String str = FirmwareUpdateFragment.C0;
                        FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                        String str2 = FirmwareUpdateViewModel.t;
                        firmwareUpdateViewModelA1.p(true, true);
                        break;
                    case 1:
                        String str3 = FirmwareUpdateFragment.C0;
                        if (view instanceof MaterialButton) {
                            if (!Logger.a) {
                                Json json = FirmwareUtils.a;
                                if (FirmwareUtilsKt.a) {
                                    Set set = Utils.a;
                                    if (!Utils.w()) {
                                        firmwareUpdateFragment.y0.post(new n6(firmwareUpdateFragment, i8));
                                    }
                                }
                            }
                            MaterialButton materialButton = (MaterialButton) view;
                            if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.check_for_updates))) {
                                FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                                String str4 = FirmwareUpdateViewModel.t;
                                firmwareUpdateViewModelA2.p(true, true);
                            } else if (Intrinsics.a(materialButton.getText(), firmwareUpdateFragment.d0().getString(R.string.download_and_install))) {
                                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(firmwareUpdateFragment.d0(), "android.permission.POST_NOTIFICATIONS") != 0) {
                                    firmwareUpdateFragment.B0.a("android.permission.POST_NOTIFICATIONS");
                                } else {
                                    firmwareUpdateFragment.F0();
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        String str5 = FirmwareUpdateFragment.C0;
                        firmwareUpdateFragment.F0();
                        break;
                    default:
                        String str6 = FirmwareUpdateFragment.C0;
                        BundleKt.a(new Pair("macAddress", firmwareUpdateFragment.y0().a));
                        FragmentKt.a(firmwareUpdateFragment).f(R.id.fragment_buds_details, false);
                        break;
                }
            }
        });
        z0().t0.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i7 = i;
                int i8 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding7).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding8).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i8), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding10).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding11).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding12).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding13).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                            viewDataBinding14.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding14).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding15).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding18).A.setEnabled(false);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding19).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding110 = firmwareUpdateFragment.l0;
                                viewDataBinding110.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding110).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding111 = firmwareUpdateFragment.l0;
                                viewDataBinding111.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding111).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding112 = firmwareUpdateFragment.l0;
                                viewDataBinding112.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding112).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding113 = firmwareUpdateFragment.l0;
                                viewDataBinding113.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding113).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        z0().i0.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i7 = i5;
                int i8 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding7).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding8).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i8), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding10).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding11).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding12).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding13).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                            viewDataBinding14.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding14).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding15).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding18).A.setEnabled(false);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding19).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding110 = firmwareUpdateFragment.l0;
                                viewDataBinding110.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding110).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding111 = firmwareUpdateFragment.l0;
                                viewDataBinding111.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding111).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding112 = firmwareUpdateFragment.l0;
                                viewDataBinding112.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding112).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding113 = firmwareUpdateFragment.l0;
                                viewDataBinding113.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding113).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        A0().p.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i7 = i6;
                int i8 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i7) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding7).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding8).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i8), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding10).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding11).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding12).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding13).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                            viewDataBinding14.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding14).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding15).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding18).A.setEnabled(false);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding19).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding110 = firmwareUpdateFragment.l0;
                                viewDataBinding110.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding110).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding111 = firmwareUpdateFragment.l0;
                                viewDataBinding111.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding111).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding112 = firmwareUpdateFragment.l0;
                                viewDataBinding112.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding112).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding113 = firmwareUpdateFragment.l0;
                                viewDataBinding113.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding113).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        final int i7 = 4;
        z0().g0.e(A(), new FirmwareUpdateFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: l6
            public final /* synthetic */ FirmwareUpdateFragment g;

            {
                this.g = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                String str;
                int i8 = i7;
                int i9 = 1;
                Unit unit = Unit.a;
                FirmwareUpdateFragment firmwareUpdateFragment = this.g;
                switch (i8) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                            firmwareUpdateFragment.G0();
                        } else {
                            ViewDataBinding viewDataBinding7 = firmwareUpdateFragment.l0;
                            viewDataBinding7.getClass();
                            View view = ((FragmentFirmwareUpdateBinding) viewDataBinding7).D.j;
                            view.getClass();
                            if (view.getVisibility() == 0) {
                                ViewDataBinding viewDataBinding8 = firmwareUpdateFragment.l0;
                                viewDataBinding8.getClass();
                                MarqueeMaterialButton marqueeMaterialButton = ((FragmentFirmwareUpdateBinding) viewDataBinding8).A;
                                bool.getClass();
                                marqueeMaterialButton.setEnabled(bool.booleanValue());
                            }
                            if (firmwareUpdateFragment.A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m) {
                                if (bool.booleanValue() && firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = false;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, i9), 3000L);
                                } else if (!bool.booleanValue() && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 2), 60000L);
                                }
                            }
                        }
                        break;
                    case 1:
                        Boolean bool2 = (Boolean) obj;
                        String str3 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().q && !bool2.booleanValue()) {
                            firmwareUpdateFragment.A0().r(FirmwareController.InstallError.INTERRUPT_CASE);
                            firmwareUpdateFragment.G0();
                        }
                        break;
                    case 2:
                        Integer num = (Integer) obj;
                        String str4 = FirmwareUpdateFragment.C0;
                        num.getClass();
                        int iIntValue = num.intValue();
                        if (firmwareUpdateFragment.A0().q || iIntValue == 100) {
                            ViewDataBinding viewDataBinding9 = firmwareUpdateFragment.l0;
                            viewDataBinding9.getClass();
                            View view2 = ((FragmentFirmwareUpdateBinding) viewDataBinding9).G.j;
                            view2.getClass();
                            if (view2.getVisibility() != 0) {
                                firmwareUpdateFragment.H0();
                            }
                            ViewDataBinding viewDataBinding10 = firmwareUpdateFragment.l0;
                            viewDataBinding10.getClass();
                            TextView textView = ((FragmentFirmwareUpdateBinding) viewDataBinding10).G.A;
                            Set set = Utils.a;
                            textView.setText(Utils.f(num));
                            ViewDataBinding viewDataBinding11 = firmwareUpdateFragment.l0;
                            viewDataBinding11.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding11).G.B.setVisibility(0);
                            if (iIntValue > 0) {
                                ViewDataBinding viewDataBinding12 = firmwareUpdateFragment.l0;
                                viewDataBinding12.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding12).G.B.setIndeterminate(false);
                            }
                            ViewDataBinding viewDataBinding13 = firmwareUpdateFragment.l0;
                            viewDataBinding13.getClass();
                            ((FragmentFirmwareUpdateBinding) viewDataBinding13).G.B.setProgress(iIntValue);
                        }
                        break;
                    case 3:
                        String str5 = FirmwareUpdateFragment.C0;
                        if (((Boolean) obj).booleanValue()) {
                            FirmwareUpdateViewModel firmwareUpdateViewModelA1 = firmwareUpdateFragment.A0();
                            FirmwareDevice firmwareDevice = firmwareUpdateFragment.z0().S0;
                            FirmwareController firmwareController = firmwareUpdateViewModelA1.g;
                            firmwareUpdateViewModelA1.m = firmwareDevice;
                            if (firmwareDevice != null) {
                                CommonBluetoothDevice commonBluetoothDevice = firmwareDevice.a;
                                firmwareController.getClass();
                                LinkedHashSet linkedHashSet = firmwareController.r;
                                String str6 = commonBluetoothDevice.a;
                                firmwareUpdateViewModelA1.q = linkedHashSet.contains(str6);
                                firmwareUpdateViewModelA1.k = (FirmwareUpgradeData) firmwareController.p.get(str6);
                                FirmwareController.OTAFirmwareState oTAFirmwareStateI = firmwareController.i(str6);
                                Log.d(FirmwareUpdateViewModel.t, "setFirmwareDevice: current KMP state: " + oTAFirmwareStateI);
                                if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.o) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.n);
                                } else if (oTAFirmwareStateI == FirmwareController.OTAFirmwareState.l) {
                                    firmwareUpdateViewModelA1.t(FirmwareUpdateViewModel.FirmwareState.l);
                                }
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA2 = firmwareUpdateFragment.A0();
                            firmwareUpdateViewModelA2.t(FirmwareUpdateViewModel.FirmwareState.f);
                            if (firmwareUpdateViewModelA2.m != null) {
                                firmwareUpdateViewModelA2.g.d(firmwareUpdateViewModelA2.s);
                                e3.A("addCallbacks: isFirmwareInstalling ", FirmwareUpdateViewModel.t, firmwareUpdateViewModelA2.q);
                            }
                            if (firmwareUpdateFragment.A0().q) {
                                firmwareUpdateFragment.H0();
                            } else {
                                firmwareUpdateFragment.J0();
                            }
                            FirmwareUpdateViewModel firmwareUpdateViewModelA3 = firmwareUpdateFragment.A0();
                            Context applicationContext = firmwareUpdateFragment.d0().getApplicationContext();
                            applicationContext.getClass();
                            firmwareUpdateViewModelA3.q(applicationContext);
                        }
                        break;
                    case 4:
                        String str7 = (String) obj;
                        String str8 = FirmwareUpdateFragment.C0;
                        if (firmwareUpdateFragment.A0().o.d() != FirmwareUpdateViewModel.FirmwareState.m) {
                            ViewDataBinding viewDataBinding14 = firmwareUpdateFragment.l0;
                            viewDataBinding14.getClass();
                            TextView textView2 = ((FragmentFirmwareUpdateBinding) viewDataBinding14).K.z;
                            Context contextS = firmwareUpdateFragment.s();
                            textView2.setText(contextS != null ? contextS.getString(R.string.current_version_content, str7) : null);
                        }
                        break;
                    case 5:
                        FirmwareUpdateViewModel.FirmwareState firmwareState = (FirmwareUpdateViewModel.FirmwareState) obj;
                        String str9 = FirmwareUpdateFragment.C0;
                        Log.d(str9, "newState: " + firmwareState);
                        switch (firmwareState == null ? -1 : FirmwareUpdateFragment.WhenMappings.a[firmwareState.ordinal()]) {
                            case 1:
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding15 = firmwareUpdateFragment.l0;
                                viewDataBinding15.getClass();
                                LottieAnimationView lottieAnimationView = ((FragmentFirmwareUpdateBinding) viewDataBinding15).B;
                                lottieAnimationView.getClass();
                                lottieAnimationView.setVisibility(0);
                                String strX = firmwareUpdateFragment.x(R.string.fw_checking);
                                strX.getClass();
                                String strX2 = firmwareUpdateFragment.x(R.string.fw_wait_moment);
                                strX2.getClass();
                                firmwareUpdateFragment.I0(strX, strX2);
                                ViewDataBinding viewDataBinding16 = firmwareUpdateFragment.l0;
                                viewDataBinding16.getClass();
                                MarqueeMaterialButton marqueeMaterialButton2 = ((FragmentFirmwareUpdateBinding) viewDataBinding16).C;
                                marqueeMaterialButton2.getClass();
                                marqueeMaterialButton2.setVisibility(8);
                                ViewDataBinding viewDataBinding17 = firmwareUpdateFragment.l0;
                                viewDataBinding17.getClass();
                                MarqueeMaterialButton marqueeMaterialButton3 = ((FragmentFirmwareUpdateBinding) viewDataBinding17).N;
                                marqueeMaterialButton3.getClass();
                                marqueeMaterialButton3.setVisibility(8);
                                ViewDataBinding viewDataBinding18 = firmwareUpdateFragment.l0;
                                viewDataBinding18.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding18).A.setEnabled(false);
                                ViewDataBinding viewDataBinding19 = firmwareUpdateFragment.l0;
                                viewDataBinding19.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding19).A.setTextColor(ContextCompat.c(firmwareUpdateFragment.d0(), R.color.surfaces_on_surface));
                                ViewDataBinding viewDataBinding110 = firmwareUpdateFragment.l0;
                                viewDataBinding110.getClass();
                                MarqueeMaterialButton marqueeMaterialButton4 = ((FragmentFirmwareUpdateBinding) viewDataBinding110).A;
                                Context contextS2 = firmwareUpdateFragment.s();
                                marqueeMaterialButton4.setText(contextS2 != null ? contextS2.getString(R.string.checking_for_updates) : null);
                                ViewDataBinding viewDataBinding111 = firmwareUpdateFragment.l0;
                                viewDataBinding111.getClass();
                                MarqueeMaterialButton marqueeMaterialButton5 = ((FragmentFirmwareUpdateBinding) viewDataBinding111).A;
                                marqueeMaterialButton5.getClass();
                                marqueeMaterialButton5.setVisibility(0);
                                firmwareUpdateFragment.E0(false);
                                break;
                            case 2:
                                firmwareUpdateFragment.J0();
                                break;
                            case 3:
                                firmwareUpdateFragment.K0();
                                break;
                            case 4:
                                Log.d(str9, "updateVersionUpToDateUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding112 = firmwareUpdateFragment.l0;
                                viewDataBinding112.getClass();
                                View view3 = ((FragmentFirmwareUpdateBinding) viewDataBinding112).K.j;
                                view3.getClass();
                                view3.setVisibility(0);
                                ViewDataBinding viewDataBinding113 = firmwareUpdateFragment.l0;
                                viewDataBinding113.getClass();
                                TextView textView3 = ((FragmentFirmwareUpdateBinding) viewDataBinding113).K.A;
                                textView3.getClass();
                                textView3.setVisibility(0);
                                String strX3 = firmwareUpdateFragment.x(R.string.version_up_to_date);
                                strX3.getClass();
                                String strX4 = firmwareUpdateFragment.x(R.string.fw_auto_continue);
                                strX4.getClass();
                                firmwareUpdateFragment.I0(strX3, strX4);
                                ViewDataBinding viewDataBinding20 = firmwareUpdateFragment.l0;
                                viewDataBinding20.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding20).A.setVisibility(8);
                                ViewDataBinding viewDataBinding21 = firmwareUpdateFragment.l0;
                                viewDataBinding21.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding21).N.setVisibility(8);
                                ViewDataBinding viewDataBinding22 = firmwareUpdateFragment.l0;
                                viewDataBinding22.getClass();
                                MarqueeMaterialButton marqueeMaterialButton6 = ((FragmentFirmwareUpdateBinding) viewDataBinding22).C;
                                marqueeMaterialButton6.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton6, true);
                                ViewDataBinding viewDataBinding23 = firmwareUpdateFragment.l0;
                                viewDataBinding23.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding23).C.setVisibility(0);
                                ViewDataBinding viewDataBinding24 = firmwareUpdateFragment.l0;
                                viewDataBinding24.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding24).C.setEnabled(true);
                                ViewDataBinding viewDataBinding25 = firmwareUpdateFragment.l0;
                                viewDataBinding25.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding25).C.setText(firmwareUpdateFragment.x(R.string.done));
                                break;
                            case 5:
                                Log.d(str9, "postUpdateSuccessUI: ");
                                firmwareUpdateFragment.B0();
                                ViewDataBinding viewDataBinding26 = firmwareUpdateFragment.l0;
                                viewDataBinding26.getClass();
                                View view4 = ((FragmentFirmwareUpdateBinding) viewDataBinding26).K.j;
                                view4.getClass();
                                view4.setVisibility(0);
                                ViewDataBinding viewDataBinding27 = firmwareUpdateFragment.l0;
                                viewDataBinding27.getClass();
                                TextView textView4 = ((FragmentFirmwareUpdateBinding) viewDataBinding27).K.A;
                                textView4.getClass();
                                textView4.setVisibility(8);
                                FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateFragment.A0().k;
                                if ((firmwareUpgradeData == null || (str = firmwareUpgradeData.a) == null) && (str = (String) firmwareUpdateFragment.z0().r0.d()) == null && (str = (String) firmwareUpdateFragment.A0().i.d()) == null) {
                                    str = "";
                                }
                                String strX5 = firmwareUpdateFragment.x(R.string.fw_update_complete);
                                strX5.getClass();
                                String strY = firmwareUpdateFragment.y(R.string.fw_current_version, str);
                                strY.getClass();
                                firmwareUpdateFragment.I0(strX5, strY);
                                if (str.length() > 0) {
                                    ViewDataBinding viewDataBinding28 = firmwareUpdateFragment.l0;
                                    viewDataBinding28.getClass();
                                    ((FragmentFirmwareUpdateBinding) viewDataBinding28).K.z.setText(str);
                                }
                                ViewDataBinding viewDataBinding29 = firmwareUpdateFragment.l0;
                                viewDataBinding29.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding29).A.setVisibility(8);
                                ViewDataBinding viewDataBinding30 = firmwareUpdateFragment.l0;
                                viewDataBinding30.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding30).L.setVisibility(8);
                                ViewDataBinding viewDataBinding31 = firmwareUpdateFragment.l0;
                                viewDataBinding31.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding31).N.setVisibility(8);
                                ViewDataBinding viewDataBinding32 = firmwareUpdateFragment.l0;
                                viewDataBinding32.getClass();
                                MarqueeMaterialButton marqueeMaterialButton7 = ((FragmentFirmwareUpdateBinding) viewDataBinding32).C;
                                marqueeMaterialButton7.getClass();
                                firmwareUpdateFragment.C0(marqueeMaterialButton7, true);
                                ViewDataBinding viewDataBinding33 = firmwareUpdateFragment.l0;
                                viewDataBinding33.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding33).C.setVisibility(0);
                                ViewDataBinding viewDataBinding34 = firmwareUpdateFragment.l0;
                                viewDataBinding34.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding34).C.setEnabled(false);
                                ViewDataBinding viewDataBinding35 = firmwareUpdateFragment.l0;
                                viewDataBinding35.getClass();
                                ((FragmentFirmwareUpdateBinding) viewDataBinding35).C.setText(firmwareUpdateFragment.x(R.string.done));
                                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(firmwareUpdateFragment.d0());
                                u4 u4Var = new u4(13);
                                builder.e = Integer.valueOf(R.layout.dialog_reboot_bud);
                                builder.f = u4Var;
                                builder.i = false;
                                builder.a();
                                if (Intrinsics.a(firmwareUpdateFragment.z0().t0.d(), Boolean.FALSE) && !firmwareUpdateFragment.z0) {
                                    firmwareUpdateFragment.z0 = true;
                                    new Handler(Looper.getMainLooper()).postDelayed(new n6(firmwareUpdateFragment, 3), 60000L);
                                }
                                FirmwareUpdateViewModel firmwareUpdateViewModelA4 = firmwareUpdateFragment.A0();
                                Context applicationContext2 = firmwareUpdateFragment.d0().getApplicationContext();
                                applicationContext2.getClass();
                                firmwareUpdateViewModelA4.s(applicationContext2);
                                firmwareUpdateFragment.z0().S0 = null;
                                BudsDetailedInfoViewModel budsDetailedInfoViewModelZ0 = firmwareUpdateFragment.z0();
                                budsDetailedInfoViewModelZ0.r0.i(null);
                                budsDetailedInfoViewModelZ0.R0 = false;
                                firmwareUpdateFragment.z0().d1 = null;
                                break;
                            case 6:
                                firmwareUpdateFragment.G0();
                                break;
                        }
                        break;
                    default:
                        String str10 = (String) obj;
                        String str11 = FirmwareUpdateFragment.C0;
                        Context contextS3 = firmwareUpdateFragment.s();
                        String string = contextS3 != null ? contextS3.getString(R.string.current_version_content, str10) : null;
                        ViewDataBinding viewDataBinding36 = firmwareUpdateFragment.l0;
                        viewDataBinding36.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding36).K.z.setText(str10);
                        ViewDataBinding viewDataBinding37 = firmwareUpdateFragment.l0;
                        viewDataBinding37.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding37).G.z.setText(string);
                        ViewDataBinding viewDataBinding38 = firmwareUpdateFragment.l0;
                        viewDataBinding38.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding38).D.z.setText(string);
                        ViewDataBinding viewDataBinding39 = firmwareUpdateFragment.l0;
                        viewDataBinding39.getClass();
                        ((FragmentFirmwareUpdateBinding) viewDataBinding39).E.z.setText(string);
                        ViewDataBinding viewDataBinding40 = firmwareUpdateFragment.l0;
                        viewDataBinding40.getClass();
                        View view5 = ((FragmentFirmwareUpdateBinding) viewDataBinding40).D.j;
                        view5.getClass();
                        if (view5.getVisibility() != 0) {
                            ViewDataBinding viewDataBinding41 = firmwareUpdateFragment.l0;
                            viewDataBinding41.getClass();
                            View view6 = ((FragmentFirmwareUpdateBinding) viewDataBinding41).G.j;
                            view6.getClass();
                            if (view6.getVisibility() == 0) {
                                String strX6 = firmwareUpdateFragment.x(R.string.installing);
                                strX6.getClass();
                                String strY2 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                                strY2.getClass();
                                firmwareUpdateFragment.I0(strX6, strY2);
                            }
                        } else {
                            String strX7 = firmwareUpdateFragment.x(R.string.fw_new_available);
                            strX7.getClass();
                            String strY3 = firmwareUpdateFragment.y(R.string.fw_current_version, str10);
                            strY3.getClass();
                            firmwareUpdateFragment.I0(strX7, strY3);
                        }
                        break;
                }
                return unit;
            }
        }));
        ViewDataBinding viewDataBinding7 = this.l0;
        viewDataBinding7.getClass();
        View view = ((FragmentFirmwareUpdateBinding) viewDataBinding7).j;
        view.getClass();
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void L0() {
        FragmentFirmwareUpdateBinding fragmentFirmwareUpdateBinding;
        WindowStateManager.WindowState windowState;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int dimensionPixelSize;
        boolean z5;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null || (fragmentFirmwareUpdateBinding = (FragmentFirmwareUpdateBinding) this.l0) == null) {
            return;
        }
        TextView textView = fragmentFirmwareUpdateBinding.J;
        TextView textView2 = fragmentFirmwareUpdateBinding.I;
        ConstraintLayout constraintLayout = fragmentFirmwareUpdateBinding.M;
        ConstraintLayout constraintLayout2 = fragmentFirmwareUpdateBinding.z;
        o0().j.i("");
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextS, windowState);
        boolean zC = postureStateA.c();
        boolean zD = postureStateA.d();
        boolean zE = postureStateA.e();
        boolean z6 = true;
        boolean z7 = false;
        if (postureStateA.e) {
            z = true;
        } else {
            Set set = Utils.a;
            if (DisplayUtil.a(contextS)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (postureStateA.a) {
            z2 = true;
        } else {
            Set set2 = Utils.a;
            if (Utils.v(contextS) || z) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (postureStateA.b()) {
            z3 = true;
        } else {
            if (z) {
                Set set3 = Utils.a;
                if (DisplayUtil.b(contextS)) {
                    z3 = true;
                }
            }
            z3 = false;
        }
        if (postureStateA.b) {
            z4 = true;
        } else {
            if (z) {
                Set set4 = Utils.a;
                if (!DisplayUtil.b(contextS)) {
                    z4 = true;
                }
            }
            z4 = false;
        }
        int dimensionPixelSize2 = zC ? 0 : w().getDimensionPixelSize(R.dimen.margin_6dp);
        if (zD) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.screen_button_horizontal_padding_parker_fold);
        } else if (zE || (z && z3)) {
            dimensionPixelSize = w().getDimensionPixelSize(R.dimen.scan_button_horizontal_margin_landscape);
        } else {
            dimensionPixelSize = (z2 && z4) ? w().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed) : w().getDimensionPixelSize(R.dimen.margin_32dp);
        }
        int dimensionPixelSize3 = zC ? 0 : w().getDimensionPixelSize(R.dimen.padding_12dp);
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            if (((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin != dimensionPixelSize2) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = dimensionPixelSize2;
                z5 = true;
            } else {
                z5 = false;
            }
            if (layoutParams2.getMarginStart() != dimensionPixelSize || layoutParams2.getMarginEnd() != dimensionPixelSize) {
                layoutParams2.setMarginStart(dimensionPixelSize);
                layoutParams2.setMarginEnd(dimensionPixelSize);
                z5 = true;
            }
            if (z5) {
                constraintLayout2.setLayoutParams(layoutParams2);
            }
        }
        if (constraintLayout2.getPaddingTop() != dimensionPixelSize3) {
            constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), dimensionPixelSize3, constraintLayout2.getPaddingRight(), constraintLayout2.getPaddingBottom());
        }
        int dimensionPixelSize4 = zC ? w().getDimensionPixelSize(R.dimen.size_8dp) : w().getDimensionPixelSize(R.dimen.margin_24dp);
        int dimensionPixelSize5 = zC ? w().getDimensionPixelSize(R.dimen.size_8dp) : w().getDimensionPixelSize(R.dimen.margin_24dp);
        ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            if (((ViewGroup.MarginLayoutParams) layoutParams4).topMargin != dimensionPixelSize4) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = dimensionPixelSize4;
                z7 = true;
            }
            if (((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin != dimensionPixelSize5) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = dimensionPixelSize5;
            } else {
                z6 = z7;
            }
            if (z6) {
                constraintLayout.setLayoutParams(layoutParams4);
            }
        }
        int dimensionPixelSize6 = zC ? w().getDimensionPixelSize(R.dimen.size_8dp) : w().getDimensionPixelSize(R.dimen.margin_16dp);
        int dimensionPixelSize7 = zC ? w().getDimensionPixelSize(R.dimen.size_4dp) : w().getDimensionPixelSize(R.dimen.margin_16dp);
        ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null && ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin != dimensionPixelSize6) {
            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = dimensionPixelSize6;
            textView2.setLayoutParams(layoutParams6);
        }
        ViewGroup.LayoutParams layoutParams7 = textView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams8 = layoutParams7 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null && ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin != dimensionPixelSize7) {
            ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = dimensionPixelSize7;
            textView.setLayoutParams(layoutParams8);
        }
        u0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        o0().y.i(Boolean.FALSE);
        FirmwareUpdateViewModel firmwareUpdateViewModelA0 = A0();
        Log.d(FirmwareUpdateViewModel.t, "releaseCallbacks: ");
        firmwareUpdateViewModelA0.g.q(firmwareUpdateViewModelA0.s);
        super.N();
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        Log.d(C0, "onPause: ");
        this.M = true;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        L0();
        o0().j.i("");
        o0().x.i(Integer.valueOf(R.drawable.ic_system_update));
        MutableLiveData mutableLiveData = o0().y;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.i(bool);
        Log.d(C0, "onResume: isConnected=" + z0().t0.d() + " : state=" + A0().o.d());
        BudsCore.Companion.a().a().m(y0().a, Attributes.T0, "FirmwareUpdate");
        if (A0().o.d() == FirmwareUpdateViewModel.FirmwareState.m && Intrinsics.a(z0().t0.d(), bool)) {
            this.z0 = false;
            LifecycleOwner lifecycleOwnerA = A();
            lifecycleOwnerA.getClass();
            BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new FirmwareUpdateFragment$onResume$1(this, null), 3);
        }
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        view.getClass();
        super.X(view, bundle);
        Set set = Utils.a;
        if (Utils.u()) {
            ViewDataBinding viewDataBinding = this.l0;
            viewDataBinding.getClass();
            ViewGroup.LayoutParams layoutParams = ((FragmentFirmwareUpdateBinding) viewDataBinding).z.getLayoutParams();
            layoutParams.getClass();
            ViewCompat.E(view, new o6(((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).bottomMargin, this));
        }
        L0();
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new FirmwareUpdateFragment$onViewCreated$2(this, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new FirmwareUpdateFragment$onViewCreated$3(this, null), 3);
        o0().r(false);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        Resources resourcesW = w();
        FragmentActivity fragmentActivityE = e();
        budsActivityViewModelO0.p(resourcesW.getColor(R.color.dynamic_surface, fragmentActivityE != null ? fragmentActivityE.getTheme() : null));
        LifecycleOwner lifecycleOwnerA3 = A();
        lifecycleOwnerA3.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA3), null, null, new FirmwareUpdateFragment$onViewCreated$4(this, null), 3);
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        L0();
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment
    public final void r0(BudsActivityViewModel.DialogType dialogType) {
        dialogType.getClass();
        int iOrdinal = dialogType.ordinal();
        if (iOrdinal == 14) {
            D0(x(R.string.battery_low_threshold_title), x(R.string.battery_low_threshold_content));
        } else {
            if (iOrdinal != 15) {
                return;
            }
            D0(null, x(R.string.put_earbuds_in_case));
        }
    }

    public final void u0() {
        FragmentFirmwareUpdateBinding fragmentFirmwareUpdateBinding;
        Context contextS = s();
        if (contextS == null || (fragmentFirmwareUpdateBinding = (FragmentFirmwareUpdateBinding) this.l0) == null) {
            return;
        }
        LayoutFirmwareInstallingBinding layoutFirmwareInstallingBinding = fragmentFirmwareUpdateBinding.G;
        if (DisplayUtil.c(contextS)) {
            CircularProgressIndicator circularProgressIndicator = layoutFirmwareInstallingBinding.B;
            FrameLayout frameLayout = layoutFirmwareInstallingBinding.F;
            TextView textView = layoutFirmwareInstallingBinding.A;
            circularProgressIndicator.setIndicatorSize(w0(50));
            layoutFirmwareInstallingBinding.B.setTrackThickness(w0(3));
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = w0(50);
                layoutParams.height = w0(50);
                frameLayout.setLayoutParams(layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = w0(42);
                layoutParams2.height = w0(42);
                textView.setLayoutParams(layoutParams2);
            }
            TextViewCompat.b(textView, 6, 11, 2);
            return;
        }
        CircularProgressIndicator circularProgressIndicator2 = layoutFirmwareInstallingBinding.B;
        FrameLayout frameLayout2 = layoutFirmwareInstallingBinding.F;
        TextView textView2 = layoutFirmwareInstallingBinding.A;
        circularProgressIndicator2.setIndicatorSize(w0(40));
        layoutFirmwareInstallingBinding.B.setTrackThickness(w0(4));
        ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = w0(40);
            layoutParams3.height = w0(40);
            frameLayout2.setLayoutParams(layoutParams3);
        }
        ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.width = -2;
            layoutParams4.height = -2;
            textView2.setLayoutParams(layoutParams4);
        }
        TextViewCompat.c(textView2);
        textView2.setTextSize(11.0f);
    }

    public final void v0() {
        MarqueeMaterialButton marqueeMaterialButton;
        Activity activity;
        WeakReference weakReference = AdaptiveDialogManager.b;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            activity.finish();
        }
        AdaptiveDialogManager.b = null;
        FragmentFirmwareUpdateBinding fragmentFirmwareUpdateBinding = (FragmentFirmwareUpdateBinding) this.l0;
        if (fragmentFirmwareUpdateBinding == null || (marqueeMaterialButton = fragmentFirmwareUpdateBinding.C) == null) {
            return;
        }
        marqueeMaterialButton.setEnabled(true);
    }

    public final int w0(int i) {
        return (int) (i * w().getDisplayMetrics().density);
    }

    public final void x0() {
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding).A.setEnabled(true);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding2).A.setTextColor(ContextCompat.c(d0(), R.color.dynamic_on_focus));
        ViewDataBinding viewDataBinding3 = this.l0;
        viewDataBinding3.getClass();
        ((FragmentFirmwareUpdateBinding) viewDataBinding3).A.setVisibility(0);
    }

    public final FirmwareUpdateFragmentArgs y0() {
        return (FirmwareUpdateFragmentArgs) this.t0.getValue();
    }

    public final BudsDetailedInfoViewModel z0() {
        return (BudsDetailedInfoViewModel) this.s0.getValue();
    }
}
