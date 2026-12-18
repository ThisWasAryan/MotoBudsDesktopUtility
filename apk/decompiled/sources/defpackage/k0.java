package defpackage;

import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.bluetooth.gatt.AndroidBudsGattTransport;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0 implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ AndroidBudsGattTransport g;

    public /* synthetic */ k0(AndroidBudsGattTransport androidBudsGattTransport, int i) {
        this.f = i;
        this.g = androidBudsGattTransport;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f;
        Unit unit = Unit.a;
        AndroidBudsGattTransport androidBudsGattTransport = this.g;
        switch (i) {
            case 0:
                BudsBluetoothTransport.State state = (BudsBluetoothTransport.State) obj;
                int iIntValue = ((Integer) obj2).intValue();
                state.getClass();
                Iterator it = androidBudsGattTransport.j.iterator();
                while (it.hasNext()) {
                    ((BudsBluetoothTransport.Listener) it.next()).c(state, iIntValue);
                }
                AndroidDfuTransport androidDfuTransport = androidBudsGattTransport.k;
                if (androidDfuTransport != null) {
                    androidDfuTransport.c(state, iIntValue);
                }
                break;
            case 1:
                String str = (String) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                str.getClass();
                if (!AndroidBudsGattTransport.i(str)) {
                    Iterator it2 = androidBudsGattTransport.j.iterator();
                    while (it2.hasNext()) {
                        ((BudsBluetoothTransport.Listener) it2.next()).d(iIntValue2, str);
                    }
                } else {
                    AndroidDfuTransport androidDfuTransport2 = androidBudsGattTransport.k;
                    if (androidDfuTransport2 != null) {
                        androidDfuTransport2.d(iIntValue2, str);
                    }
                }
                break;
            default:
                String str2 = (String) obj;
                byte[] bArr = (byte[]) obj2;
                str2.getClass();
                bArr.getClass();
                if (!AndroidBudsGattTransport.i(str2)) {
                    Iterator it3 = androidBudsGattTransport.j.iterator();
                    while (it3.hasNext()) {
                        ((BudsBluetoothTransport.Listener) it3.next()).b(str2, bArr);
                    }
                } else {
                    AndroidDfuTransport androidDfuTransport3 = androidBudsGattTransport.k;
                    if (androidDfuTransport3 != null) {
                        androidDfuTransport3.b(str2, bArr);
                    }
                }
                break;
        }
        return unit;
    }
}
