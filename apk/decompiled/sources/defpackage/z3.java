package defpackage;

import android.content.Intent;
import android.util.Log;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkLauncherImpl;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.CancelWorkRunnable;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.messaging.EnhancedIntentService;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z3 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ z3(String str, DeviceClientImpl deviceClientImpl, CommonBluetoothDevice commonBluetoothDevice) {
        this.f = 2;
        BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
        BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
        this.h = str;
        this.g = deviceClientImpl;
        this.i = commonBluetoothDevice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        BudsSession budsSessionA;
        boolean zBooleanValue;
        switch (this.f) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) this.g;
                String str = (String) this.h;
                WorkManagerImpl workManagerImpl = (WorkManagerImpl) this.i;
                Iterator<String> it = workDatabase.E().getUnfinishedWorkWithName(str).iterator();
                while (it.hasNext()) {
                    CancelWorkRunnable.a(workManagerImpl, it.next());
                }
                return;
            case 1:
                DefaultScheduler defaultScheduler = (DefaultScheduler) this.g;
                TransportContext transportContext = (TransportContext) this.h;
                EventInternal eventInternal = (EventInternal) this.i;
                Logger logger = DefaultScheduler.f;
                try {
                    TransportBackend transportBackendC = defaultScheduler.c.c(transportContext.b());
                    if (transportBackendC == null) {
                        String str2 = "Transport backend '" + transportContext.b() + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        defaultScheduler.e.c(new c5(defaultScheduler, transportContext, transportBackendC.b(eventInternal)));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 2:
                String str3 = (String) this.h;
                DeviceClientImpl deviceClientImpl = (DeviceClientImpl) this.g;
                CommonBluetoothDevice commonBluetoothDevice = (CommonBluetoothDevice) this.i;
                BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
                BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
                try {
                    boolean z = com.motorola.motobuds.common.Logger.a;
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Executing handler.post task on main thread for ".concat(str3));
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Fetching/creating KMP session for ".concat(str3));
                    AndroidBudsClient.Companion companion = AndroidBudsClient.c;
                    AndroidBudsClient androidBudsClientA = companion.a(deviceClientImpl.a);
                    synchronized (androidBudsClientA.b) {
                        budsSessionA = androidBudsClientA.a.a(commonBluetoothDevice);
                    }
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Successfully retrieved session: " + budsSessionA + ". Registering stateListener and configListener if present.");
                    deviceClientImpl.f.put(str3, budsStateListenerClient);
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Registering mStateListener: " + budsStateListenerClient);
                    synchronized (budsSessionA.c) {
                        if (!budsSessionA.e.contains(budsStateListenerClient)) {
                            budsSessionA.e.add(budsStateListenerClient);
                        }
                        break;
                    }
                    deviceClientImpl.g.put(str3, budsConfigListenerClient);
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Registering mConfigListener: " + budsConfigListenerClient);
                    synchronized (budsSessionA.c) {
                        if (!budsSessionA.f.contains(budsConfigListenerClient)) {
                            budsSessionA.f.add(budsConfigListenerClient);
                        }
                        break;
                    }
                    Log.i(com.motorola.motobuds.common.Logger.Companion.a(), "[APP-CONN-FLOW] addDevice: Initiating connection through AndroidBudsClient for ".concat(str3));
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Initiating connection through AndroidBudsClient for ".concat(str3));
                    companion.a(deviceClientImpl.a).a(commonBluetoothDevice);
                    Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] Connection request successfully dispatched via AndroidBudsClient");
                    return;
                } catch (Throwable th) {
                    boolean z2 = com.motorola.motobuds.common.Logger.a;
                    Log.e(com.motorola.motobuds.common.Logger.Companion.a(), "[addDevice] EXCEPTION inside handler.post block on main thread for ".concat(str3), th);
                    return;
                }
            case 3:
                EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.g;
                Intent intent = (Intent) this.h;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.i;
                int i = EnhancedIntentService.k;
                try {
                    enhancedIntentService.c(intent);
                    return;
                } finally {
                    taskCompletionSource.b(null);
                }
            case 4:
                Processor processor = (Processor) this.g;
                ListenableFuture listenableFuture = (ListenableFuture) this.h;
                WorkerWrapper workerWrapper = (WorkerWrapper) this.i;
                String str4 = Processor.l;
                try {
                    zBooleanValue = ((Boolean) listenableFuture.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                    zBooleanValue = true;
                }
                synchronized (processor.k) {
                    try {
                        WorkGenerationalId workGenerationalIdA = WorkSpecKt.a(workerWrapper.a);
                        String str5 = workGenerationalIdA.a;
                        if (processor.c(str5) == workerWrapper) {
                            processor.b(str5);
                        }
                        androidx.work.Logger.e().a(Processor.l, processor.getClass().getSimpleName() + " " + str5 + " executed; reschedule = " + zBooleanValue);
                        ArrayList arrayList = processor.j;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((ExecutionListener) obj).b(workGenerationalIdA, zBooleanValue);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ((WorkLauncherImpl) this.g).a.g((StartStopToken) this.h, (WorkerParameters.RuntimeExtras) this.i);
                return;
        }
    }

    public /* synthetic */ z3(DefaultScheduler defaultScheduler, TransportContext transportContext, yb ybVar, EventInternal eventInternal) {
        this.f = 1;
        this.g = defaultScheduler;
        this.h = transportContext;
        this.i = eventInternal;
    }

    public /* synthetic */ z3(int i, Object obj, Object obj2, Object obj3) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }
}
