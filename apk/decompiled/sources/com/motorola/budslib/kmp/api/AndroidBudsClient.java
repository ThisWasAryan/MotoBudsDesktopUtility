package com.motorola.budslib.kmp.api;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsKitImpl;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsLogStateListener;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/api/AndroidBudsClient;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidBudsClient {
    public static final Companion c = new Companion();
    public static volatile AndroidBudsClient d;
    public final BudsKitImpl a;
    public final Object b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/budslib/kmp/api/AndroidBudsClient$Companion;", "", "Lcom/motorola/budslib/kmp/api/AndroidBudsClient;", "instance", "Lcom/motorola/budslib/kmp/api/AndroidBudsClient;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public final AndroidBudsClient a(Context context) {
            AndroidBudsClient androidBudsClient;
            context.getClass();
            AndroidBudsClient androidBudsClient2 = AndroidBudsClient.d;
            if (androidBudsClient2 != null) {
                return androidBudsClient2;
            }
            synchronized (this) {
                androidBudsClient = AndroidBudsClient.d;
                if (androidBudsClient == null) {
                    context.getApplicationContext().getClass();
                    androidBudsClient = new AndroidBudsClient();
                    AndroidBudsClient.d = androidBudsClient;
                }
            }
            return androidBudsClient;
        }
    }

    public AndroidBudsClient() {
        BudsKitImpl budsKitImpl = BudsKitImpl.e;
        if (budsKitImpl == null) {
            j.m("BudsKit not initialized");
            throw null;
        }
        this.a = budsKitImpl;
        this.b = new Object();
    }

    public final void a(CommonBluetoothDevice commonBluetoothDevice) {
        Log.i("AndroidBudsClient", "connect proxy called for device: " + commonBluetoothDevice.a);
        synchronized (this.b) {
            this.a.a(commonBluetoothDevice).l();
        }
    }

    public final BudsSession b(String str) {
        BudsSession budsSessionB;
        str.getClass();
        synchronized (this.b) {
            budsSessionB = this.a.b(str);
        }
        return budsSessionB;
    }

    public final void c(String str, BudsConfigType budsConfigType, int i) {
        str.getClass();
        Log.i("AndroidBudsClient", "setConfigState proxy called for device: " + str + ", type: " + budsConfigType + ", state: " + i);
        synchronized (this.b) {
            BudsSession budsSessionB = this.a.b(str);
            if (budsSessionB != null) {
                budsSessionB.q(budsConfigType, i);
            }
        }
    }

    public final void d(String str, int i, int i2, int i3) {
        str.getClass();
        Log.i("AndroidBudsClient", "setGesture proxy called for device: " + str + ", unit: " + i + ", index: " + i2 + ", config: " + i3);
        synchronized (this.b) {
            BudsSession budsSessionB = this.a.b(str);
            if (budsSessionB != null) {
                budsSessionB.t(i, i2, i3);
            }
        }
    }

    public final void e(String str, BudsLogStateListener budsLogStateListener) {
        budsLogStateListener.getClass();
        Log.i("AndroidBudsClient", "unregisterLogStateListener proxy called for device: ".concat(str));
        synchronized (this.b) {
            BudsSession budsSessionB = this.a.b(str);
            if (budsSessionB != null) {
                BudsLogger.a(budsSessionB.b, "unregisterLogStateListener requested");
                budsSessionB.d.w = null;
            }
        }
    }
}
