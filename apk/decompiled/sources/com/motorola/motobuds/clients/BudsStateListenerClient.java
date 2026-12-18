package com.motorola.motobuds.clients;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.motobuds.common.Logger;
import defpackage.q2;
import defpackage.r2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/clients/BudsStateListenerClient;", "Lcom/motorola/budslib/kmp/sdk/BudsStateListener;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsStateListenerClient implements BudsStateListener {
    public static final BudsStateListenerClient a = new BudsStateListenerClient();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static void a(String str, BudsStateListener budsStateListener) {
        budsStateListener.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Object objComputeIfAbsent = b.computeIfAbsent(str, new r2(1, new q2(booleanRef, 1)));
        objComputeIfAbsent.getClass();
        if (((CopyOnWriteArrayList) objComputeIfAbsent).addIfAbsent(budsStateListener)) {
            if (booleanRef.f) {
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "StateListener. First add for macAddress: ".concat(str));
            } else {
                boolean z2 = Logger.a;
                Log.d(Logger.Companion.a(), "StateListener. Subsequent add for macAddress: ".concat(str));
            }
        }
    }

    public static void c(String str, BudsStateListener budsStateListener) {
        str.getClass();
        budsStateListener.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str);
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.remove(budsStateListener)) {
            return;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "StateListener. Remove for macAddress: ".concat(str));
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        budsInfo.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i = 0;
        while (it.hasNext()) {
            BudsStateListener budsStateListener = (BudsStateListener) it.next();
            budsStateListener.getClass();
            budsStateListener.b(commonBluetoothDevice, budsInfo);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onInfoChanged. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void g(CommonBluetoothDevice commonBluetoothDevice) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i = 0;
        while (it.hasNext()) {
            BudsStateListener budsStateListener = (BudsStateListener) it.next();
            budsStateListener.getClass();
            budsStateListener.g(commonBluetoothDevice);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onReady. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void j(CommonBluetoothDevice commonBluetoothDevice, int i, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i3 = 0;
        while (it.hasNext()) {
            BudsStateListener budsStateListener = (BudsStateListener) it.next();
            budsStateListener.getClass();
            budsStateListener.j(commonBluetoothDevice, i, i2);
            i3++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onConnectStateChanged. Listener size for address " + str + " , is: " + i3);
    }
}
