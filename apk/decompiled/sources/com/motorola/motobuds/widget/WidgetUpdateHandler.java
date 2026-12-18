package com.motorola.motobuds.widget;

import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothDevice;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.metrics.BudsStats;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetUpdateHandler;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class WidgetUpdateHandler {
    public static volatile int l = -1;
    public final Context a;
    public final ContextScope b;
    public volatile Job c;
    public CLIWidgetViewProvider d;
    public HomeWidgetViewProvider e;
    public DeviceClientImpl f;
    public BluetoothUtils g;
    public MotoBudsPreferencesManager h;
    public BudsStats i;
    public BudsDatabaseManager j;
    public MotoBudsConnectivityManager k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/widget/WidgetUpdateHandler$Companion;", "", "", "mClickId", "I", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public WidgetUpdateHandler(Context context) {
        this.a = context;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        this.b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(DefaultIoScheduler.h.K0(1, null), SupervisorKt.b()));
    }

    public static Pair c(int i) {
        Pair pair = new Pair(-1, -1);
        if (i == R.id.layout_anc_off_unselected) {
            return new Pair(0, 0);
        }
        if (i == R.id.layout_anc_transparency_unselected) {
            return new Pair(2, 0);
        }
        if (i == R.id.layout_adaptive_hearing_unselected) {
            return new Pair(1, 1);
        }
        if (i == R.id.layout_noise_cancellation_unselected) {
            return new Pair(1, 3);
        }
        if (i == R.id.layout_anc_off_selected) {
            return new Pair(2, 0);
        }
        if (i == R.id.layout_anc_transparency_selected) {
            return new Pair(1, 1);
        }
        if (i == R.id.layout_adaptive_hearing_selected) {
            return new Pair(1, 3);
        }
        return i == R.id.layout_noise_cancellation_selected ? new Pair(0, 0) : pair;
    }

    public static boolean f(String str) {
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -1738648251:
                return str.equals("motorola.appwidget.action.APPWIDGET_UPDATE_WAITING_READY");
            case -1473461681:
                return str.equals("motorola.appwidget.action.APPWIDGET_UPDATE_ON_READY");
            case -1233913650:
                return str.equals("motorola.appwidget.action.APPWIDGET_ADDED_FEEDBACK");
            case -852959595:
                return str.equals("motorola.appwidget.action.APPWIDGET_ANC_CLICK");
            case -689938766:
                return str.equals("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS");
            case 867899781:
                return str.equals("motorola.appwidget.action.APPWIDGET_DISCONNECTED");
            case 971620438:
                return str.equals("motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
            case 1619576947:
                return str.equals("android.appwidget.action.APPWIDGET_UPDATE");
            default:
                return false;
        }
    }

    public final void a(Context context, WidgetUtil.BudData budData) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.getClass();
        budData.getClass();
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) BudsResizeWidgetProvider.class));
        appWidgetIds.getClass();
        for (int i : appWidgetIds) {
            Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
            boolean z = appWidgetOptions.containsKey("motorola.cli_widget_host") ? appWidgetOptions.getBoolean("motorola.cli_widget_host") : false;
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "updateWidget. AppWidgetId:" + i + "  isCLIHost: " + z);
            if (z) {
                try {
                    CLIWidgetViewProvider cLIWidgetViewProvider = this.d;
                    if (cLIWidgetViewProvider == null) {
                        Intrinsics.f("mCLIWidgetViewProvider");
                        throw null;
                    }
                    appWidgetManager.updateAppWidget(i, cLIWidgetViewProvider.g(budData));
                } catch (Exception e) {
                    boolean z3 = Logger.a;
                    Log.e(Logger.Companion.a(), "updateWidget failed for AppWidgetId: " + i, e);
                }
            } else {
                HomeWidgetViewProvider homeWidgetViewProvider = this.e;
                if (homeWidgetViewProvider == null) {
                    Intrinsics.f("mHomeWidgetViewProvider");
                    throw null;
                }
                appWidgetManager.updateAppWidget(i, homeWidgetViewProvider.h(budData));
            }
            WidgetUtil.c = new Pair(Long.valueOf(System.currentTimeMillis()), budData);
        }
    }

    public final void b(Context context, WidgetUtil.BudData budData) {
        if (budData.getAddress() != null && d().n(budData.getAddress()) == 2) {
            if (l != -1) {
                Pair pairC = c(l);
                l = -1;
                d().B(budData.getAddress(), ((Number) pairC.f).intValue(), ((Number) pairC.g).intValue());
                budData.j((Integer) pairC.f);
                budData.k((Integer) pairC.g);
                BuildersKt.c(this.b, null, null, new WidgetUpdateHandler$updateAncSelection$1(budData, ((Number) pairC.f).intValue(), this, null), 3);
            }
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "actionOnWaitingReady: Update widget as CONNECTED " + budData);
            a(context, budData);
            return;
        }
        String address = budData.getAddress();
        if (address == null) {
            address = e().d();
        }
        if (!e().f().getBoolean("app_on_foreground", false) && ContextCompat.a(context, "android.permission.BLUETOOTH_CONNECT") == 0 && address != null) {
            Set set = Utils.a;
            if (!Utils.k(context, address)) {
                BluetoothUtils bluetoothUtils = this.g;
                if (bluetoothUtils == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                BluetoothDevice bluetoothDeviceB = bluetoothUtils.b(address);
                if (address.length() == 0) {
                    return;
                }
                if (this.g == null) {
                    Intrinsics.f("mBluetoothUtils");
                    throw null;
                }
                if (BluetoothUtils.h(bluetoothDeviceB)) {
                    boolean z2 = Logger.a;
                    Log.d(Logger.Companion.a(), "Last used BT device: " + bluetoothDeviceB);
                    MotoBudsConnectivityManager motoBudsConnectivityManager = this.k;
                    if (motoBudsConnectivityManager != null) {
                        motoBudsConnectivityManager.h(bluetoothDeviceB, true);
                        return;
                    } else {
                        Intrinsics.f("mMotoBudsConnectivityManager");
                        throw null;
                    }
                }
                return;
            }
        }
        if (l != -1) {
            boolean z3 = Logger.a;
            Log.e(Logger.Companion.a(), "Couldn't handle ANC click");
            l = -1;
        }
        a(context, budData);
    }

    public final DeviceClientImpl d() {
        DeviceClientImpl deviceClientImpl = this.f;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mDeviceClientImpl");
        throw null;
    }

    public final MotoBudsPreferencesManager e() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.h;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0230  */
    /* JADX WARN: Code duplicated, block: B:103:0x023a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0242  */
    /* JADX WARN: Code duplicated, block: B:108:0x024c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0254  */
    /* JADX WARN: Code duplicated, block: B:135:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:149:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0303  */
    /* JADX WARN: Code duplicated, block: B:160:0x0379  */
    /* JADX WARN: Code duplicated, block: B:162:0x0387  */
    /* JADX WARN: Code duplicated, block: B:164:0x038b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0394  */
    /* JADX WARN: Code duplicated, block: B:171:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0216  */
    /* JADX WARN: Code duplicated, block: B:95:0x0220  */
    /* JADX WARN: Code duplicated, block: B:97:0x0228  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x025a, code lost:
    
        if (r2.equals("motorola.appwidget.action.APPWIDGET_ANC_CLICK") == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x025e, code lost:
    
        r2 = r1.getAddress();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0262, code lost:
    
        if (r2 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0264, code lost:
    
        r7 = kotlin.jvm.internal.Intrinsics.a(r3.getAction(), "motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI");
        r8 = r24.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0270, code lost:
    
        if (r7 == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0272, code lost:
    
        if (r8 == null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0274, code lost:
    
        r7 = com.motorola.buds.core.metrics.Attributes.S;
        r5.i = r3;
        r5.j = r1;
        r5.k = null;
        r5.n = 4;
        com.motorola.motobuds.metrics.BudsStats.b(r7, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0281, code lost:
    
        if (r4 != r6) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0284, code lost:
    
        kotlin.jvm.internal.Intrinsics.f("mBudsStats");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0287, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0288, code lost:
    
        if (r8 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x028a, code lost:
    
        r7 = com.motorola.buds.core.metrics.Attributes.R;
        r5.i = r3;
        r5.j = r1;
        r5.k = null;
        r5.n = 5;
        com.motorola.motobuds.metrics.BudsStats.b(r7, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0298, code lost:
    
        if (r4 != r6) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x029b, code lost:
    
        kotlin.jvm.internal.Intrinsics.f("mBudsStats");
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x029e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0144, code lost:
    
        if (r2 == r6) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x022c, code lost:
    
        if (r2.equals("motorola.appwidget.action.APPWIDGET_ANC_CLICK_CLI") == false) goto L168;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(android.content.Intent r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instruction units count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.widget.WidgetUpdateHandler.g(android.content.Intent, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
