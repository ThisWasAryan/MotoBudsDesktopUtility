package com.motorola.motobuds.viewmodel;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsLogStateListener;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.DeviceClientImpl$registerBudsLogStateListener$kmpListener$1;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/viewmodel/SendBugViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Companion", "LogUIState", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SendBugViewModel extends ViewModel {
    public static final String n;
    public DeviceClientImpl g;
    public BudsDatabaseManager h;
    public BluetoothDevice i;
    public final MutableLiveData j = new MutableLiveData(LogUIState.f);
    public final MutableLiveData k = new MutableLiveData();
    public final MutableLiveData l = new MutableLiveData(Boolean.TRUE);
    public final SendBugViewModel$mBudsLogStateListener$1 m = new BudsLogStateListener() { // from class: com.motorola.motobuds.viewmodel.SendBugViewModel$mBudsLogStateListener$1
        @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
        public final void a(CommonBluetoothDevice commonBluetoothDevice) {
            commonBluetoothDevice.getClass();
            Log.i(SendBugViewModel.n, "onLogsSendFailed: ");
            SendBugViewModel sendBugViewModel = this.a;
            sendBugViewModel.j.i(SendBugViewModel.LogUIState.i);
            sendBugViewModel.l.i(Boolean.TRUE);
        }

        @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
        public final void b(CommonBluetoothDevice commonBluetoothDevice) {
            commonBluetoothDevice.getClass();
            Log.i(SendBugViewModel.n, "onLogsNotAvailable: ");
            SendBugViewModel sendBugViewModel = this.a;
            sendBugViewModel.j.i(SendBugViewModel.LogUIState.j);
            sendBugViewModel.l.i(Boolean.TRUE);
        }

        @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
        public final void c(CommonBluetoothDevice commonBluetoothDevice) {
            commonBluetoothDevice.getClass();
            Log.i(SendBugViewModel.n, "onLogsCompleted: ");
            SendBugViewModel sendBugViewModel = this.a;
            sendBugViewModel.j.i(SendBugViewModel.LogUIState.h);
            sendBugViewModel.l.i(Boolean.TRUE);
        }

        @Override // com.motorola.budslib.kmp.sdk.BudsLogStateListener
        public final void d(CommonBluetoothDevice commonBluetoothDevice, int i) {
            commonBluetoothDevice.getClass();
            Log.i(SendBugViewModel.n, "onLogsStarted: progress:  ");
            SendBugViewModel sendBugViewModel = this.a;
            sendBugViewModel.j.i(SendBugViewModel.LogUIState.g);
            sendBugViewModel.k.i(Integer.valueOf(i));
            String str = commonBluetoothDevice.a;
            BluetoothDevice bluetoothDevice = sendBugViewModel.i;
            if (Intrinsics.a(str, bluetoothDevice != null ? bluetoothDevice.getAddress() : null)) {
                return;
            }
            sendBugViewModel.l.i(Boolean.FALSE);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/viewmodel/SendBugViewModel$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/SendBugViewModel$LogUIState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class LogUIState {
        public static final LogUIState f;
        public static final LogUIState g;
        public static final LogUIState h;
        public static final LogUIState i;
        public static final LogUIState j;
        public static final /* synthetic */ LogUIState[] k;
        public static final /* synthetic */ EnumEntries l;

        static {
            LogUIState logUIState = new LogUIState("IDLE", 0);
            f = logUIState;
            LogUIState logUIState2 = new LogUIState("SENDING", 1);
            g = logUIState2;
            LogUIState logUIState3 = new LogUIState("DONE", 2);
            h = logUIState3;
            LogUIState logUIState4 = new LogUIState("SEND_FAILED", 3);
            i = logUIState4;
            LogUIState logUIState5 = new LogUIState("NOT_AVAILABLE", 4);
            j = logUIState5;
            LogUIState[] logUIStateArr = {logUIState, logUIState2, logUIState3, logUIState4, logUIState5};
            k = logUIStateArr;
            l = EnumEntriesKt.a(logUIStateArr);
        }

        public static LogUIState valueOf(String str) {
            return (LogUIState) Enum.valueOf(LogUIState.class, str);
        }

        public static LogUIState[] values() {
            return (LogUIState[]) k.clone();
        }
    }

    static {
        boolean z = Logger.a;
        n = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.motorola.motobuds.viewmodel.SendBugViewModel$mBudsLogStateListener$1] */
    @Inject
    public SendBugViewModel() {
    }

    public final void o() {
        Object objPutIfAbsent;
        Log.d(n, "addCallbacks: SendBugViewModel bluetoothDevice: " + this.i);
        BluetoothDevice bluetoothDevice = this.i;
        if (bluetoothDevice != null) {
            DeviceClientImpl deviceClientImpl = this.g;
            if (deviceClientImpl == null) {
                Intrinsics.f("mDeviceClientImpl");
                throw null;
            }
            SendBugViewModel$mBudsLogStateListener$1 sendBugViewModel$mBudsLogStateListener$1 = this.m;
            sendBugViewModel$mBudsLogStateListener$1.getClass();
            Log.i("DeviceClientImpl", "registerBudsLogStateListener: ");
            String address = bluetoothDevice.getAddress();
            DeviceClientImpl$registerBudsLogStateListener$kmpListener$1 deviceClientImpl$registerBudsLogStateListener$kmpListener$1 = new DeviceClientImpl$registerBudsLogStateListener$kmpListener$1(sendBugViewModel$mBudsLogStateListener$1);
            ConcurrentHashMap concurrentHashMap = deviceClientImpl.h;
            Object concurrentHashMap2 = concurrentHashMap.get(address);
            if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(address, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
                concurrentHashMap2 = objPutIfAbsent;
            }
            ((ConcurrentHashMap) concurrentHashMap2).put(sendBugViewModel$mBudsLogStateListener$1, deviceClientImpl$registerBudsLogStateListener$kmpListener$1);
            AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(deviceClientImpl.a);
            address.getClass();
            Log.i("AndroidBudsClient", "registerLogStateListener proxy called for device: ".concat(address));
            synchronized (androidBudsClientA.b) {
                BudsSession budsSessionB = androidBudsClientA.a.b(address);
                if (budsSessionB != null) {
                    BudsLogger.a(budsSessionB.b, "registerLogStateListener requested");
                    budsSessionB.d.w = deviceClientImpl$registerBudsLogStateListener$kmpListener$1;
                }
            }
        }
    }

    public final void p(Context context) {
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new SendBugViewModel$saveVersionInfo$1(this, context, null), 2);
    }
}
