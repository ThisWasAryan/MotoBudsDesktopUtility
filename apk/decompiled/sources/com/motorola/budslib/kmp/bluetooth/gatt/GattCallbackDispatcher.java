package com.motorola.budslib.kmp.bluetooth.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.handshake.MippHandshakeHandler;
import com.motorola.budslib.kmp.server.utils.PduParser;
import defpackage.e3;
import defpackage.k;
import defpackage.k0;
import defpackage.l;
import defpackage.l0;
import defpackage.u4;
import defpackage.wa;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/GattCallbackDispatcher;", "Landroid/bluetooth/BluetoothGattCallback;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GattCallbackDispatcher extends BluetoothGattCallback {
    public static final /* synthetic */ int n = 0;
    public final String a = "AndroidBudsGattTransport";
    public final ConnectionStateMachine b;
    public final GattOperationQueue c;
    public final ReadyStateChecker d;
    public final HandshakeManager e;
    public final PermissionGuard f;
    public final NotificationRegistrar g;
    public final Set h;
    public final k i;
    public final l0 j;
    public final k0 k;
    public final k0 l;
    public AndroidBudsGattTransport m;

    public GattCallbackDispatcher(ConnectionStateMachine connectionStateMachine, GattOperationQueue gattOperationQueue, ReadyStateChecker readyStateChecker, HandshakeManager handshakeManager, PermissionGuard permissionGuard, NotificationRegistrar notificationRegistrar, Set set, k kVar, l0 l0Var, k0 k0Var, k0 k0Var2) {
        this.b = connectionStateMachine;
        this.c = gattOperationQueue;
        this.d = readyStateChecker;
        this.e = handshakeManager;
        this.f = permissionGuard;
        this.g = notificationRegistrar;
        this.h = set;
        this.i = kVar;
        this.j = l0Var;
        this.k = k0Var;
        this.l = k0Var2;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        bluetoothGatt.getClass();
        bluetoothGattCharacteristic.getClass();
        bArr.getClass();
        String string = bluetoothGattCharacteristic.getUuid().toString();
        string.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        int length = bArr.length;
        String strJ = ArraysKt.J(bArr, "", new u4(18), 30);
        StringBuilder sbQ = e3.q("[BLE-FLOW] onCharacteristicChanged: char=", length, lowerCase, ", length=", ", bytes=[");
        sbQ.append(strJ);
        sbQ.append("]");
        String string2 = sbQ.toString();
        String str = this.a;
        BluetoothLogger.a(str, string2);
        if (!l.C("fc9d9ff1-4899-11ee-be56-0242ac120002", locale, lowerCase) && !l.C("00009ff1-4899-11ee-be56-0242ac120002", locale, lowerCase)) {
            String string3 = bluetoothGattCharacteristic.getUuid().toString();
            string3.getClass();
            this.l.invoke(string3, bArr);
        } else {
            BudsLogger.a(str, "[BLE-FLOW] onCharacteristicChanged: Routing raw packet to mippHandler");
            MippHandshakeHandler mippHandshakeHandler = this.e.d;
            if (mippHandshakeHandler != null) {
                BudsLogger.a("MippHandshake", "<<< [MIPP RECV] Raw Data: ".concat(PduParser.f(bArr)));
                mippHandshakeHandler.c.t(bArr);
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        bluetoothGatt.getClass();
        bluetoothGattCharacteristic.getClass();
        GattOperationQueue gattOperationQueue = this.c;
        gattOperationQueue.c.set(false);
        BluetoothLogger.a(this.a, "[BLE-FLOW] onCharacteristicWrite completed for char: " + bluetoothGattCharacteristic.getUuid() + ", status: " + i + " (" + (i == 0 ? "SUCCESS" : "FAILED") + ")");
        String string = bluetoothGattCharacteristic.getUuid().toString();
        string.getClass();
        this.k.invoke(string, Integer.valueOf(i != 0 ? -1 : 0));
        gattOperationQueue.a(bluetoothGatt);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        String strValueOf;
        bluetoothGatt.getClass();
        if (i2 == 0) {
            strValueOf = "DISCONNECTED";
        } else if (i2 == 1) {
            strValueOf = "CONNECTING";
        } else if (i2 != 2) {
            strValueOf = i2 != 3 ? String.valueOf(i2) : "DISCONNECTING";
        } else {
            strValueOf = "CONNECTED";
        }
        String address = bluetoothGatt.getDevice().getAddress();
        StringBuilder sbH = wa.h(i, i2, "[BLE-FLOW] onConnectionStateChange: status=", ", newState=", " (");
        sbH.append(strValueOf);
        sbH.append("), address=");
        sbH.append(address);
        String string = sbH.toString();
        String str = this.a;
        BluetoothLogger.c(str, string);
        l0 l0Var = this.j;
        if (i2 == 0) {
            l0Var.i(Integer.valueOf(i));
            return;
        }
        if (i2 != 2) {
            return;
        }
        if (i != 0) {
            l0Var.i(Integer.valueOf(i));
            return;
        }
        this.b.b(ConnectionState.Connected.a, i);
        if (this.f.a()) {
            Log.i(str, "[BLE-FLOW] onConnectionStateChange: Discovering services...");
            bluetoothGatt.discoverServices();
        } else {
            Log.e(str, "[BLE-FLOW] onConnectionStateChange: Cannot discover services - BLUETOOTH_CONNECT permission missing", null);
            l0Var.i(257);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        ContextScope contextScopeA;
        bluetoothGatt.getClass();
        bluetoothGattDescriptor.getClass();
        GattOperationQueue gattOperationQueue = this.c;
        gattOperationQueue.c.set(false);
        String string = bluetoothGattDescriptor.getCharacteristic().getUuid().toString();
        string.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String str = i == 0 ? "SUCCESS" : "FAILED";
        StringBuilder sbQ = e3.q("[BLE-FLOW] onDescriptorWrite completed for char: ", i, lowerCase, ", status: ", " (");
        sbQ.append(str);
        sbQ.append(")");
        String string2 = sbQ.toString();
        String str2 = this.a;
        BluetoothLogger.a(str2, string2);
        if (i == 0) {
            Set set = this.h;
            set.add(lowerCase);
            Log.i(str2, "[BLE-FLOW] onDescriptorWrite: Notification successfully enabled for: ".concat(lowerCase));
            AndroidBudsGattTransport androidBudsGattTransport = this.m;
            if (androidBudsGattTransport == null) {
                androidBudsGattTransport = null;
            }
            if (androidBudsGattTransport == null || (contextScopeA = androidBudsGattTransport.m) == null) {
                DefaultScheduler defaultScheduler = Dispatchers.a;
                contextScopeA = CoroutineScopeKt.a(MainDispatcherLoader.a);
            }
            HandshakeManager handshakeManager = this.e;
            handshakeManager.getClass();
            String lowerCase2 = "fc9d9ff1-4899-11ee-be56-0242ac120002".toLowerCase(locale);
            lowerCase2.getClass();
            if ((lowerCase.equals(lowerCase2) || l.C("00009ff1-4899-11ee-be56-0242ac120002", locale, lowerCase)) && handshakeManager.c.compareAndSet(false, true)) {
                Log.i("AndroidBudsGattTransport", "HandshakeManager: Verified short notify (" + lowerCase + "). Launching cryptographic MIPP Handshake...");
                BuildersKt.c(contextScopeA, null, null, new HandshakeManager$startHandshakeIfNeeded$1(handshakeManager, null), 3);
            }
            this.d.a(bluetoothGatt, set);
        } else {
            Log.e(str2, "[BLE-FLOW] onDescriptorWrite FAILED for char " + lowerCase + " with status: " + i, null);
        }
        gattOperationQueue.a(bluetoothGatt);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        PermissionGuard permissionGuard = this.f;
        bluetoothGatt.getClass();
        l0 l0Var = this.j;
        String str = this.a;
        if (i2 != 0) {
            BluetoothLogger.b(str, "[BLE-FLOW] onMtuChanged failed with status: " + i2);
            l0Var.i(Integer.valueOf(i2));
            return;
        }
        BluetoothLogger.c(str, "[BLE-FLOW] onMtuChanged successful: MTU changed to " + i);
        try {
            if (permissionGuard.a()) {
                bluetoothGatt.setPreferredPhy(2, 2, 0);
            }
        } catch (Exception e) {
            Log.e(str, "Error setting preferred PHY in onMtuChanged", e);
        }
        if (permissionGuard.a()) {
            NotificationRegistrar notificationRegistrar = this.g;
            notificationRegistrar.getClass();
            Log.i("AndroidBudsGattTransport", "Enabling notifications for registered Motorola services...");
            this.h.clear();
            HandshakeManager handshakeManager = this.e;
            handshakeManager.c.set(false);
            handshakeManager.d = null;
            ReadyStateChecker readyStateChecker = this.d;
            readyStateChecker.b = false;
            readyStateChecker.c = false;
            AndroidBudsGattTransport androidBudsGattTransport = this.m;
            if (androidBudsGattTransport != null) {
                handshakeManager.d = new MippHandshakeHandler(androidBudsGattTransport, handshakeManager.a);
            }
            for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
                String string = bluetoothGattService.getUuid().toString();
                string.getClass();
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = "fc9d9fe0-4899-11ee-be56-0242ac120002".toLowerCase(locale);
                lowerCase2.getClass();
                if (lowerCase.equals(lowerCase2) || l.C("00009fe0-4899-11ee-be56-0242ac120002", locale, lowerCase) || l.C("fc9d9fef-4899-11ee-be56-0242ac120002", locale, lowerCase) || l.C("66666666-6666-6666-6666-666666666666", locale, lowerCase)) {
                    BudsLogger.a("AndroidBudsGattTransport", "Discovered matching Motorola service: ".concat(lowerCase));
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                        String string2 = bluetoothGattCharacteristic.getUuid().toString();
                        string2.getClass();
                        Locale locale2 = Locale.ROOT;
                        String lowerCase3 = string2.toLowerCase(locale2);
                        lowerCase3.getClass();
                        String lowerCase4 = "fc9d9ff1-4899-11ee-be56-0242ac120002".toLowerCase(locale2);
                        lowerCase4.getClass();
                        if (lowerCase3.equals(lowerCase4) || l.C("00009ff1-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("fc9d9ff3-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("00009ff3-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("fc9d9fff-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("77777777-7777-7777-7777-777777777777", locale2, lowerCase3)) {
                            Log.i("AndroidBudsGattTransport", e3.m("Found target notify characteristic: ", lowerCase3, " inside service: ", lowerCase, ". Enabling notifications..."));
                            GattOperationQueue gattOperationQueue = notificationRegistrar.b;
                            if (notificationRegistrar.a.a()) {
                                BudsLogger.a("AndroidBudsGattTransport", "Enabling local notify for char: " + bluetoothGattCharacteristic.getUuid());
                                BudsLogger.a("AndroidBudsGattTransport", "  Local notify set status: " + bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true));
                                BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(UUID.fromString("00002902-0000-1000-8000-00805f9b34fb"));
                                if (descriptor != null) {
                                    BudsLogger.a("AndroidBudsGattTransport", "  Queuing CCCD descriptor write for notify char: " + bluetoothGattCharacteristic.getUuid());
                                    byte[] bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
                                    bArr.getClass();
                                    gattOperationQueue.b.add(new GattOperationQueue.GattRequest.WriteDescriptor(descriptor, bArr));
                                    gattOperationQueue.a(bluetoothGatt);
                                } else {
                                    Log.e("AndroidBudsGattTransport", "  CCCD Descriptor not found for notify char: " + bluetoothGattCharacteristic.getUuid(), null);
                                }
                            } else {
                                Log.e("AndroidBudsGattTransport", "Cannot enable notifications: BLUETOOTH_CONNECT permission not granted", null);
                            }
                        }
                    }
                }
            }
        } else {
            Log.e(str, "[BLE-FLOW] onMtuChanged: Cannot enable notifications - BLUETOOTH_CONNECT permission missing", null);
            l0Var.i(257);
        }
        this.b.b(ConnectionState.Connected.a, i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        bluetoothGatt.getClass();
        String str = this.a;
        if (i != 0) {
            BluetoothLogger.b(str, "[BLE-FLOW] onServicesDiscovered failed with status: " + i);
            this.j.i(Integer.valueOf(i));
            return;
        }
        BluetoothLogger.c(str, "[BLE-FLOW] onServicesDiscovered successful. Services list:");
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            BudsLogger.a(str, "[BLE-FLOW]   Service UUID: " + bluetoothGattService.getUuid());
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                BudsLogger.a(str, "[BLE-FLOW]     Char UUID: " + bluetoothGattCharacteristic.getUuid() + ", properties: " + bluetoothGattCharacteristic.getProperties());
            }
        }
        this.i.i(bluetoothGatt);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        bluetoothGatt.getClass();
        bluetoothGattCharacteristic.getClass();
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, value);
    }
}
