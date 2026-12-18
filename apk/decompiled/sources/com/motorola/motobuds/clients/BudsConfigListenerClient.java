package com.motorola.motobuds.clients;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/clients/BudsConfigListenerClient;", "Lcom/motorola/budslib/kmp/sdk/BudsConfigListener;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsConfigListenerClient implements BudsConfigListener {
    public static final BudsConfigListenerClient a = new BudsConfigListenerClient();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static void b(String str, BudsConfigListener budsConfigListener) {
        budsConfigListener.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Object objComputeIfAbsent = b.computeIfAbsent(str, new r2(0, new q2(booleanRef, 0)));
        objComputeIfAbsent.getClass();
        if (((CopyOnWriteArrayList) objComputeIfAbsent).addIfAbsent(budsConfigListener)) {
            if (booleanRef.f) {
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "ConfigListener. First add for macAddress: ".concat(str));
            } else {
                boolean z2 = Logger.a;
                Log.d(Logger.Companion.a(), "ConfigListener. Subsequent add for macAddress: ".concat(str));
            }
        }
    }

    public static void g(String str, BudsConfigListener budsConfigListener) {
        budsConfigListener.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str);
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.remove(budsConfigListener)) {
            return;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "ConfigListener. Remove for macAddress: ".concat(str));
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit) {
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
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.a(commonBluetoothDevice, toggleUnit);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onToggleUnitChanged. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void c(CommonBluetoothDevice commonBluetoothDevice, int i, EqualiserConfig equaliserConfig) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i2 = 0;
        while (it.hasNext()) {
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.c(commonBluetoothDevice, i, equaliserConfig);
            i2++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onEqualiserConfigChanged. Listener size for address " + str + " , is: " + i2);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void d(CommonBluetoothDevice commonBluetoothDevice, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i4 = 0;
        while (it.hasNext()) {
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.d(commonBluetoothDevice, i, i2, i3);
            i4++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onGestureTutorialResult. Listener size for address " + str + " , is: " + i4);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void e(CommonBluetoothDevice commonBluetoothDevice, BudsConfig budsConfig) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        commonBluetoothDevice.getClass();
        budsConfig.getClass();
        String str = commonBluetoothDevice.a;
        if (str == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) b.get(str)) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        int i = 0;
        while (it.hasNext()) {
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.e(commonBluetoothDevice, budsConfig);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onConfigChanged. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig) {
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
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.f(commonBluetoothDevice, audioSharingConfig);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onAudioSharingStateChanged. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs) {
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
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.h(commonBluetoothDevice, toggleConfigs);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onToggleConfigsChanged. Listener size for address " + str + " , is: " + i);
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig) {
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
            BudsConfigListener budsConfigListener = (BudsConfigListener) it.next();
            budsConfigListener.getClass();
            budsConfigListener.i(commonBluetoothDevice, dualConnectionConfig);
            i++;
        }
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "onDualConnectionConfigChanged. Listener size for address " + str + " , is: " + i);
    }
}
