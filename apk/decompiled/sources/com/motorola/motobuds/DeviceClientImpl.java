package com.motorola.motobuds;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BatteryDetails;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.budslib.kmp.AndroidCryptoKit;
import com.motorola.budslib.kmp.BudsKitImpl;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSecurity;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.bluetooth.AndroidBudsBluetoothManager;
import com.motorola.budslib.kmp.models.BatteryState;
import com.motorola.budslib.kmp.models.BudsConnectionState;
import com.motorola.budslib.kmp.models.BudsState;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.CommonBluetoothDeviceAndroidKt;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.BudsLogStateListener;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.ConfigInfoManager;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.ColorInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.HardwareInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.NameInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.budslib.kmp.server.utils.PduParser;
import com.motorola.budslib.kmp.utils.CommonFlow;
import com.motorola.motobuds.common.BluetoothUtils;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.features.FeaturesConfigManager;
import defpackage.e3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/DeviceClientImpl;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class DeviceClientImpl {
    public final Context a;
    public BluetoothUtils b;
    public BudsDatabaseManager c;
    public MotoBudsPreferencesManager d;
    public FeaturesConfigManager e;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap g;
    public final ConcurrentHashMap h;
    public boolean i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/DeviceClientImpl$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DeviceClientImpl(Context context) {
        this.a = context;
        AndroidBudsBluetoothManager.Companion companion = AndroidBudsBluetoothManager.n;
        AndroidBudsBluetoothManager androidBudsBluetoothManager = AndroidBudsBluetoothManager.o;
        if (androidBudsBluetoothManager == null) {
            synchronized (companion) {
                androidBudsBluetoothManager = AndroidBudsBluetoothManager.o;
                if (androidBudsBluetoothManager == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    androidBudsBluetoothManager = new AndroidBudsBluetoothManager(applicationContext);
                    AndroidBudsBluetoothManager.o = androidBudsBluetoothManager;
                }
            }
        }
        AndroidBudsClient.Companion companion2 = AndroidBudsClient.c;
        AndroidCryptoKit androidCryptoKit = new AndroidCryptoKit();
        if (BudsKitImpl.e == null) {
            synchronized (BudsKitImpl.d) {
                if (BudsKitImpl.e == null) {
                    BudsSecurity.a = androidCryptoKit;
                    BudsKitImpl.e = new BudsKitImpl(androidBudsBluetoothManager);
                }
            }
        }
        companion2.a(context);
        new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        this.i = true;
    }

    public final ToggleConfigs A(String str) {
        Map map;
        Map map2;
        CommonFlow commonFlow;
        str.getClass();
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsState budsState = (budsSessionB == null || (commonFlow = budsSessionB.i) == null) ? null : (BudsState) commonFlow.getValue();
        int[] iArr = new int[7];
        for (int i = 0; i < 7; i++) {
            iArr[i] = -1;
        }
        int[] iArr2 = new int[7];
        for (int i2 = 0; i2 < 7; i2++) {
            iArr2[i2] = -1;
        }
        if (budsState != null && (map2 = budsState.L) != null) {
            for (Map.Entry entry : MapsKt.m(map2).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                int iIntValue2 = ((Number) entry.getValue()).intValue();
                if (iIntValue >= 0 && iIntValue < 7) {
                    iArr[iIntValue] = iIntValue2;
                }
            }
        }
        if (budsState != null && (map = budsState.M) != null) {
            for (Map.Entry entry2 : MapsKt.m(map).entrySet()) {
                int iIntValue3 = ((Number) entry2.getKey()).intValue();
                int iIntValue4 = ((Number) entry2.getValue()).intValue();
                if (iIntValue3 >= 0 && iIntValue3 < 7) {
                    iArr2[iIntValue3] = iIntValue4;
                }
            }
        }
        ToggleConfigs toggleConfigs = new ToggleConfigs();
        toggleConfigs.b = iArr;
        toggleConfigs.c = iArr2;
        return toggleConfigs;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015 A[PHI: r4
  0x0015: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:12:0x0017, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    public final void B(String str, int i, int i2) {
        str.getClass();
        BudsConfigType budsConfigType = BudsConfigType.j;
        int i3 = 0;
        if (i != 0) {
            int i4 = 1;
            if (i != 1) {
                i4 = 2;
                if (i == 2) {
                    if (i2 == 4) {
                        i3 = 3;
                    } else {
                        i3 = i4;
                    }
                }
            } else if (i2 == 3) {
                i3 = 4;
            } else {
                i3 = i4;
            }
        }
        AndroidBudsClient.c.a(this.a).c(str, budsConfigType, i3);
    }

    public final void C(String str, BudsConfig budsConfig) {
        str.getClass();
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        Log.i("AndroidBudsClient", "setConfig proxy called for device: " + str + ", config: " + budsConfig + ", type: " + budsConfig.getE());
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                BudsLogger.a(budsSessionB.b, "setConfig requested: " + budsConfig);
                budsSessionB.d.r(budsConfig);
            }
        }
    }

    public final Integer D(String str, int i, int i2) {
        BudsConfigType.h.getClass();
        BudsConfigType budsConfigTypeA = BudsConfigType.Companion.a(i);
        if (budsConfigTypeA == null) {
            return 1;
        }
        AndroidBudsClient.c.a(this.a).c(str, budsConfigTypeA, i2);
        return 0;
    }

    public final void E(String str, Float[] fArr) {
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        Log.i("AndroidBudsClient", "setEqBands proxy called for device: ".concat(str));
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                budsSessionB.r(fArr2);
            }
        }
    }

    public final void F(int i, String str) {
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        Log.i("AndroidBudsClient", "setSelectEq proxy called for device: " + str + ", selectEq: " + i);
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                BudsLogger.a(budsSessionB.b, "setSelectEq requested: " + i);
                BudsProxy budsProxy = budsSessionB.d;
                budsProxy.m(771, new byte[]{(byte) i});
                ConfigInfoManager configInfoManager = budsProxy.y;
                if (configInfoManager != null) {
                    configInfoManager.b().e = i;
                }
            }
        }
    }

    public final void G(String str, boolean z, boolean z2) {
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        Log.i("AndroidBudsClient", "setFindDevice proxy called for device: " + str + ", L: " + z + ", R: " + z2);
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                budsSessionB.s(z, z2);
            }
        }
    }

    public final void H(String str, ToggleUnit toggleUnit) {
        str.getClass();
        AndroidBudsClient.c.a(this.a).d(str, toggleUnit.a, toggleUnit.b, toggleUnit.c);
    }

    public final void a(String str, AudioSharingConfig audioSharingConfig) {
        if (audioSharingConfig != null) {
            AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
            Log.i("AndroidBudsClient", "connectAudioSharing proxy called for device: ".concat(str));
            synchronized (androidBudsClientA.b) {
                BudsSession budsSessionB = androidBudsClientA.a.b(str);
                if (budsSessionB != null) {
                    BudsLogger.a(budsSessionB.b, "connectAudioSharing requested");
                    BudsProxy budsProxy = budsSessionB.d;
                    budsProxy.getClass();
                    budsProxy.m(2560, PduParser.a(1, audioSharingConfig));
                    ConfigInfoManager configInfoManager = budsProxy.y;
                    if (configInfoManager != null) {
                        configInfoManager.d(audioSharingConfig);
                    }
                }
            }
        }
    }

    public final void b(String str, AudioSharingConfig audioSharingConfig) {
        if (audioSharingConfig != null) {
            AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
            Log.i("AndroidBudsClient", "disconnectAudioSharing proxy called for device: ".concat(str));
            synchronized (androidBudsClientA.b) {
                BudsSession budsSessionB = androidBudsClientA.a.b(str);
                if (budsSessionB != null) {
                    BudsLogger.a(budsSessionB.b, "disconnectAudioSharing requested");
                    BudsProxy budsProxy = budsSessionB.d;
                    budsProxy.getClass();
                    budsProxy.m(2560, PduParser.a(0, audioSharingConfig));
                    ConfigInfoManager configInfoManager = budsProxy.y;
                    if (configInfoManager != null) {
                        configInfoManager.d(audioSharingConfig);
                    }
                }
            }
        }
    }

    public final void c(String str) {
        str.getClass();
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] disconnectToBuds: Called for address: ".concat(str));
        Log.d(Logger.Companion.a(), "[disconnectToBuds] Called for address: ".concat(str));
        AndroidBudsClient.Companion companion = AndroidBudsClient.c;
        BudsSession budsSessionB = companion.a(this.a).b(str);
        if (budsSessionB == null) {
            Log.d(Logger.Companion.a(), "[disconnectToBuds] No active session found for ".concat(str));
            return;
        }
        Log.i(Logger.Companion.a(), "[APP-CONN-FLOW] disconnectToBuds: Found active session for " + str + ", calling AndroidBudsClient.disconnect");
        Log.d(Logger.Companion.a(), "[disconnectToBuds] Found active session for " + str + ", disconnecting");
        AndroidBudsClient androidBudsClientA = companion.a(this.a);
        CommonBluetoothDevice commonBluetoothDevice = budsSessionB.a;
        commonBluetoothDevice.getClass();
        Log.i("AndroidBudsClient", "disconnect proxy called for device: " + commonBluetoothDevice.a);
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB2 = androidBudsClientA.a.b(commonBluetoothDevice.a);
            if (budsSessionB2 != null) {
                synchronized (budsSessionB2.c) {
                    BudsLogger.d(budsSessionB2.b, "Executing disconnect() for session");
                    budsSessionB2.g = true;
                    budsSessionB2.p();
                    BudsProxy budsProxy = budsSessionB2.d;
                    budsProxy.p();
                    budsProxy.c.a();
                }
            }
        }
    }

    public final void d() {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "unbindToService ");
        Enumeration enumerationKeys = this.f.keys();
        enumerationKeys.getClass();
        ArrayList list = Collections.list(enumerationKeys);
        list.getClass();
        int size = list.size();
        int i = 0;
        while (i < size) {
            Object obj = list.get(i);
            i++;
            String str = (String) obj;
            str.getClass();
            BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
            if (budsSessionB != null) {
                BudsStateListener budsStateListener = (BudsStateListener) this.f.remove(str);
                if (budsStateListener != null) {
                    synchronized (budsSessionB.c) {
                        budsSessionB.e.remove(budsStateListener);
                    }
                }
                BudsConfigListener budsConfigListener = (BudsConfigListener) this.g.remove(str);
                if (budsConfigListener != null) {
                    synchronized (budsSessionB.c) {
                        budsSessionB.f.remove(budsConfigListener);
                    }
                }
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.h.remove(str);
            if (concurrentHashMap != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    AndroidBudsClient.c.a(this.a).e(str, (BudsLogStateListener) entry.getValue());
                }
            }
            AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
            Log.i("AndroidBudsClient", "cleanupSession proxy called for device: ".concat(str));
            synchronized (androidBudsClientA.b) {
                BudsKitImpl budsKitImpl = androidBudsClientA.a;
                budsKitImpl.getClass();
                Log.i("BudsKit", "cleanupSession requested for: ".concat(str));
                synchronized (budsKitImpl.b) {
                    BudsSession budsSession = (BudsSession) budsKitImpl.c.remove(str);
                    if (budsSession != null) {
                        budsSession.k();
                    }
                }
            }
        }
        this.i = false;
    }

    public final NoiseConfig e(String str) {
        str.getClass();
        try {
            BudsConfig budsConfigM = m(1, str);
            if (budsConfigM == null) {
                return null;
            }
            NoiseConfig noiseConfig = new NoiseConfig(-1, -1);
            noiseConfig.b(budsConfigM.g());
            return noiseConfig;
        } catch (Exception e) {
            Log.e("DeviceClientImpl", "Failed to get ANC config", e);
            return null;
        }
    }

    public final AudioSharingConfig f(String str) {
        AudioSharingConfig audioSharingConfig;
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        Log.i("AndroidBudsClient", "getAudioSharingConfig proxy called for device: ".concat(str));
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                BudsLogger.a(budsSessionB.b, "getAudioSharingConfig requested");
                ConfigInfoManager configInfoManager = budsSessionB.d.y;
                if (configInfoManager != null) {
                    synchronized (configInfoManager.a) {
                        BudsConfig budsConfigA = configInfoManager.a(BudsConfigType.o);
                        budsConfigA.getClass();
                        audioSharingConfig = (AudioSharingConfig) budsConfigA;
                    }
                } else {
                    audioSharingConfig = new AudioSharingConfig();
                }
            } else {
                audioSharingConfig = null;
            }
        }
        return audioSharingConfig;
    }

    public final Integer g(String str) {
        int i;
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(this.a);
        Log.i("AndroidBudsClient", "requestAudioSharingState proxy called for device: ".concat(str));
        synchronized (androidBudsClientA.b) {
            BudsSession budsSessionB = androidBudsClientA.a.b(str);
            if (budsSessionB != null) {
                BudsLogger.a(budsSessionB.b, "requestAudioSharingState requested");
                budsSessionB.d.m(2561, null);
                i = 0;
            } else {
                i = 1;
            }
        }
        return Integer.valueOf(i);
    }

    public final BatteryDetails h(String str) {
        BatteryState batteryState;
        BatteryState batteryState2;
        BatteryState batteryState3;
        CommonFlow commonFlow;
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsState budsState = (budsSessionB == null || (commonFlow = budsSessionB.i) == null) ? null : (BudsState) commonFlow.getValue();
        int i = -1;
        int i2 = (budsState == null || (batteryState3 = budsState.j) == null) ? -1 : batteryState3.a;
        int i3 = (budsState == null || (batteryState2 = budsState.k) == null) ? -1 : batteryState2.a;
        if (budsState != null && (batteryState = budsState.l) != null) {
            i = batteryState.a;
        }
        return new BatteryDetails(i2, i3, i);
    }

    public final BluetoothDevice i(String str) {
        CommonBluetoothDevice commonBluetoothDevice;
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "getBudsDevice for ".concat(str));
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        if (budsSessionB == null || (commonBluetoothDevice = budsSessionB.a) == null) {
            return null;
        }
        return CommonBluetoothDeviceAndroidKt.a(commonBluetoothDevice);
    }

    public final InCaseConfig j(String str) {
        BudsConfig budsConfigM = m(20, str);
        if (budsConfigM == null) {
            boolean z = Logger.a;
            Log.e(Logger.Companion.a(), "getBudsInCaseInfo: Failed to fetch in-case status (getConfig returned null) for address: ".concat(str));
        }
        InCaseConfig inCaseConfig = budsConfigM instanceof InCaseConfig ? (InCaseConfig) budsConfigM : null;
        if (inCaseConfig == null && budsConfigM != null) {
            boolean z2 = Logger.a;
            Log.e(Logger.Companion.a(), "getBudsInCaseInfo: Cast to InCaseConfig failed for configuration: " + budsConfigM);
        }
        return inCaseConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BudsInfo k(int i, String str) {
        String str2;
        Object obj;
        String str3;
        int i2;
        BatteryState batteryState;
        int i3;
        BatteryState batteryState2;
        BatteryState batteryState3;
        int i4;
        BatteryState batteryState4;
        int i5;
        BatteryState batteryState5;
        BatteryState batteryState6;
        String str4;
        CommonFlow commonFlow;
        str.getClass();
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsState budsState = (budsSessionB == null || (commonFlow = budsSessionB.i) == null) ? null : (BudsState) commonFlow.getValue();
        String str5 = "";
        int i6 = 1;
        if (i == 1) {
            BudsInfo budsInfoN = budsSessionB != null ? budsSessionB.n(i) : null;
            if (!(budsInfoN instanceof HardwareInfo)) {
                budsInfoN = null;
            }
            HardwareInfo hardwareInfo = (HardwareInfo) budsInfoN;
            if (hardwareInfo == null || (str2 = hardwareInfo.a) == null) {
                str2 = budsState != null ? budsState.N : null;
                if (str2 == null) {
                    str2 = "";
                }
            }
            if (hardwareInfo == null || (str3 = hardwareInfo.e) == null) {
                obj = budsState != null ? budsState.R : null;
                if (obj != null) {
                    str5 = obj;
                }
            } else {
                str5 = str3;
            }
            return new HardwareInfo(str2, 46, str5);
        }
        int i7 = -1;
        if (i == 2) {
            Object objN = budsSessionB != null ? budsSessionB.n(i) : null;
            BatteryInfo batteryInfo = (BatteryInfo) (objN instanceof BatteryInfo ? objN : null);
            if (batteryInfo != null) {
                i2 = batteryInfo.c;
            } else {
                i2 = (budsState == null || (batteryState = budsState.l) == null) ? -1 : batteryState.a;
            }
            if (batteryInfo != null) {
                i3 = batteryInfo.a;
            } else {
                i3 = (budsState == null || (batteryState2 = budsState.j) == null) ? -1 : batteryState2.a;
            }
            if (batteryInfo != null) {
                i7 = batteryInfo.b;
            } else if (budsState != null && (batteryState3 = budsState.k) != null) {
                i7 = batteryState3.a;
            }
            return new BatteryInfo(i3, i7, i2);
        }
        int i8 = 6;
        if (i == 3) {
            Object objN2 = budsSessionB != null ? budsSessionB.n(i) : null;
            PrimaryEarbud primaryEarbud = (PrimaryEarbud) (objN2 instanceof PrimaryEarbud ? objN2 : null);
            if (primaryEarbud != null) {
                i7 = primaryEarbud.a;
            } else if (budsState != null) {
                i7 = budsState.K;
            }
            return new PrimaryEarbud(i7, i8);
        }
        if (i == 4) {
            Object objN3 = budsSessionB != null ? budsSessionB.n(i) : null;
            ChargeStatus chargeStatus = (ChargeStatus) (objN3 instanceof ChargeStatus ? objN3 : null);
            if (chargeStatus != null) {
                i4 = chargeStatus.a;
            } else {
                i4 = (budsState == null || (batteryState4 = budsState.l) == null || !batteryState4.b) ? 0 : 1;
            }
            if (chargeStatus != null) {
                i5 = chargeStatus.b;
            } else {
                i5 = (budsState == null || (batteryState5 = budsState.j) == null || !batteryState5.b) ? 0 : 1;
            }
            if (chargeStatus != null) {
                i6 = chargeStatus.c;
            } else if (budsState == null || (batteryState6 = budsState.k) == null || !batteryState6.b) {
                i6 = 0;
            }
            return new ChargeStatus(i4, i5, i6);
        }
        if (i != 6) {
            if (i != 7) {
                return null;
            }
            Object objN4 = budsSessionB != null ? budsSessionB.n(i) : null;
            ColorInfo colorInfo = (ColorInfo) (objN4 instanceof ColorInfo ? objN4 : null);
            if (colorInfo != null) {
                i7 = colorInfo.a;
            } else if (budsState != null) {
                i7 = budsState.Q;
            }
            return new ColorInfo(i7);
        }
        BudsInfo budsInfoN2 = budsSessionB != null ? budsSessionB.n(i) : null;
        if (!(budsInfoN2 instanceof NameInfo)) {
            budsInfoN2 = null;
        }
        NameInfo nameInfo = (NameInfo) budsInfoN2;
        if (nameInfo == null || (str4 = nameInfo.a) == null) {
            obj = budsState != null ? budsState.b : null;
            if (obj != null) {
                str5 = obj;
            }
        } else {
            str5 = str4;
        }
        NameInfo nameInfo2 = new NameInfo();
        nameInfo2.a = str5;
        return nameInfo2;
    }

    public final int l(String str) {
        CommonFlow commonFlow;
        BudsState budsState;
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        if (budsSessionB == null || (commonFlow = budsSessionB.i) == null || (budsState = (BudsState) commonFlow.getValue()) == null) {
            return -1;
        }
        return budsState.S;
    }

    public final BudsConfig m(int i, String str) {
        str.getClass();
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsConfig budsConfigH = budsSessionB != null ? budsSessionB.d.h(i, false) : null;
        boolean z = Logger.a;
        String strA = Logger.Companion.a();
        boolean z2 = budsSessionB != null;
        boolean z3 = budsConfigH != null;
        StringBuilder sbQ = e3.q("getConfig: address=", i, str, ", type=", ", sessionActive=");
        sbQ.append(z2);
        sbQ.append(", configNonNull=");
        sbQ.append(z3);
        Log.d(strA, sbQ.toString());
        return budsConfigH;
    }

    public final int n(String str) {
        CommonFlow commonFlow;
        BudsState budsState;
        str.getClass();
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsConnectionState budsConnectionState = (budsSessionB == null || (commonFlow = budsSessionB.i) == null || (budsState = (BudsState) commonFlow.getValue()) == null) ? null : budsState.d;
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "[getConnectState] Called for address: " + str + ", kmpState: " + budsConnectionState);
        if (budsConnectionState instanceof BudsConnectionState.Connected) {
            return 2;
        }
        if (budsConnectionState instanceof BudsConnectionState.Connecting) {
            return 1;
        }
        return budsConnectionState instanceof BudsConnectionState.Disdisconnecting ? 3 : 0;
    }

    public final ConversationAwarenessConfig o(String str) {
        BudsConfig budsConfigM = m(41, str);
        if (budsConfigM instanceof ConversationAwarenessConfig) {
            return (ConversationAwarenessConfig) budsConfigM;
        }
        return null;
    }

    public final CrystalTalkConfig p(String str) {
        BudsConfig budsConfigM = m(22, str);
        if (budsConfigM instanceof CrystalTalkConfig) {
            return (CrystalTalkConfig) budsConfigM;
        }
        return null;
    }

    public final EqualiserConfig q(String str) {
        CommonFlow commonFlow;
        BudsState budsState;
        AndroidBudsClient.Companion companion = AndroidBudsClient.c;
        BudsSession budsSessionB = companion.a(this.a).b(str);
        EqualiserConfig equaliserConfig = (budsSessionB == null || (commonFlow = budsSessionB.i) == null || (budsState = (BudsState) commonFlow.getValue()) == null) ? null : budsState.U;
        if (equaliserConfig == null || equaliserConfig.c <= 0) {
            AndroidBudsClient androidBudsClientA = companion.a(this.a);
            Log.i("AndroidBudsClient", "refreshEqualiser proxy called for device: " + str + ", configId: 1");
            synchronized (androidBudsClientA.b) {
                BudsSession budsSessionB2 = androidBudsClientA.a.b(str);
                if (budsSessionB2 != null) {
                    BudsLogger.a(budsSessionB2.b, "refreshEqualiser requested: id=1, numOfSet=0");
                    BudsProxy budsProxy = budsSessionB2.d;
                    if (budsProxy.y != null) {
                        budsProxy.g();
                        ConfigInfoManager configInfoManager = budsProxy.y;
                        if (configInfoManager != null) {
                            configInfoManager.b();
                        }
                    } else {
                        budsProxy.g();
                    }
                }
            }
        }
        if (equaliserConfig != null) {
            return new EqualiserConfig(equaliserConfig.c, equaliserConfig.d, equaliserConfig.e, equaliserConfig.b);
        }
        return null;
    }

    public final DangerDetectionConfig r(String str) {
        BudsConfig budsConfigM = m(37, str);
        if (budsConfigM instanceof DangerDetectionConfig) {
            return (DangerDetectionConfig) budsConfigM;
        }
        return null;
    }

    public final DualConnectionConfig s(String str) {
        CommonFlow commonFlow;
        BudsState budsState;
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        int i = 0;
        if (budsSessionB != null && (commonFlow = budsSessionB.i) != null && (budsState = (BudsState) commonFlow.getValue()) != null && budsState.q) {
            i = 1;
        }
        return new DualConnectionConfig(i, 4);
    }

    public final FeaturesConfigManager t() {
        FeaturesConfigManager featuresConfigManager = this.e;
        if (featuresConfigManager != null) {
            return featuresConfigManager;
        }
        Intrinsics.f("featuresConfigManager");
        throw null;
    }

    public final HardwareDetails u(String str) {
        Pair pair;
        CommonFlow commonFlow;
        BudsSession budsSessionB = AndroidBudsClient.c.a(this.a).b(str);
        BudsInfo budsInfoK = k(7, str);
        ColorInfo colorInfo = budsInfoK instanceof ColorInfo ? (ColorInfo) budsInfoK : null;
        int i = colorInfo != null ? colorInfo.a : -1;
        BudsState budsState = (budsSessionB == null || (commonFlow = budsSessionB.i) == null) ? null : (BudsState) commonFlow.getValue();
        String str2 = budsState != null ? budsState.O : null;
        if (str2 == null) {
            pair = new Pair(null, null);
        } else if (StringsKt.m(str2, "|", false)) {
            List listN = StringsKt.N(str2, new String[]{"|"}, 6);
            pair = new Pair(CollectionsKt.B(0, listN), CollectionsKt.B(1, listN));
        } else {
            pair = new Pair(str2, null);
        }
        return new HardwareDetails(budsState != null ? budsState.N : null, (String) pair.f, (String) pair.g, budsState != null ? budsState.O : null, budsState != null ? budsState.R : null, Integer.valueOf(i));
    }

    public final InEarDetectionConfig v(String str) {
        BudsConfig budsConfigM = m(5, str);
        if (budsConfigM instanceof InEarDetectionConfig) {
            return (InEarDetectionConfig) budsConfigM;
        }
        return null;
    }

    public final InEarStatusConfig w(String str) {
        str.getClass();
        BudsConfig budsConfigM = m(6, str);
        if (budsConfigM instanceof InEarStatusConfig) {
            return (InEarStatusConfig) budsConfigM;
        }
        return null;
    }

    public final int x(String str) {
        ToggleConfigs toggleConfigsA = str != null ? A(str) : null;
        Integer numValueOf = toggleConfigsA != null ? Integer.valueOf(toggleConfigsA.b[3]) : null;
        Integer numValueOf2 = toggleConfigsA != null ? Integer.valueOf(toggleConfigsA.c[3]) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            return numValueOf2.intValue();
        }
        return 4;
    }

    public final PrimaryEarbud y(String str) {
        str.getClass();
        BudsInfo budsInfoK = k(3, str);
        if (budsInfoK instanceof PrimaryEarbud) {
            return (PrimaryEarbud) budsInfoK;
        }
        return null;
    }

    public final SpatialAudioConfig z(String str) {
        str.getClass();
        BudsConfig budsConfigM = m(8, str);
        if (budsConfigM instanceof SpatialAudioConfig) {
            return (SpatialAudioConfig) budsConfigM;
        }
        return null;
    }
}
