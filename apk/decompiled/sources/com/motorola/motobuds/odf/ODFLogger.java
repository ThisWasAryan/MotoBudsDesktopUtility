package com.motorola.motobuds.odf;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.odf.ODFLogger;
import defpackage.qa;
import defpackage.ra;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/odf/ODFLogger;", "", "Companion", "ODFHandler", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ODFLogger {
    public final Context a;
    public final Lazy b = LazyKt.b(new Function0() { // from class: com.motorola.motobuds.odf.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new ODFLogger.ODFHandler(this.f);
        }
    });
    public final Lazy c = LazyKt.b(new qa(0, this));

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/odf/ODFLogger$Companion;", "", "", "MSG_DUMP_DEVICE_INFO", "I", "MSG_LOGS_DUMP_COMPLETE", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/odf/ODFLogger$ODFHandler;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class ODFHandler {
        public HandlerThread a;
        public Handler b;
        public final ra c;

        /* JADX WARN: Type inference failed for: r0v0, types: [ra] */
        public ODFHandler(final ODFLogger oDFLogger) {
            this.c = new Handler.Callback() { // from class: ra
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    NetworkCapabilities networkCapabilities;
                    message.getClass();
                    int i = message.what;
                    ODFLogger oDFLogger2 = oDFLogger;
                    if (i != 100) {
                        if (i != 200) {
                            return false;
                        }
                        ((Handler) oDFLogger2.c.getValue()).sendEmptyMessage(200);
                        return true;
                    }
                    boolean z = Logger.a;
                    Log.d(Logger.Companion.a(), "MSG_DUMP_DEVICE_INFO: ");
                    Log.d(Logger.Companion.a(), "logDeviceInfo: ");
                    Context context = oDFLogger2.a;
                    ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                    PackageManager packageManager = context.getPackageManager();
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    int iCeil = (int) Math.ceil(memoryInfo.totalMem / 1.073741824E9d);
                    String str = packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                        networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    } catch (Exception unused) {
                        networkCapabilities = null;
                    }
                    StringBuilder sb = new StringBuilder("\n");
                    sb.append("Device memory: " + iCeil + "GB");
                    sb.append("\n");
                    sb.append("App version: " + str);
                    sb.append("\n");
                    if (networkCapabilities != null) {
                        sb.append("Device network: " + networkCapabilities);
                        sb.append("\n");
                    }
                    boolean z2 = Logger.a;
                    Log.i(Logger.Companion.a(), "DeviceInfo: " + ((Object) sb));
                    return true;
                }
            };
        }

        public static void a(ODFHandler oDFHandler, int i) {
            ra raVar = oDFHandler.c;
            HandlerThread handlerThread = oDFHandler.a;
            if (handlerThread == null) {
                HandlerThread handlerThread2 = new HandlerThread("ODFThreadHandler");
                oDFHandler.a = handlerThread2;
                handlerThread2.start();
                HandlerThread handlerThread3 = oDFHandler.a;
                handlerThread3.getClass();
                oDFHandler.b = new Handler(handlerThread3.getLooper(), raVar);
            } else {
                Thread.State state = handlerThread.getState();
                Thread.State state2 = Thread.State.NEW;
                HandlerThread handlerThread4 = oDFHandler.a;
                if (state == state2) {
                    handlerThread4.getClass();
                    handlerThread4.start();
                    HandlerThread handlerThread5 = oDFHandler.a;
                    handlerThread5.getClass();
                    oDFHandler.b = new Handler(handlerThread5.getLooper(), raVar);
                } else {
                    handlerThread4.getClass();
                    if (handlerThread4.getState() == Thread.State.WAITING) {
                        HandlerThread handlerThread6 = oDFHandler.a;
                        handlerThread6.getClass();
                        oDFHandler.b = new Handler(handlerThread6.getLooper(), raVar);
                    } else {
                        HandlerThread handlerThread7 = oDFHandler.a;
                        handlerThread7.getClass();
                        if (handlerThread7.getState() == Thread.State.TERMINATED) {
                            oDFHandler.a = null;
                            HandlerThread handlerThread8 = new HandlerThread("ODFThreadHandler");
                            oDFHandler.a = handlerThread8;
                            handlerThread8.start();
                            HandlerThread handlerThread9 = oDFHandler.a;
                            handlerThread9.getClass();
                            oDFHandler.b = new Handler(handlerThread9.getLooper(), raVar);
                        }
                    }
                }
            }
            Handler handler = oDFHandler.b;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(i);
                messageObtainMessage.getClass();
                handler.sendMessage(messageObtainMessage);
            }
        }
    }

    public ODFLogger(Context context) {
        this.a = context;
    }

    public final void a() {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "dump: ");
        Lazy lazy = this.b;
        ODFHandler.a((ODFHandler) lazy.getValue(), 100);
        ODFHandler.a((ODFHandler) lazy.getValue(), 200);
    }
}
