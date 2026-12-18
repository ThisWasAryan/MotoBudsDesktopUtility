package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsInitConnectListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import defpackage.e3;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/BudsListenManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsListenManager {
    public static String e;
    public DeviceClientImpl a;
    public MotoBudsPreferencesManager b;
    public BudsDatabaseManager c;
    public BluetoothUtils d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/BudsListenManager$Companion;", "", "", "btBindInprogress", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x0027, please report this as an issue */
    public final void a(BluetoothDevice bluetoothDevice, boolean z) {
        if (z) {
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "Call for addDevice");
            DeviceClientImpl deviceClientImplC = c();
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
            Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] addDevice: Called for device=" + bluetoothDevice.getAddress() + ", name=" + bluetoothDevice.getName());
            Log.d(Logger.Companion.a(), "[addDevice] Entry point - router received device: " + bluetoothDevice + " (name=" + bluetoothDevice.getName() + ", address=" + bluetoothDevice.getAddress() + ")");
            Handler handler = new Handler(Looper.getMainLooper());
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new DeviceClientImpl$addDevice$1(bluetoothDevice, deviceClientImplC, handler, null), 3);
        } else {
            DeviceClientImpl deviceClientImplC2 = c();
            String address = bluetoothDevice.getAddress();
            address.getClass();
            if (deviceClientImplC2.i(address) != null) {
                DeviceClientImpl deviceClientImplC3 = c();
                String address2 = bluetoothDevice.getAddress();
                address2.getClass();
                if (deviceClientImplC3.n(address2) != 2) {
                    boolean z3 = Logger.a;
                    Log.d(Logger.Companion.a(), "Call for addDevice");
                    DeviceClientImpl deviceClientImplC4 = c();
                    BudsStateListenerClient budsStateListenerClient2 = BudsStateListenerClient.a;
                    BudsConfigListenerClient budsConfigListenerClient2 = BudsConfigListenerClient.a;
                    Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] addDevice: Called for device=" + bluetoothDevice.getAddress() + ", name=" + bluetoothDevice.getName());
                    Log.d(Logger.Companion.a(), "[addDevice] Entry point - router received device: " + bluetoothDevice + " (name=" + bluetoothDevice.getName() + ", address=" + bluetoothDevice.getAddress() + ")");
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    DefaultScheduler defaultScheduler2 = Dispatchers.a;
                    BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new DeviceClientImpl$addDevice$1(bluetoothDevice, deviceClientImplC4, handler2, null), 3);
                }
            } else {
                boolean z4 = Logger.a;
                Log.d(Logger.Companion.a(), "Call for addDevice");
                DeviceClientImpl deviceClientImplC5 = c();
                BudsStateListenerClient budsStateListenerClient3 = BudsStateListenerClient.a;
                BudsConfigListenerClient budsConfigListenerClient3 = BudsConfigListenerClient.a;
                Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] addDevice: Called for device=" + bluetoothDevice.getAddress() + ", name=" + bluetoothDevice.getName());
                Log.d(Logger.Companion.a(), "[addDevice] Entry point - router received device: " + bluetoothDevice + " (name=" + bluetoothDevice.getName() + ", address=" + bluetoothDevice.getAddress() + ")");
                Handler handler3 = new Handler(Looper.getMainLooper());
                DefaultScheduler defaultScheduler3 = Dispatchers.a;
                BuildersKt.c(CoroutineScopeKt.a(DefaultIoScheduler.h), null, null, new DeviceClientImpl$addDevice$1(bluetoothDevice, deviceClientImplC5, handler3, null), 3);
            }
        }
        DefaultScheduler defaultScheduler4 = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        BuildersKt.c(CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA)), null, null, new BudsListenManager$addDevice$1(this, bluetoothDevice, null), 3);
        DeviceClientImpl deviceClientImplC6 = c();
        String address3 = bluetoothDevice.getAddress();
        address3.getClass();
        int iN = deviceClientImplC6.n(address3);
        boolean z5 = Logger.a;
        e3.y("state is  ", iN, Logger.Companion.a());
        if (iN != 1) {
            if (iN != 2) {
                return;
            }
            BudsInitConnectListenerClient.a.a(bluetoothDevice);
        } else {
            Log.d(Logger.Companion.a(), "state is  " + iN + ", do not do anything");
        }
    }

    public final void b() {
        if (c().i && BudsInitConnectListenerClient.b.size() == 0 && BudsStateListenerClient.b.size() == 0 && BudsConfigListenerClient.b.size() == 0) {
            c().d();
            e = null;
        }
    }

    public final DeviceClientImpl c() {
        DeviceClientImpl deviceClientImpl = this.a;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mDeviceClientImpl");
        throw null;
    }
}
