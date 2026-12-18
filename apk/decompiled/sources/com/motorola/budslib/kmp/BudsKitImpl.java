package com.motorola.budslib.kmp;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.bluetooth.AndroidBudsBluetoothManager;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.utils.CommonFlow;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/BudsKitImpl;", "Lcom/motorola/budslib/kmp/BudsKit;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsKitImpl implements BudsKit {
    public static final Object d = new Object();
    public static volatile BudsKitImpl e;
    public final MutableStateFlow a = StateFlowKt.a(EmptyList.f);
    public final Object b;
    public final LinkedHashMap c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/budslib/kmp/BudsKitImpl$Companion;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "lock", "Ljava/lang/Object;", "Lcom/motorola/budslib/kmp/BudsKitImpl;", "instance", "Lcom/motorola/budslib/kmp/BudsKitImpl;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
    }

    public BudsKitImpl(AndroidBudsBluetoothManager androidBudsBluetoothManager) {
        SharedFlow sharedFlow = androidBudsBluetoothManager.e;
        sharedFlow.getClass();
        new CommonFlow(sharedFlow);
        this.b = new Object();
        this.c = new LinkedHashMap();
    }

    public final BudsSession a(CommonBluetoothDevice commonBluetoothDevice) {
        BudsSession budsSession;
        commonBluetoothDevice.getClass();
        synchronized (this.b) {
            try {
                LinkedHashMap linkedHashMap = this.c;
                String str = commonBluetoothDevice.a;
                Object budsSession2 = linkedHashMap.get(str);
                if (budsSession2 == null) {
                    Log.i("BudsKit", "Creating new BudsSession for device: " + commonBluetoothDevice.a);
                    budsSession2 = new BudsSession(commonBluetoothDevice);
                    linkedHashMap.put(str, budsSession2);
                }
                BudsLogger.a("BudsKit", "Providing session for " + commonBluetoothDevice.a + " (Total active: " + this.c.size() + ")");
                budsSession = (BudsSession) budsSession2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return budsSession;
    }

    public final BudsSession b(String str) {
        BudsSession budsSession;
        str.getClass();
        synchronized (this.b) {
            budsSession = (BudsSession) this.c.get(str);
            BudsLogger.a("BudsKit", "getSessionIfActive: " + str + ", active: " + (budsSession != null));
        }
        return budsSession;
    }
}
