package com.motorola.motobuds.clients;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/clients/BudsInitConnectListenerClient;", "Lcom/motorola/motobuds/clients/BudsInitConnectListener;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsInitConnectListenerClient implements BudsInitConnectListener {
    public static final BudsInitConnectListenerClient a = new BudsInitConnectListenerClient();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    @Override // com.motorola.motobuds.clients.BudsInitConnectListener
    public final void a(BluetoothDevice bluetoothDevice) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(bluetoothDevice.getAddress());
        Iterator it = copyOnWriteArrayList != null ? copyOnWriteArrayList.iterator() : null;
        if (it == null || !it.hasNext()) {
            return;
        }
        int i = 0;
        while (it.hasNext()) {
            ((BudsInitConnectListener) it.next()).a(bluetoothDevice);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onInitConnected. Listener size for address " + bluetoothDevice.getAddress() + " , is: " + i);
    }
}
