package com.motorola.budslib.kmp.bluetooth.gatt;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import defpackage.e3;
import defpackage.j;
import defpackage.k;
import defpackage.k0;
import defpackage.l;
import defpackage.l0;
import defpackage.o;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/AndroidBudsGattTransport;", "Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidBudsGattTransport implements BudsBluetoothTransport {
    public final Context a;
    public final BluetoothAdapter b;
    public final PermissionGuard c;
    public final ConnectionStateMachine d;
    public final GattOperationQueue e;
    public final CharacteristicRepository f;
    public final ReadyStateChecker g;
    public final HandshakeManager h;
    public BluetoothGatt i;
    public final CopyOnWriteArrayList j;
    public AndroidDfuTransport k;
    public final Set l;
    public final ContextScope m;
    public final GattCallbackDispatcher n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/AndroidBudsGattTransport$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "MTU_MAX", "I", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AndroidBudsGattTransport(Context context, CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        this.a = context;
        Object systemService = context.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        this.b = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        PermissionGuard permissionGuard = new PermissionGuard(context);
        this.c = permissionGuard;
        ConnectionStateMachine connectionStateMachine = new ConnectionStateMachine(new k0(this, 0));
        this.d = connectionStateMachine;
        GattOperationQueue gattOperationQueue = new GattOperationQueue(permissionGuard);
        this.e = gattOperationQueue;
        this.f = new CharacteristicRepository();
        ReadyStateChecker readyStateChecker = new ReadyStateChecker(new o(2, this));
        this.g = readyStateChecker;
        HandshakeManager handshakeManager = new HandshakeManager(commonBluetoothDevice, new l0(this, 0));
        this.h = handshakeManager;
        NotificationRegistrar notificationRegistrar = new NotificationRegistrar(permissionGuard, gattOperationQueue);
        this.j = new CopyOnWriteArrayList();
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        this.l = setSynchronizedSet;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MainCoroutineDispatcher mainCoroutineDispatcher = MainDispatcherLoader.a;
        CompletableJob completableJobB = SupervisorKt.b();
        mainCoroutineDispatcher.getClass();
        this.m = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(mainCoroutineDispatcher, completableJobB));
        setSynchronizedSet.getClass();
        GattCallbackDispatcher gattCallbackDispatcher = new GattCallbackDispatcher(connectionStateMachine, gattOperationQueue, readyStateChecker, handshakeManager, permissionGuard, notificationRegistrar, setSynchronizedSet, new k(2), new l0(this, 1), new k0(this, 1), new k0(this, 2));
        gattCallbackDispatcher.m = this;
        this.n = gattCallbackDispatcher;
    }

    public static boolean i(String str) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = "fc9d9fff-4899-11ee-be56-0242ac120002".toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase.equals(lowerCase2) || l.C("77777777-7777-7777-7777-777777777777", locale, lowerCase);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void a() {
        Log.i("AndroidBudsGattTransport", "[BLE-FLOW] disconnect requested, mGatt=" + this.i);
        JobKt.d(this.m.f);
        if (this.c.a()) {
            BluetoothGatt bluetoothGatt = this.i;
            if (bluetoothGatt != null) {
                bluetoothGatt.disconnect();
            }
        } else {
            Log.e("AndroidBudsGattTransport", "[BLE-FLOW] Cannot disconnect: BLUETOOTH_CONNECT permission missing", null);
        }
        ReadyStateChecker readyStateChecker = this.g;
        readyStateChecker.b = false;
        readyStateChecker.c = false;
        HandshakeManager handshakeManager = this.h;
        handshakeManager.c.set(false);
        handshakeManager.d = null;
        this.l.clear();
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final int b(String str) {
        str.getClass();
        if (!this.c.a()) {
            Log.e("AndroidBudsGattTransport", "[BLE-FLOW] Cannot connect: BLUETOOTH_CONNECT permission not granted", null);
            return -1;
        }
        BluetoothGatt bluetoothGatt = this.i;
        ConnectionStateMachine connectionStateMachine = this.d;
        if (bluetoothGatt != null) {
            Log.i("AndroidBudsGattTransport", "[BLE-FLOW] connect: Existing mGatt found. Closing and nullifying for a fresh connection.");
            try {
                BluetoothGatt bluetoothGatt2 = this.i;
                if (bluetoothGatt2 != null) {
                    bluetoothGatt2.disconnect();
                }
            } catch (Exception e) {
                Log.e("AndroidBudsGattTransport", "Error disconnecting existing gatt", e);
            }
            try {
                BluetoothGatt bluetoothGatt3 = this.i;
                if (bluetoothGatt3 != null) {
                    bluetoothGatt3.close();
                }
            } catch (Exception e2) {
                Log.e("AndroidBudsGattTransport", "Error closing existing gatt", e2);
            }
            this.i = null;
        } else if (connectionStateMachine.a() != BudsBluetoothTransport.State.f) {
            Log.i("AndroidBudsGattTransport", "[BLE-FLOW] connect() ignored: already in state " + connectionStateMachine.a());
            return -1;
        }
        BluetoothAdapter bluetoothAdapter = this.b;
        if (bluetoothAdapter == null) {
            j.m("BluetoothAdapter is not initialized");
            return 0;
        }
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        remoteDevice.getClass();
        Log.i("AndroidBudsGattTransport", "[BLE-FLOW] connect: address=" + remoteDevice.getAddress() + ", currentState=" + connectionStateMachine.a());
        connectionStateMachine.b(ConnectionState.Connecting.a, 0);
        ReadyStateChecker readyStateChecker = this.g;
        readyStateChecker.b = false;
        readyStateChecker.c = false;
        HandshakeManager handshakeManager = this.h;
        handshakeManager.c.set(false);
        handshakeManager.d = null;
        this.l.clear();
        boolean zIsLe2MPhySupported = bluetoothAdapter.isLe2MPhySupported();
        Context context = this.a;
        if (zIsLe2MPhySupported) {
            this.i = remoteDevice.connectGatt(context, false, this.n, 2, 2, null);
        } else {
            this.i = remoteDevice.connectGatt(context, false, this.n, 2);
        }
        return this.i != null ? 0 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f A[PHI: r9
  0x008f: PHI (r9v6 java.lang.String) = (r9v4 java.lang.String), (r9v5 java.lang.String) binds: [B:22:0x008d, B:28:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final int c(byte[] bArr, String str, Boolean bool) {
        BluetoothGattCharacteristic characteristic;
        bArr.getClass();
        BluetoothGatt bluetoothGatt = this.i;
        if (bluetoothGatt == null) {
            Log.e("AndroidBudsGattTransport", "[BLE-FLOW] writeData failed: mGatt is null", null);
            return -1;
        }
        String str2 = "fc9d9ff2-4899-11ee-be56-0242ac120002";
        if (str == null) {
            str = "fc9d9ff2-4899-11ee-be56-0242ac120002";
        }
        int i = 1;
        String strJ = ArraysKt.J(bArr, "", new k(1), 30);
        StringBuilder sbQ = e3.q("[BLE-FLOW] writeData requested: char=", bArr.length, str, ", length=", ", bytes=[");
        sbQ.append(strJ);
        sbQ.append("]");
        BudsLogger.a("AndroidBudsGattTransport", sbQ.toString());
        this.f.getClass();
        UUID uuidFromString = UUID.fromString(str);
        Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
        do {
            if (!it.hasNext()) {
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = "fc9d9ff0-4899-11ee-be56-0242ac120002".toLowerCase(locale);
                lowerCase2.getClass();
                if (lowerCase.equals(lowerCase2)) {
                    str2 = "00009ff0-4899-11ee-be56-0242ac120002";
                } else if (l.C("00009ff0-4899-11ee-be56-0242ac120002", locale, lowerCase)) {
                    str2 = "fc9d9ff0-4899-11ee-be56-0242ac120002";
                } else {
                    String str3 = "00009ff2-4899-11ee-be56-0242ac120002";
                    if (l.C("fc9d9ff2-4899-11ee-be56-0242ac120002", locale, lowerCase)) {
                        str2 = str3;
                    } else if (!l.C("00009ff2-4899-11ee-be56-0242ac120002", locale, lowerCase)) {
                        str2 = "fc9d9fff-4899-11ee-be56-0242ac120002";
                        str3 = "77777777-7777-7777-7777-777777777777";
                        if (l.C("fc9d9fff-4899-11ee-be56-0242ac120002", locale, lowerCase)) {
                            str2 = str3;
                        } else if (!l.C("77777777-7777-7777-7777-777777777777", locale, lowerCase)) {
                            str2 = null;
                        }
                    }
                }
                if (str2 == null) {
                    characteristic = null;
                    break;
                }
                BudsLogger.a("AndroidBudsGattTransport", "Characteristic " + str + " not found, trying fallback " + str2);
                UUID uuidFromString2 = UUID.fromString(str2);
                Iterator<BluetoothGattService> it2 = bluetoothGatt.getServices().iterator();
                do {
                    if (!it2.hasNext()) {
                        characteristic = null;
                        break;
                    }
                    characteristic = it2.next().getCharacteristic(uuidFromString2);
                } while (characteristic == null);
            } else {
                characteristic = it.next().getCharacteristic(uuidFromString);
            }
        } while (characteristic == null);
        if (characteristic == null) {
            Log.e("AndroidBudsGattTransport", "[BLE-FLOW] writeData failed: Characteristic " + str + " not found", null);
            return -1;
        }
        if (bool == null ? (characteristic.getProperties() & 4) == 0 : bool.booleanValue()) {
            i = 2;
        }
        BudsLogger.a("AndroidBudsGattTransport", "[BLE-FLOW] Queuing write request to char: " + str + " with writeType: " + i);
        GattOperationQueue.GattRequest.WriteCharacteristic writeCharacteristic = new GattOperationQueue.GattRequest.WriteCharacteristic(characteristic, bArr, i);
        GattOperationQueue gattOperationQueue = this.e;
        gattOperationQueue.getClass();
        gattOperationQueue.b.add(writeCharacteristic);
        gattOperationQueue.a(bluetoothGatt);
        return 0;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void d(AndroidDfuTransport androidDfuTransport) {
        this.k = androidDfuTransport;
        androidDfuTransport.c(this.d.a(), 0);
        if (this.g.b) {
            androidDfuTransport.a();
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    /* JADX INFO: renamed from: f */
    public final BudsBluetoothTransport.State getF() {
        return this.d.a();
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void g(BudsProxy budsProxy) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.j;
        if (budsProxy == null) {
            copyOnWriteArrayList.clear();
            return;
        }
        if (!copyOnWriteArrayList.contains(budsProxy)) {
            copyOnWriteArrayList.add(budsProxy);
        }
        budsProxy.c(this.d.a(), 0);
        if (this.g.b) {
            budsProxy.a();
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final boolean h() {
        if (!this.c.a()) {
            Log.e("AndroidBudsGattTransport", "Cannot update connection parameters: BLUETOOTH_CONNECT permission not granted", null);
            return false;
        }
        BluetoothGatt bluetoothGatt = this.i;
        if (bluetoothGatt != null) {
            return bluetoothGatt.requestConnectionPriority(0);
        }
        return false;
    }
}
