package com.motorola.motobuds.viewmodel;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/viewmodel/FirmwareUpdateViewModel;", "Landroidx/lifecycle/ViewModel;", "Companion", "FirmwareState", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FirmwareUpdateViewModel extends ViewModel {
    public static final String t;
    public final FirmwareController g;
    public BudsDatabaseManager h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public FirmwareUpgradeData k;
    public BluetoothDevice l;
    public FirmwareDevice m;
    public final LinkedList n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public boolean q;
    public boolean r;
    public final FirmwareUpdateViewModel$mFirmwareStateCallback$1 s;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/FirmwareUpdateViewModel$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/FirmwareUpdateViewModel$FirmwareState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class FirmwareState {
        public static final FirmwareState f;
        public static final FirmwareState g;
        public static final FirmwareState h;
        public static final FirmwareState i;
        public static final FirmwareState j;
        public static final FirmwareState k;
        public static final FirmwareState l;
        public static final FirmwareState m;
        public static final FirmwareState n;
        public static final /* synthetic */ FirmwareState[] o;
        public static final /* synthetic */ EnumEntries p;

        static {
            FirmwareState firmwareState = new FirmwareState("IDLE", 0);
            f = firmwareState;
            FirmwareState firmwareState2 = new FirmwareState("CHECKING", 1);
            g = firmwareState2;
            FirmwareState firmwareState3 = new FirmwareState("CHECKING_FAIL", 2);
            h = firmwareState3;
            FirmwareState firmwareState4 = new FirmwareState("NEW_FIRMWARE_AVAILABLE", 3);
            i = firmwareState4;
            FirmwareState firmwareState5 = new FirmwareState("NEW_FIRMWARE_UNAVAILABLE", 4);
            j = firmwareState5;
            FirmwareState firmwareState6 = new FirmwareState("DOWNLOADED", 5);
            k = firmwareState6;
            FirmwareState firmwareState7 = new FirmwareState("DOWNLOAD_FAILED", 6);
            l = firmwareState7;
            FirmwareState firmwareState8 = new FirmwareState("INSTALLED", 7);
            m = firmwareState8;
            FirmwareState firmwareState9 = new FirmwareState("INSTALL_FAILED", 8);
            n = firmwareState9;
            FirmwareState[] firmwareStateArr = {firmwareState, firmwareState2, firmwareState3, firmwareState4, firmwareState5, firmwareState6, firmwareState7, firmwareState8, firmwareState9};
            o = firmwareStateArr;
            p = EnumEntriesKt.a(firmwareStateArr);
        }

        public static FirmwareState valueOf(String str) {
            return (FirmwareState) Enum.valueOf(FirmwareState.class, str);
        }

        public static FirmwareState[] values() {
            return (FirmwareState[]) o.clone();
        }
    }

    static {
        boolean z = Logger.a;
        t = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$mFirmwareStateCallback$1] */
    public FirmwareUpdateViewModel(FirmwareController firmwareController) {
        firmwareController.getClass();
        this.g = firmwareController;
        this.i = new MutableLiveData();
        this.j = new MutableLiveData();
        this.n = new LinkedList();
        this.o = new MutableLiveData(FirmwareState.f);
        this.p = new MutableLiveData();
        this.r = true;
        this.s = new FirmwareStateCallback() { // from class: com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$mFirmwareStateCallback$1
            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void a(FirmwareDevice firmwareDevice, int i) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onCheckFail: device: " + firmwareDevice);
                    firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.h);
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void b(FirmwareDevice firmwareDevice) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onCheckingUpdate: device: " + firmwareDevice);
                    firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.g);
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void c(FirmwareDevice firmwareDevice, boolean z) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onDownload: device: " + firmwareDevice + ", success: " + z);
                    if (z) {
                        firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.k);
                    }
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void d(FirmwareDevice firmwareDevice) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onInstallFail: device: " + firmwareDevice);
                    firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.n);
                    firmwareUpdateViewModel.q = false;
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void e(FirmwareDevice firmwareDevice, FirmwareUpgradeData firmwareUpgradeData, boolean z) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onUpdateAvailable: device: " + firmwareDevice + ", available: " + z + ", data: " + (firmwareUpgradeData != null ? firmwareUpgradeData.a : null));
                    firmwareUpdateViewModel.k = firmwareUpgradeData;
                    if (z) {
                        firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.i);
                    } else {
                        firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.j);
                    }
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void f(FirmwareDevice firmwareDevice) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                BluetoothDevice bluetoothDevice = this.a.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onIdle: device: " + firmwareDevice);
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void g(FirmwareDevice firmwareDevice) {
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onDownloadFail: device: " + firmwareDevice);
                    firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.l);
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void h(FirmwareDevice firmwareDevice, int i) {
                firmwareDevice.getClass();
                String str = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    firmwareUpdateViewModel.q = true;
                    firmwareUpdateViewModel.p.i(Integer.valueOf(i));
                }
            }

            @Override // com.motorola.buds.core.firmware.FirmwareStateCallback
            public final void i(FirmwareDevice firmwareDevice) {
                String str;
                firmwareDevice.getClass();
                String str2 = firmwareDevice.a.a;
                FirmwareUpdateViewModel firmwareUpdateViewModel = this.a;
                BluetoothDevice bluetoothDevice = firmwareUpdateViewModel.l;
                if (Intrinsics.a(str2, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                    Log.d(FirmwareUpdateViewModel.t, "onInstall: device: " + firmwareDevice + ", success: true");
                    firmwareUpdateViewModel.p.i(100);
                    FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateViewModel.k;
                    if (firmwareUpgradeData != null && (str = firmwareUpgradeData.a) != null) {
                        firmwareUpdateViewModel.i.i(str);
                    }
                    firmwareUpdateViewModel.t(FirmwareUpdateViewModel.FirmwareState.m);
                    firmwareUpdateViewModel.q = false;
                }
            }
        };
    }

    public static final String o(FirmwareUpdateViewModel firmwareUpdateViewModel, Context context, long j) {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "timestamp is " + j);
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        calendar.setTimeInMillis(j);
        int i = calendar.get(5);
        int i2 = Calendar.getInstance(Locale.getDefault()).get(5);
        String str = DateFormat.getTimeFormat(context).format(calendar.getTime());
        if (i == i2) {
            String string = context.getString(R.string.last_updated_today, str);
            string.getClass();
            return string;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 86400000;
        if (((int) jCurrentTimeMillis) <= 1) {
            String string2 = context.getString(R.string.last_updated_yesterday, str);
            string2.getClass();
            return string2;
        }
        if (jCurrentTimeMillis < 7) {
            String string3 = context.getString(R.string.last_updated_days_ago, Long.valueOf(jCurrentTimeMillis));
            string3.getClass();
            return string3;
        }
        if (jCurrentTimeMillis < 14) {
            String string4 = context.getString(R.string.last_updated_week_ago, Long.valueOf(jCurrentTimeMillis / 7));
            string4.getClass();
            return string4;
        }
        if (jCurrentTimeMillis < 30) {
            String string5 = context.getString(R.string.last_updated_weeks_ago, Long.valueOf(jCurrentTimeMillis / 7));
            string5.getClass();
            return string5;
        }
        if (jCurrentTimeMillis < 60) {
            String string6 = context.getString(R.string.last_updated_month_ago, Long.valueOf(jCurrentTimeMillis / 30));
            string6.getClass();
            return string6;
        }
        if (jCurrentTimeMillis < 365) {
            String string7 = context.getString(R.string.last_updated_months_ago, Long.valueOf(jCurrentTimeMillis / 30));
            string7.getClass();
            return string7;
        }
        String string8 = context.getString(R.string.last_updated_years_ago);
        string8.getClass();
        return string8;
    }

    public final void p(boolean z, boolean z2) {
        FirmwareDevice firmwareDevice = this.m;
        if (firmwareDevice != null) {
            boolean z3 = this.q;
            String str = t;
            if (z3) {
                Log.d(str, "checkFirmwareUpdate: firmware already installing!!");
                return;
            }
            e3.A("checkFirmwareUpdate: notifyCheckStates: ", str, z);
            this.r = z;
            t(FirmwareState.g);
            this.g.f(firmwareDevice, z2);
        }
    }

    public final void q(Context context) {
        Context applicationContext = context.getApplicationContext();
        FirmwareDevice firmwareDevice = this.m;
        if (firmwareDevice != null) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new FirmwareUpdateViewModel$setBudsVersionData$1$1(this, firmwareDevice, applicationContext, null), 2);
        }
    }

    public final void r(FirmwareController.InstallError installError) {
        Log.d(t, "stopFirmwareInstall: " + installError);
        FirmwareDevice firmwareDevice = this.m;
        if (firmwareDevice != null) {
            this.g.t(firmwareDevice.a.a, installError);
            this.q = false;
        }
    }

    public final void s(Context context) {
        Log.d(t, "updateFirmwareDetails: ");
        Context applicationContext = context.getApplicationContext();
        FirmwareDevice firmwareDevice = this.m;
        if (firmwareDevice != null) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new FirmwareUpdateViewModel$updateFirmwareDetails$1$1(this, firmwareDevice, applicationContext, null), 2);
        }
    }

    public final void t(FirmwareState firmwareState) {
        LinkedList linkedList = this.n;
        linkedList.add(firmwareState);
        if (linkedList.size() == 1) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new FirmwareUpdateViewModel$updateFirmwareState$1(this, null), 2);
        }
    }
}
