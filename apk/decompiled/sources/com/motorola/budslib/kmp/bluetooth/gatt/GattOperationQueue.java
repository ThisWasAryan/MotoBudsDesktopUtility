package com.motorola.budslib.kmp.bluetooth.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.y5;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue;", "", "GattRequest", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GattOperationQueue {
    public final PermissionGuard a;
    public final LinkedBlockingQueue b = new LinkedBlockingQueue();
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest;", "", "WriteCharacteristic", "WriteDescriptor", "Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest$WriteCharacteristic;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest$WriteDescriptor;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static abstract class GattRequest {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest$WriteCharacteristic;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class WriteCharacteristic extends GattRequest {
            public final BluetoothGattCharacteristic a;
            public final byte[] b;
            public final int c;

            public WriteCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
                bArr.getClass();
                this.a = bluetoothGattCharacteristic;
                this.b = bArr;
                this.c = i;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest$WriteDescriptor;", "Lcom/motorola/budslib/kmp/bluetooth/gatt/GattOperationQueue$GattRequest;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class WriteDescriptor extends GattRequest {
            public final BluetoothGattDescriptor a;
            public final byte[] b;

            public WriteDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
                this.a = bluetoothGattDescriptor;
                this.b = bArr;
            }
        }
    }

    public GattOperationQueue(PermissionGuard permissionGuard) {
        this.a = permissionGuard;
    }

    public final void a(BluetoothGatt bluetoothGatt) {
        GattRequest gattRequest;
        AtomicBoolean atomicBoolean = this.c;
        if (atomicBoolean.get()) {
            BudsLogger.a("AndroidBudsGattTransport", "processNextRequest: GATT engine is currently busy, waiting for callback");
            return;
        }
        if (bluetoothGatt == null || (gattRequest = (GattRequest) this.b.poll()) == null) {
            return;
        }
        if (!this.a.a()) {
            Log.e("AndroidBudsGattTransport", "Cannot process next request: BLUETOOTH_CONNECT permission not granted", null);
            return;
        }
        atomicBoolean.set(true);
        if (gattRequest instanceof GattRequest.WriteCharacteristic) {
            GattRequest.WriteCharacteristic writeCharacteristic = (GattRequest.WriteCharacteristic) gattRequest;
            BluetoothGattCharacteristic bluetoothGattCharacteristic = writeCharacteristic.a;
            BudsLogger.a("AndroidBudsGattTransport", "Executing write to characteristic: " + bluetoothGattCharacteristic.getUuid());
            bluetoothGattCharacteristic.setValue(writeCharacteristic.b);
            bluetoothGattCharacteristic.setWriteType(writeCharacteristic.c);
            if (bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
                return;
            }
            Log.e("AndroidBudsGattTransport", "writeCharacteristic returned false (failed to trigger) for: " + bluetoothGattCharacteristic.getUuid(), null);
            atomicBoolean.set(false);
            a(bluetoothGatt);
            return;
        }
        if (!(gattRequest instanceof GattRequest.WriteDescriptor)) {
            y5.d();
            return;
        }
        GattRequest.WriteDescriptor writeDescriptor = (GattRequest.WriteDescriptor) gattRequest;
        BluetoothGattDescriptor bluetoothGattDescriptor = writeDescriptor.a;
        BudsLogger.a("AndroidBudsGattTransport", "Executing write to descriptor on char: " + bluetoothGattDescriptor.getCharacteristic().getUuid());
        bluetoothGattDescriptor.setValue(writeDescriptor.b);
        if (bluetoothGatt.writeDescriptor(bluetoothGattDescriptor)) {
            return;
        }
        Log.e("AndroidBudsGattTransport", "writeDescriptor returned false (failed to trigger) for descriptor on char: " + bluetoothGattDescriptor.getCharacteristic().getUuid(), null);
        atomicBoolean.set(false);
        a(bluetoothGatt);
    }
}
