package com.motorola.motobuds;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothDevice;
import android.companion.AssociatedDevice;
import android.companion.AssociationInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.icu.text.NumberFormat;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.motorola.buds.core.analytics.AndroidFirmwareAnalyticsDeviceClient;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.buds.core.utils.PermissionUtils;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.CommonBluetoothDeviceAndroidKt;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareUtils;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.iotsdk.IotDeviceUtils;
import com.motorola.motobuds.metrics.BudsStats;
import com.motorola.motobuds.moto.ai.MotoAiEventController;
import com.motorola.motobuds.moto.ai.MotoAiSdkManager;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.ui.activity.HomeActivity;
import com.motorola.motobuds.widget.WidgetUtil;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.e3;
import defpackage.l;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/MotoBudBindCompanionService;", "Landroid/companion/CompanionDeviceService;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class MotoBudBindCompanionService extends Hilt_MotoBudBindCompanionService {
    public static final String B;
    public final MotoBudBindCompanionService$mBudsConfigListener$1 A;
    public BudsListenManager i;
    public PermissionUtils j;
    public BluetoothUtils k;
    public DeviceClientImpl l;
    public MotoBudsPreferencesManager m;
    public BudsStats n;
    public BudsFeatureManager o;
    public AndroidFirmwareAnalyticsDeviceClient p;
    public final ContextScope q;
    public final String r;
    public MotoBudsConnectivityManager s;
    public MotoAiEventController t;
    public GestureRepositoryImpl u;
    public AudioShareClient v;
    public final IntentFilter w;
    public boolean x;
    public final MotoBudBindCompanionService$volumeReceiver$1 y;
    public final MotoBudBindCompanionService$mBudsStateListener$1 z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/motorola/motobuds/MotoBudBindCompanionService$Companion;", "", "", "GET_CHECKPOINT_STATUS_TIMEOUT", "J", "GET_CHECKPOINT_DATA_TIMEOUT", "", "CHECKPOINT_MAX_RETRY", "I", "LOW_BATTERY_NOTIFICATION_ID", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        B = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.motorola.motobuds.MotoBudBindCompanionService$volumeReceiver$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.motorola.motobuds.MotoBudBindCompanionService$mBudsStateListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.motorola.motobuds.MotoBudBindCompanionService$mBudsConfigListener$1] */
    public MotoBudBindCompanionService() {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        JobImpl jobImplA = JobKt.a();
        defaultIoScheduler.getClass();
        this.q = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultIoScheduler, jobImplA));
        this.r = "1002";
        this.w = new IntentFilter("android.media.VOLUME_CHANGED_ACTION");
        this.y = new BroadcastReceiver() { // from class: com.motorola.motobuds.MotoBudBindCompanionService$volumeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                context.getClass();
                if (Intrinsics.a(intent != null ? intent.getAction() : null, "android.media.VOLUME_CHANGED_ACTION")) {
                    Log.i(MotoBudBindCompanionService.B, "Volume changed " + AudioShareUtils.b(context));
                    MotoBudBindCompanionService motoBudBindCompanionService = this.a;
                    AudioShareClient audioShareClient = motoBudBindCompanionService.v;
                    if (audioShareClient != null && audioShareClient.h != null) {
                        audioShareClient.k(false);
                        return;
                    }
                    AudioShareClient audioShareClient2 = motoBudBindCompanionService.v;
                    if (audioShareClient2 != null) {
                        audioShareClient2.k(true);
                    }
                }
            }
        };
        this.z = new BudsStateListener() { // from class: com.motorola.motobuds.MotoBudBindCompanionService$mBudsStateListener$1
            /* JADX WARN: Code duplicated, block: B:53:0x0128  */
            /* JADX WARN: Code duplicated, block: B:58:0x0135  */
            /* JADX WARN: Code duplicated, block: B:60:0x0138  */
            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
                Integer num;
                Triple batteryLevel;
                Integer num2;
                Triple batteryLevel2;
                Integer num3;
                commonBluetoothDevice.getClass();
                budsInfo.getClass();
                MotoBudBindCompanionService motoBudBindCompanionService = this.a;
                BluetoothUtils bluetoothUtilsE = motoBudBindCompanionService.e();
                String str = commonBluetoothDevice.a;
                BluetoothDevice bluetoothDeviceB = bluetoothUtilsE.b(str);
                boolean z = Logger.a;
                Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] MotoBudBindCompanionService.mBudsStateListener.onInfoChanged: type=" + budsInfo.a() + " for device=" + str);
                if (budsInfo.a() == 2 || budsInfo.a() == 6) {
                    if (System.currentTimeMillis() - ((Number) WidgetUtil.c.f).longValue() > 300000 || !Intrinsics.a(bluetoothDeviceB.getAddress(), ((WidgetUtil.BudData) WidgetUtil.c.g).getAddress())) {
                        Log.d(Logger.Companion.a(), "Widget query and update: Device changed or time elapsed");
                        Context applicationContext = motoBudBindCompanionService.getApplicationContext();
                        applicationContext.getClass();
                        WidgetUtil.h(applicationContext, null);
                        if (budsInfo.a() == 2) {
                            BatteryInfo batteryInfo = budsInfo instanceof BatteryInfo ? (BatteryInfo) budsInfo : null;
                            if (batteryInfo != null) {
                                int i = batteryInfo.a;
                                int i2 = batteryInfo.b;
                                String address = bluetoothDeviceB.getAddress();
                                address.getClass();
                                MotoBudBindCompanionService.a(motoBudBindCompanionService, i, i2, address);
                            }
                        }
                    } else if (budsInfo.a() == 2) {
                        BatteryInfo batteryInfo2 = budsInfo instanceof BatteryInfo ? (BatteryInfo) budsInfo : null;
                        if (batteryInfo2 != null) {
                            int i3 = batteryInfo2.a;
                            int i4 = batteryInfo2.c;
                            int i5 = batteryInfo2.b;
                            Triple batteryLevel3 = ((WidgetUtil.BudData) WidgetUtil.c.g).getBatteryLevel();
                            if (batteryLevel3 == null || (num = (Integer) batteryLevel3.f) == null || num.intValue() != i3 || (batteryLevel = ((WidgetUtil.BudData) WidgetUtil.c.g).getBatteryLevel()) == null || (num2 = (Integer) batteryLevel.g) == null || num2.intValue() != i4 || (batteryLevel2 = ((WidgetUtil.BudData) WidgetUtil.c.g).getBatteryLevel()) == null || (num3 = (Integer) batteryLevel2.h) == null || num3.intValue() != i5) {
                                Object obj = WidgetUtil.c.g;
                                ((WidgetUtil.BudData) obj).l(new Triple(Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
                                Context applicationContext2 = motoBudBindCompanionService.getApplicationContext();
                                applicationContext2.getClass();
                                WidgetUtil.m(applicationContext2, (WidgetUtil.BudData) obj);
                            }
                            String address2 = bluetoothDeviceB.getAddress();
                            address2.getClass();
                            MotoBudBindCompanionService.a(motoBudBindCompanionService, i3, i5, address2);
                        }
                    } else if (budsInfo.a() == 6 && motoBudBindCompanionService.h().a(PermissionUtils.b)) {
                        String alias = bluetoothDeviceB.getAlias();
                        if (alias == null) {
                            alias = bluetoothDeviceB.getName();
                            if (alias != null || StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                alias = "";
                            }
                        } else {
                            if (StringsKt.B(alias)) {
                                alias = null;
                            }
                            if (alias == null) {
                                alias = bluetoothDeviceB.getName();
                                if (alias != null) {
                                    alias = null;
                                } else {
                                    alias = null;
                                }
                                if (alias == null) {
                                    alias = "";
                                }
                            }
                        }
                        if (!Intrinsics.a(((WidgetUtil.BudData) WidgetUtil.c.g).getName(), alias)) {
                            Object obj2 = WidgetUtil.c.g;
                            ((WidgetUtil.BudData) obj2).n(alias);
                            Context applicationContext3 = motoBudBindCompanionService.getApplicationContext();
                            applicationContext3.getClass();
                            WidgetUtil.m(applicationContext3, (WidgetUtil.BudData) obj2);
                        }
                    }
                }
                if (budsInfo.a() == 2) {
                    BatteryInfo batteryInfo3 = budsInfo instanceof BatteryInfo ? (BatteryInfo) budsInfo : null;
                    if (batteryInfo3 != null) {
                        HashMap map = new HashMap();
                        map.put("text1", String.valueOf(batteryInfo3.a));
                        map.put("text2", String.valueOf(batteryInfo3.b));
                        map.put("battery_level", String.valueOf(batteryInfo3.c));
                        String str2 = IotDeviceUtils.a;
                        Context applicationContext4 = motoBudBindCompanionService.getApplicationContext();
                        applicationContext4.getClass();
                        String address3 = bluetoothDeviceB.getAddress();
                        address3.getClass();
                        IotDeviceUtils.a(applicationContext4, address3, map);
                    }
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void g(CommonBluetoothDevice commonBluetoothDevice) {
                commonBluetoothDevice.getClass();
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "onReady");
                MotoBudBindCompanionService motoBudBindCompanionService = this.a;
                Context applicationContext = motoBudBindCompanionService.getApplicationContext();
                applicationContext.getClass();
                WidgetUtil.j(applicationContext, commonBluetoothDevice);
                ContextScope contextScope = motoBudBindCompanionService.q;
                BuildersKt.c(contextScope, null, null, new MotoBudBindCompanionService$mBudsStateListener$1$onReady$1(motoBudBindCompanionService, commonBluetoothDevice, null), 3);
                BluetoothDevice bluetoothDeviceA = CommonBluetoothDeviceAndroidKt.a(commonBluetoothDevice);
                Log.i(MotoBudBindCompanionService.B, "getFirmwareMetricsForBuds: ");
                BuildersKt.c(contextScope, null, null, new MotoBudBindCompanionService$getFirmwareMetricsForBuds$1(motoBudBindCompanionService, bluetoothDeviceA, null), 3);
                String address = CommonBluetoothDeviceAndroidKt.a(commonBluetoothDevice).getAddress();
                if (address == null) {
                    return;
                }
                String modelId = motoBudBindCompanionService.e().f(motoBudBindCompanionService.e().b(address)).getModelId();
                GestureRepositoryImpl gestureRepositoryImpl = motoBudBindCompanionService.u;
                if (gestureRepositoryImpl != null) {
                    gestureRepositoryImpl.a(modelId, address);
                } else {
                    Intrinsics.f("gestureRepository");
                    throw null;
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
            public final void j(CommonBluetoothDevice commonBluetoothDevice, int i, int i2) {
                commonBluetoothDevice.getClass();
                MotoBudBindCompanionService motoBudBindCompanionService = this.a;
                BluetoothDevice bluetoothDeviceB = motoBudBindCompanionService.e().b(commonBluetoothDevice.a);
                boolean z = Logger.a;
                e3.s(i, i2, "onConnectStateChanged, state : ", ", reason : ", Logger.Companion.a());
                if (i != 2) {
                    Context applicationContext = motoBudBindCompanionService.getApplicationContext();
                    applicationContext.getClass();
                    WidgetUtil.l(applicationContext, bluetoothDeviceB);
                    motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_toast_shown", false).apply();
                    motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_notification_shown", false).apply();
                }
                String address = bluetoothDeviceB.getAddress();
                if (i == 0) {
                    String str = IotDeviceUtils.a;
                    Context applicationContext2 = motoBudBindCompanionService.getApplicationContext();
                    applicationContext2.getClass();
                    address.getClass();
                    IotDeviceUtils.a(applicationContext2, address, MapsKt.f(new Pair("status", "DISCONNECTED")));
                    return;
                }
                if (i == 1) {
                    String str2 = IotDeviceUtils.a;
                    Context applicationContext3 = motoBudBindCompanionService.getApplicationContext();
                    applicationContext3.getClass();
                    address.getClass();
                    IotDeviceUtils.a(applicationContext3, address, MapsKt.f(new Pair("status", "SYNCING")));
                    return;
                }
                if (i != 2) {
                    String str3 = IotDeviceUtils.a;
                    Context applicationContext4 = motoBudBindCompanionService.getApplicationContext();
                    applicationContext4.getClass();
                    address.getClass();
                    IotDeviceUtils.a(applicationContext4, address, MapsKt.f(new Pair("status", "UNAVAILABLE")));
                    return;
                }
                String str4 = IotDeviceUtils.a;
                Context applicationContext5 = motoBudBindCompanionService.getApplicationContext();
                applicationContext5.getClass();
                address.getClass();
                IotDeviceUtils.a(applicationContext5, address, MapsKt.f(new Pair("status", "CONNECTED")));
                Context applicationContext6 = motoBudBindCompanionService.getApplicationContext();
                applicationContext6.getClass();
                WidgetUtil.h(applicationContext6, null);
            }
        };
        this.A = new BudsConfigListener() { // from class: com.motorola.motobuds.MotoBudBindCompanionService$mBudsConfigListener$1
            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void c(CommonBluetoothDevice commonBluetoothDevice, int i, EqualiserConfig equaliserConfig) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void d(CommonBluetoothDevice commonBluetoothDevice, int i, int i2, int i3) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void e(CommonBluetoothDevice commonBluetoothDevice, BudsConfig budsConfig) {
                String modelId;
                commonBluetoothDevice.getClass();
                budsConfig.getClass();
                MotoBudBindCompanionService motoBudBindCompanionService = this.a;
                BluetoothUtils bluetoothUtilsE = motoBudBindCompanionService.e();
                String str = commonBluetoothDevice.a;
                BluetoothDevice bluetoothDeviceB = bluetoothUtilsE.b(str);
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "onConfigChanged type " + budsConfig.getE() + ", device: " + str);
                if (budsConfig.getE() == 1 || budsConfig.getE() == 6 || budsConfig.getE() == 5) {
                    ScanBudsEntity scanBudsEntityF = motoBudBindCompanionService.e().f(bluetoothDeviceB);
                    if (scanBudsEntityF != null && (modelId = scanBudsEntityF.getModelId()) != null) {
                        MotoAiEventController motoAiEventController = motoBudBindCompanionService.t;
                        if (motoAiEventController == null) {
                            Intrinsics.f("motoAiEventController");
                            throw null;
                        }
                        Context applicationContext = motoBudBindCompanionService.getApplicationContext();
                        applicationContext.getClass();
                        motoAiEventController.c(bluetoothDeviceB, budsConfig, applicationContext, modelId);
                    }
                    if (System.currentTimeMillis() - ((Number) WidgetUtil.c.f).longValue() > 300000 || !Intrinsics.a(str, ((WidgetUtil.BudData) WidgetUtil.c.g).getAddress())) {
                        Log.d(Logger.Companion.a(), "Widget query and update: Device changed or time elapsed");
                        Context applicationContext2 = motoBudBindCompanionService.getApplicationContext();
                        applicationContext2.getClass();
                        WidgetUtil.h(applicationContext2, null);
                        return;
                    }
                    if (budsConfig.getE() != 1) {
                        if (budsConfig.getE() == 6 || budsConfig.getE() == 5) {
                            InEarStatusConfig inEarStatusConfigW = motoBudBindCompanionService.f().w(str);
                            Object obj = WidgetUtil.c.g;
                            ((WidgetUtil.BudData) obj).m(inEarStatusConfigW != null && inEarStatusConfigW.b == 1 && inEarStatusConfigW.c == 1);
                            Context applicationContext3 = motoBudBindCompanionService.getApplicationContext();
                            applicationContext3.getClass();
                            WidgetUtil.m(applicationContext3, (WidgetUtil.BudData) obj);
                            return;
                        }
                        return;
                    }
                    NoiseConfig noiseConfigE = motoBudBindCompanionService.f().e(str);
                    if (Intrinsics.a(((WidgetUtil.BudData) WidgetUtil.c.g).getAncType(), noiseConfigE != null ? Integer.valueOf(noiseConfigE.c) : null)) {
                        if (Intrinsics.a(((WidgetUtil.BudData) WidgetUtil.c.g).getAncMode(), noiseConfigE != null ? Integer.valueOf(noiseConfigE.b) : null)) {
                            return;
                        }
                    }
                    Object obj2 = WidgetUtil.c.g;
                    ((WidgetUtil.BudData) obj2).k(noiseConfigE != null ? Integer.valueOf(noiseConfigE.c) : null);
                    WidgetUtil.BudData budData = (WidgetUtil.BudData) obj2;
                    budData.j(noiseConfigE != null ? Integer.valueOf(noiseConfigE.b) : null);
                    Context applicationContext4 = motoBudBindCompanionService.getApplicationContext();
                    applicationContext4.getClass();
                    WidgetUtil.m(applicationContext4, budData);
                }
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs) {
                commonBluetoothDevice.getClass();
            }

            @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
            public final void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig) {
                commonBluetoothDevice.getClass();
            }
        };
    }

    public static final void a(MotoBudBindCompanionService motoBudBindCompanionService, int i, int i2, String str) {
        boolean z = Logger.a;
        e3.s(i, i2, "Left Bud Battery ", ", Right Bud Battery ", Logger.Companion.a());
        if (i == -1 || i2 == -1) {
            return;
        }
        int i3 = i <= i2 ? i : i2;
        String str2 = NumberFormat.getPercentInstance(Locale.getDefault()).format(((double) i3) / 100.0d);
        if (i3 <= 5) {
            BudsInfo budsInfoK = motoBudBindCompanionService.f().k(4, str);
            ChargeStatus chargeStatus = budsInfoK instanceof ChargeStatus ? (ChargeStatus) budsInfoK : null;
            boolean z2 = chargeStatus != null && chargeStatus.b == 1;
            boolean z3 = chargeStatus != null && chargeStatus.c == 1;
            if ((i < 0 || i >= 6 || z2) && (i2 < 0 || i2 >= 6 || z3)) {
                Object systemService = motoBudBindCompanionService.getSystemService("notification");
                systemService.getClass();
                ((NotificationManager) systemService).cancel(101);
                motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_notification_shown", false).apply();
            } else if (!motoBudBindCompanionService.g().f().getBoolean("low_battery_notification_shown", false)) {
                String string = motoBudBindCompanionService.getApplicationContext().getString(R.string.low_battery_notification_description_text, str2);
                string.getClass();
                Object systemService2 = motoBudBindCompanionService.getSystemService("notification");
                systemService2.getClass();
                NotificationManager notificationManager = (NotificationManager) systemService2;
                String str3 = motoBudBindCompanionService.r;
                notificationManager.createNotificationChannel(new NotificationChannel(str3, motoBudBindCompanionService.getApplicationContext().getString(R.string.firmware_notification_channel_name), 4));
                int iC = ContextCompat.c(motoBudBindCompanionService.getApplicationContext(), R.color.button_dialog_outlined_normal_state_text_colour);
                NotificationCompat.Builder builder = new NotificationCompat.Builder(motoBudBindCompanionService.getApplicationContext(), str3);
                builder.v.icon = R.drawable.low_battery_icon;
                builder.e = NotificationCompat.Builder.b(motoBudBindCompanionService.g().c());
                builder.f = NotificationCompat.Builder.b(string);
                builder.j = 1;
                builder.c(16, true);
                builder.q = iC;
                builder.g = PendingIntent.getActivity(motoBudBindCompanionService.getApplicationContext(), 0, new Intent(motoBudBindCompanionService.getApplicationContext(), (Class<?>) HomeActivity.class), 201326592);
                notificationManager.notify(101, builder.a());
                motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_notification_shown", true).apply();
            }
        } else {
            Object systemService3 = motoBudBindCompanionService.getSystemService("notification");
            systemService3.getClass();
            ((NotificationManager) systemService3).cancel(101);
            motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_notification_shown", false).apply();
        }
        if (5 > i3 || i3 >= 11 || motoBudBindCompanionService.g().f().getBoolean("low_battery_toast_shown", false)) {
            return;
        }
        String strC = motoBudBindCompanionService.g().c();
        CharSequence text = motoBudBindCompanionService.getApplicationContext().getText(R.string.low_battery_toast_text);
        text.getClass();
        String str4 = strC + " " + ((Object) text) + "  " + str2;
        SpannableString spannableString = new SpannableString(str4);
        str2.getClass();
        int iZ = StringsKt.z(str4, str2, 0, false, 6);
        int length = str2.length() + iZ;
        spannableString.setSpan(new ForegroundColorSpan(-65536), iZ, length, 33);
        if (iZ > 0) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.c(motoBudBindCompanionService.getApplicationContext(), R.color.black)), 0, iZ, 33);
        }
        if (length < text.length()) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.c(motoBudBindCompanionService.getApplicationContext(), R.color.black)), length, text.length(), 33);
        }
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(CoroutineScopeKt.a(MainDispatcherLoader.a), null, null, new MotoBudBindCompanionService$showCustomToast$1(motoBudBindCompanionService, spannableString, null), 3);
        motoBudBindCompanionService.g().f().edit().putBoolean("low_battery_toast_shown", true).apply();
    }

    public final void b(BluetoothDevice bluetoothDevice) {
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        String address = bluetoothDevice.getAddress();
        e();
        boolean zH = BluetoothUtils.h(bluetoothDevice);
        DeviceClientImpl deviceClientImplF = f();
        String address2 = bluetoothDevice.getAddress();
        address2.getClass();
        Log.i(strA, "[APP-CONN-FLOW] MotoBudBindCompanionService.actionOnDeviceAppeared: address=" + address + ", isConnected=" + zH + ", connectState=" + deviceClientImplF.n(address2));
        BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
        String address3 = bluetoothDevice.getAddress();
        address3.getClass();
        BudsStateListenerClient.a(address3, this.z);
        BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
        String address4 = bluetoothDevice.getAddress();
        address4.getClass();
        BudsConfigListenerClient.b(address4, this.A);
        String modelId = e().f(bluetoothDevice).getModelId();
        BudsFeatureManager budsFeatureManager = this.o;
        if (budsFeatureManager == null) {
            Intrinsics.f("budsFeatureManager");
            throw null;
        }
        boolean zF = budsFeatureManager.f(modelId, BudsFeature.AUDIO_SHARING, null);
        AudioShareClient audioShareClient = this.v;
        boolean z2 = false;
        if (audioShareClient != null && audioShareClient.e()) {
            z2 = true;
        }
        StringBuilder sbT = l.t("setUpAudioSharingVolume: device=", bluetoothDevice.getAddress(), ", modelId=", modelId, ", isAudioSharingSupported=");
        sbT.append(zF);
        sbT.append(", hasAudioSharingServer=");
        sbT.append(z2);
        String string = sbT.toString();
        String str = B;
        Log.i(str, string);
        if (zF && z2) {
            try {
                if (this.x) {
                    Log.d(str, "setUpAudioSharingVolume: Volume receiver already registered");
                } else {
                    Log.i(str, "setUpAudioSharingVolume: Registering volume receiver for audio sharing");
                    registerReceiver(this.y, this.w);
                    this.x = true;
                }
                Log.i(str, "setUpAudioSharingVolume: Binding AudioShareClient");
                AudioShareClient audioShareClient2 = this.v;
                if (audioShareClient2 != null) {
                    audioShareClient2.b();
                }
            } catch (Exception e) {
                Log.e(str, "setUpAudioSharingVolume: Failed to register receiver or bind client", e);
            }
        } else {
            Log.d(str, "setUpAudioSharingVolume: Skipping Audio Sharing setup (supported=" + zF + ", hasServer=" + z2 + ")");
        }
        DeviceClientImpl deviceClientImplF2 = f();
        String address5 = bluetoothDevice.getAddress();
        address5.getClass();
        if (deviceClientImplF2.n(address5) != 2) {
            BuildersKt.c(this.q, null, null, new MotoBudBindCompanionService$actionOnDeviceAppeared$1(this, bluetoothDevice, null), 3);
            return;
        }
        boolean z3 = Logger.a;
        Log.d(Logger.Companion.a(), "actionOnDeviceAppeared for " + bluetoothDevice.getAddress() + ": already connected");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (r6 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
    
        if (r1 != 1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.MotoBudBindCompanionService.c(java.lang.String):void");
    }

    public final BluetoothUtils e() {
        BluetoothUtils bluetoothUtils = this.k;
        if (bluetoothUtils != null) {
            return bluetoothUtils;
        }
        Intrinsics.f("mBluetoothUtils");
        throw null;
    }

    public final DeviceClientImpl f() {
        DeviceClientImpl deviceClientImpl = this.l;
        if (deviceClientImpl != null) {
            return deviceClientImpl;
        }
        Intrinsics.f("mDeviceClientImpl");
        throw null;
    }

    public final MotoBudsPreferencesManager g() {
        MotoBudsPreferencesManager motoBudsPreferencesManager = this.m;
        if (motoBudsPreferencesManager != null) {
            return motoBudsPreferencesManager;
        }
        Intrinsics.f("mMotoBudsPreferencesManager");
        throw null;
    }

    public final PermissionUtils h() {
        PermissionUtils permissionUtils = this.j;
        if (permissionUtils != null) {
            return permissionUtils;
        }
        Intrinsics.f("mPermissionUtils");
        throw null;
    }

    @Override // com.motorola.motobuds.Hilt_MotoBudBindCompanionService, android.app.Service
    public final void onCreate() {
        String strD;
        super.onCreate();
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "onCreate");
        this.v = AudioShareClient.n.a(this);
        MotoAiEventController motoAiEventController = this.t;
        if (motoAiEventController == null) {
            Intrinsics.f("motoAiEventController");
            throw null;
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        motoAiEventController.e(applicationContext);
        Log.d(B, "observeManualDeviceAppearanceEvents: ");
        MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1 motoBudBindCompanionService$observeManualDeviceAppearanceEvents$1 = new MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$1(this, null);
        ContextScope contextScope = this.q;
        BuildersKt.c(contextScope, null, null, motoBudBindCompanionService$observeManualDeviceAppearanceEvents$1, 3);
        BuildersKt.c(contextScope, null, null, new MotoBudBindCompanionService$observeManualDeviceAppearanceEvents$2(this, null), 3);
        if (!h().a(PermissionUtils.b) || (strD = g().d()) == null) {
            return;
        }
        Set set = Utils.a;
        Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        if (Utils.k(applicationContext2, strD)) {
            BluetoothDevice bluetoothDeviceB = e().b(strD);
            e();
            if (BluetoothUtils.h(bluetoothDeviceB)) {
                Log.d(Logger.Companion.a(), "Last used BT device: " + bluetoothDeviceB);
                b(bluetoothDeviceB);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "onDestroy: ");
        BudsListenManager budsListenManager = this.i;
        if (budsListenManager == null) {
            Intrinsics.f("mBudListenManager");
            throw null;
        }
        budsListenManager.b();
        CoroutineScopeKt.b(this.q, null);
        MotoAiEventController motoAiEventController = this.t;
        if (motoAiEventController == null) {
            Intrinsics.f("motoAiEventController");
            throw null;
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        try {
            Log.i(Logger.Companion.a(), "Un-Registering for Moto Ai Trigger Receiver ");
            applicationContext.unregisterReceiver(motoAiEventController.j);
        } catch (Exception e) {
            boolean z2 = Logger.a;
            Log.e(Logger.Companion.a(), "Un-Registering for Moto Ai Trigger Receiver error : " + e.getMessage() + " ");
        }
        MotoAiSdkManager motoAiSdkManager = motoAiEventController.e;
        if (motoAiSdkManager == null) {
            Intrinsics.f("motoAiSdkManager");
            throw null;
        }
        motoAiSdkManager.c();
        CoroutineScopeKt.b(motoAiEventController.i, null);
        try {
            if (this.x) {
                unregisterReceiver(this.y);
                this.x = false;
            }
        } catch (Exception e2) {
            Log.w(B, "Failed to unregister receiver", e2);
        }
        this.v = null;
        super.onDestroy();
    }

    @Override // android.companion.CompanionDeviceService
    public final void onDeviceAppeared(AssociationInfo associationInfo) {
        associationInfo.getClass();
        super.onDeviceAppeared(associationInfo);
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] MotoBudBindCompanionService.onDeviceAppeared (AssociationInfo): " + associationInfo);
        if (h().a(PermissionUtils.b)) {
            int i = Build.VERSION.SDK_INT;
            if (i > 33) {
                AssociatedDevice associatedDevice = associationInfo.getAssociatedDevice();
                BluetoothDevice bluetoothDevice = associatedDevice != null ? associatedDevice.getBluetoothDevice() : null;
                if (bluetoothDevice != null) {
                    b(bluetoothDevice);
                    return;
                }
                return;
            }
            if (i == 33) {
                BluetoothUtils bluetoothUtilsE = e();
                String strValueOf = String.valueOf(associationInfo.getDeviceMacAddress());
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = strValueOf.toUpperCase(locale);
                upperCase.getClass();
                b(bluetoothUtilsE.b(upperCase));
            }
        }
    }

    @Override // android.companion.CompanionDeviceService
    public final void onDeviceDisappeared(AssociationInfo associationInfo) {
        associationInfo.getClass();
        super.onDeviceDisappeared(associationInfo);
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] MotoBudBindCompanionService.onDeviceDisappeared (AssociationInfo): " + associationInfo);
        if (h().a(PermissionUtils.b)) {
            int i = Build.VERSION.SDK_INT;
            if (i > 33) {
                AssociatedDevice associatedDevice = associationInfo.getAssociatedDevice();
                BluetoothDevice bluetoothDevice = associatedDevice != null ? associatedDevice.getBluetoothDevice() : null;
                if (bluetoothDevice != null) {
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    c(address);
                    return;
                }
                return;
            }
            if (i == 33) {
                BluetoothUtils bluetoothUtilsE = e();
                String strValueOf = String.valueOf(associationInfo.getDeviceMacAddress());
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = strValueOf.toUpperCase(locale);
                upperCase.getClass();
                String address2 = bluetoothUtilsE.b(upperCase).getAddress();
                address2.getClass();
                c(address2);
            }
        }
    }

    @Override // android.companion.CompanionDeviceService
    public final void onDeviceAppeared(String str) {
        str.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            boolean z = Logger.a;
            Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] MotoBudBindCompanionService.onDeviceAppeared (String): ".concat(str));
            if (h().a(PermissionUtils.b)) {
                b(e().b(str));
            }
        }
    }

    @Override // android.companion.CompanionDeviceService
    public final void onDeviceDisappeared(String str) {
        str.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            boolean z = Logger.a;
            Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] MotoBudBindCompanionService.onDeviceDisappeared (String): ".concat(str));
            if (h().a(PermissionUtils.b)) {
                c(str);
            }
        }
    }
}
