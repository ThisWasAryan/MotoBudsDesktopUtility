package defpackage;

import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.util.Log;
import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u9 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoBudsAudioShareBLEScanner g;

    public /* synthetic */ u9(MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner, int i) {
        this.f = i;
        this.g = motoBudsAudioShareBLEScanner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.g;
        switch (i) {
            case 0:
                String str = MotoBudsAudioShareBLEScanner.n;
                BluetoothLeScanner bluetoothLeScanner = ((BluetoothManager) motoBudsAudioShareBLEScanner.e.getValue()).getAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(motoBudsAudioShareBLEScanner.l);
                }
                motoBudsAudioShareBLEScanner.i = false;
                Log.d(MotoBudsAudioShareBLEScanner.n, "notifyStopped: ");
                motoBudsAudioShareBLEScanner.g.clear();
                motoBudsAudioShareBLEScanner.c().post(new u9(motoBudsAudioShareBLEScanner, 2));
                break;
            case 1:
                motoBudsAudioShareBLEScanner.g.clear();
                BluetoothLeScanner bluetoothLeScanner2 = ((BluetoothManager) motoBudsAudioShareBLEScanner.e.getValue()).getAdapter().getBluetoothLeScanner();
                if (bluetoothLeScanner2 != null) {
                    bluetoothLeScanner2.startScan(motoBudsAudioShareBLEScanner.l);
                }
                motoBudsAudioShareBLEScanner.i = true;
                Log.d(MotoBudsAudioShareBLEScanner.n, "notifyStarted: ");
                motoBudsAudioShareBLEScanner.c().post(new u9(motoBudsAudioShareBLEScanner, 3));
                break;
            case 2:
                Iterator it = motoBudsAudioShareBLEScanner.h.iterator();
                while (it.hasNext()) {
                    ((MotoBudsAudioShareBLEScanner.MotoBudsAudioShareBLEScannerInterface) it.next()).getClass();
                }
                break;
            default:
                Iterator it2 = motoBudsAudioShareBLEScanner.h.iterator();
                while (it2.hasNext()) {
                    ((MotoBudsAudioShareBLEScanner.MotoBudsAudioShareBLEScannerInterface) it2.next()).getClass();
                }
                break;
        }
    }
}
