package com.motorola.motobuds.ui.fragment;

import android.bluetooth.BluetoothDevice;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.sdk.BudsLogStateListener;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.DialogLogProgressBinding;
import com.motorola.motobuds.databinding.FragmentSendBugBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.SendBugFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import com.motorola.motobuds.viewmodel.BaseViewModel;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.SendBugViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e2;
import defpackage.h9;
import defpackage.t8;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SendBugFragment;", "Lcom/motorola/motobuds/ui/fragment/BaseFragment;", "Lcom/motorola/motobuds/databinding/FragmentSendBugBinding;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
@SourceDebugExtension
public final class SendBugFragment extends Hilt_SendBugFragment<FragmentSendBugBinding> {
    public static final String y0;
    public AlertDialog t0;
    public DialogLogProgressBinding u0;
    public BluetoothUtils w0;
    public final ViewModelLazy r0 = new ViewModelLazy(Reflection.a(SendBugViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final ViewModelLazy s0 = new ViewModelLazy(Reflection.a(BudsDetailedInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().n();
        }
    }, new Function0<ViewModelProvider.Factory>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().i();
        }
    }, new Function0<CreationExtras>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.g.b0().j();
        }
    });
    public final NavArgsLazy v0 = new NavArgsLazy(Reflection.a(FirmwareUpdateFragmentArgs.class), new Function0<Bundle>() { // from class: com.motorola.motobuds.ui.fragment.SendBugFragment$special$$inlined$navArgs$1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SendBugFragment sendBugFragment = this.f;
            Bundle bundle = sendBugFragment.l;
            if (bundle != null) {
                return bundle;
            }
            h9.v(sendBugFragment, " has null arguments", "Fragment ");
            return null;
        }
    });
    public final ActivityResultLauncher x0 = a0(new defpackage.f(12, this), new ActivityResultContracts.StartActivityForResult());

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SendBugFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SendBugViewModel.LogUIState.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                SendBugViewModel.LogUIState logUIState = SendBugViewModel.LogUIState.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                SendBugViewModel.LogUIState logUIState2 = SendBugViewModel.LogUIState.f;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                SendBugViewModel.LogUIState logUIState3 = SendBugViewModel.LogUIState.f;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                SendBugViewModel.LogUIState logUIState4 = SendBugViewModel.LogUIState.f;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        boolean z = Logger.a;
        y0 = Logger.Companion.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.l0 = DataBindingUtil.b(layoutInflater, R.layout.fragment_send_bug, viewGroup, false, null);
        BudsActivityViewModel budsActivityViewModelO0 = o0();
        String strX = x(R.string.send_bug);
        strX.getClass();
        budsActivityViewModelO0.j.i(strX);
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSendBugBinding) viewDataBinding).w(A());
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        View view = ((FragmentSendBugBinding) viewDataBinding2).j;
        view.getClass();
        return view;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseFragment, com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void N() {
        super.N();
        SendBugViewModel sendBugViewModelV0 = v0();
        Log.d(SendBugViewModel.n, "releaseCallbacks: ");
        BluetoothDevice bluetoothDevice = sendBugViewModelV0.i;
        if (bluetoothDevice != null) {
            DeviceClientImpl deviceClientImpl = sendBugViewModelV0.g;
            if (deviceClientImpl == null) {
                Intrinsics.f("mDeviceClientImpl");
                throw null;
            }
            Log.i("DeviceClientImpl", "unRegisterBudsLogStateListener: ");
            String address = bluetoothDevice.getAddress();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) deviceClientImpl.h.remove(address);
            if (concurrentHashMap != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    BudsLogStateListener budsLogStateListener = (BudsLogStateListener) entry.getValue();
                    AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(deviceClientImpl.a);
                    address.getClass();
                    androidBudsClientA.e(address, budsLogStateListener);
                }
            }
        }
        sendBugViewModelV0.j.i(SendBugViewModel.LogUIState.f);
        sendBugViewModelV0.l.i(Boolean.TRUE);
        AlertDialog alertDialog = this.t0;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.t0 = null;
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        w0();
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
        SendBugViewModel sendBugViewModelV0 = v0();
        BluetoothUtils bluetoothUtils = this.w0;
        if (bluetoothUtils == null) {
            Intrinsics.f("mBluetoothUtils");
            throw null;
        }
        NavArgsLazy navArgsLazy = this.v0;
        sendBugViewModelV0.i = bluetoothUtils.b(((FirmwareUpdateFragmentArgs) navArgsLazy.getValue()).a);
        v0().o();
        ViewDataBinding viewDataBinding = this.l0;
        viewDataBinding.getClass();
        ((FragmentSendBugBinding) viewDataBinding).z.setText(x(R.string.app_name) + " - " + ((FirmwareUpdateFragmentArgs) navArgsLazy.getValue()).a);
        u0();
        w0();
        LifecycleOwner lifecycleOwnerA = A();
        lifecycleOwnerA.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA), null, null, new SendBugFragment$onViewCreated$1(this, null), 3);
        LifecycleOwner lifecycleOwnerA2 = A();
        lifecycleOwnerA2.getClass();
        BuildersKt.c(LifecycleOwnerKt.a(lifecycleOwnerA2), null, null, new SendBugFragment$onViewCreated$2(this, null), 3);
        ViewDataBinding viewDataBinding2 = this.l0;
        viewDataBinding2.getClass();
        ((FragmentSendBugBinding) viewDataBinding2).A.setOnClickListener(new e2(14, this));
        v0().l.e(A(), new SendBugFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: hc
            public final /* synthetic */ SendBugFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AlertDialog alertDialog;
                String str;
                AlertDialog alertDialog2;
                AlertDialog alertDialog3;
                AlertDialog alertDialog4;
                LinearProgressIndicator linearProgressIndicator;
                LinearProgressIndicator linearProgressIndicator2;
                AlertDialog alertDialog5;
                int i2 = i;
                Unit unit = Unit.a;
                SendBugFragment sendBugFragment = this.g;
                switch (i2) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = SendBugFragment.y0;
                        ViewDataBinding viewDataBinding3 = sendBugFragment.l0;
                        viewDataBinding3.getClass();
                        MaterialButton materialButton = ((FragmentSendBugBinding) viewDataBinding3).A;
                        bool.getClass();
                        materialButton.setEnabled(bool.booleanValue());
                        return unit;
                    case 1:
                        SendBugViewModel.LogUIState logUIState = (SendBugViewModel.LogUIState) obj;
                        String str3 = SendBugFragment.y0;
                        if (logUIState == null) {
                            Log.d(str3, "SendLogUIState: null ");
                            return unit;
                        }
                        int iOrdinal = logUIState.ordinal();
                        if (iOrdinal == 0) {
                            Log.d(str3, "SendLogUIState: Idle ");
                            AlertDialog alertDialog6 = sendBugFragment.t0;
                            if (alertDialog6 != null && alertDialog6.isShowing() && (alertDialog = sendBugFragment.t0) != null) {
                                alertDialog.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            return unit;
                        }
                        if (iOrdinal == 1) {
                            Log.d(str3, "SendLogUIState: Sending ");
                            return unit;
                        }
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                Log.d(str3, "SendLogUIState: Failed ");
                                AlertDialog alertDialog7 = sendBugFragment.t0;
                                if (alertDialog7 != null && alertDialog7.isShowing() && (alertDialog3 = sendBugFragment.t0) != null) {
                                    alertDialog3.dismiss();
                                }
                                sendBugFragment.t0 = null;
                                Toast.makeText(sendBugFragment.b0(), "Failed to collect logs", 1).show();
                                return unit;
                            }
                            if (iOrdinal != 4) {
                                y5.d();
                                return null;
                            }
                            AlertDialog alertDialog8 = sendBugFragment.t0;
                            if (alertDialog8 != null && alertDialog8.isShowing() && (alertDialog4 = sendBugFragment.t0) != null) {
                                alertDialog4.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            Log.d(str3, "SendLogUIState: Logs Not Available");
                            Toast.makeText(sendBugFragment.b0(), sendBugFragment.x(R.string.logs_not_available), 0).show();
                            return unit;
                        }
                        Log.d(str3, "SendLogUIState: Done ");
                        AlertDialog alertDialog9 = sendBugFragment.t0;
                        if (alertDialog9 != null && alertDialog9.isShowing() && (alertDialog2 = sendBugFragment.t0) != null) {
                            alertDialog2.dismiss();
                        }
                        sendBugFragment.t0 = null;
                        sendBugFragment.v0().p(sendBugFragment.d0());
                        ActivityResultLauncher activityResultLauncher = sendBugFragment.x0;
                        String str4 = (String) ((BudsDetailedInfoViewModel) sendBugFragment.s0.getValue()).n1.g;
                        MotoBudsModel.Companion companion = MotoBudsModel.i;
                        if (Intrinsics.a(str4, "XT2545-1")) {
                            str = "Oboe";
                        } else if (Intrinsics.a(str4, "XT2443-1")) {
                            str = "Guitar";
                        } else if (Intrinsics.a(str4, "XT2441-1")) {
                            str = "Flute";
                        } else {
                            str = Intrinsics.a(str4, "XT2641-1") ? "Bass" : "";
                        }
                        Log.d(str3, "startMotorolaBug2GoActivity: Buds model name: ".concat(str));
                        Set set = Utils.a;
                        if (Utils.r(sendBugFragment.d0())) {
                            try {
                                Intent intent = new Intent();
                                intent.setComponent(new ComponentName("com.motorola.bug2go", "com.motorola.bug2go.StartReportActivity"));
                                intent.addFlags(268435456);
                                intent.putExtra("ISSUE_CATEGORY", str);
                                intent.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent);
                                return unit;
                            } catch (ActivityNotFoundException e) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go StartReportActivity not found!", e);
                                return unit;
                            }
                        }
                        PackageManager packageManager = sendBugFragment.d0().getPackageManager();
                        packageManager.getClass();
                        try {
                            packageManager.getPackageInfo("com.motorola.bug2go.lite", 1);
                            try {
                                Intent intent2 = new Intent();
                                intent2.setComponent(new ComponentName("com.motorola.bug2go.lite", "com.motorola.bug2go.lite.StartReportActivity"));
                                intent2.addFlags(268435456);
                                intent2.putExtra("ISSUE_CATEGORY", str);
                                intent2.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent2.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent2);
                                return unit;
                            } catch (ActivityNotFoundException e2) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go lite StartReportActivity not found!", e2);
                                return unit;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            Log.e(str3, "startMotorolaBug2GoActivity: bug2go.lite not installed!");
                            return unit;
                        }
                    default:
                        Integer num = (Integer) obj;
                        Log.d(SendBugFragment.y0, "sendProgressUI: " + num);
                        if (num.intValue() > 0 && sendBugFragment.u0 != null && Intrinsics.a(sendBugFragment.v0().l.d(), Boolean.TRUE)) {
                            if (sendBugFragment.t0 == null) {
                                sendBugFragment.u0();
                            }
                            AlertDialog alertDialog10 = sendBugFragment.t0;
                            if (alertDialog10 != null && !alertDialog10.isShowing() && (alertDialog5 = sendBugFragment.t0) != null) {
                                alertDialog5.show();
                            }
                            DialogLogProgressBinding dialogLogProgressBinding = sendBugFragment.u0;
                            if (dialogLogProgressBinding != null && (linearProgressIndicator2 = dialogLogProgressBinding.A) != null) {
                                linearProgressIndicator2.setIndeterminate(false);
                            }
                            DialogLogProgressBinding dialogLogProgressBinding2 = sendBugFragment.u0;
                            if (dialogLogProgressBinding2 != null && (linearProgressIndicator = dialogLogProgressBinding2.A) != null) {
                                linearProgressIndicator.setProgress(num.intValue());
                            }
                        }
                        return unit;
                }
            }
        }));
        final int i2 = 1;
        v0().j.e(A(), new SendBugFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: hc
            public final /* synthetic */ SendBugFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AlertDialog alertDialog;
                String str;
                AlertDialog alertDialog2;
                AlertDialog alertDialog3;
                AlertDialog alertDialog4;
                LinearProgressIndicator linearProgressIndicator;
                LinearProgressIndicator linearProgressIndicator2;
                AlertDialog alertDialog5;
                int i3 = i2;
                Unit unit = Unit.a;
                SendBugFragment sendBugFragment = this.g;
                switch (i3) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = SendBugFragment.y0;
                        ViewDataBinding viewDataBinding3 = sendBugFragment.l0;
                        viewDataBinding3.getClass();
                        MaterialButton materialButton = ((FragmentSendBugBinding) viewDataBinding3).A;
                        bool.getClass();
                        materialButton.setEnabled(bool.booleanValue());
                        return unit;
                    case 1:
                        SendBugViewModel.LogUIState logUIState = (SendBugViewModel.LogUIState) obj;
                        String str3 = SendBugFragment.y0;
                        if (logUIState == null) {
                            Log.d(str3, "SendLogUIState: null ");
                            return unit;
                        }
                        int iOrdinal = logUIState.ordinal();
                        if (iOrdinal == 0) {
                            Log.d(str3, "SendLogUIState: Idle ");
                            AlertDialog alertDialog6 = sendBugFragment.t0;
                            if (alertDialog6 != null && alertDialog6.isShowing() && (alertDialog = sendBugFragment.t0) != null) {
                                alertDialog.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            return unit;
                        }
                        if (iOrdinal == 1) {
                            Log.d(str3, "SendLogUIState: Sending ");
                            return unit;
                        }
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                Log.d(str3, "SendLogUIState: Failed ");
                                AlertDialog alertDialog7 = sendBugFragment.t0;
                                if (alertDialog7 != null && alertDialog7.isShowing() && (alertDialog3 = sendBugFragment.t0) != null) {
                                    alertDialog3.dismiss();
                                }
                                sendBugFragment.t0 = null;
                                Toast.makeText(sendBugFragment.b0(), "Failed to collect logs", 1).show();
                                return unit;
                            }
                            if (iOrdinal != 4) {
                                y5.d();
                                return null;
                            }
                            AlertDialog alertDialog8 = sendBugFragment.t0;
                            if (alertDialog8 != null && alertDialog8.isShowing() && (alertDialog4 = sendBugFragment.t0) != null) {
                                alertDialog4.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            Log.d(str3, "SendLogUIState: Logs Not Available");
                            Toast.makeText(sendBugFragment.b0(), sendBugFragment.x(R.string.logs_not_available), 0).show();
                            return unit;
                        }
                        Log.d(str3, "SendLogUIState: Done ");
                        AlertDialog alertDialog9 = sendBugFragment.t0;
                        if (alertDialog9 != null && alertDialog9.isShowing() && (alertDialog2 = sendBugFragment.t0) != null) {
                            alertDialog2.dismiss();
                        }
                        sendBugFragment.t0 = null;
                        sendBugFragment.v0().p(sendBugFragment.d0());
                        ActivityResultLauncher activityResultLauncher = sendBugFragment.x0;
                        String str4 = (String) ((BudsDetailedInfoViewModel) sendBugFragment.s0.getValue()).n1.g;
                        MotoBudsModel.Companion companion = MotoBudsModel.i;
                        if (Intrinsics.a(str4, "XT2545-1")) {
                            str = "Oboe";
                        } else if (Intrinsics.a(str4, "XT2443-1")) {
                            str = "Guitar";
                        } else if (Intrinsics.a(str4, "XT2441-1")) {
                            str = "Flute";
                        } else {
                            str = Intrinsics.a(str4, "XT2641-1") ? "Bass" : "";
                        }
                        Log.d(str3, "startMotorolaBug2GoActivity: Buds model name: ".concat(str));
                        Set set = Utils.a;
                        if (Utils.r(sendBugFragment.d0())) {
                            try {
                                Intent intent = new Intent();
                                intent.setComponent(new ComponentName("com.motorola.bug2go", "com.motorola.bug2go.StartReportActivity"));
                                intent.addFlags(268435456);
                                intent.putExtra("ISSUE_CATEGORY", str);
                                intent.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent);
                                return unit;
                            } catch (ActivityNotFoundException e) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go StartReportActivity not found!", e);
                                return unit;
                            }
                        }
                        PackageManager packageManager = sendBugFragment.d0().getPackageManager();
                        packageManager.getClass();
                        try {
                            packageManager.getPackageInfo("com.motorola.bug2go.lite", 1);
                            try {
                                Intent intent2 = new Intent();
                                intent2.setComponent(new ComponentName("com.motorola.bug2go.lite", "com.motorola.bug2go.lite.StartReportActivity"));
                                intent2.addFlags(268435456);
                                intent2.putExtra("ISSUE_CATEGORY", str);
                                intent2.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent2.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent2);
                                return unit;
                            } catch (ActivityNotFoundException e2) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go lite StartReportActivity not found!", e2);
                                return unit;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            Log.e(str3, "startMotorolaBug2GoActivity: bug2go.lite not installed!");
                            return unit;
                        }
                    default:
                        Integer num = (Integer) obj;
                        Log.d(SendBugFragment.y0, "sendProgressUI: " + num);
                        if (num.intValue() > 0 && sendBugFragment.u0 != null && Intrinsics.a(sendBugFragment.v0().l.d(), Boolean.TRUE)) {
                            if (sendBugFragment.t0 == null) {
                                sendBugFragment.u0();
                            }
                            AlertDialog alertDialog10 = sendBugFragment.t0;
                            if (alertDialog10 != null && !alertDialog10.isShowing() && (alertDialog5 = sendBugFragment.t0) != null) {
                                alertDialog5.show();
                            }
                            DialogLogProgressBinding dialogLogProgressBinding = sendBugFragment.u0;
                            if (dialogLogProgressBinding != null && (linearProgressIndicator2 = dialogLogProgressBinding.A) != null) {
                                linearProgressIndicator2.setIndeterminate(false);
                            }
                            DialogLogProgressBinding dialogLogProgressBinding2 = sendBugFragment.u0;
                            if (dialogLogProgressBinding2 != null && (linearProgressIndicator = dialogLogProgressBinding2.A) != null) {
                                linearProgressIndicator.setProgress(num.intValue());
                            }
                        }
                        return unit;
                }
            }
        }));
        final int i3 = 2;
        v0().k.e(A(), new SendBugFragment$sam$androidx_lifecycle_Observer$0(new Function1(this) { // from class: hc
            public final /* synthetic */ SendBugFragment g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AlertDialog alertDialog;
                String str;
                AlertDialog alertDialog2;
                AlertDialog alertDialog3;
                AlertDialog alertDialog4;
                LinearProgressIndicator linearProgressIndicator;
                LinearProgressIndicator linearProgressIndicator2;
                AlertDialog alertDialog5;
                int i4 = i3;
                Unit unit = Unit.a;
                SendBugFragment sendBugFragment = this.g;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        String str2 = SendBugFragment.y0;
                        ViewDataBinding viewDataBinding3 = sendBugFragment.l0;
                        viewDataBinding3.getClass();
                        MaterialButton materialButton = ((FragmentSendBugBinding) viewDataBinding3).A;
                        bool.getClass();
                        materialButton.setEnabled(bool.booleanValue());
                        return unit;
                    case 1:
                        SendBugViewModel.LogUIState logUIState = (SendBugViewModel.LogUIState) obj;
                        String str3 = SendBugFragment.y0;
                        if (logUIState == null) {
                            Log.d(str3, "SendLogUIState: null ");
                            return unit;
                        }
                        int iOrdinal = logUIState.ordinal();
                        if (iOrdinal == 0) {
                            Log.d(str3, "SendLogUIState: Idle ");
                            AlertDialog alertDialog6 = sendBugFragment.t0;
                            if (alertDialog6 != null && alertDialog6.isShowing() && (alertDialog = sendBugFragment.t0) != null) {
                                alertDialog.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            return unit;
                        }
                        if (iOrdinal == 1) {
                            Log.d(str3, "SendLogUIState: Sending ");
                            return unit;
                        }
                        if (iOrdinal != 2) {
                            if (iOrdinal == 3) {
                                Log.d(str3, "SendLogUIState: Failed ");
                                AlertDialog alertDialog7 = sendBugFragment.t0;
                                if (alertDialog7 != null && alertDialog7.isShowing() && (alertDialog3 = sendBugFragment.t0) != null) {
                                    alertDialog3.dismiss();
                                }
                                sendBugFragment.t0 = null;
                                Toast.makeText(sendBugFragment.b0(), "Failed to collect logs", 1).show();
                                return unit;
                            }
                            if (iOrdinal != 4) {
                                y5.d();
                                return null;
                            }
                            AlertDialog alertDialog8 = sendBugFragment.t0;
                            if (alertDialog8 != null && alertDialog8.isShowing() && (alertDialog4 = sendBugFragment.t0) != null) {
                                alertDialog4.dismiss();
                            }
                            sendBugFragment.t0 = null;
                            Log.d(str3, "SendLogUIState: Logs Not Available");
                            Toast.makeText(sendBugFragment.b0(), sendBugFragment.x(R.string.logs_not_available), 0).show();
                            return unit;
                        }
                        Log.d(str3, "SendLogUIState: Done ");
                        AlertDialog alertDialog9 = sendBugFragment.t0;
                        if (alertDialog9 != null && alertDialog9.isShowing() && (alertDialog2 = sendBugFragment.t0) != null) {
                            alertDialog2.dismiss();
                        }
                        sendBugFragment.t0 = null;
                        sendBugFragment.v0().p(sendBugFragment.d0());
                        ActivityResultLauncher activityResultLauncher = sendBugFragment.x0;
                        String str4 = (String) ((BudsDetailedInfoViewModel) sendBugFragment.s0.getValue()).n1.g;
                        MotoBudsModel.Companion companion = MotoBudsModel.i;
                        if (Intrinsics.a(str4, "XT2545-1")) {
                            str = "Oboe";
                        } else if (Intrinsics.a(str4, "XT2443-1")) {
                            str = "Guitar";
                        } else if (Intrinsics.a(str4, "XT2441-1")) {
                            str = "Flute";
                        } else {
                            str = Intrinsics.a(str4, "XT2641-1") ? "Bass" : "";
                        }
                        Log.d(str3, "startMotorolaBug2GoActivity: Buds model name: ".concat(str));
                        Set set = Utils.a;
                        if (Utils.r(sendBugFragment.d0())) {
                            try {
                                Intent intent = new Intent();
                                intent.setComponent(new ComponentName("com.motorola.bug2go", "com.motorola.bug2go.StartReportActivity"));
                                intent.addFlags(268435456);
                                intent.putExtra("ISSUE_CATEGORY", str);
                                intent.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent);
                                return unit;
                            } catch (ActivityNotFoundException e) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go StartReportActivity not found!", e);
                                return unit;
                            }
                        }
                        PackageManager packageManager = sendBugFragment.d0().getPackageManager();
                        packageManager.getClass();
                        try {
                            packageManager.getPackageInfo("com.motorola.bug2go.lite", 1);
                            try {
                                Intent intent2 = new Intent();
                                intent2.setComponent(new ComponentName("com.motorola.bug2go.lite", "com.motorola.bug2go.lite.StartReportActivity"));
                                intent2.addFlags(268435456);
                                intent2.putExtra("ISSUE_CATEGORY", str);
                                intent2.putExtra("DESCRIPTION", "Oboe firmware logs");
                                intent2.putExtra("SUMMARY", "Bug");
                                activityResultLauncher.a(intent2);
                                return unit;
                            } catch (ActivityNotFoundException e2) {
                                Log.e(str3, "startMotorolaBug2GoActivity: bug2go lite StartReportActivity not found!", e2);
                                return unit;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                            Log.e(str3, "startMotorolaBug2GoActivity: bug2go.lite not installed!");
                            return unit;
                        }
                    default:
                        Integer num = (Integer) obj;
                        Log.d(SendBugFragment.y0, "sendProgressUI: " + num);
                        if (num.intValue() > 0 && sendBugFragment.u0 != null && Intrinsics.a(sendBugFragment.v0().l.d(), Boolean.TRUE)) {
                            if (sendBugFragment.t0 == null) {
                                sendBugFragment.u0();
                            }
                            AlertDialog alertDialog10 = sendBugFragment.t0;
                            if (alertDialog10 != null && !alertDialog10.isShowing() && (alertDialog5 = sendBugFragment.t0) != null) {
                                alertDialog5.show();
                            }
                            DialogLogProgressBinding dialogLogProgressBinding = sendBugFragment.u0;
                            if (dialogLogProgressBinding != null && (linearProgressIndicator2 = dialogLogProgressBinding.A) != null) {
                                linearProgressIndicator2.setIndeterminate(false);
                            }
                            DialogLogProgressBinding dialogLogProgressBinding2 = sendBugFragment.u0;
                            if (dialogLogProgressBinding2 != null && (linearProgressIndicator = dialogLogProgressBinding2.A) != null) {
                                linearProgressIndicator.setProgress(num.intValue());
                            }
                        }
                        return unit;
                }
            }
        }));
    }

    @Override // com.motorola.motobuds.ui.fragment.BaseCoreFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        w0();
    }

    public final void u0() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(d0(), 0);
        LayoutInflater layoutInflaterT = t();
        int i = DialogLogProgressBinding.B;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        DialogLogProgressBinding dialogLogProgressBinding = (DialogLogProgressBinding) ViewDataBinding.m(layoutInflaterT, R.layout.dialog_log_progress, null, false, null);
        this.u0 = dialogLogProgressBinding;
        materialAlertDialogBuilder.e(dialogLogProgressBinding != null ? dialogLogProgressBinding.j : null);
        AlertController.AlertParams alertParams = materialAlertDialogBuilder.a;
        alertParams.k = true;
        alertParams.l = new t8(1, this);
        this.t0 = materialAlertDialogBuilder.a();
    }

    public final SendBugViewModel v0() {
        return (SendBugViewModel) this.r0.getValue();
    }

    public final void w0() {
        FragmentSendBugBinding fragmentSendBugBinding;
        WindowStateManager.WindowState windowState;
        StateFlow stateFlow;
        Context contextS = s();
        if (contextS == null || (fragmentSendBugBinding = (FragmentSendBugBinding) this.l0) == null) {
            return;
        }
        MaterialButton materialButton = fragmentSendBugBinding.A;
        FragmentActivity fragmentActivityE = e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        BaseViewModel baseViewModelH = baseActivity != null ? baseActivity.H() : null;
        if (baseViewModelH == null || (stateFlow = baseViewModelH.h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        int dimensionPixelSize = PostureState.Companion.a(contextS, windowState).c() ? 0 : w().getDimensionPixelSize(R.dimen.margin_54dp);
        ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.bottomMargin == dimensionPixelSize) {
            return;
        }
        marginLayoutParams.bottomMargin = dimensionPixelSize;
        materialButton.setLayoutParams(marginLayoutParams);
    }
}
