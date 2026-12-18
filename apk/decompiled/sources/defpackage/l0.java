package defpackage;

import android.bluetooth.BluetoothGatt;
import android.util.Log;
import com.motorola.budslib.kmp.bluetooth.gatt.AndroidBudsGattTransport;
import com.motorola.budslib.kmp.bluetooth.gatt.ConnectionState;
import com.motorola.budslib.kmp.bluetooth.gatt.HandshakeManager;
import com.motorola.budslib.kmp.bluetooth.gatt.ReadyStateChecker;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ AndroidBudsGattTransport g;

    public /* synthetic */ l0(AndroidBudsGattTransport androidBudsGattTransport, int i) {
        this.f = i;
        this.g = androidBudsGattTransport;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        AndroidBudsGattTransport androidBudsGattTransport = this.g;
        switch (i) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Log.e("AndroidBudsGattTransport", "[BLE-FLOW] Handshake failed, disconnecting", null);
                    androidBudsGattTransport.a();
                } else {
                    ReadyStateChecker readyStateChecker = androidBudsGattTransport.g;
                    BluetoothGatt bluetoothGatt = androidBudsGattTransport.i;
                    Set set = androidBudsGattTransport.l;
                    set.getClass();
                    readyStateChecker.getClass();
                    readyStateChecker.c = true;
                    if (bluetoothGatt != null) {
                        readyStateChecker.a(bluetoothGatt, set);
                    }
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                Log.i("AndroidBudsGattTransport", "[BLE-FLOW] handleGattDisconnection: status=" + iIntValue);
                androidBudsGattTransport.d.b(ConnectionState.Disconnected.a, iIntValue);
                ReadyStateChecker readyStateChecker2 = androidBudsGattTransport.g;
                readyStateChecker2.b = false;
                readyStateChecker2.c = false;
                HandshakeManager handshakeManager = androidBudsGattTransport.h;
                handshakeManager.c.set(false);
                handshakeManager.d = null;
                androidBudsGattTransport.l.clear();
                JobKt.d(androidBudsGattTransport.m.f);
                BluetoothGatt bluetoothGatt2 = androidBudsGattTransport.i;
                if (bluetoothGatt2 != null) {
                    bluetoothGatt2.close();
                }
                androidBudsGattTransport.i = null;
                break;
        }
        return unit;
    }
}
