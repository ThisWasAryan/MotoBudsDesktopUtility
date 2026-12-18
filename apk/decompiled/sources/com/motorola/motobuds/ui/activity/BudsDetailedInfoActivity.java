package com.motorola.motobuds.ui.activity;

import android.bluetooth.BluetoothDevice;
import android.companion.AssociationInfo;
import android.companion.CompanionDeviceManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.MacAddress;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavInflater;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.internal.NavControllerImpl;
import androidx.navigation.internal.NavDestinationImpl;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.motobuds.BudsListenManager;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsInitConnectListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.databinding.ActivityBudsDetailedInfoBinding;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.interfaces.BudConnectionStateListener;
import com.motorola.motobuds.layouts.DisableDragBehavior;
import com.motorola.motobuds.moto.ai.QiraOobeManager;
import com.motorola.motobuds.odf.ODFLogger;
import com.motorola.motobuds.odf.ODFManager;
import com.motorola.motobuds.ui.BindingUtilsKt;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.BudsDetailFragmentDirections;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsInitConnectListener$1;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import com.motorola.motobuds.widget.WidgetUtil;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.c3;
import defpackage.e3;
import defpackage.f3;
import defpackage.g3;
import defpackage.i3;
import defpackage.j;
import defpackage.j3;
import defpackage.k3;
import defpackage.l3;
import defpackage.r;
import defpackage.s2;
import defpackage.tc;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BudsDetailedInfoActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Landroid/view/View;", "view", "", "showPopUpMenu", "(Landroid/view/View;)V", "Companion", "FirmwareUpdateCheckCallback", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class BudsDetailedInfoActivity extends Hilt_BudsDetailedInfoActivity {
    public static final String t0;
    public ActivityBudsDetailedInfoBinding S;
    public AdaptiveAlertDialog U;
    public long V;
    public ODFLogger Z;
    public ODFManager a0;
    public FirmwareController b0;
    public MotoBudsPreferencesManager c0;
    public BudsFeatureManager d0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public QiraOobeManager m0;
    public final Lazy o0;
    public final ActivityResultRegistry$register$2 q0;
    public String T = "";
    public final ViewModelLazy W = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ViewModelLazy X = new ViewModelLazy(Reflection.a(BudsActivityViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final ViewModelLazy Y = new ViewModelLazy(Reflection.a(GestureControlsViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$8
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$7
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$special$$inlined$viewModels$default$9
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.j();
        }
    });
    public final String e0 = "";
    public String f0 = "";
    public final Lazy g0 = LazyKt.b(new g3(this, 3));
    public final Lazy l0 = LazyKt.b(new s2(24));
    public final BudsDetailedInfoActivity$mBudConnectionStateListener$1 n0 = new BudConnectionStateListener() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$mBudConnectionStateListener$1
        @Override // com.motorola.motobuds.interfaces.BudConnectionStateListener
        public final void a(String str, boolean z) {
            str.getClass();
            String str2 = BudsDetailedInfoActivity.t0;
            BudsDetailedInfoActivity budsDetailedInfoActivity = this.a;
            Log.d(str2, "onLeAudioStateChanged: state=" + z + ", device=" + str + ", mMacAddress=" + budsDetailedInfoActivity.T);
            if (str.equalsIgnoreCase(budsDetailedInfoActivity.T)) {
                BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
                e3.A("setUpdateLeAudioState called with isConnected = ", BudsDetailedInfoViewModel.D1, z);
                budsDetailedInfoViewModelQ.v0.i(Boolean.valueOf(z));
            }
        }

        @Override // com.motorola.motobuds.interfaces.BudConnectionStateListener
        public final void b(String str, boolean z) {
            NavHostController navHostControllerR;
            NavDestination navDestinationF;
            str.getClass();
            boolean z2 = Logger.a;
            String strA = Logger.Companion.a();
            BudsDetailedInfoActivity budsDetailedInfoActivity = this.a;
            Log.d(strA, "state:" + z + " device:" + str + " mMacAddress:" + budsDetailedInfoActivity.T);
            if (str.equals(budsDetailedInfoActivity.T)) {
                if (z) {
                    budsDetailedInfoActivity.Q().H();
                    budsDetailedInfoActivity.O().i.i(Boolean.TRUE);
                    if (budsDetailedInfoActivity.P().f().getBoolean("nps_survey_allowed", false)) {
                        return;
                    }
                    if (!budsDetailedInfoActivity.h0 && !budsDetailedInfoActivity.P().f().getBoolean("nps_dialog_shown", false)) {
                        BudsDetailedInfoActivity.M(budsDetailedInfoActivity, true);
                        budsDetailedInfoActivity.h0 = true;
                        return;
                    } else {
                        if (budsDetailedInfoActivity.i0 || !budsDetailedInfoActivity.P().f().getBoolean("nps_dialog_shown", false) || budsDetailedInfoActivity.P().f().getBoolean("nps__sec_dialog_shown", false)) {
                            return;
                        }
                        BudsDetailedInfoActivity.M(budsDetailedInfoActivity, false);
                        budsDetailedInfoActivity.i0 = true;
                        return;
                    }
                }
                FirmwareController firmwareController = budsDetailedInfoActivity.b0;
                Integer numValueOf = null;
                if (firmwareController == null) {
                    Intrinsics.f("mFirmwareController");
                    throw null;
                }
                if (firmwareController.i(budsDetailedInfoActivity.T) == FirmwareController.OTAFirmwareState.m) {
                    FirmwareController firmwareController2 = budsDetailedInfoActivity.b0;
                    if (firmwareController2 == null) {
                        Intrinsics.f("mFirmwareController");
                        throw null;
                    }
                    firmwareController2.t(budsDetailedInfoActivity.T, FirmwareController.InstallError.INTERRUPT_DISCONNECT);
                }
                try {
                    navHostControllerR = (budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed()) ? null : budsDetailedInfoActivity.R();
                } catch (Exception unused) {
                }
                Integer numValueOf2 = navHostControllerR != null ? Integer.valueOf(navHostControllerR.b.g().l.c) : null;
                if (navHostControllerR != null && (navDestinationF = navHostControllerR.b.f()) != null) {
                    numValueOf = Integer.valueOf(navDestinationF.g.e);
                }
                if (navHostControllerR != null && numValueOf2 != null && numValueOf != null && !numValueOf.equals(numValueOf2) && numValueOf.intValue() != R.id.fragment_sound && numValueOf.intValue() != R.id.fragment_firmware_update && numValueOf.intValue() != R.id.fragment_le_audio && numValueOf.intValue() != R.id.fragment_others) {
                    navHostControllerR.f(numValueOf2.intValue(), false);
                }
                budsDetailedInfoActivity.Q().f0.k(Boolean.TRUE);
                budsDetailedInfoActivity.O().i.i(Boolean.FALSE);
            }
        }
    };
    public final b p0 = new NavController.OnDestinationChangedListener() { // from class: com.motorola.motobuds.ui.activity.b
        @Override // androidx.navigation.NavController.OnDestinationChangedListener
        public final void a(NavController navController, NavDestination navDestination, Bundle bundle) {
            String str = BudsDetailedInfoActivity.t0;
            navDestination.getClass();
            boolean z = Logger.a;
            String strA = Logger.Companion.a();
            NavDestinationImpl navDestinationImpl = navDestination.g;
            e3.y("OnDestinationChangedListener: id = ", navDestinationImpl.e, strA);
            BudsDetailedInfoActivity budsDetailedInfoActivity = this.a;
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = budsDetailedInfoActivity.S;
            if (activityBudsDetailedInfoBinding == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding.z.B.setVisibility(0);
            if (navDestinationImpl.e != R.id.fragment_firmware_update) {
                budsDetailedInfoActivity.O().y.i(Boolean.FALSE);
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding2 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding2.A.setVisibility(8);
            }
            budsDetailedInfoActivity.e0(Integer.valueOf(navDestinationImpl.e));
            if (navDestinationImpl.e == R.id.fragment_buds_details) {
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding3.z.F.setOnClickListener(new l3(budsDetailedInfoActivity, 0));
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding4 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding4.z.D.setOnClickListener(new l3(budsDetailedInfoActivity, 1));
                budsDetailedInfoActivity.O().v.e(budsDetailedInfoActivity, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(budsDetailedInfoActivity, 2)));
                budsDetailedInfoActivity.O().u.e(budsDetailedInfoActivity, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(budsDetailedInfoActivity, 3)));
                budsDetailedInfoActivity.O().j.i(" ");
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding5 != null) {
                    activityBudsDetailedInfoBinding5.z.C.setNavigationOnClickListener(new l3(budsDetailedInfoActivity, 2));
                } else {
                    Intrinsics.f("mBinding");
                    throw null;
                }
            }
        }
    };
    public final FirmwareUpdateCheckCallback r0 = new FirmwareUpdateCheckCallback(this);
    public final ActivityResultRegistry$register$2 s0 = (ActivityResultRegistry$register$2) x(new f3(this, 1), new ActivityResultContracts.StartActivityForResult());

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BudsDetailedInfoActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "CDM_MAX_DENIED", "I", "ACTION_LAUNCH_FROM_NOTIFICATION", "ACTION_LAUNCH_LOGGING_FROM_NOTIFICATION", "ACTION_LAUNCH_FROM_PAIRING", "ACTION_LAUNCH_HOME_EMBEDDED", "ACTION_LAUNCH_FROM_FEATURE_SOURCE", "EXTRA_FEATURE_ID", "", "AUTO_POP_BACK_STACK_TIMER", "J", "EXTRA_NAVIGATE_TO", "EXTRA_DEMO_MODE_STATUS", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BudsDetailedInfoActivity$FirmwareUpdateCheckCallback;", "Lcom/motorola/buds/core/firmware/FirmwareStateCallback;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FirmwareUpdateCheckCallback implements FirmwareStateCallback {
        public final WeakReference a;

        public FirmwareUpdateCheckCallback(BudsDetailedInfoActivity budsDetailedInfoActivity) {
            this.a = new WeakReference(budsDetailedInfoActivity);
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void a(FirmwareDevice firmwareDevice, int i) {
            firmwareDevice.getClass();
            BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this.a.get();
            if (budsDetailedInfoActivity == null || budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed() || !Intrinsics.a(firmwareDevice.a.a, budsDetailedInfoActivity.Q().B().getAddress())) {
                return;
            }
            e3.y("Firmware onCheckFail: errorType: ", i, BudsDetailedInfoActivity.t0);
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void d(FirmwareDevice firmwareDevice) {
            firmwareDevice.getClass();
            BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this.a.get();
            if (budsDetailedInfoActivity == null || budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed() || !Intrinsics.a(firmwareDevice.a.a, budsDetailedInfoActivity.Q().B().getAddress())) {
                return;
            }
            budsDetailedInfoActivity.Q().T0 = false;
            budsDetailedInfoActivity.Q().S0 = null;
            BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
            budsDetailedInfoViewModelQ.r0.i(null);
            budsDetailedInfoViewModelQ.R0 = false;
            budsDetailedInfoActivity.Q().d1 = null;
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void e(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
            firmwareDevice.getClass();
            BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this.a.get();
            if (budsDetailedInfoActivity == null || budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed() || !Intrinsics.a(firmwareDevice.a.a, budsDetailedInfoActivity.Q().B().getAddress())) {
                return;
            }
            Log.d(BudsDetailedInfoActivity.t0, "Firmware onUpdateAvailable: available: " + z + ", data: " + firmwareUpgradeData);
            budsDetailedInfoActivity.Q().d1 = firmwareUpgradeData;
            BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
            budsDetailedInfoViewModelQ.r0.i(firmwareUpgradeData != null ? firmwareUpgradeData.a : null);
            budsDetailedInfoViewModelQ.R0 = z;
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void h(FirmwareDevice firmwareDevice, int i) {
            firmwareDevice.getClass();
            BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this.a.get();
            if (budsDetailedInfoActivity == null || budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed() || !Intrinsics.a(firmwareDevice.a.a, budsDetailedInfoActivity.Q().B().getAddress())) {
                return;
            }
            budsDetailedInfoActivity.Q().T0 = true;
        }

        @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
        public final void i(FirmwareDevice firmwareDevice) {
            firmwareDevice.getClass();
            BudsDetailedInfoActivity budsDetailedInfoActivity = (BudsDetailedInfoActivity) this.a.get();
            if (budsDetailedInfoActivity == null || budsDetailedInfoActivity.isFinishing() || budsDetailedInfoActivity.isDestroyed() || !Intrinsics.a(firmwareDevice.a.a, budsDetailedInfoActivity.Q().B().getAddress())) {
                return;
            }
            budsDetailedInfoActivity.Q().T0 = false;
            budsDetailedInfoActivity.Q().S0 = null;
            BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = budsDetailedInfoActivity.Q();
            budsDetailedInfoViewModelQ.r0.i(null);
            budsDetailedInfoViewModelQ.R0 = false;
            budsDetailedInfoActivity.Q().d1 = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BudsActivityViewModel.DialogType.values().length];
            try {
                BudsActivityViewModel.DialogType dialogType = BudsActivityViewModel.DialogType.f;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType2 = BudsActivityViewModel.DialogType.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType3 = BudsActivityViewModel.DialogType.f;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType4 = BudsActivityViewModel.DialogType.f;
                iArr[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                BudsActivityViewModel.DialogType dialogType5 = BudsActivityViewModel.DialogType.f;
                iArr[0] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$1", f = "BudsDetailedInfoActivity.kt", l = {194}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BudsDetailedInfoActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                BudsDetailedInfoActivity budsDetailedInfoActivity = BudsDetailedInfoActivity.this;
                if (!budsDetailedInfoActivity.P().f().getBoolean("qira_oobe_setup_completed", false)) {
                    QiraOobeManager qiraOobeManager = budsDetailedInfoActivity.m0;
                    if (qiraOobeManager == null) {
                        Intrinsics.f("qiraOobeManager");
                        throw null;
                    }
                    this.j = 1;
                    if (qiraOobeManager.b(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$3", f = "BudsDetailedInfoActivity.kt", l = {268}, m = "invokeSuspend", v = 2)
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$3$1", f = "BudsDetailedInfoActivity.kt", l = {269}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ BudsDetailedInfoActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BudsDetailedInfoActivity budsDetailedInfoActivity, Continuation continuation) {
                super(2, continuation);
                this.k = budsDetailedInfoActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    StateFlow stateFlow = ParkerPostureRepository.f;
                    final BudsDetailedInfoActivity budsDetailedInfoActivity = this.k;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity.onCreate.3.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            String str = BudsDetailedInfoActivity.t0;
                            budsDetailedInfoActivity.c0();
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                j.t();
                return null;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BudsDetailedInfoActivity.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                Lifecycle.State state = Lifecycle.State.f;
                BudsDetailedInfoActivity budsDetailedInfoActivity = BudsDetailedInfoActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(budsDetailedInfoActivity, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(budsDetailedInfoActivity, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$4", f = "BudsDetailedInfoActivity.kt", l = {276}, m = "invokeSuspend", v = 2)
    final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @DebugMetadata(c = "com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$onCreate$4$1", f = "BudsDetailedInfoActivity.kt", l = {277}, m = "invokeSuspend", v = 2)
        final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int j;
            public final /* synthetic */ BudsDetailedInfoActivity k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BudsDetailedInfoActivity budsDetailedInfoActivity, Continuation continuation) {
                super(2, continuation);
                this.k = budsDetailedInfoActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
                return CoroutineSingletons.f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                int i = this.j;
                if (i == 0) {
                    ResultKt.b(obj);
                    StateFlow stateFlow = ParkerPostureRepository.d;
                    final BudsDetailedInfoActivity budsDetailedInfoActivity = this.k;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity.onCreate.4.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            String str = BudsDetailedInfoActivity.t0;
                            budsDetailedInfoActivity.c0();
                            return Unit.a;
                        }
                    };
                    this.j = 1;
                    if (stateFlow.b(flowCollector, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.b(obj);
                }
                j.t();
                return null;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BudsDetailedInfoActivity.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                Lifecycle.State state = Lifecycle.State.f;
                BudsDetailedInfoActivity budsDetailedInfoActivity = BudsDetailedInfoActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(budsDetailedInfoActivity, null);
                this.j = 1;
                if (RepeatOnLifecycleKt.b(budsDetailedInfoActivity, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    static {
        boolean z = Logger.a;
        t0 = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity$mBudConnectionStateListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.motorola.motobuds.ui.activity.b] */
    public BudsDetailedInfoActivity() {
        int i = 0;
        this.o0 = LazyKt.b(new a(this, i));
        this.q0 = (ActivityResultRegistry$register$2) x(new f3(this, i), new ActivityResultContracts.StartIntentSenderForResult());
    }

    public static final void M(BudsDetailedInfoActivity budsDetailedInfoActivity, boolean z) {
        if (z) {
            long j = budsDetailedInfoActivity.P().f().getLong("get_Last_Skip_InTime", -1L);
            if (j != -1) {
                if (System.currentTimeMillis() >= j + 432000000) {
                    budsDetailedInfoActivity.Z(true);
                    return;
                }
                return;
            }
            return;
        }
        long j2 = budsDetailedInfoActivity.P().f().getLong("nps_sec_dialog_skip_time", -1L);
        if (j2 != -1) {
            if (System.currentTimeMillis() >= j2 + 864000000) {
                budsDetailedInfoActivity.Z(false);
            }
        }
    }

    public static boolean T(Integer num) {
        if (num != null && num.intValue() == R.id.fragment_buds_details) {
            return true;
        }
        if (num != null && num.intValue() == R.id.fragment_gesture) {
            return true;
        }
        if (num != null && num.intValue() == R.id.fragment_equalizer) {
            return true;
        }
        if (num != null && num.intValue() == R.id.fragment_fit_test) {
            return true;
        }
        if (num != null && num.intValue() == R.id.fragment_find_my_earbuds) {
            return true;
        }
        if (num != null && num.intValue() == R.id.fragment_others) {
            return true;
        }
        return num != null && num.intValue() == R.id.fragment_gesture_nod;
    }

    public static final void a0(int i, int i2, Button button, EditText editText, CardView cardView, BudsDetailedInfoActivity budsDetailedInfoActivity, boolean z) {
        int color;
        int color2;
        String string = editText.getText().toString();
        boolean zHasFocus = editText.hasFocus();
        Set set = Utils.a;
        string.getClass();
        boolean zMatches = Patterns.EMAIL_ADDRESS.matcher(string).matches();
        if (string.length() > 0 && !zMatches) {
            color = budsDetailedInfoActivity.getResources().getColor(R.color.colour_red);
            color2 = budsDetailedInfoActivity.getResources().getColor(R.color.nps_edit_text_bg);
        } else if (zHasFocus) {
            color2 = i2;
            color = i;
        } else {
            color = budsDetailedInfoActivity.getResources().getColor(R.color.grey_border);
            color2 = budsDetailedInfoActivity.getResources().getColor(R.color.nps_edit_text_bg);
        }
        cardView.getClass();
        Utils.H(budsDetailedInfoActivity, cardView, color, color2);
        int length = string.length();
        int i3 = R.color.black;
        if (length <= 0 || !zMatches) {
            button.setEnabled(false);
            button.setBackgroundColor(budsDetailedInfoActivity.getResources().getColor(R.color.widget_gray));
            button.setTextColor(budsDetailedInfoActivity.getResources().getColor(R.color.black));
        } else {
            button.setEnabled(true);
            button.setBackgroundColor(i);
            Resources resources = budsDetailedInfoActivity.getResources();
            if (!z) {
                i3 = R.color.white;
            }
            button.setTextColor(resources.getColor(i3));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean C() {
        if (Intrinsics.a(this.e0, "") || !Intrinsics.a(getIntent().getAction(), "com.motorola.mobiledesktop.IOT_SETTING")) {
            return R().e() || super.C();
        }
        getH().c();
        return true;
    }

    public final void N() {
        O().t(true);
        g3 g3Var = new g3(this, 0);
        g3Var.invoke();
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = this.S;
        if (activityBudsDetailedInfoBinding != null) {
            activityBudsDetailedInfoBinding.z.C.post(new r(2, g3Var));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final BudsActivityViewModel O() {
        return (BudsActivityViewModel) this.X.getValue();
    }

    public final MotoBudsPreferencesManager P() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.c0;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final BudsDetailedInfoViewModel Q() {
        return (BudsDetailedInfoViewModel) this.W.getValue();
    }

    public final NavHostController R() {
        Fragment fragmentG = y().G(R.id.nav_host_fragment);
        fragmentG.getClass();
        return ((NavHostFragment) fragmentG).m0();
    }

    public final void S(Intent intent) {
        int intExtra = intent != null ? intent.getIntExtra("extra_navigate_to", -1) : -1;
        if (intExtra != -1) {
            Q().l0.f(Boolean.valueOf(intent != null ? intent.getBooleanExtra("extra_demo_mode_status", false) : false));
            try {
                R().c(intExtra, null, null);
            } catch (Exception e) {
                Log.e(t0, "handleTutorialNavigation: Failed to navigate to " + intExtra, e);
            }
        }
    }

    public final void U() {
        Log.d(t0, "launchHomeActivity: ");
        Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
        intent.putExtra("extra_auto_launch_details_activity", false);
        finishAffinity();
        startActivity(intent);
    }

    public final void V() {
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "Associate: CDM request denied");
        Q().U(false);
        if (this.T.length() > 0) {
            MotoBudsPreferencesManager motoBudsPreferencesManagerP = P();
            String str = this.T;
            str.getClass();
            motoBudsPreferencesManagerP.f().edit().putInt("cdm_denied_count_".concat(str), motoBudsPreferencesManagerP.f().getInt("cdm_denied_count_".concat(str), 0) + 1).apply();
        }
        this.k0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    public final void W() {
        boolean zA;
        Object next;
        String string;
        Lazy lazy = this.g0;
        BluetoothDevice bluetoothDeviceB = Q().B();
        try {
            if (Build.VERSION.SDK_INT >= 36) {
                List myAssociations = ((CompanionDeviceManager) lazy.getValue()).getMyAssociations();
                myAssociations.getClass();
                Iterator it = myAssociations.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    MacAddress deviceMacAddress = tc.a(next).getDeviceMacAddress();
                    if (deviceMacAddress != null && (string = deviceMacAddress.toString()) != null && string.equalsIgnoreCase(bluetoothDeviceB.getAddress())) {
                        break;
                    }
                }
                AssociationInfo associationInfoA = tc.a(next);
                if (associationInfoA != null) {
                    zA = ((CompanionDeviceManager) lazy.getValue()).removeBond(associationInfoA.getId());
                } else {
                    zA = false;
                }
            } else {
                zA = false;
            }
            if (!zA) {
                Method method = BluetoothDevice.class.getMethod("removeBond", null);
                method.getClass();
                Object objInvoke = method.invoke(bluetoothDeviceB, null);
                zA = Intrinsics.a(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
            }
            if (zA) {
                BudsActivityViewModel.u(O(), BudsActivityViewModel.DialogType.i);
            } else {
                Toast.makeText(getApplicationContext(), getString(R.string.remove_device_failed), 0).show();
                O().o();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), getString(R.string.remove_device_failed), 0).show();
            O().o();
        }
    }

    public final void X() {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplA = LifecycleOwnerKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(lifecycleCoroutineScopeImplA, DefaultIoScheduler.h, null, new BudsDetailedInfoActivity$requestForCDMPermission$1(this, null), 2);
    }

    public final void Y() throws Exception {
        Intent intent = new Intent("com.motorola.iotservice.ACTION_REQUEST_PERMISSION");
        intent.setPackage("com.motorola.iotservice");
        if (intent.resolveActivity(getPackageManager()) != null) {
            this.s0.a(intent);
        } else {
            Toast.makeText(this, R.string.update_latest_iot_service_app, 0).show();
        }
    }

    public final void Z(boolean z) {
        BudsActivityViewModel.u(O(), BudsActivityViewModel.DialogType.j);
        if (z) {
            P().f().edit().putBoolean("nps_dialog_shown", true).apply();
            return;
        }
        SharedPreferences.Editor editorEdit = P().f().edit();
        editorEdit.getClass();
        editorEdit.putBoolean("nps__sec_dialog_shown", true);
        editorEdit.apply();
    }

    public final void b0() {
        if (Q().G() == 15) {
            boolean zJ = Q().J();
            ViewModelLazy viewModelLazy = this.Y;
            GestureType.LongPress longPress = GestureType.LongPress.b;
            if (zJ) {
                GestureControlsViewModel.u((GestureControlsViewModel) viewModelLazy.getValue(), longPress, false, false, false, 1, 12);
            }
            GestureControlsViewModel.u((GestureControlsViewModel) viewModelLazy.getValue(), longPress, false, false, false, 0, 12);
        }
    }

    public final void c0() {
        boolean zY;
        int dimensionPixelSize;
        Set set = Utils.a;
        boolean zM = Utils.m(this);
        boolean zA = DisplayUtil.a(this);
        boolean z = true;
        boolean z2 = (zM && !zA) || Utils.v(this);
        Q().F0.k(Boolean.FALSE);
        Rect bounds = getWindowManager().getMaximumWindowMetrics().getBounds();
        bounds.getClass();
        if (bounds.width() <= bounds.height()) {
            boolean z3 = ((WindowStateManager.WindowState) H().h.getValue()).m;
        }
        boolean z4 = ((WindowStateManager.WindowState) H().h.getValue()).o || (zA && DisplayUtil.b(this));
        if (!z2 && !zA) {
            z = false;
        }
        try {
            zY = Utils.y(this);
        } catch (Exception unused) {
            zY = false;
        }
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = this.S;
        if (activityBudsDetailedInfoBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        FragmentContainerView fragmentContainerView = activityBudsDetailedInfoBinding.C;
        int paddingTop = fragmentContainerView.getPaddingTop();
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = this.S;
        if (activityBudsDetailedInfoBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        fragmentContainerView.setPaddingRelative(0, paddingTop, 0, activityBudsDetailedInfoBinding2.C.getPaddingBottom());
        if (z && z4 && !zY) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_64dp);
        } else {
            dimensionPixelSize = (!z || (!zY && z4)) ? getResources().getDimensionPixelSize(R.dimen.size_32dp) : getResources().getDimensionPixelSize(R.dimen.devices_list_horizontal_padding_closed);
        }
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = this.S;
        if (activityBudsDetailedInfoBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding3.z.B.setExpandedTitleMarginStart(dimensionPixelSize);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = this.S;
        if (activityBudsDetailedInfoBinding4 != null) {
            activityBudsDetailedInfoBinding4.z.B.setExpandedTitleMarginEnd(dimensionPixelSize);
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    public final void d0() {
        String str = (String) Q().n1.g;
        if (str == null) {
            str = "";
        }
        String str2 = (String) Q().p1.g;
        String str3 = str2 != null ? str2 : "";
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = this.S;
        if (activityBudsDetailedInfoBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        CoordinatorLayout coordinatorLayout = activityBudsDetailedInfoBinding.B;
        coordinatorLayout.getClass();
        Utils.G(this, coordinatorLayout, str, str3);
    }

    public final void e0(Integer num) {
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = this.S;
        if (activityBudsDetailedInfoBinding == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        int i = 0;
        activityBudsDetailedInfoBinding.z.A.setVisibility((num != null && num.intValue() == R.id.fragment_buds_details) ? 0 : 8);
        if (!T(num)) {
            O().t(false);
        }
        int i2 = 1;
        if (num != null && num.intValue() == R.id.fragment_buds_details) {
            N();
        } else {
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = this.S;
            if (activityBudsDetailedInfoBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = activityBudsDetailedInfoBinding2.z.E.getLayoutParams();
            layoutParams.getClass();
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            CoordinatorLayout.Behavior behavior = layoutParams2.a;
            DisableDragBehavior disableDragBehavior = behavior instanceof DisableDragBehavior ? (DisableDragBehavior) behavior : null;
            if (disableDragBehavior == null) {
                disableDragBehavior = new DisableDragBehavior(this, null);
                layoutParams2.b(disableDragBehavior);
            }
            Boolean bool = (Boolean) O().h.d();
            disableDragBehavior.u = bool != null ? bool.booleanValue() : false;
            TypedValue typedValue = new TypedValue();
            int iComplexToDimensionPixelSize = getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : getResources().getDimensionPixelSize(R.dimen.abc_action_bar_default_height_material);
            int iComplexToDimensionPixelSize2 = getTheme().resolveAttribute(R.attr.collapsingToolbarLayoutMediumSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : -2;
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = this.S;
            if (activityBudsDetailedInfoBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding3.z.B.setMinimumHeight(iComplexToDimensionPixelSize);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = this.S;
            if (activityBudsDetailedInfoBinding4 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = activityBudsDetailedInfoBinding4.z.B.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null && marginLayoutParams.height != iComplexToDimensionPixelSize2) {
                marginLayoutParams.height = iComplexToDimensionPixelSize2;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = this.S;
                if (activityBudsDetailedInfoBinding5 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding5.z.B.setLayoutParams(marginLayoutParams);
            }
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = this.S;
            if (activityBudsDetailedInfoBinding6 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding6.z.C.setMinimumHeight(iComplexToDimensionPixelSize);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = this.S;
            if (activityBudsDetailedInfoBinding7 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams4 = activityBudsDetailedInfoBinding7.z.C.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams2 != null && (marginLayoutParams2.height != iComplexToDimensionPixelSize || marginLayoutParams2.topMargin != 0)) {
                marginLayoutParams2.height = iComplexToDimensionPixelSize;
                marginLayoutParams2.topMargin = 0;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = this.S;
                if (activityBudsDetailedInfoBinding8 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                activityBudsDetailedInfoBinding8.z.C.setLayoutParams(marginLayoutParams2);
            }
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding9 = this.S;
            if (activityBudsDetailedInfoBinding9 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            LinearLayout linearLayout = activityBudsDetailedInfoBinding9.z.z;
            int paddingStart = linearLayout.getPaddingStart();
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding10 = this.S;
            if (activityBudsDetailedInfoBinding10 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            int paddingEnd = activityBudsDetailedInfoBinding10.z.z.getPaddingEnd();
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding11 = this.S;
            if (activityBudsDetailedInfoBinding11 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            linearLayout.setPaddingRelative(paddingStart, 0, paddingEnd, activityBudsDetailedInfoBinding11.z.z.getPaddingBottom());
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding12 = this.S;
            if (activityBudsDetailedInfoBinding12 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding12.z.z.setGravity(16);
        }
        if (num != null && num.intValue() == R.id.fragment_buds_details) {
            return;
        }
        if (num != null && num.intValue() == R.id.fragment_forceOta) {
            g3 g3Var = new g3(this, i2);
            g3Var.invoke();
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding13 = this.S;
            if (activityBudsDetailedInfoBinding13 != null) {
                activityBudsDetailedInfoBinding13.z.C.post(new r(3, g3Var));
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        if (num != null && num.intValue() == R.id.fragment_oboe_tutorial_main) {
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding14 = this.S;
            if (activityBudsDetailedInfoBinding14 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding14.z.B.setVisibility(8);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding15 = this.S;
            if (activityBudsDetailedInfoBinding15 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding15.z.D.setVisibility(8);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding16 = this.S;
            if (activityBudsDetailedInfoBinding16 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding16.z.F.setVisibility(8);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding17 = this.S;
            if (activityBudsDetailedInfoBinding17 != null) {
                activityBudsDetailedInfoBinding17.z.D.setOnClickListener(null);
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        if (num != null && num.intValue() == R.id.fragment_oob_ota) {
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding18 = this.S;
            if (activityBudsDetailedInfoBinding18 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding18.z.C.setNavigationIcon((Drawable) null);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding19 = this.S;
            if (activityBudsDetailedInfoBinding19 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding19.z.D.setVisibility(8);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding20 = this.S;
            if (activityBudsDetailedInfoBinding20 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding20.z.F.setVisibility(8);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding21 = this.S;
            if (activityBudsDetailedInfoBinding21 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding21.z.D.setOnClickListener(null);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding22 = this.S;
            if (activityBudsDetailedInfoBinding22 != null) {
                activityBudsDetailedInfoBinding22.z.C.setNavigationOnClickListener(new c3(1));
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        if ((num != null && num.intValue() == R.id.fragment_fit_test) || (num != null && num.intValue() == R.id.fragment_ambient_sound)) {
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding23 = this.S;
            if (activityBudsDetailedInfoBinding23 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding23.z.E.e(false, false, true);
            O().r(false);
            j3 j3Var = new j3(this, num, i);
            j3Var.invoke();
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding24 = this.S;
            if (activityBudsDetailedInfoBinding24 != null) {
                activityBudsDetailedInfoBinding24.z.C.post(new r(4, j3Var));
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        if (num == null || num.intValue() != R.id.fragment_oob_qira) {
            j3 j3Var2 = new j3(this, num, i2);
            j3Var2.invoke();
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding25 = this.S;
            if (activityBudsDetailedInfoBinding25 != null) {
                activityBudsDetailedInfoBinding25.z.C.post(new r(5, j3Var2));
                return;
            } else {
                Intrinsics.f("mBinding");
                throw null;
            }
        }
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding26 = this.S;
        if (activityBudsDetailedInfoBinding26 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding26.z.E.e(false, false, true);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding27 = this.S;
        if (activityBudsDetailedInfoBinding27 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding27.z.B.setVisibility(0);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding28 = this.S;
        if (activityBudsDetailedInfoBinding28 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding28.z.D.setVisibility(8);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding29 = this.S;
        if (activityBudsDetailedInfoBinding29 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding29.z.F.setVisibility(8);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding30 = this.S;
        if (activityBudsDetailedInfoBinding30 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding30.z.D.setOnClickListener(null);
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding31 = this.S;
        if (activityBudsDetailedInfoBinding31 != null) {
            activityBudsDetailedInfoBinding31.z.C.post(new k3(this, i));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        NavDestination navDestinationF;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Q().F0.k(Boolean.FALSE);
        Integer numValueOf = null;
        try {
            if (!isFinishing() && !isDestroyed() && (navDestinationF = R().b.f()) != null) {
                numValueOf = Integer.valueOf(navDestinationF.g.e);
            }
        } catch (Exception unused) {
        }
        e0(numValueOf);
        c0();
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_BudsDetailedInfoActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        NavDestination navDestinationF;
        NavDestination navDestinationF2;
        super.onCreate(bundle);
        BuildersKt.c(LifecycleOwnerKt.a(this), DefaultIoScheduler.h, null, new AnonymousClass1(null), 2);
        String str = t0;
        Log.d(str, "BudsDetailedInfoActivity.onCreate");
        final int i = 0;
        BaseActivity.G(this, false);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_buds_detailed_info);
        viewDataBindingC.getClass();
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = (ActivityBudsDetailedInfoBinding) viewDataBindingC;
        this.S = activityBudsDetailedInfoBinding;
        ViewGroup.LayoutParams layoutParams = activityBudsDetailedInfoBinding.A.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        final int i2 = layoutParams2 != null ? ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin : 0;
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = this.S;
        if (activityBudsDetailedInfoBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding2.j.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: h3
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                String str2 = BudsDetailedInfoActivity.t0;
                view.getClass();
                windowInsets.getClass();
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
                int i3 = windowInsets.getInsets(WindowInsets.Type.statusBars()).top;
                TypedValue typedValue = new TypedValue();
                BudsDetailedInfoActivity budsDetailedInfoActivity = this.a;
                int iComplexToDimensionPixelSize = (((budsDetailedInfoActivity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, budsDetailedInfoActivity.getResources().getDisplayMetrics()) : budsDetailedInfoActivity.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_default_height_material)) - budsDetailedInfoActivity.getResources().getDimensionPixelSize(R.dimen.size_48dp)) / 2) + i3;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding3 == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = activityBudsDetailedInfoBinding3.A.getLayoutParams();
                CoordinatorLayout.LayoutParams layoutParams4 = layoutParams3 instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 == null) {
                    return windowInsets;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = iComplexToDimensionPixelSize + i2;
                ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = budsDetailedInfoActivity.S;
                if (activityBudsDetailedInfoBinding4 != null) {
                    activityBudsDetailedInfoBinding4.A.setLayoutParams(layoutParams4);
                    return windowInsets;
                }
                Intrinsics.f("mBinding");
                throw null;
            }
        });
        this.j0 = getIntent().getBooleanExtra("isFmdLaunch", false);
        if (!F()) {
            Log.e(str, "onCreate: returning since Bluetooth permissions are missing!!");
            return;
        }
        String stringExtra = getIntent().getStringExtra("macAddress");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("mac_address");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f0 = stringExtra2;
        Log.d("Intent_BudsDetail", getIntent().toURI());
        if (!StringsKt.B(this.f0)) {
            stringExtra = this.f0;
        } else if (StringsKt.B(stringExtra)) {
            U();
            return;
        }
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = this.S;
        if (activityBudsDetailedInfoBinding3 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding3.z(Q());
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding4 = this.S;
        if (activityBudsDetailedInfoBinding4 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        activityBudsDetailedInfoBinding4.w(this);
        Q().T(stringExtra);
        Q().Q(stringExtra);
        String address = Q().B().getAddress();
        address.getClass();
        this.T = address;
        ((GestureControlsViewModel) this.Y.getValue()).p = this.T;
        d0();
        if (!this.j0) {
            Set set = Utils.a;
            if (!Utils.k(this, this.T)) {
                MotoBudsPreferencesManager motoBudsPreferencesManagerP = P();
                String str2 = this.T;
                str2.getClass();
                if (motoBudsPreferencesManagerP.f().getInt("cdm_denied_count_".concat(str2), 0) < 2) {
                    X();
                }
            }
        }
        WidgetUtil.b = Q();
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding5 = this.S;
        if (activityBudsDetailedInfoBinding5 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        D(activityBudsDetailedInfoBinding5.z.C);
        View viewFindViewById = findViewById(R.id.mb_collapsible_tbl);
        viewFindViewById.getClass();
        final CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) viewFindViewById;
        O().j.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 4)));
        O().l.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 5)));
        O().p.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 6)));
        O().x.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 7)));
        O().y.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 8)));
        O().w.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 9)));
        O().m.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: m3
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i3 = i;
                Unit unit = Unit.a;
                BudsDetailedInfoActivity budsDetailedInfoActivity = this;
                CollapsingToolbarLayout collapsingToolbarLayout2 = collapsingToolbarLayout;
                Integer num = (Integer) obj;
                switch (i3) {
                    case 0:
                        String str3 = BudsDetailedInfoActivity.t0;
                        if (num != null && num.intValue() == 0) {
                            collapsingToolbarLayout2.setBackgroundColor(0);
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding6.z.E.setBackgroundColor(0);
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        } else {
                            num.getClass();
                            int iA = BindingUtilsKt.a(budsDetailedInfoActivity, num.intValue());
                            collapsingToolbarLayout2.setBackgroundColor(iA);
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding7.z.E.setBackgroundColor(iA);
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        }
                        return unit;
                    default:
                        String str4 = BudsDetailedInfoActivity.t0;
                        if (num != null && num.intValue() != 0) {
                            collapsingToolbarLayout2.setBackgroundColor(num.intValue());
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding8.z.E.setBackgroundColor(num.intValue());
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        }
                        return unit;
                }
            }
        }));
        final int i3 = 1;
        O().n.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: m3
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                int i4 = i3;
                Unit unit = Unit.a;
                BudsDetailedInfoActivity budsDetailedInfoActivity = this;
                CollapsingToolbarLayout collapsingToolbarLayout2 = collapsingToolbarLayout;
                Integer num = (Integer) obj;
                switch (i4) {
                    case 0:
                        String str3 = BudsDetailedInfoActivity.t0;
                        if (num != null && num.intValue() == 0) {
                            collapsingToolbarLayout2.setBackgroundColor(0);
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding6 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding6 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding6.z.E.setBackgroundColor(0);
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        } else {
                            num.getClass();
                            int iA = BindingUtilsKt.a(budsDetailedInfoActivity, num.intValue());
                            collapsingToolbarLayout2.setBackgroundColor(iA);
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding7 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding7 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding7.z.E.setBackgroundColor(iA);
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        }
                        return unit;
                    default:
                        String str4 = BudsDetailedInfoActivity.t0;
                        if (num != null && num.intValue() != 0) {
                            collapsingToolbarLayout2.setBackgroundColor(num.intValue());
                            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding8 = budsDetailedInfoActivity.S;
                            if (activityBudsDetailedInfoBinding8 == null) {
                                Intrinsics.f("mBinding");
                                throw null;
                            }
                            activityBudsDetailedInfoBinding8.z.E.setBackgroundColor(num.intValue());
                            budsDetailedInfoActivity.getWindow().setStatusBarColor(0);
                        }
                        return unit;
                }
            }
        }));
        O().h.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 10)));
        Bundle bundle2 = new Bundle();
        bundle2.putString("macAddress", this.T);
        NavHostController navHostControllerR = R();
        navHostControllerR.b.r(((NavInflater) navHostControllerR.h.getValue()).b(R.navigation.navigation_graph), bundle2);
        ActivityKt.a(this, R(), (AppBarConfiguration) this.o0.getValue());
        R().a(this.p0);
        e3.z("BudsDetail: ", getIntent().getAction(), str);
        if (!Intrinsics.a(this.e0, "") && Intrinsics.a(getIntent().getAction(), "com.motorola.mobiledesktop.IOT_SETTING")) {
            R().f(R.id.fragment_buds_details, true);
            NavHostController navHostControllerR2 = R();
            NavOptions.Builder builder = new NavOptions.Builder();
            builder.b(R.id.fragment_others, true, false);
            navHostControllerR2.c(R.id.fragment_others, bundle2, builder.a());
        }
        if (Intrinsics.a(getIntent().getAction(), "action_launch_from_notification")) {
            NavDestination navDestinationF3 = R().b.f();
            Integer numValueOf = navDestinationF3 != null ? Integer.valueOf(navDestinationF3.g.e) : null;
            if ((numValueOf != null && numValueOf.intValue() == R.id.fragment_buds_details) || ((numValueOf != null && numValueOf.intValue() == R.id.fragment_forceOta) || (numValueOf != null && numValueOf.intValue() == R.id.fragment_others))) {
                Q().Q0 = true;
                R().d(BudsDetailFragmentDirections.Companion.d(this.T));
            }
        }
        if (Intrinsics.a(getIntent().getAction(), "action_launch_logging_from_notification") && (navDestinationF2 = R().b.f()) != null && navDestinationF2.g.e == R.id.fragment_buds_details) {
            R().d(BudsDetailFragmentDirections.Companion.a(this.T));
        }
        if (Intrinsics.a(getIntent().getAction(), "action_launch_from_feature_source") && (navDestinationF = R().b.f()) != null && navDestinationF.g.e == R.id.fragment_buds_details && getIntent().getIntExtra("extra_feature_id", -1) == 103) {
            R().d(BudsDetailFragmentDirections.Companion.e());
        }
        Q().M.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 11)));
        Q().I.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 12)));
        Q().u.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 13)));
        Q().E0.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, 14)));
        S(getIntent());
        c0();
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass3(null), 3);
        BuildersKt.c(LifecycleOwnerKt.a(this), null, null, new AnonymousClass4(null), 3);
        Q().I.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, i)));
        O().z.e(this, new BudsDetailedInfoActivity$sam$androidx_lifecycle_Observer$0(new i3(this, i3)));
        getH().a(this, new OnBackPressedCallback() { // from class: com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity.onCreate.7
            @Override // androidx.activity.OnBackPressedCallback
            public final void e() {
                Log.d(BudsDetailedInfoActivity.t0, "handleOnBackPressed()");
                BudsDetailedInfoActivity budsDetailedInfoActivity = BudsDetailedInfoActivity.this;
                NavDestination navDestinationF4 = budsDetailedInfoActivity.R().b.f();
                Integer numValueOf2 = navDestinationF4 != null ? Integer.valueOf(navDestinationF4.g.e) : null;
                if ((numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_forceOta) || (numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_buds_details)) {
                    budsDetailedInfoActivity.finish();
                } else {
                    if (numValueOf2 != null && numValueOf2.intValue() == R.id.fragment_oob_ota) {
                        return;
                    }
                    i(false);
                    budsDetailedInfoActivity.getH().c();
                    i(true);
                }
            }
        });
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_BudsDetailedInfoActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        AdaptiveAlertDialog adaptiveAlertDialog;
        Log.d(t0, "onDestroy");
        ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding = this.S;
        if (activityBudsDetailedInfoBinding != null) {
            activityBudsDetailedInfoBinding.z.D.setOnClickListener(null);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding2 = this.S;
            if (activityBudsDetailedInfoBinding2 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding2.z.F.setOnClickListener(null);
            ActivityBudsDetailedInfoBinding activityBudsDetailedInfoBinding3 = this.S;
            if (activityBudsDetailedInfoBinding3 == null) {
                Intrinsics.f("mBinding");
                throw null;
            }
            activityBudsDetailedInfoBinding3.z.C.setNavigationOnClickListener(null);
        }
        FirmwareController firmwareController = this.b0;
        if (firmwareController == null) {
            Intrinsics.f("mFirmwareController");
            throw null;
        }
        firmwareController.q(this.r0);
        NavHostController navHostControllerR = R();
        navHostControllerR.getClass();
        b bVar = this.p0;
        bVar.getClass();
        NavControllerImpl navControllerImpl = navHostControllerR.b;
        navControllerImpl.getClass();
        navControllerImpl.q.remove(bVar);
        Set set = Utils.a;
        if (Utils.k(this, this.T)) {
            BudsDetailedInfoViewModel budsDetailedInfoViewModelQ = Q();
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsStateListenerClient.c(e3.g(budsDetailedInfoViewModelQ), budsDetailedInfoViewModelQ.B1);
            BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
            BudsConfigListenerClient.g(e3.g(budsDetailedInfoViewModelQ), budsDetailedInfoViewModelQ.C1);
            BudsInitConnectListenerClient budsInitConnectListenerClient = BudsInitConnectListenerClient.a;
            String strG = e3.g(budsDetailedInfoViewModelQ);
            BudsDetailedInfoViewModel$mBudsInitConnectListener$1 budsDetailedInfoViewModel$mBudsInitConnectListener$1 = budsDetailedInfoViewModelQ.A1;
            budsDetailedInfoViewModel$mBudsInitConnectListener$1.getClass();
            ConcurrentHashMap concurrentHashMap = BudsInitConnectListenerClient.b;
            if (concurrentHashMap.containsKey(strG)) {
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "onInitConnect. Remove for macAddress: ".concat(strG));
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(strG);
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(budsDetailedInfoViewModel$mBudsInitConnectListener$1);
                }
            }
            BudsListenManager budsListenManager = budsDetailedInfoViewModelQ.q;
            if (budsListenManager == null) {
                Intrinsics.f("mBudListenManager");
                throw null;
            }
            budsListenManager.b();
        }
        AdaptiveAlertDialog adaptiveAlertDialog2 = this.U;
        if (adaptiveAlertDialog2 != null) {
            adaptiveAlertDialog2.a();
        }
        if (!isChangingConfigurations() && (adaptiveAlertDialog = this.U) != null) {
            adaptiveAlertDialog.b();
        }
        this.U = null;
        ((Handler) this.l0.getValue()).removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        S(intent);
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Log.d(t0, "BudsDetailedInfoActivity.onPause");
        if (this.V > 0) {
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.V) / 1000);
            if (iCurrentTimeMillis > 0 && !StringsKt.B(this.T)) {
                BudsCore.Companion.a().a().l(this.T, Attributes.R0, iCurrentTimeMillis);
            }
            this.V = 0L;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        Log.d(t0, "BudsDetailedInfoActivity.onResume");
        c0();
        Q().F0.k(Boolean.FALSE);
        P().f().edit().putBoolean("app_on_foreground", true).apply();
        MotoBudsConnectivityManager motoBudsConnectivityManagerI = I();
        BluetoothDevice bluetoothDeviceB = Q().B();
        String str = MotoBudsConnectivityManager.z;
        motoBudsConnectivityManagerI.h(bluetoothDeviceB, false);
        this.V = System.currentTimeMillis();
        if (StringsKt.B(this.T)) {
            return;
        }
        BudsCore.Companion.a().a().i(Attributes.Q0, this.T);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (F()) {
            I().c(this.n0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        Log.d(t0, "onStop");
        P().f().edit().putBoolean("app_on_foreground", false).apply();
        BudsDetailedInfoActivity$mBudConnectionStateListener$1 budsDetailedInfoActivity$mBudConnectionStateListener$1 = this.n0;
        if (budsDetailedInfoActivity$mBudConnectionStateListener$1 != null) {
            I().w.remove(budsDetailedInfoActivity$mBudConnectionStateListener$1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    public final void showPopUpMenu(@NotNull View view) {
        boolean z;
        view.getClass();
        PopupMenu popupMenu = new PopupMenu(this, view);
        SupportMenuInflater supportMenuInflater = new SupportMenuInflater(this);
        MenuBuilder menuBuilder = popupMenu.a;
        supportMenuInflater.inflate(R.menu.menu_buds_detail_info, menuBuilder);
        MenuItem menuItemFindItem = menuBuilder.findItem(R.id.feedback);
        if (menuItemFindItem != null) {
            ODFManager oDFManager = this.a0;
            if (oDFManager == null) {
                Intrinsics.f("mODFManager");
                throw null;
            }
            menuItemFindItem.setVisible(oDFManager.a() != null);
        }
        MenuItem menuItemFindItem2 = menuBuilder.findItem(R.id.b2g);
        if (menuItemFindItem2 != null) {
            Set set = Utils.a;
            menuItemFindItem2.setVisible(false);
        }
        MenuItem menuItemFindItem3 = menuBuilder.findItem(R.id.fmd);
        if (menuItemFindItem3 != null) {
            BudsFeatureManager budsFeatureManager = this.d0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            String str = (String) Q().n1.g;
            if (str == null) {
                str = "";
            }
            if (budsFeatureManager.f(str, BudsFeature.FMD, null)) {
                Set set2 = Utils.a;
                z = Utils.w() ? false : true;
            }
            menuItemFindItem3.setVisible(z);
        }
        popupMenu.c = new f3(this, 2);
        MenuPopupHelper menuPopupHelper = popupMenu.b;
        if (menuPopupHelper.b()) {
            return;
        }
        if (menuPopupHelper.e != null) {
            menuPopupHelper.e(0, 0, false, false);
        } else {
            j.m("MenuPopupHelper cannot be used without an anchor");
        }
    }
}
