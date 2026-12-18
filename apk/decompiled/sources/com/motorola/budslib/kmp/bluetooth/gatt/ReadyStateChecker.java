package com.motorola.budslib.kmp.bluetooth.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.l;
import defpackage.o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/gatt/ReadyStateChecker;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ReadyStateChecker {
    public final o a;
    public boolean b;
    public boolean c;

    public ReadyStateChecker(o oVar) {
        this.a = oVar;
    }

    public final void a(BluetoothGatt bluetoothGatt, Set set) {
        bluetoothGatt.getClass();
        set.getClass();
        if (this.b) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            String string = bluetoothGattService.getUuid().toString();
            string.getClass();
            Locale locale = Locale.ROOT;
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = "fc9d9fe0-4899-11ee-be56-0242ac120002".toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase.equals(lowerCase2) || l.C("00009fe0-4899-11ee-be56-0242ac120002", locale, lowerCase) || l.C("fc9d9fef-4899-11ee-be56-0242ac120002", locale, lowerCase) || l.C("66666666-6666-6666-6666-666666666666", locale, lowerCase)) {
                Iterator<BluetoothGattCharacteristic> it = bluetoothGattService.getCharacteristics().iterator();
                while (it.hasNext()) {
                    String string2 = it.next().getUuid().toString();
                    string2.getClass();
                    Locale locale2 = Locale.ROOT;
                    String lowerCase3 = string2.toLowerCase(locale2);
                    lowerCase3.getClass();
                    String lowerCase4 = "fc9d9ff1-4899-11ee-be56-0242ac120002".toLowerCase(locale2);
                    lowerCase4.getClass();
                    if (lowerCase3.equals(lowerCase4) || l.C("00009ff1-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("fc9d9ff3-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("00009ff3-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("fc9d9fff-4899-11ee-be56-0242ac120002", locale2, lowerCase3) || l.C("77777777-7777-7777-7777-777777777777", locale2, lowerCase3)) {
                        linkedHashSet.add(lowerCase3);
                    }
                }
            }
        }
        if (!linkedHashSet.isEmpty() && set.containsAll(linkedHashSet) && this.c) {
            BudsLogger.a("AndroidBudsGattTransport", "ReadyStateChecker: Handshake complete and all notifications (" + linkedHashSet + ") ready. Device is READY.");
            this.b = true;
            this.a.invoke();
            return;
        }
        BudsLogger.a("AndroidBudsGattTransport", "ReadyStateChecker: Waiting. HandshakeCompleted=" + this.c + ", Notifying: " + set + ", Required: " + linkedHashSet);
    }
}
