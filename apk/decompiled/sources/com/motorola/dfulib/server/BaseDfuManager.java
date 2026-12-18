package com.motorola.dfulib.server;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.firmware.FirmwareController;
import com.motorola.buds.core.firmware.FirmwareController$createInstallServiceListener$1;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import com.motorola.dfulib.sdk.DfuTransport;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/dfulib/server/BaseDfuManager;", "Lcom/motorola/dfulib/sdk/DfuTransport$DfuTransportListener;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class BaseDfuManager implements DfuTransport.DfuTransportListener {
    public final OTAServiceConfig a;
    public final FirmwareController$createInstallServiceListener$1 b;
    public AndroidDfuTransport c;
    public boolean d;
    public final ContextScope e;
    public final LinkedHashMap f;
    public final Object g;

    public BaseDfuManager(OTAServiceConfig oTAServiceConfig, FirmwareController$createInstallServiceListener$1 firmwareController$createInstallServiceListener$1) {
        this.a = oTAServiceConfig;
        this.b = firmwareController$createInstallServiceListener$1;
        Job jobB = SupervisorKt.b();
        DefaultScheduler defaultScheduler = Dispatchers.a;
        this.e = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) jobB, MainDispatcherLoader.a));
        this.f = new LinkedHashMap();
        this.g = new Object();
        BudsLogger.a("BaseDfuManager", "BaseDfuManager initialized");
    }

    public final void c(long j, int i) {
        BudsLogger.a("BaseDfuManager", "TIMEOUT: addTimeoutJob id=" + i + " for " + j + "ms");
        synchronized (this.g) {
            try {
                Job job = (Job) this.f.get(Integer.valueOf(i));
                if (job != null) {
                    job.i(null);
                }
                this.f.put(Integer.valueOf(i), BuildersKt.c(this.e, null, null, new BaseDfuManager$addTimeoutJob$1$1(j, this, i, null), 3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(int i) {
        String str = this.a.b;
        FirmwareController$createInstallServiceListener$1 firmwareController$createInstallServiceListener$1 = this.b;
        FirmwareController firmwareController = firmwareController$createInstallServiceListener$1.a;
        Log.e("FirmwareController", "onErrorMessage: code=" + i + " device=" + str, null);
        FirmwareDevice firmwareDevice = firmwareController$createInstallServiceListener$1.b;
        firmwareController.n(firmwareDevice, FirmwareController.InstallError.FLASHING_FAILED);
        firmwareController.u(firmwareDevice, (FirmwareUpgradeData) firmwareController.p.get(firmwareDevice.a.a), true);
    }

    public final void e(int i, String str) {
        BudsLogger.a("BaseDfuManager", "callBackStateChangedMessage: msgStr = " + str + ", msgINT = " + i);
        Log.i("FirmwareController", "onStateChangedMessage: " + str + " (" + i + ")");
    }

    public void f(int i) {
        Log.i("BaseDfuManager", "handleTimeout: ---------" + i);
        if (i == 1025) {
            BudsLogger.a("BaseDfuManager", "handleTimeout: ------NOTI_MSG_TIMEOUT_TOTA_START");
        } else {
            if (i != 1028) {
                return;
            }
            BudsLogger.a("BaseDfuManager", "handleTimeout: ------MSG_TIME_OUT");
            d(1028);
        }
    }

    public void g(byte[] bArr) {
        bArr.getClass();
        if (bArr.length >= 2 && bArr[0] == 0 && bArr[1] == 0) {
            return;
        }
        i(1028);
    }

    public void h(int i) {
        BudsLogger.a("BaseDfuManager", "onStatusChanged: " + i);
        if (i == 666) {
            this.d = true;
        } else {
            this.d = false;
        }
    }

    public final void i(int i) {
        BudsLogger.a("BaseDfuManager", "TIMEOUT: removeTimeoutJob id=" + i);
        synchronized (this.g) {
            Job job = (Job) this.f.remove(Integer.valueOf(i));
            if (job != null) {
                job.i(null);
            }
        }
    }

    public final void j(int i, String str) {
        BudsLogger.a("BaseDfuManager", "startConnect: state=" + i + ", id=" + str);
        if (i == 656) {
            if (str == null) {
                Log.e("BaseDfuManager", "startConnect failed: deviceIdentifier is null", null);
                return;
            }
            Log.i("BaseDfuManager", "Initiating transport connection to ".concat(str));
            this.d = true;
            e(666, "");
            h(666);
        }
    }
}
