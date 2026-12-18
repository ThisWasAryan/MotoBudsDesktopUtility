package com.motorola.budslib.kmp;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.buds.core.firmware.FirmwareController$createInstallServiceListener$1;
import com.motorola.budslib.kmp.bluetooth.AndroidBudsBluetoothManager;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.bluetooth.spp.AndroidBudsSppTransport;
import com.motorola.budslib.kmp.models.BatteryState;
import com.motorola.budslib.kmp.models.BudsConnectionState;
import com.motorola.budslib.kmp.models.BudsState;
import com.motorola.budslib.kmp.models.CaseStatus;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.models.DisconnectReason;
import com.motorola.budslib.kmp.models.EarbudStatus;
import com.motorola.budslib.kmp.models.FitResult;
import com.motorola.budslib.kmp.models.GestureTutorialResult;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.BudsStateListener;
import com.motorola.budslib.kmp.sdk.ConfigInfoManager;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.BudsInfoType;
import com.motorola.budslib.kmp.sdk.constant.EqualiserBandUnit;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.UserSetEqualiserUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DemoConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FindDeviceConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FitConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChannelIdInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.ColorInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.HardwareInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.NameInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.budslib.kmp.server.utils.PduParser;
import com.motorola.budslib.kmp.utils.CommonFlow;
import com.motorola.dfulib.sdk.AndroidDfuTransport;
import com.motorola.dfulib.sdk.DeviceProtocol;
import com.motorola.dfulib.server.OTAServiceConfig;
import com.motorola.dfulib.server.OtaDfuManager;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/budslib/kmp/BudsSession;", "Lcom/motorola/budslib/kmp/sdk/BudsStateListener;", "Lcom/motorola/budslib/kmp/sdk/BudsConfigListener;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsSession implements BudsStateListener, BudsConfigListener {
    public static final Set o = ArraysKt.Z(new String[]{"XT2545-1", "XT2641-1", "XT2441-1"});
    public final CommonBluetoothDevice a;
    public final String b;
    public final Object c;
    public final BudsProxy d;
    public final ArrayList e;
    public final ArrayList f;
    public boolean g;
    public final MutableStateFlow h;
    public final CommonFlow i;
    public final SharedFlowImpl j;
    public final CommonFlow k;
    public boolean l;
    public final ContextScope m;
    public Job n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/motorola/budslib/kmp/BudsSession$Companion;", "", "", "STATUS_SUCCESS", "I", "STATUS_FAILURE", "STATUS_CONNECTION_LOSS", "STATUS_FAIL_TO_ESTABLISH_CONNECTION", "STATUS_NOT_SUPPORT", "STATUS_COMMAND_PENDING", "STATUS_INFO_NOT_EXIST", "STATUS_CONFIG_NOT_EXIST", "STATUS_HANDSHAKE_FAILURE", "CONNECT_STATE_DISCONNECTED", "CONNECT_STATE_CONNECTING", "CONNECT_STATE_CONNECTED", "CONNECT_STATE_DISCONNECTING", "", "", "BOSE_MODELS", "Ljava/util/Set;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsConfigType.values().length];
            try {
                iArr[11] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsConfigType.Companion companion = BudsConfigType.h;
                iArr[10] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BudsConfigType.Companion companion2 = BudsConfigType.h;
                iArr[5] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BudsConfigType.Companion companion3 = BudsConfigType.h;
                iArr[13] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                BudsConfigType.Companion companion4 = BudsConfigType.h;
                iArr[22] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                BudsConfigType.Companion companion5 = BudsConfigType.h;
                iArr[27] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                BudsConfigType.Companion companion6 = BudsConfigType.h;
                iArr[37] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                BudsConfigType.Companion companion7 = BudsConfigType.h;
                iArr[25] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                BudsConfigType.Companion companion8 = BudsConfigType.h;
                iArr[30] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                BudsConfigType.Companion companion9 = BudsConfigType.h;
                iArr[21] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                BudsConfigType.Companion companion10 = BudsConfigType.h;
                iArr[39] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                BudsConfigType.Companion companion11 = BudsConfigType.h;
                iArr[40] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                BudsConfigType.Companion companion12 = BudsConfigType.h;
                iArr[41] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                BudsConfigType.Companion companion13 = BudsConfigType.h;
                iArr[42] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public BudsSession(CommonBluetoothDevice commonBluetoothDevice) {
        commonBluetoothDevice.getClass();
        this.a = commonBluetoothDevice;
        this.b = l.k("BudsSession[", commonBluetoothDevice.a, "]");
        this.c = new Object();
        BudsProxy budsProxy = new BudsProxy(commonBluetoothDevice);
        this.d = budsProxy;
        this.e = new ArrayList();
        this.f = new ArrayList();
        String str = commonBluetoothDevice.a;
        String str2 = commonBluetoothDevice.b;
        String str3 = str2 != null ? str2 : "";
        String str4 = str2 != null ? str2 : "";
        String strO = o(commonBluetoothDevice.e);
        String str5 = commonBluetoothDevice.e;
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(new BudsState(str, str3, str4, null, strO, str5, commonBluetoothDevice.f, CollectionsKt.p(o, str5), -24));
        this.h = mutableStateFlowA;
        this.i = new CommonFlow(mutableStateFlowA);
        SharedFlowImpl sharedFlowImplB = SharedFlowKt.b(64, 5);
        this.j = sharedFlowImplB;
        this.k = new CommonFlow(sharedFlowImplB);
        this.m = CoroutineScopeKt.a(Dispatchers.a);
        budsProxy.d = this;
        budsProxy.e = this;
    }

    public static String o(String str) {
        String string = str != null ? StringsKt.f0(str).toString() : null;
        if (string == null) {
            return "default";
        }
        int iHashCode = string.hashCode();
        if (iHashCode == 1767277345) {
            return string.equals("XT2641-1") ? "Bass" : "default";
        }
        if (iHashCode != 1767279267) {
            return (iHashCode == 1767281189 && string.equals("XT2645-1")) ? "Violin" : "default";
        }
        return !string.equals("XT2643-1") ? "default" : "Uke";
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void a(CommonBluetoothDevice commonBluetoothDevice, ToggleUnit toggleUnit) {
        Object value;
        BudsState budsState;
        List listK0;
        Object value2;
        BudsState budsState2;
        commonBluetoothDevice.getClass();
        int i = toggleUnit.b;
        int i2 = toggleUnit.c;
        int i3 = toggleUnit.a;
        if (i3 == 0) {
            MutableStateFlow mutableStateFlow = this.h;
            do {
                value2 = mutableStateFlow.getValue();
                budsState2 = (BudsState) value2;
            } while (!mutableStateFlow.c(value2, BudsState.a(budsState2, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, MapsKt.j(budsState2.L, new Pair(Integer.valueOf(i), Integer.valueOf(i2))), null, null, null, null, 0, null, 0, false, null, -1, 131039)));
        } else if (i3 == 1) {
            MutableStateFlow mutableStateFlow2 = this.h;
            do {
                value = mutableStateFlow2.getValue();
                budsState = (BudsState) value;
            } while (!mutableStateFlow2.c(value, BudsState.a(budsState, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, MapsKt.j(budsState.M, new Pair(Integer.valueOf(i), Integer.valueOf(i2))), null, null, null, 0, null, 0, false, null, -1, 131007)));
        }
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).a(commonBluetoothDevice, toggleUnit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0674 A[LOOP:1: B:89:0x066e->B:91:0x0674, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0663 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void b(CommonBluetoothDevice commonBluetoothDevice, BudsInfo budsInfo) {
        BudsSession budsSession;
        Iterator it;
        commonBluetoothDevice.getClass();
        budsInfo.getClass();
        BudsLogger.a(this.b, "onInfoChanged received: type " + budsInfo.a());
        if (!(budsInfo instanceof BatteryInfo)) {
            if (budsInfo instanceof ChargeStatus) {
                ChargeStatus chargeStatus = (ChargeStatus) budsInfo;
                boolean z = chargeStatus.b == 1;
                boolean z2 = chargeStatus.c == 1;
                boolean z3 = chargeStatus.a == 1;
                BudsLogger.a(this.b, "Charge Status Update: L=" + z + ", R=" + z2 + ", Case=" + z3);
                MutableStateFlow mutableStateFlow = this.h;
                while (true) {
                    Object value = mutableStateFlow.getValue();
                    BudsState budsState = (BudsState) value;
                    EarbudStatus earbudStatusA = EarbudStatus.a(budsState.g, 0, z, false, false, 13);
                    boolean z4 = z2;
                    EarbudStatus earbudStatusA2 = EarbudStatus.a(budsState.h, 0, z4, false, false, 13);
                    CaseStatus caseStatus = budsState.i;
                    int i = caseStatus.a;
                    caseStatus.getClass();
                    if (mutableStateFlow.c(value, BudsState.a(budsState, null, null, null, null, false, earbudStatusA, earbudStatusA2, new CaseStatus(i, z3), BatteryState.a(budsState.j, 0, z, false, 5), BatteryState.a(budsState.k, 0, z4, false, 5), BatteryState.a(budsState.l, 0, z3, false, 5), 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4033, 131071))) {
                        break;
                    } else {
                        z2 = z4;
                    }
                }
            } else {
                if (budsInfo instanceof HardwareInfo) {
                    HardwareInfo hardwareInfo = (HardwareInfo) budsInfo;
                    String str = hardwareInfo.a;
                    String strO = o(str);
                    String string = StringsKt.f0(hardwareInfo.b).toString();
                    String string2 = StringsKt.f0(hardwareInfo.c).toString();
                    if (!StringsKt.B(string) && !StringsKt.B(string2)) {
                        string = e3.l(string, "|", string2);
                    } else if (StringsKt.B(string)) {
                        string = string2;
                    }
                    String str2 = string;
                    MutableStateFlow mutableStateFlow2 = this.h;
                    while (true) {
                        Object value2 = mutableStateFlow2.getValue();
                        MutableStateFlow mutableStateFlow3 = mutableStateFlow2;
                        String str3 = str;
                        HardwareInfo hardwareInfo2 = hardwareInfo;
                        if (mutableStateFlow3.c(value2, BudsState.a((BudsState) value2, null, null, null, strO, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, str3, str2, hardwareInfo2, 0, hardwareInfo.e, 0, CollectionsKt.p(o, str), null, -17, 95359))) {
                            break;
                        }
                        mutableStateFlow2 = mutableStateFlow3;
                        str = str3;
                        hardwareInfo = hardwareInfo2;
                    }
                } else if (budsInfo instanceof NameInfo) {
                    String str4 = ((NameInfo) budsInfo).a;
                    MutableStateFlow mutableStateFlow4 = this.h;
                    while (true) {
                        Object value3 = mutableStateFlow4.getValue();
                        MutableStateFlow mutableStateFlow5 = mutableStateFlow4;
                        if (mutableStateFlow5.c(value3, BudsState.a((BudsState) value3, str4, str4, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -7, 131071))) {
                            break;
                        } else {
                            mutableStateFlow4 = mutableStateFlow5;
                        }
                    }
                } else if (budsInfo instanceof ColorInfo) {
                    int i2 = ((ColorInfo) budsInfo).a;
                    BudsLogger.a(this.b, "Color Update from Protocol: " + i2);
                    MutableStateFlow mutableStateFlow6 = this.h;
                    while (true) {
                        Object value4 = mutableStateFlow6.getValue();
                        MutableStateFlow mutableStateFlow7 = mutableStateFlow6;
                        int i3 = i2;
                        if (mutableStateFlow7.c(value4, BudsState.a((BudsState) value4, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, i3, null, 0, false, null, -1, 130047))) {
                            break;
                        }
                        mutableStateFlow6 = mutableStateFlow7;
                        i2 = i3;
                    }
                } else if (budsInfo instanceof PrimaryEarbud) {
                    int i4 = ((PrimaryEarbud) budsInfo).a;
                    BudsLogger.a(this.b, "Primary Earbud Update: " + i4);
                    MutableStateFlow mutableStateFlow8 = this.h;
                    while (true) {
                        Object value5 = mutableStateFlow8.getValue();
                        MutableStateFlow mutableStateFlow9 = mutableStateFlow8;
                        int i5 = i4;
                        if (mutableStateFlow9.c(value5, BudsState.a((BudsState) value5, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, i5, null, null, null, null, null, 0, null, 0, false, null, -1, 131055))) {
                            break;
                        }
                        mutableStateFlow8 = mutableStateFlow9;
                        i4 = i5;
                    }
                } else if (budsInfo instanceof ChannelIdInfo) {
                    int i6 = ((ChannelIdInfo) budsInfo).a;
                    BudsLogger.a(this.b, "channel Id: " + i6);
                    MutableStateFlow mutableStateFlow10 = this.h;
                    while (true) {
                        Object value6 = mutableStateFlow10.getValue();
                        MutableStateFlow mutableStateFlow11 = mutableStateFlow10;
                        int i7 = i6;
                        if (mutableStateFlow11.c(value6, BudsState.a((BudsState) value6, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, i7, false, null, -1, 114687))) {
                            break;
                        }
                        mutableStateFlow10 = mutableStateFlow11;
                        i6 = i7;
                    }
                }
                budsSession = this;
            }
            synchronized (budsSession.c) {
                List listK0 = CollectionsKt.k0(budsSession.e);
            }
            it = listK0.iterator();
            while (it.hasNext()) {
                ((BudsStateListener) it.next()).b(commonBluetoothDevice, budsInfo);
            }
        }
        BatteryInfo batteryInfo = (BatteryInfo) budsInfo;
        int i8 = batteryInfo.a;
        int i9 = batteryInfo.b;
        int i10 = batteryInfo.c;
        String str5 = this.b;
        StringBuilder sbH = wa.h(i8, i9, "Battery Update: L=", "%, R=", "%, Case=");
        sbH.append(i10);
        sbH.append("%");
        BudsLogger.a(str5, sbH.toString());
        MutableStateFlow mutableStateFlow12 = this.h;
        while (true) {
            Object value7 = mutableStateFlow12.getValue();
            BudsState budsState2 = (BudsState) value7;
            EarbudStatus earbudStatusA3 = EarbudStatus.a(budsState2.g, i8, false, false, false, 14);
            int i11 = i9;
            EarbudStatus earbudStatusA4 = EarbudStatus.a(budsState2.h, i11, false, false, false, 14);
            CaseStatus caseStatus2 = budsState2.i;
            boolean z5 = caseStatus2.b;
            caseStatus2.getClass();
            if (mutableStateFlow12.c(value7, BudsState.a(budsState2, null, null, null, null, false, earbudStatusA3, earbudStatusA4, new CaseStatus(i10, z5), BatteryState.a(budsState2.j, i8, false, i8 >= 0, 2), BatteryState.a(budsState2.k, i11, false, i11 >= 0, 2), BatteryState.a(budsState2.l, i10, false, i10 >= 0, 2), 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4033, 131071))) {
                break;
            } else {
                i9 = i11;
            }
        }
        budsSession = this;
        synchronized (budsSession.c) {
            List listK1 = CollectionsKt.k0(budsSession.e);
            it = listK1.iterator();
            while (it.hasNext()) {
                ((BudsStateListener) it.next()).b(commonBluetoothDevice, budsInfo);
            }
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void c(CommonBluetoothDevice commonBluetoothDevice, int i, EqualiserConfig equaliserConfig) {
        Object value;
        List listK0;
        commonBluetoothDevice.getClass();
        BudsLogger.a(this.b, "onEqualiserConfigChanged received: id=" + i);
        MutableStateFlow mutableStateFlow = this.h;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.c(value, BudsState.a((BudsState) value, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, equaliserConfig, -1, 65535)));
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).c(commonBluetoothDevice, i, equaliserConfig);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void d(CommonBluetoothDevice commonBluetoothDevice, int i, int i2, int i3) {
        List listK0;
        commonBluetoothDevice.getClass();
        String str = "GESTURE EVENT RECEIVED -> index=" + i + ", config=" + i2 + ", result=" + i3;
        BudsLogger.d(this.b, str);
        System.out.println((Object) str);
        this.j.f(new GestureTutorialResult(i, i2, i3));
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).d(commonBluetoothDevice, i, i2, i3);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void f(CommonBluetoothDevice commonBluetoothDevice, AudioSharingConfig audioSharingConfig) {
        List listK0;
        commonBluetoothDevice.getClass();
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).f(commonBluetoothDevice, audioSharingConfig);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void g(CommonBluetoothDevice commonBluetoothDevice) {
        Object value;
        List listK0;
        commonBluetoothDevice.getClass();
        BudsLogger.d(this.b, "onReady received");
        MutableStateFlow mutableStateFlow = this.h;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.c(value, BudsState.a((BudsState) value, null, null, BudsConnectionState.Connected.a, null, true, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, true, false, 0, null, null, null, null, null, 0, null, 0, false, null, -41, 131067)));
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.e);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsStateListener) it.next()).g(commonBluetoothDevice);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void h(CommonBluetoothDevice commonBluetoothDevice, ToggleConfigs toggleConfigs) {
        List listK0;
        commonBluetoothDevice.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i = 0; i < 7; i++) {
            int i2 = toggleConfigs.b[i];
            if (i2 != -1) {
                linkedHashMap.put(Integer.valueOf(i), Integer.valueOf(i2));
            }
            int i3 = toggleConfigs.c[i];
            if (i3 != -1) {
                linkedHashMap2.put(Integer.valueOf(i), Integer.valueOf(i3));
            }
        }
        MutableStateFlow mutableStateFlow = this.h;
        while (true) {
            Object value = mutableStateFlow.getValue();
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            LinkedHashMap linkedHashMap4 = linkedHashMap2;
            MutableStateFlow mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.c(value, BudsState.a((BudsState) value, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, linkedHashMap3, linkedHashMap4, null, null, null, 0, null, 0, false, null, -1, 130975))) {
                break;
            }
            mutableStateFlow = mutableStateFlow2;
            linkedHashMap = linkedHashMap3;
            linkedHashMap2 = linkedHashMap4;
        }
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).h(commonBluetoothDevice, toggleConfigs);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsConfigListener
    public final void i(CommonBluetoothDevice commonBluetoothDevice, DualConnectionConfig dualConnectionConfig) {
        List listK0;
        commonBluetoothDevice.getClass();
        u(dualConnectionConfig);
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.f);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsConfigListener) it.next()).i(commonBluetoothDevice, dualConnectionConfig);
        }
    }

    @Override // com.motorola.budslib.kmp.sdk.BudsStateListener
    public final void j(CommonBluetoothDevice commonBluetoothDevice, int i, int i2) {
        boolean z;
        DisconnectReason disconnectReason;
        boolean z2;
        BudsConnectionState disconnected;
        Object value;
        BudsState budsState;
        List listK0;
        commonBluetoothDevice.getClass();
        BudsLogger.a(this.b, "onConnectStateChanged received: " + i + ", reason: " + i2);
        synchronized (this.c) {
            z = this.g;
            this.g = false;
        }
        if (z) {
            disconnectReason = DisconnectReason.g;
        } else if (i2 == 2) {
            disconnectReason = DisconnectReason.h;
        } else if (i2 == 8) {
            disconnectReason = DisconnectReason.i;
        } else if (i2 == 3) {
            disconnectReason = DisconnectReason.j;
        } else {
            disconnectReason = i2 == 0 ? DisconnectReason.h : DisconnectReason.k;
        }
        synchronized (this.c) {
            z2 = this.l;
            if (i == 2 || (i == 0 && z2)) {
                this.l = false;
                Job job = this.n;
                if (job != null) {
                    job.i(null);
                }
            }
        }
        if (i != 0) {
            if (i != 1) {
                disconnected = i != 2 ? new BudsConnectionState.Disconnected(disconnectReason) : BudsConnectionState.Connected.a;
            } else {
                disconnected = BudsConnectionState.Connecting.a;
            }
        } else if (z2) {
            BudsLogger.a(this.b, "onConnectStateChanged: Disconnected expectedly due to Low Latency toggle. Preserving state.");
            disconnected = new BudsConnectionState.Disconnected(disconnectReason);
        } else {
            p();
            disconnected = new BudsConnectionState.Disconnected(disconnectReason);
        }
        BudsConnectionState budsConnectionState = disconnected;
        MutableStateFlow mutableStateFlow = this.h;
        do {
            value = mutableStateFlow.getValue();
            budsState = (BudsState) value;
        } while (!mutableStateFlow.c(value, BudsState.a(budsState, null, null, budsConnectionState, null, budsConnectionState instanceof BudsConnectionState.Connected, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, i == 0 ? false : budsState.I, false, 0, null, null, null, null, null, 0, null, 0, false, null, -41, 131067)));
        synchronized (this.c) {
            listK0 = CollectionsKt.k0(this.e);
        }
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            ((BudsStateListener) it.next()).j(commonBluetoothDevice, i, i2);
        }
    }

    public final void k() {
        BudsLogger.d(this.b, "Executing cleanup() for session");
        CoroutineScopeKt.b(this.m, null);
        BudsProxy budsProxy = this.d;
        budsProxy.d = null;
        budsProxy.e = null;
        BudsBluetoothTransport budsBluetoothTransport = budsProxy.c;
        budsBluetoothTransport.g(null);
        if (budsBluetoothTransport.getF() == BudsBluetoothTransport.State.h) {
            budsProxy.p();
            budsBluetoothTransport.a();
        }
        if (budsProxy.y != null) {
            budsProxy.y = null;
        }
        Job job = budsProxy.z.c;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        CoroutineScopeKt.b(budsProxy.b, null);
    }

    public final void l() {
        synchronized (this.c) {
            if (!((BudsState) this.h.getValue()).f && !Intrinsics.a(((BudsState) this.h.getValue()).d, BudsConnectionState.Connecting.a)) {
                BudsLogger.d(this.b, "Executing connect() for session");
                this.g = false;
                BudsProxy budsProxy = this.d;
                budsProxy.c.b(budsProxy.a.a);
                return;
            }
            BudsLogger.a(this.b, "connect() ignored: Session is already " + ((BudsState) this.h.getValue()).d);
        }
    }

    public final OtaDfuManager m(OTAServiceConfig oTAServiceConfig, FirmwareController$createInstallServiceListener$1 firmwareController$createInstallServiceListener$1) {
        BluetoothDevice remoteDevice;
        String str = this.b;
        BudsLogger.a(str, "createOtaTask requested");
        CommonBluetoothDevice commonBluetoothDevice = this.a;
        AndroidBudsBluetoothManager androidBudsBluetoothManager = AndroidBudsBluetoothManager.o;
        if (androidBudsBluetoothManager == null) {
            j.m("AndroidBudsBluetoothManager not initialized with context");
            return null;
        }
        commonBluetoothDevice.getClass();
        String str2 = commonBluetoothDevice.a;
        BudsBluetoothTransport budsBluetoothTransportA = androidBudsBluetoothManager.a(commonBluetoothDevice);
        if (budsBluetoothTransportA instanceof AndroidBudsSppTransport) {
            LinkedHashMap linkedHashMap = androidBudsBluetoothManager.k;
            Object obj = linkedHashMap.get(str2);
            if (obj == null) {
                BluetoothAdapter bluetoothAdapter = androidBudsBluetoothManager.c;
                if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str2)) == null) {
                    j.x(l.j("Invalid Bluetooth address: ", str2));
                    return null;
                }
                AndroidBudsSppTransport androidBudsSppTransport = new AndroidBudsSppTransport(remoteDevice, "66666666-6666-6666-6666-666666666666");
                linkedHashMap.put(str2, androidBudsSppTransport);
                obj = androidBudsSppTransport;
            }
            budsBluetoothTransportA = (BudsBluetoothTransport) obj;
            if (budsBluetoothTransportA.getF() == BudsBluetoothTransport.State.f) {
                BudsLogger.d(androidBudsBluetoothManager.b, "Connecting dedicated SPP OTA transport for " + str2);
                budsBluetoothTransportA.b(str2);
            }
        }
        AndroidDfuTransport androidDfuTransport = new AndroidDfuTransport(budsBluetoothTransportA);
        DeviceProtocol deviceProtocol = budsBluetoothTransportA.e() ? DeviceProtocol.g : DeviceProtocol.f;
        oTAServiceConfig.a = deviceProtocol;
        Log.i(str, "createOtaTask: resolved transport deviceProtocol=" + deviceProtocol);
        OtaDfuManager otaDfuManager = new OtaDfuManager(oTAServiceConfig, firmwareController$createInstallServiceListener$1);
        otaDfuManager.c = androidDfuTransport;
        androidDfuTransport.b = otaDfuManager;
        return otaDfuManager;
    }

    public final BudsInfo n(int i) {
        int i2;
        BudsProxy budsProxy = this.d;
        budsProxy.getClass();
        BudsInfoType.h.getClass();
        BudsInfoType budsInfoType = (BudsInfoType) BudsInfoType.i.get(Integer.valueOf(i));
        if (budsInfoType == null) {
            return null;
        }
        ConfigInfoManager configInfoManager = budsProxy.y;
        if (configInfoManager != null) {
            BudsInfo budsInfoC = configInfoManager.c(budsInfoType);
            if (budsInfoC != null) {
                return budsInfoC;
            }
            switch (i) {
                case 0:
                    i2 = 0;
                    break;
                case 1:
                    i2 = 4;
                    break;
                case 2:
                    i2 = 5;
                    break;
                case 3:
                    i2 = 6;
                    break;
                case 4:
                default:
                    i2 = 65535;
                    break;
                case 5:
                    i2 = 1;
                    break;
                case 6:
                    i2 = 3;
                    break;
                case 7:
                    i2 = 10;
                    break;
                case 8:
                    i2 = 12;
                    break;
            }
            if (!budsProxy.i) {
                Log.w("BudsProxy", "fetch info before ready - allowed for prototype");
            }
            budsProxy.q(i2, null);
        }
        return (BudsInfo) budsInfoType.g.invoke();
    }

    public final void p() {
        MutableStateFlow mutableStateFlow;
        Object value;
        CommonBluetoothDevice commonBluetoothDevice;
        String str;
        String str2;
        String str3;
        String strO;
        String str4;
        BudsLogger.a(this.b, "Resetting BudsState to initial device metadata");
        do {
            mutableStateFlow = this.h;
            value = mutableStateFlow.getValue();
            commonBluetoothDevice = this.a;
            str = commonBluetoothDevice.a;
            String str5 = commonBluetoothDevice.b;
            str2 = str5 != null ? str5 : "";
            str3 = str5 != null ? str5 : "";
            strO = o(commonBluetoothDevice.e);
            str4 = commonBluetoothDevice.e;
        } while (!mutableStateFlow.c(value, new BudsState(str, str2, str3, new BudsConnectionState.Disconnected(DisconnectReason.f), strO, str4, commonBluetoothDevice.f, CollectionsKt.p(o, str4), -32)));
        this.d.p();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x018b  */
    public final void q(BudsConfigType budsConfigType, int i) {
        Object value;
        boolean z;
        Object value2;
        boolean z2;
        Object value3;
        boolean z3;
        Object value4;
        boolean z4;
        Object value5;
        boolean z5;
        Object value6;
        boolean z6;
        Object value7;
        Object value8;
        boolean z7;
        Object value9;
        boolean z8;
        Object value10;
        boolean z9;
        Object value11;
        boolean z10;
        Object value12;
        boolean z11;
        Object value13;
        boolean z12;
        Integer num;
        Integer num2;
        Integer num3;
        BudsSession budsSession;
        int i2;
        int i3;
        int i4;
        Pair pair;
        char c = 2;
        Integer num4 = 2;
        int i5 = 0;
        Integer num5 = 0;
        boolean z13 = true;
        Integer num6 = 1;
        BudsLogger.d(this.b, "Executing setConfigState for " + budsConfigType + " with state: " + i);
        char c2 = 3;
        Object obj = null;
        if (budsConfigType == BudsConfigType.j) {
            MutableStateFlow mutableStateFlow = this.h;
            while (true) {
                Object value14 = mutableStateFlow.getValue();
                num = num4;
                num2 = num5;
                num3 = num6;
                if (mutableStateFlow.c(value14, BudsState.a((BudsState) value14, null, null, null, null, false, null, null, null, null, null, null, i, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4097, 131071))) {
                    break;
                }
                num4 = num;
                num5 = num2;
                num6 = num3;
                c = 2;
                z13 = true;
                c2 = 3;
                obj = null;
            }
            if (i != 0) {
                i4 = 1;
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        i2 = 3;
                        if (i == 3) {
                            budsSession = this;
                            pair = new Pair(num, 4);
                        } else if (i != 4) {
                            budsSession = this;
                            BudsLogger.b(budsSession.b, "Invalid ANC mode requested: " + i, null);
                            pair = null;
                        } else {
                            budsSession = this;
                            pair = new Pair(num3, 3);
                        }
                    } else {
                        budsSession = this;
                        i2 = 3;
                        pair = new Pair(num, num2);
                    }
                } else {
                    budsSession = this;
                    i2 = 3;
                    i3 = 2;
                    pair = new Pair(num3, num3);
                }
            } else {
                budsSession = this;
                i2 = 3;
                i3 = 2;
                i4 = 1;
                pair = new Pair(num2, num2);
            }
            if (pair != null) {
                int iIntValue = ((Number) pair.f).intValue();
                int iIntValue2 = ((Number) pair.g).intValue();
                BudsProxy budsProxy = budsSession.d;
                budsProxy.getClass();
                if (iIntValue == 0) {
                    if (iIntValue2 != 0) {
                        Log.w("BudsProxy", "unexpected type 0 set with none mode");
                    }
                    budsProxy.r(new NoiseConfig(iIntValue, iIntValue2));
                    return;
                }
                if (iIntValue != i4) {
                    if (iIntValue != i3) {
                        return;
                    }
                    if (iIntValue2 == i4 || iIntValue2 == i3 || iIntValue2 == i2) {
                        Log.w("BudsProxy", "unexpected type " + iIntValue2 + " set with transparency mode");
                        iIntValue = 0;
                    } else {
                        i5 = iIntValue2;
                    }
                } else if (iIntValue2 == 0 || iIntValue2 == 4) {
                    Log.w("BudsProxy", "unexpected type " + iIntValue2 + " set with noise cancellation mode");
                    iIntValue = 0;
                } else {
                    i5 = iIntValue2;
                }
                iIntValue2 = i5;
                budsProxy.r(new NoiseConfig(iIntValue, iIntValue2));
                return;
            }
            return;
        }
        boolean z14 = i == 1;
        int iOrdinal = budsConfigType.ordinal();
        if (iOrdinal == 5) {
            boolean z15 = z14;
            MutableStateFlow mutableStateFlow2 = this.h;
            do {
                value = mutableStateFlow2.getValue();
                z = z15;
                z15 = z;
            } while (!mutableStateFlow2.c(value, BudsState.a((BudsState) value, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, z, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -32769, 131071)));
        } else if (iOrdinal == 13) {
            boolean z16 = z14;
            MutableStateFlow mutableStateFlow3 = this.h;
            do {
                value2 = mutableStateFlow3.getValue();
                z2 = z16;
                z16 = z2;
            } while (!mutableStateFlow3.c(value2, BudsState.a((BudsState) value2, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, z2, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -65537, 131071)));
        } else if (iOrdinal == 25) {
            boolean z17 = z14;
            MutableStateFlow mutableStateFlow4 = this.h;
            do {
                value3 = mutableStateFlow4.getValue();
                z3 = z17;
                z17 = z3;
            } while (!mutableStateFlow4.c(value3, BudsState.a((BudsState) value3, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, z3, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -1048577, 131071)));
        } else if (iOrdinal == 27) {
            boolean z18 = z14;
            MutableStateFlow mutableStateFlow5 = this.h;
            do {
                value4 = mutableStateFlow5.getValue();
                z4 = z18;
                z18 = z4;
            } while (!mutableStateFlow5.c(value4, BudsState.a((BudsState) value4, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, z4, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -262145, 131071)));
        } else if (iOrdinal == 30) {
            boolean z19 = z14;
            MutableStateFlow mutableStateFlow6 = this.h;
            do {
                value5 = mutableStateFlow6.getValue();
                z5 = z19;
                z19 = z5;
            } while (!mutableStateFlow6.c(value5, BudsState.a((BudsState) value5, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, z5, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -2097153, 131071)));
        } else if (iOrdinal == 37) {
            boolean z20 = z14;
            MutableStateFlow mutableStateFlow7 = this.h;
            do {
                value6 = mutableStateFlow7.getValue();
                z6 = z20;
                z20 = z6;
            } while (!mutableStateFlow7.c(value6, BudsState.a((BudsState) value6, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, z6, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -524289, 131071)));
        } else if (iOrdinal == 10) {
            boolean z21 = z14;
            MutableStateFlow mutableStateFlow8 = this.h;
            do {
                value7 = mutableStateFlow8.getValue();
            } while (!mutableStateFlow8.c(value7, BudsState.a((BudsState) value7, null, null, null, null, false, null, null, null, null, null, null, 0, false, z21, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -16385, 131071)));
        } else if (iOrdinal == 11) {
            boolean z22 = z14;
            MutableStateFlow mutableStateFlow9 = this.h;
            do {
                value8 = mutableStateFlow9.getValue();
                z7 = z22;
                z22 = z7;
            } while (!mutableStateFlow9.c(value8, BudsState.a((BudsState) value8, null, null, null, null, false, null, null, null, null, null, null, 0, z7, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -8193, 131071)));
            synchronized (this.c) {
                try {
                    this.l = true;
                    Job job = this.n;
                    if (job != null) {
                        job.i(null);
                    }
                    this.n = BuildersKt.c(this.m, null, null, new BudsSession$setConfigState$4$1(this, null), 3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iOrdinal == 21) {
            boolean z23 = z14;
            MutableStateFlow mutableStateFlow10 = this.h;
            do {
                value9 = mutableStateFlow10.getValue();
                z8 = z23;
                z23 = z8;
            } while (!mutableStateFlow10.c(value9, BudsState.a((BudsState) value9, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, z8, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4194305, 131071)));
        } else if (iOrdinal != 22) {
            switch (iOrdinal) {
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    boolean z24 = z14;
                    MutableStateFlow mutableStateFlow11 = this.h;
                    do {
                        value11 = mutableStateFlow11.getValue();
                        z10 = z24;
                        z24 = z10;
                    } while (!mutableStateFlow11.c(value11, BudsState.a((BudsState) value11, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, z10, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -8388609, 131071)));
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    boolean z25 = z14;
                    MutableStateFlow mutableStateFlow12 = this.h;
                    do {
                        value12 = mutableStateFlow12.getValue();
                        z11 = z25;
                        z25 = z11;
                    } while (!mutableStateFlow12.c(value12, BudsState.a((BudsState) value12, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, z11, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -16777217, 131071)));
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    boolean z26 = z14;
                    MutableStateFlow mutableStateFlow13 = this.h;
                    do {
                        value13 = mutableStateFlow13.getValue();
                        z12 = z26;
                        z26 = z12;
                    } while (!mutableStateFlow13.c(value13, BudsState.a((BudsState) value13, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, z12, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -33554433, 131071)));
                    break;
                case 42:
                    MutableStateFlow mutableStateFlow14 = this.h;
                    while (true) {
                        Object value15 = mutableStateFlow14.getValue();
                        boolean z27 = z14;
                        if (!mutableStateFlow14.c(value15, BudsState.a((BudsState) value15, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, z27, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -268435457, 131071))) {
                            z14 = z27;
                        }
                        break;
                    }
                    break;
            }
        } else {
            boolean z28 = z14;
            MutableStateFlow mutableStateFlow15 = this.h;
            do {
                value10 = mutableStateFlow15.getValue();
                z9 = z28;
                z28 = z9;
            } while (!mutableStateFlow15.c(value10, BudsState.a((BudsState) value10, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, z9, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -131073, 131071)));
        }
        this.d.s(budsConfigType.f, i);
    }

    public final void r(float[] fArr) {
        boolean z;
        UserSetEqualiserUnit userSetEqualiserUnit;
        UserSetEqualiserUnit userSetEqualiserUnit2;
        BudsLogger.a(this.b, "setEqBands requested");
        BudsProxy budsProxy = this.d;
        budsProxy.getClass();
        if (fArr.length > 10) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        int i2 = 0;
        for (float f : fArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) String.valueOf(f));
        }
        sb.append((CharSequence) "");
        Log.i("BudsProxy", "setEqBands called with gains: ".concat(sb.toString()));
        ConfigInfoManager configInfoManager = budsProxy.y;
        if (configInfoManager != null) {
            EqualiserConfig equaliserConfigB = configInfoManager.b();
            List list = equaliserConfigB.g;
            byte[] bArrL = null;
            ArrayList arrayList = (list == null || (userSetEqualiserUnit2 = (UserSetEqualiserUnit) CollectionsKt.y(list)) == null) ? null : userSetEqualiserUnit2.e;
            if (list == null || list.isEmpty() || arrayList == null || arrayList.isEmpty() || arrayList.size() != fArr.length) {
                Log.i("BudsProxy", "setEqBands: equaliserBandUnitList is empty, null, or has mismatched size (" + (arrayList != null ? Integer.valueOf(arrayList.size()) : null) + " vs " + fArr.length + "). Rebuilding default configuration.");
                List list2 = budsProxy.f().g;
                list2.getClass();
                equaliserConfigB.g = list2;
                UserSetEqualiserUnit userSetEqualiserUnit3 = (UserSetEqualiserUnit) CollectionsKt.y(list2);
                arrayList = userSetEqualiserUnit3 != null ? userSetEqualiserUnit3.e : null;
                z = true;
            } else {
                z = false;
            }
            if (arrayList != null) {
                Log.i("BudsProxy", wa.d(arrayList.size(), fArr.length, "setEqBands: Comparing active bandUnits (", " bands) with new gains (", " bands)"));
                int length = fArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if (i3 < arrayList.size()) {
                        BudsLogger.a("BudsProxy", "setEqBands gains[" + i3 + "] old=" + ((EqualiserBandUnit) arrayList.get(i3)).b + " new=" + fArr[i3]);
                        if (((EqualiserBandUnit) arrayList.get(i3)).b != fArr[i3]) {
                            ((EqualiserBandUnit) arrayList.get(i3)).b = fArr[i3];
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                Log.w("BudsProxy", "EQ gain not changed");
                return;
            }
            Log.i("BudsProxy", "setEqBands: Changes detected, sending PDU.OP_SET_USER_SET_CONFIGURATION command.");
            List list3 = equaliserConfigB.g;
            if (list3 != null && (userSetEqualiserUnit = (UserSetEqualiserUnit) CollectionsKt.y(list3)) != null) {
                ArrayList arrayList2 = userSetEqualiserUnit.e;
                byte[] bArrL2 = ArraysKt.L(ArraysKt.L(ArraysKt.L(new byte[]{(byte) (userSetEqualiserUnit.a & 255)}, PduParser.c(PduParser.j(Float.floatToRawIntBits(userSetEqualiserUnit.b)))), PduParser.c(PduParser.j(Float.floatToRawIntBits(userSetEqualiserUnit.c)))), PduParser.c(PduParser.j(userSetEqualiserUnit.d)));
                int size = arrayList2.size();
                bArrL = bArrL2;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    EqualiserBandUnit equaliserBandUnit = (EqualiserBandUnit) obj;
                    bArrL = ArraysKt.L(bArrL, ArraysKt.L(ArraysKt.L(ArraysKt.L(PduParser.c(PduParser.j(equaliserBandUnit.a)), PduParser.c(PduParser.j(Float.floatToRawIntBits(equaliserBandUnit.b)))), PduParser.c(PduParser.j(Float.floatToRawIntBits(equaliserBandUnit.c)))), PduParser.c(PduParser.j(Float.floatToRawIntBits(equaliserBandUnit.d)))));
                }
            }
            budsProxy.m(774, bArrL);
        }
    }

    public final void s(boolean z, boolean z2) {
        BudsLogger.a(this.b, "setFindDevice requested: L=" + z + ", R=" + z2);
        FindDeviceConfig findDeviceConfig = new FindDeviceConfig();
        findDeviceConfig.b = z ? 1 : 0;
        findDeviceConfig.c = z2 ? 1 : 0;
        this.d.r(findDeviceConfig);
    }

    public final void t(int i, int i2, int i3) {
        StringBuilder sbH = wa.h(i, i2, "Executing setGesture for unit: ", ", index: ", ", config: ");
        sbH.append(i3);
        BudsLogger.d(this.b, sbH.toString());
        ToggleUnit toggleUnit = new ToggleUnit(i, i2, i3);
        BudsProxy budsProxy = this.d;
        budsProxy.m(258, new byte[]{(byte) i, (byte) i2, (byte) i3});
        if (i2 >= 7) {
            Log.e("BudsProxy", "unreachable config index " + i2, null);
        } else {
            if (i == 255) {
                budsProxy.o = i3;
                BudsLogger.a("BudsProxy", "only use for demo mode, only, no storage required");
                return;
            }
            ConfigInfoManager configInfoManager = budsProxy.y;
            if (configInfoManager != null) {
                configInfoManager.f(toggleUnit);
                if (budsProxy.o != 0) {
                    budsProxy.o = 0;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[PHI: r5
  0x0022: PHI (r5v3 int) = (r5v0 int), (r5v2 int) binds: [B:11:0x0020, B:17:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public final void u(BudsConfig budsConfig) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        BudsState budsState;
        Object value14;
        Object value15;
        BudsState budsState2;
        Object value16;
        Object value17;
        Object value18;
        int i;
        Object value19;
        Object value20;
        int i2;
        Object value21;
        boolean z = budsConfig instanceof NoiseConfig;
        MutableStateFlow mutableStateFlow = this.h;
        int i3 = 1;
        if (z) {
            NoiseConfig noiseConfig = (NoiseConfig) budsConfig;
            int i4 = noiseConfig.b;
            int i5 = noiseConfig.c;
            if (i4 == 0) {
                i2 = 0;
            } else if (i4 == 1 && i5 == 3) {
                i2 = 4;
            } else if (i4 == 1) {
                i2 = i3;
            } else {
                i3 = 2;
                if (i4 == 2 && i5 == 4) {
                    i2 = 3;
                } else if (i4 == 2) {
                    i2 = i3;
                } else {
                    i2 = 0;
                }
            }
            do {
                value21 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value21, BudsState.a((BudsState) value21, null, null, null, null, false, null, null, null, null, null, null, i2, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4097, 131071)));
            return;
        }
        if (budsConfig instanceof GameModeConfig) {
            boolean z2 = ((GameModeConfig) budsConfig).c == 1;
            do {
                value20 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value20, BudsState.a((BudsState) value20, null, null, null, null, false, null, null, null, null, null, null, 0, z2, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -8193, 131071)));
            return;
        }
        if (budsConfig instanceof FitConfig) {
            FitConfig fitConfig = (FitConfig) budsConfig;
            int i6 = fitConfig.c;
            if (i6 == -1 && fitConfig.d == -1 && fitConfig.e != 4 && (i = fitConfig.b) != 0 && i != -1) {
                boolean z3 = i == 1;
                do {
                    value19 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.c(value19, BudsState.a((BudsState) value19, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, z3, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, Integer.MAX_VALUE, 131071)));
                return;
            } else {
                FitResult.g.getClass();
                FitResult fitResultA = FitResult.Companion.a(i6);
                FitResult fitResultA2 = FitResult.Companion.a(fitConfig.d);
                do {
                    value18 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.c(value18, BudsState.a((BudsState) value18, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, fitResultA, fitResultA2, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, Integer.MAX_VALUE, 131068)));
                return;
            }
        }
        if (budsConfig instanceof HiResConfig) {
            boolean z4 = ((HiResConfig) budsConfig).c == 1;
            do {
                value17 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value17, BudsState.a((BudsState) value17, null, null, null, null, false, null, null, null, null, null, null, 0, false, z4, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -16385, 131071)));
            return;
        }
        if (budsConfig instanceof InEarDetectionConfig) {
            boolean z5 = ((InEarDetectionConfig) budsConfig).b == 1;
            do {
                value16 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value16, BudsState.a((BudsState) value16, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, z5, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -32769, 131071)));
            return;
        }
        if (budsConfig instanceof InEarStatusConfig) {
            InEarStatusConfig inEarStatusConfig = (InEarStatusConfig) budsConfig;
            boolean z6 = inEarStatusConfig.b == 1;
            boolean z7 = inEarStatusConfig.c == 1;
            do {
                value15 = mutableStateFlow.getValue();
                budsState2 = (BudsState) value15;
            } while (!mutableStateFlow.c(value15, BudsState.a(budsState2, null, null, null, null, false, EarbudStatus.a(budsState2.g, 0, false, z6, false, 11), EarbudStatus.a(budsState2.h, 0, false, z7, false, 11), null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -193, 131071)));
            return;
        }
        if (budsConfig instanceof DualConnectionConfig) {
            boolean z8 = ((DualConnectionConfig) budsConfig).c == 1;
            do {
                value14 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value14, BudsState.a((BudsState) value14, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, z8, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -65537, 131071)));
            return;
        }
        if (budsConfig instanceof InCaseConfig) {
            InCaseConfig inCaseConfig = (InCaseConfig) budsConfig;
            boolean z9 = inCaseConfig.b == 1;
            boolean z10 = inCaseConfig.c == 1;
            do {
                value13 = mutableStateFlow.getValue();
                budsState = (BudsState) value13;
            } while (!mutableStateFlow.c(value13, BudsState.a(budsState, null, null, null, null, false, EarbudStatus.a(budsState.g, 0, false, false, z9, 7), EarbudStatus.a(budsState.h, 0, false, false, z10, 7), null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -193, 131071)));
            return;
        }
        if (budsConfig instanceof CrystalTalkConfig) {
            boolean z11 = ((CrystalTalkConfig) budsConfig).c == 1;
            do {
                value12 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value12, BudsState.a((BudsState) value12, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, z11, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -131073, 131071)));
            return;
        }
        if (budsConfig instanceof CaseRecordingConfig) {
            boolean z12 = ((CaseRecordingConfig) budsConfig).c == 1;
            do {
                value11 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value11, BudsState.a((BudsState) value11, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, z12, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -262145, 131071)));
            return;
        }
        if (budsConfig instanceof DangerDetectionConfig) {
            boolean z13 = ((DangerDetectionConfig) budsConfig).c == 1;
            do {
                value10 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value10, BudsState.a((BudsState) value10, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, z13, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -524289, 131071)));
            return;
        }
        if (budsConfig instanceof AutoVolumeConfig) {
            boolean z14 = ((AutoVolumeConfig) budsConfig).c == 1;
            do {
                value9 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value9, BudsState.a((BudsState) value9, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, z14, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -1048577, 131071)));
            return;
        }
        if (budsConfig instanceof BassEnhancementConfig) {
            boolean z15 = ((BassEnhancementConfig) budsConfig).c == 1;
            do {
                value8 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value8, BudsState.a((BudsState) value8, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, z15, false, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -2097153, 131071)));
            return;
        }
        if (budsConfig instanceof VolumeBoostConfig) {
            boolean z16 = ((VolumeBoostConfig) budsConfig).c == 1;
            do {
                value7 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value7, BudsState.a((BudsState) value7, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, z16, false, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -4194305, 131071)));
            return;
        }
        if (budsConfig instanceof FindDeviceConfig) {
            FindDeviceConfig findDeviceConfig = (FindDeviceConfig) budsConfig;
            boolean z17 = findDeviceConfig.b == 1;
            boolean z18 = findDeviceConfig.c == 1;
            do {
                value6 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value6, BudsState.a((BudsState) value6, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, z17, z18, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -1610612737, 131071)));
            return;
        }
        if (budsConfig instanceof MaxVolumeProtectionConfig) {
            boolean z19 = ((MaxVolumeProtectionConfig) budsConfig).c == 1;
            do {
                value5 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value5, BudsState.a((BudsState) value5, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, z19, false, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -8388609, 131071)));
            return;
        }
        if (budsConfig instanceof BoostVoiceStronglyConfig) {
            boolean z20 = ((BoostVoiceStronglyConfig) budsConfig).c == 1;
            do {
                value4 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value4, BudsState.a((BudsState) value4, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, z20, false, 0, 0, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -16777217, 131071)));
            return;
        }
        if (budsConfig instanceof ConversationAwarenessConfig) {
            ConversationAwarenessConfig conversationAwarenessConfig = (ConversationAwarenessConfig) budsConfig;
            boolean z21 = conversationAwarenessConfig.c == 1;
            do {
                value3 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value3, BudsState.a((BudsState) value3, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, z21, conversationAwarenessConfig.d, conversationAwarenessConfig.e, false, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -234881025, 131071)));
            return;
        }
        if (budsConfig instanceof LeakageCompensationConfig) {
            boolean z22 = ((LeakageCompensationConfig) budsConfig).c == 1;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value2, BudsState.a((BudsState) value2, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, z22, false, false, false, null, null, false, false, 0, null, null, null, null, null, 0, null, 0, false, null, -268435457, 131071)));
        } else if (budsConfig instanceof DemoConfig) {
            boolean z23 = ((DemoConfig) budsConfig).c == 1;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.c(value, BudsState.a((BudsState) value, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, z23, 0, null, null, null, null, null, 0, null, 0, false, null, -1, 131063)));
        }
    }
}
