package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x9 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoBudsConnectivityManager g;
    public final /* synthetic */ BluetoothDevice h;
    public final /* synthetic */ boolean i;

    public /* synthetic */ x9(MotoBudsConnectivityManager motoBudsConnectivityManager, BluetoothDevice bluetoothDevice, boolean z, int i) {
        this.f = i;
        this.g = motoBudsConnectivityManager;
        this.h = bluetoothDevice;
        this.i = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        boolean z = this.i;
        BluetoothDevice bluetoothDevice = this.h;
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.g;
        int i2 = 1;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                Context context = motoBudsConnectivityManager.a;
                String address = bluetoothDevice.getAddress();
                address.getClass();
                motoBudsConnectivityManager.n(context, address, 22, iIntValue);
                boolean z2 = iIntValue == 2;
                String str = MotoBudsConnectivityManager.z;
                StringBuilder sbQ = e3.q("[APP-CONN-FLOW] checkLeAudioProfileState: device=", iIntValue, bluetoothDevice.getAddress(), ", leAudioState=", ", isConnected=");
                sbQ.append(z2);
                Log.i(str, sbQ.toString());
                if (z2) {
                    String address2 = bluetoothDevice.getAddress();
                    address2.getClass();
                    motoBudsConnectivityManager.o(address2, true);
                    if (z) {
                        MotoBudsConnectivityManager.f(motoBudsConnectivityManager, bluetoothDevice, 6);
                    }
                }
                String address3 = bluetoothDevice.getAddress();
                address3.getClass();
                motoBudsConnectivityManager.p(address3, z2);
                break;
            case 1:
                Context context2 = motoBudsConnectivityManager.a;
                String address4 = bluetoothDevice.getAddress();
                address4.getClass();
                motoBudsConnectivityManager.n(context2, address4, 1, iIntValue);
                if (iIntValue == 2) {
                    String address5 = bluetoothDevice.getAddress();
                    address5.getClass();
                    motoBudsConnectivityManager.o(address5, true);
                    if (z) {
                        MotoBudsConnectivityManager.f(motoBudsConnectivityManager, bluetoothDevice, 6);
                    }
                }
                break;
            default:
                Context context3 = motoBudsConnectivityManager.a;
                String address6 = bluetoothDevice.getAddress();
                address6.getClass();
                motoBudsConnectivityManager.n(context3, address6, 2, iIntValue);
                if (iIntValue != 2) {
                    motoBudsConnectivityManager.d(bluetoothDevice, 1, new x9(motoBudsConnectivityManager, bluetoothDevice, z, i2));
                } else {
                    String address7 = bluetoothDevice.getAddress();
                    address7.getClass();
                    motoBudsConnectivityManager.o(address7, true);
                    if (z) {
                        MotoBudsConnectivityManager.f(motoBudsConnectivityManager, bluetoothDevice, 6);
                    }
                }
                break;
        }
        return unit;
    }
}
