package com.motorola.budslib.kmp.bluetooth.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/bluetooth/spp/AndroidBudsSppTransport;", "Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AndroidBudsSppTransport implements BudsBluetoothTransport {
    public final BluetoothDevice a;
    public final String b;
    public BluetoothSocket c;
    public BudsBluetoothTransport.Listener d;
    public AndroidDfuTransport e;
    public BudsBluetoothTransport.State f = BudsBluetoothTransport.State.f;
    public final MutexImpl g = new MutexImpl();
    public final ContextScope h;
    public Job i;
    public Job j;

    public AndroidBudsSppTransport(BluetoothDevice bluetoothDevice, String str) {
        this.a = bluetoothDevice;
        this.b = str;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultIoScheduler.getClass();
        this.h = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, completableJobB));
    }

    public static String i(int i, byte[] bArr) {
        StringBuilder sb = new StringBuilder(i * 2);
        for (int i2 = 0; i2 < i; i2++) {
            byte b = bArr[i2];
            sb.append("0123456789ABCDEF".charAt((b & 240) >>> 4));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        return sb.toString();
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void a() {
        Log.i("AndroidBudsSppTransport", "[SPP-FLOW] disconnect requested");
        j(0);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final int b(String str) {
        str.getClass();
        BudsBluetoothTransport.State state = this.f;
        if (state != BudsBluetoothTransport.State.f) {
            Log.w("AndroidBudsSppTransport", "[SPP-FLOW] connect() ignored: already in state " + state);
            return -1;
        }
        Log.i("AndroidBudsSppTransport", "[SPP-FLOW] connect: address=" + str + ", currentState=" + state);
        BudsBluetoothTransport.State state2 = BudsBluetoothTransport.State.g;
        this.f = state2;
        BudsBluetoothTransport.Listener listener = this.d;
        if (listener != null) {
            listener.c(state2, 0);
        }
        AndroidDfuTransport androidDfuTransport = this.e;
        if (androidDfuTransport != null) {
            androidDfuTransport.c(state2, 0);
        }
        this.i = BuildersKt.c(this.h, null, null, new AndroidBudsSppTransport$connect$1(this, null), 3);
        return 0;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final int c(byte[] bArr, String str, Boolean bool) {
        bArr.getClass();
        String strI = i(bArr.length, bArr);
        BudsLogger.a("AndroidBudsSppTransport", "[SPP-FLOW] writeData: length=" + bArr.length + ", bytes=[" + strI + "]");
        BuildersKt.c(this.h, null, null, new AndroidBudsSppTransport$writeData$1(this, str, bArr, null), 3);
        return 0;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void d(AndroidDfuTransport androidDfuTransport) {
        this.e = androidDfuTransport;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final boolean e() {
        return true;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    /* JADX INFO: renamed from: f, reason: from getter */
    public final BudsBluetoothTransport.State getF() {
        return this.f;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final void g(BudsProxy budsProxy) {
        this.d = budsProxy;
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport
    public final boolean h() {
        return true;
    }

    public final void j(int i) {
        List listAsList;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace.getClass();
        if (5 >= stackTrace.length) {
            listAsList = ArraysKt.V(stackTrace);
        } else {
            listAsList = Arrays.asList(ArraysKt.s(0, 5, stackTrace));
            listAsList.getClass();
        }
        String strD = CollectionsKt.D(listAsList, "\n    at ", null, null, null, 62);
        Log.i("AndroidBudsSppTransport", "[SPP-FLOW] disconnectWithStatus: status=" + i + ", deviceAddress=" + this.a.getAddress() + ", currentState=" + this.f + "\n    at " + strD);
        this.f = BudsBluetoothTransport.State.i;
        Job job = this.i;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        Job job2 = this.j;
        if (job2 != null) {
            ((JobSupport) job2).i(null);
        }
        try {
            BluetoothSocket bluetoothSocket = this.c;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
            }
            BudsLogger.a("AndroidBudsSppTransport", "[SPP-FLOW] disconnectWithStatus: SPP socket closed successfully");
        } catch (IOException e) {
            Log.e("AndroidBudsSppTransport", "[SPP-FLOW] disconnectWithStatus: Error closing SPP socket", e);
        }
        this.c = null;
        BudsBluetoothTransport.State state = BudsBluetoothTransport.State.f;
        this.f = state;
        BudsBluetoothTransport.Listener listener = this.d;
        if (listener != null) {
            listener.c(state, i);
        }
        AndroidDfuTransport androidDfuTransport = this.e;
        if (androidDfuTransport != null) {
            androidDfuTransport.c(state, i);
        }
    }
}
