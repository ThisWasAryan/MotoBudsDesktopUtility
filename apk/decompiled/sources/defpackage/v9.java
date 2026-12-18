package defpackage;

import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.motorola.motobuds.MotoBudsBLEScanner;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v9 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoBudsBLEScanner g;

    public /* synthetic */ v9(MotoBudsBLEScanner motoBudsBLEScanner, int i) {
        this.f = i;
        this.g = motoBudsBLEScanner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        MotoBudsBLEScanner motoBudsBLEScanner = this.g;
        switch (i) {
            case 0:
                Iterator it = motoBudsBLEScanner.f.iterator();
                while (it.hasNext()) {
                    ((MotoBudsBLEScanner.BLEScannerCallback) it.next()).c(CollectionsKt.k0(motoBudsBLEScanner.e));
                }
                break;
            case 1:
                motoBudsBLEScanner.e.clear();
                BluetoothLeScanner bluetoothLeScanner = ((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.startScan(motoBudsBLEScanner.j);
                }
                motoBudsBLEScanner.g = true;
                Log.d(MotoBudsBLEScanner.l, "notifyStarted: ");
                motoBudsBLEScanner.b().post(new v9(motoBudsBLEScanner, 4));
                break;
            case 2:
                String str = MotoBudsBLEScanner.l;
                Log.d(str, "stopScanBluetoothDevices: ");
                if (!((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().isEnabled()) {
                    Log.d(str, "scanBluetoothDevices: adapter is off");
                } else if (ContextCompat.a(motoBudsBLEScanner.a, "android.permission.BLUETOOTH_SCAN") != 0) {
                    Log.d(str, "stopScanBluetoothDevices: scan permission denied");
                } else {
                    motoBudsBLEScanner.b().post(new v9(motoBudsBLEScanner, 3));
                    motoBudsBLEScanner.b().removeCallbacks(motoBudsBLEScanner.k);
                }
                break;
            case 3:
                String str2 = MotoBudsBLEScanner.l;
                BluetoothLeScanner bluetoothLeScanner2 = ((BluetoothManager) motoBudsBLEScanner.c.getValue()).getAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner2 != null) {
                    bluetoothLeScanner2.stopScan(motoBudsBLEScanner.j);
                }
                motoBudsBLEScanner.g = false;
                Log.d(MotoBudsBLEScanner.l, "notifyStopped: ");
                motoBudsBLEScanner.b().post(new v9(motoBudsBLEScanner, 5));
                break;
            case 4:
                Iterator it2 = motoBudsBLEScanner.f.iterator();
                while (it2.hasNext()) {
                    ((MotoBudsBLEScanner.BLEScannerCallback) it2.next()).getClass();
                }
                break;
            default:
                Iterator it3 = motoBudsBLEScanner.f.iterator();
                while (it3.hasNext()) {
                    ((MotoBudsBLEScanner.BLEScannerCallback) it3.next()).h();
                }
                break;
        }
    }
}
