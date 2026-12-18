package com.motorola.budslib.kmp.proxy;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.bluetooth.AndroidBudsBluetoothManager;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.ConfigInfoManager;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.BudsInfoType;
import com.motorola.budslib.kmp.sdk.constant.EqualiserBandUnit;
import com.motorola.budslib.kmp.sdk.constant.FeatureUnit;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.UserSetEqualiserUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckPointDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DemoConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EarCanalConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FindDeviceConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FitConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FmdValuesConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogCollectDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogDataTypeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChannelIdInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.ColorInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.FeatureInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.HardwareInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.NameInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.budslib.kmp.sdk.constant.infos.ProfileVersionInfo;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import com.motorola.budslib.kmp.server.utils.PduParser;
import com.motorola.budslib.kmp.server.utils.RetryHelper;
import com.motorola.budslib.kmp.utils.PlatformUtils;
import com.motorola.motobuds.DeviceClientImpl$registerBudsLogStateListener$kmpListener$1;
import defpackage.aa;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.AbstractCollection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.datetime.Clock;
import okio.Buffer;
import okio.FileSystem;
import okio.JvmSystemFileSystem;
import okio.Okio;
import okio.Path;
import okio.RealBufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/proxy/BudsProxy;", "Lcom/motorola/budslib/kmp/bluetooth/BudsBluetoothTransport$Listener;", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsProxy implements BudsBluetoothTransport.Listener {
    public static final int[] A = {0, 1};
    public static final int[] B = {3, 4, 5, 6, 12, 10};
    public static final int[] C = {2, 256, 512, 514};
    public static final int[] D = {768, 769, 770, 772};
    public final CommonBluetoothDevice a;
    public final CoroutineScope b;
    public final BudsBluetoothTransport c;
    public BudsSession d;
    public BudsSession e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public BudsInfo m;
    public final Object n;
    public int o;
    public int p;
    public final StringBuilder q;
    public final Buffer r;
    public Path s;
    public int t;
    public Job u;
    public final long v;
    public DeviceClientImpl$registerBudsLogStateListener$kmpListener$1 w;
    public final CoroutineDispatcher x;
    public ConfigInfoManager y;
    public final RetryHelper z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/motorola/budslib/kmp/proxy/BudsProxy$Companion;", "", "", "TAG", "Ljava/lang/String;", "MODEL_VIOLIN", "", "INFO_AND_CONFIGS_MASK", "I", "", "initOpCode", "[I", "infoOpCodes", "configOpCodes", "eqConfigOpCodes", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BudsInfoType.values().length];
            try {
                BudsInfoType.Companion companion = BudsInfoType.h;
                iArr[7] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsInfoType.Companion companion2 = BudsInfoType.h;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BudsInfoType.Companion companion3 = BudsInfoType.h;
                iArr[5] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public BudsProxy(CommonBluetoothDevice commonBluetoothDevice) {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultScheduler.getClass();
        ContextScope contextScopeA = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultScheduler, completableJobB));
        commonBluetoothDevice.getClass();
        this.a = commonBluetoothDevice;
        this.b = contextScopeA;
        AndroidBudsBluetoothManager androidBudsBluetoothManager = AndroidBudsBluetoothManager.o;
        if (androidBudsBluetoothManager == null) {
            j.m("AndroidBudsBluetoothManager not initialized with context");
            throw null;
        }
        BudsBluetoothTransport budsBluetoothTransportA = androidBudsBluetoothManager.a(commonBluetoothDevice);
        this.c = budsBluetoothTransportA;
        this.n = new Object();
        this.p = 1;
        this.q = new StringBuilder();
        this.r = new Buffer();
        this.v = 3000L;
        this.x = defaultScheduler.K0(1, null);
        this.y = new ConfigInfoManager();
        this.z = new RetryHelper(contextScopeA, new BudsProxy$retryHelper$1(this));
        budsBluetoothTransportA.g(this);
        ConfigInfoManager configInfoManager = this.y;
        if (configInfoManager != null) {
            configInfoManager.e(4, f());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:163:0x0666  */
    /* JADX WARN: Code duplicated, block: B:165:0x0669  */
    /* JADX WARN: Code duplicated, block: B:167:0x0672  */
    /* JADX WARN: Code duplicated, block: B:169:0x0676  */
    /* JADX WARN: Code duplicated, block: B:172:0x067f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0695  */
    /* JADX WARN: Code duplicated, block: B:175:0x069a  */
    /* JADX WARN: Code duplicated, block: B:176:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:182:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:185:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:187:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:189:0x070e  */
    /* JADX WARN: Code duplicated, block: B:191:0x072c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0760 A[Catch: all -> 0x0768, TryCatch #8 {all -> 0x0768, blocks: (B:193:0x075b, B:195:0x0760, B:198:0x076b), top: B:448:0x075b, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x076b A[Catch: all -> 0x0768, TRY_LEAVE, TryCatch #8 {all -> 0x0768, blocks: (B:193:0x075b, B:195:0x0760, B:198:0x076b), top: B:448:0x075b, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0784 A[Catch: Exception -> 0x07a5, TRY_LEAVE, TryCatch #9 {Exception -> 0x07a5, blocks: (B:192:0x0734, B:209:0x0784, B:213:0x07a7, B:206:0x077e, B:193:0x075b, B:195:0x0760, B:198:0x076b, B:203:0x0779), top: B:449:0x0734, inners: #8, #10 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x07a7 A[Catch: Exception -> 0x07a5, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x07a5, blocks: (B:192:0x0734, B:209:0x0784, B:213:0x07a7, B:206:0x077e, B:193:0x075b, B:195:0x0760, B:198:0x076b, B:203:0x0779), top: B:449:0x0734, inners: #8, #10 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0847  */
    /* JADX WARN: Code duplicated, block: B:256:0x0893  */
    /* JADX WARN: Code duplicated, block: B:441:0x06a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x0734 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x06dd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x070e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:209:0x0784, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v121, types: [java.lang.Throwable, kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97, types: [java.util.concurrent.CancellationException, kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    public static final void e(BudsProxy budsProxy, BudsPacket.PDU pdu) throws Throwable {
        DualConnectionConfig dualConnectionConfig;
        DualConnectionConfig dualConnectionConfig2;
        DualConnectionConfig dualConnectionConfig3;
        ToggleConfigs toggleConfigs;
        ToggleConfigs toggleConfigs2;
        EqualiserConfig equaliserConfig;
        int i;
        AudioSharingConfig audioSharingConfig;
        int i2;
        BudsConfig checkPointDataConfig;
        BudsConfig budsConfig;
        BudsConfig budsConfig2;
        ?? r2;
        LogCollectDataConfig logCollectDataConfig;
        Job job;
        int i3;
        byte[] bArr;
        int i4;
        Path path;
        RealBufferedSink realBufferedSinkB;
        Throwable th;
        Job job2;
        Path pathH;
        ?? r3;
        int i5;
        int i6 = pdu.a;
        byte[] bArr2 = pdu.f;
        BudsPacket.PAYLOAD payload = new BudsPacket.PAYLOAD(i6, bArr2);
        int i7 = payload.c;
        if (i7 == 1) {
            budsProxy.k(pdu, payload);
            return;
        }
        int i8 = 2;
        if (i7 != 2) {
            return;
        }
        switch (i6) {
            case 7:
            case 258:
            case 260:
            case 513:
            case 515:
            case 521:
            case 524:
            case 527:
            case 530:
            case 771:
            case 774:
            case 779:
            case 781:
            case 783:
            case 788:
            case 791:
            case 793:
            case 797:
            case 800:
            case 1024:
            case 1027:
            case 1029:
            case 1031:
            case 1035:
            case 1537:
            case 2560:
                return;
            default:
                int i9 = 0;
                if (i6 == 2) {
                    ArrayList arrayListK = PduParser.k(payload);
                    if (arrayListK != null) {
                        int size = arrayListK.size();
                        while (i9 < size) {
                            Object obj = arrayListK.get(i9);
                            i9++;
                            budsProxy.u((BudsConfig) obj);
                        }
                    }
                    if (arrayListK != null) {
                        BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportConfig$1(budsProxy, arrayListK, null), 3);
                        return;
                    }
                    return;
                }
                int i10 = 4;
                if (i6 != 261) {
                    if (i6 != 1030) {
                        if (i6 == 256) {
                            if (bArr2 == null) {
                                toggleConfigs = null;
                            } else {
                                int[] iArr = new int[7];
                                for (int i11 = 0; i11 < 7; i11++) {
                                    iArr[i11] = -1;
                                }
                                int[] iArr2 = new int[7];
                                for (int i12 = 0; i12 < 7; i12++) {
                                    iArr2[i12] = -1;
                                }
                                int length = bArr2.length / 2;
                                int iMin = Math.min(7, length / 2);
                                for (int i13 = 0; i13 < iMin; i13++) {
                                    int i14 = i13 * 2;
                                    iArr[i13] = PduParser.b(PduParser.l(bArr2, i14 + 1, 1));
                                    iArr2[i13] = PduParser.b(PduParser.l(bArr2, length + 1 + i14, 1));
                                }
                                toggleConfigs = new ToggleConfigs(iArr, iArr2);
                            }
                            if (toggleConfigs != null) {
                                ConfigInfoManager configInfoManager = budsProxy.y;
                                if (configInfoManager != null) {
                                    synchronized (configInfoManager.a) {
                                        synchronized (configInfoManager.a) {
                                            BudsConfig budsConfigA = configInfoManager.a(BudsConfigType.l);
                                            budsConfigA.getClass();
                                            toggleConfigs2 = (ToggleConfigs) budsConfigA;
                                        }
                                        int[] iArr3 = toggleConfigs.b;
                                        toggleConfigs2.b = Arrays.copyOf(iArr3, iArr3.length);
                                        int[] iArr4 = toggleConfigs.c;
                                        toggleConfigs2.c = Arrays.copyOf(iArr4, iArr4.length);
                                    }
                                }
                                BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportToggleConfigs$1(budsProxy, toggleConfigs, null), 3);
                                return;
                            }
                            return;
                        }
                        if (i6 != 257) {
                            int i15 = 10;
                            if (i6 != 769 && i6 != 770) {
                                if (i6 != 1032 && i6 != 1033) {
                                    if (i6 == 2561 || i6 == 2562) {
                                        if (bArr2 == null || bArr2.length < 6) {
                                            audioSharingConfig = null;
                                        } else {
                                            int i16 = bArr2[0] & 255;
                                            if (i16 != 0 && i16 != 1 && i16 != 2) {
                                                i16 = -1;
                                            }
                                            int i17 = ((bArr2[1] & 255) << 16) | ((bArr2[2] & 255) << 8) | (bArr2[3] & 255);
                                            int i18 = bArr2[4] & 255;
                                            int i19 = i18 + 5;
                                            int i20 = i18 + 6;
                                            if (bArr2.length < i20) {
                                                audioSharingConfig = null;
                                            } else {
                                                String strP = StringsKt.p(PduParser.l(bArr2, 5, i18));
                                                int i21 = 255 & bArr2[i19];
                                                if (bArr2.length < i20 + i21) {
                                                    audioSharingConfig = null;
                                                } else {
                                                    byte[] bArrL = PduParser.l(bArr2, i20, i21);
                                                    audioSharingConfig = new AudioSharingConfig();
                                                    audioSharingConfig.b(new int[]{1, i16});
                                                    audioSharingConfig.d = i17;
                                                    audioSharingConfig.e = strP;
                                                    audioSharingConfig.f = bArrL;
                                                }
                                            }
                                        }
                                        if (audioSharingConfig == null) {
                                            BudsLogger.b("BudsProxy", "null audioSharingConfig", null);
                                            return;
                                        }
                                        ConfigInfoManager configInfoManager2 = budsProxy.y;
                                        if (configInfoManager2 != null) {
                                            configInfoManager2.d(audioSharingConfig);
                                        }
                                        BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportAudioSharingStateChange$1(budsProxy, audioSharingConfig, null), 3);
                                        return;
                                    }
                                    switch (i6) {
                                        case 772:
                                        case 773:
                                        case 774:
                                        case 775:
                                        case 776:
                                        case 777:
                                            break;
                                        default:
                                            if (bArr2 != null) {
                                                switch (i6) {
                                                    case 259:
                                                    case 262:
                                                        i2 = 31;
                                                        DemoConfig demoConfig = new DemoConfig();
                                                        demoConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = demoConfig;
                                                        break;
                                                    case 512:
                                                    case 516:
                                                        i2 = 31;
                                                        BudsConfig noiseConfig = new NoiseConfig(-1, -1);
                                                        noiseConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = noiseConfig;
                                                        break;
                                                    case 514:
                                                    case 517:
                                                        i2 = 31;
                                                        BudsConfig adaptationStatusConfig = new AdaptationStatusConfig();
                                                        adaptationStatusConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 1, 1)), PduParser.b(PduParser.l(bArr2, 0, 1))});
                                                        checkPointDataConfig = adaptationStatusConfig;
                                                        break;
                                                    case 519:
                                                        i2 = 31;
                                                        EarCanalConfig earCanalConfig = new EarCanalConfig();
                                                        earCanalConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = earCanalConfig;
                                                        break;
                                                    case 520:
                                                    case 522:
                                                        i2 = 31;
                                                        DangerDetectionConfig dangerDetectionConfig = new DangerDetectionConfig(-1, -1);
                                                        dangerDetectionConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = dangerDetectionConfig;
                                                        break;
                                                    case 523:
                                                    case 525:
                                                        i2 = 31;
                                                        MaxVolumeProtectionConfig maxVolumeProtectionConfig = new MaxVolumeProtectionConfig();
                                                        maxVolumeProtectionConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = maxVolumeProtectionConfig;
                                                        break;
                                                    case 526:
                                                    case 528:
                                                        i2 = 31;
                                                        BoostVoiceStronglyConfig boostVoiceStronglyConfig = new BoostVoiceStronglyConfig();
                                                        boostVoiceStronglyConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = boostVoiceStronglyConfig;
                                                        break;
                                                    case 529:
                                                    case 531:
                                                        i2 = 31;
                                                        ConversationAwarenessConfig conversationAwarenessConfig = new ConversationAwarenessConfig();
                                                        conversationAwarenessConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        if (bArr2.length >= 2) {
                                                            conversationAwarenessConfig.d = PduParser.b(PduParser.l(bArr2, 1, 1));
                                                        }
                                                        checkPointDataConfig = conversationAwarenessConfig;
                                                        if (bArr2.length >= 3) {
                                                            conversationAwarenessConfig.e = PduParser.b(PduParser.l(bArr2, 2, 1));
                                                            checkPointDataConfig = conversationAwarenessConfig;
                                                        }
                                                        break;
                                                    case 778:
                                                    case 784:
                                                        i2 = 31;
                                                        SpatialAudioConfig spatialAudioConfig = new SpatialAudioConfig(0, 3);
                                                        int iB = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        int iB2 = PduParser.b(PduParser.l(bArr2, 1, 1));
                                                        spatialAudioConfig.c = (iB == 1 && iB2 == 0) ? 1 : (iB2 == 1 && iB == 1) ? 2 : 0;
                                                        checkPointDataConfig = spatialAudioConfig;
                                                        break;
                                                    case 780:
                                                    case 785:
                                                        i2 = 31;
                                                        HiResConfig hiResConfig = new HiResConfig();
                                                        if (bArr2.length >= 2) {
                                                            hiResConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                            checkPointDataConfig = hiResConfig;
                                                        } else {
                                                            checkPointDataConfig = hiResConfig;
                                                            if (bArr2.length == 1) {
                                                                hiResConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                                checkPointDataConfig = hiResConfig;
                                                            }
                                                        }
                                                        break;
                                                    case 782:
                                                    case 786:
                                                        i2 = 31;
                                                        GameModeConfig gameModeConfig = new GameModeConfig();
                                                        gameModeConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = gameModeConfig;
                                                        break;
                                                    case 787:
                                                    case 789:
                                                        i2 = 31;
                                                        VolumeBoostConfig volumeBoostConfig = new VolumeBoostConfig();
                                                        volumeBoostConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = volumeBoostConfig;
                                                        break;
                                                    case 790:
                                                    case 794:
                                                        i2 = 31;
                                                        AutoVolumeConfig autoVolumeConfig = new AutoVolumeConfig();
                                                        autoVolumeConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = autoVolumeConfig;
                                                        break;
                                                    case 792:
                                                    case 795:
                                                        i2 = 31;
                                                        CaseRecordingConfig caseRecordingConfig = new CaseRecordingConfig();
                                                        caseRecordingConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = caseRecordingConfig;
                                                        break;
                                                    case 797:
                                                    case 798:
                                                        i2 = 31;
                                                        BassEnhancementConfig bassEnhancementConfig = new BassEnhancementConfig();
                                                        bassEnhancementConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = bassEnhancementConfig;
                                                        break;
                                                    case 799:
                                                    case 801:
                                                        i2 = 31;
                                                        LeakageCompensationConfig leakageCompensationConfig = new LeakageCompensationConfig();
                                                        leakageCompensationConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        checkPointDataConfig = leakageCompensationConfig;
                                                        break;
                                                    case 1025:
                                                        i2 = 31;
                                                        FitConfig fitConfig = new FitConfig(7);
                                                        fitConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        fitConfig.d = PduParser.b(PduParser.l(bArr2, 1, 1));
                                                        fitConfig.b = 0;
                                                        checkPointDataConfig = fitConfig;
                                                        break;
                                                    case 1026:
                                                    case 1037:
                                                        i2 = 31;
                                                        BudsConfig inEarDetectionConfig = new InEarDetectionConfig();
                                                        inEarDetectionConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1))});
                                                        checkPointDataConfig = inEarDetectionConfig;
                                                        break;
                                                    case 1028:
                                                        i2 = 31;
                                                        BudsConfig inEarStatusConfig = new InEarStatusConfig();
                                                        inEarStatusConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = inEarStatusConfig;
                                                        break;
                                                    case 1030:
                                                    case 1039:
                                                        i2 = 31;
                                                        BudsConfig dualConnectionConfig4 = new DualConnectionConfig(0, 7);
                                                        dualConnectionConfig4.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = dualConnectionConfig4;
                                                        break;
                                                    case 1034:
                                                    case 1040:
                                                        i2 = 31;
                                                        BudsConfig leAudioConfig = new LeAudioConfig();
                                                        leAudioConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = leAudioConfig;
                                                        break;
                                                    case 1036:
                                                        i2 = 31;
                                                        BudsConfig inCaseConfig = new InCaseConfig();
                                                        inCaseConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = inCaseConfig;
                                                        break;
                                                    case 1038:
                                                        i2 = 31;
                                                        BudsConfig findDeviceConfig = new FindDeviceConfig();
                                                        findDeviceConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1))});
                                                        checkPointDataConfig = findDeviceConfig;
                                                        break;
                                                    case 1280:
                                                        i2 = 31;
                                                        checkPointDataConfig = new CheckPointDataConfig(33, 0, null, null, 30);
                                                        break;
                                                    case 1282:
                                                        i2 = 31;
                                                        checkPointDataConfig = new CheckPointDataConfig(34, PduParser.b(PduParser.l(bArr2, 0, 2)), null, null, 26);
                                                        break;
                                                    case 1283:
                                                        ArrayList arrayList = new ArrayList();
                                                        int i22 = 0;
                                                        while (i22 < bArr2.length) {
                                                            int i23 = i22 + 10;
                                                            arrayList.add(PduParser.l(bArr2, i22, Math.min(i23, bArr2.length) - i22));
                                                            i22 = i23;
                                                        }
                                                        ArrayList arrayList2 = new ArrayList();
                                                        int h = ((AbstractCollection) CheckpointActionData.Action.i).getG();
                                                        int size2 = arrayList.size();
                                                        int i24 = 0;
                                                        while (i24 < size2) {
                                                            Object obj2 = arrayList.get(i24);
                                                            i24++;
                                                            byte[] bArr3 = (byte[]) obj2;
                                                            if (bArr3 == null || bArr3.length != i15) {
                                                                CheckPointDataConfig checkPointDataConfig2 = checkPointDataConfig2;
                                                                i24 = i24;
                                                                checkPointDataConfig2 = checkPointDataConfig2;
                                                                i24 = i24;
                                                                i10 = 4;
                                                                i8 = 2;
                                                                i15 = 10;
                                                                i9 = 0;
                                                            } else {
                                                                int iB3 = PduParser.b(PduParser.l(bArr3, i9, i10));
                                                                int iB4 = PduParser.b(PduParser.l(bArr3, i10, i8));
                                                                if (iB3 != 0) {
                                                                    if (iB3 != Integer.MAX_VALUE) {
                                                                        if (iB4 < 1) {
                                                                            i8 = 2;
                                                                            i15 = 10;
                                                                        } else if (iB4 <= h) {
                                                                            CheckpointActionData.Action action = (CheckpointActionData.Action) CheckpointActionData.Action.i.get(iB4 - 1);
                                                                            action.getClass();
                                                                            CheckpointActionData checkpointActionData = new CheckpointActionData();
                                                                            checkpointActionData.a = iB3;
                                                                            checkpointActionData.b = action;
                                                                            checkpointActionData.d = "";
                                                                            String str = iB3 + "|" + iB4 + "|";
                                                                            if (action.f) {
                                                                                checkpointActionData.d = str + PduParser.b(PduParser.l(bArr3, 6, 4));
                                                                            } else {
                                                                                int iB5 = PduParser.b(PduParser.l(bArr3, 6, 1));
                                                                                int iB6 = PduParser.b(PduParser.l(bArr3, 7, 1));
                                                                                String str2 = str + iB5 + "|" + iB6 + "|" + PduParser.b(PduParser.l(bArr3, 8, 1)) + "|" + PduParser.b(PduParser.l(bArr3, 9, 1));
                                                                                checkpointActionData.c = iB6;
                                                                                checkpointActionData.d = str2;
                                                                            }
                                                                            arrayList2.add(checkpointActionData);
                                                                            checkPointDataConfig2 = checkPointDataConfig2;
                                                                            i24 = i24;
                                                                            i10 = 4;
                                                                            i8 = 2;
                                                                            i15 = 10;
                                                                            i9 = 0;
                                                                        }
                                                                    }
                                                                    i8 = 2;
                                                                }
                                                                i15 = 10;
                                                            }
                                                        }
                                                        i2 = 31;
                                                        checkPointDataConfig = new CheckPointDataConfig(35, 0, bArr2, CollectionsKt.u(arrayList2), 6);
                                                        break;
                                                    case 1536:
                                                        FmdValuesConfig fmdValuesConfig = new FmdValuesConfig();
                                                        fmdValuesConfig.c = PduParser.b(PduParser.l(bArr2, 0, 1));
                                                        fmdValuesConfig.d = PduParser.b(PduParser.l(bArr2, 1, 2));
                                                        fmdValuesConfig.e = PduParser.b(PduParser.l(bArr2, 3, 2));
                                                        budsConfig2 = fmdValuesConfig;
                                                        budsConfig = budsConfig2;
                                                        i2 = 31;
                                                        checkPointDataConfig = budsConfig;
                                                        break;
                                                    case 1792:
                                                        LogCollectDataConfig logCollectDataConfig2 = new LogCollectDataConfig(31, 14);
                                                        logCollectDataConfig2.d = PduParser.b(PduParser.l(bArr2, 0, 2));
                                                        budsConfig = logCollectDataConfig2;
                                                        i2 = 31;
                                                        checkPointDataConfig = budsConfig;
                                                        break;
                                                    case 1793:
                                                        LogCollectDataConfig logCollectDataConfig3 = new LogCollectDataConfig(32, 14);
                                                        logCollectDataConfig3.e = bArr2;
                                                        budsConfig = logCollectDataConfig3;
                                                        i2 = 31;
                                                        checkPointDataConfig = budsConfig;
                                                        break;
                                                    case 1794:
                                                        BudsConfig logDataTypeConfig = new LogDataTypeConfig();
                                                        logDataTypeConfig.b(new int[]{PduParser.b(PduParser.l(bArr2, 0, 1))});
                                                        budsConfig2 = logDataTypeConfig;
                                                        budsConfig = budsConfig2;
                                                        i2 = 31;
                                                        checkPointDataConfig = budsConfig;
                                                        break;
                                                    default:
                                                        Map map = BudsPacket.PDU.g;
                                                        Log.e("PduParser", "payloadToConfig: unknown opCode " + i6 + " [" + BudsPacket.PDU.Companion.a(i6) + "]", null);
                                                        i2 = 31;
                                                        checkPointDataConfig = null;
                                                        break;
                                                }
                                            } else {
                                                i2 = 31;
                                                checkPointDataConfig = null;
                                            }
                                            if (checkPointDataConfig == null) {
                                                BudsLogger.b("BudsProxy", "config is null", null);
                                                return;
                                            }
                                            if (checkPointDataConfig.getE() == 32 || checkPointDataConfig.getE() == i2 || checkPointDataConfig.getE() == 38) {
                                                int i25 = pdu.e;
                                                StringBuilder sb = budsProxy.q;
                                                Buffer buffer = budsProxy.r;
                                                BudsLogger.a("BudsProxy", "checkAndUpdateLogConfig: type " + checkPointDataConfig.getE());
                                                if (checkPointDataConfig instanceof LogDataTypeConfig) {
                                                    int i26 = ((LogDataTypeConfig) checkPointDataConfig).b;
                                                    Log.i("BudsProxy", "Received log data type: " + i26);
                                                    budsProxy.p = i26 == 0 ? 0 : 1;
                                                }
                                                boolean z = checkPointDataConfig instanceof LogCollectDataConfig;
                                                if (z) {
                                                    LogCollectDataConfig logCollectDataConfig4 = (LogCollectDataConfig) checkPointDataConfig;
                                                    if (logCollectDataConfig4.b == i2) {
                                                        int i27 = logCollectDataConfig4.d;
                                                        budsProxy.t = i27;
                                                        Log.i("BudsProxy", "Log status: total packets count " + i27);
                                                        budsProxy.q(1794, null);
                                                        if (budsProxy.t > 0) {
                                                            Log.i("BudsProxy", "Logs available, starting collection");
                                                            CommonBluetoothDevice commonBluetoothDevice = budsProxy.a;
                                                            String str3 = commonBluetoothDevice.g;
                                                            if (str3 == null) {
                                                                str3 = commonBluetoothDevice.a;
                                                            }
                                                            String strM = StringsKt.M(StringsKt.M(str3, ":", "-"), "/", "-");
                                                            Path path2 = PlatformUtils.a;
                                                            if (path2 != null) {
                                                                pathH = path2.h("log").h(strM);
                                                            } else {
                                                                Log.w("BudsProxy", "Platform cache directory is null, falling back to relative path");
                                                                String str4 = Path.g;
                                                                pathH = Path.Companion.a("log", false).h(strM);
                                                            }
                                                            Path path3 = pathH;
                                                            try {
                                                                Log.i("BudsProxy", "Attempting to create log directory: " + path3);
                                                                JvmSystemFileSystem jvmSystemFileSystem = FileSystem.f;
                                                                if (jvmSystemFileSystem.i(path3)) {
                                                                    BudsLogger.a("BudsProxy", "Log directory already exists, deleting recursively");
                                                                    okio.internal.FileSystem.b(jvmSystemFileSystem, path3);
                                                                }
                                                                jvmSystemFileSystem.d(path3);
                                                                budsProxy.s = path3.h("logs.txt");
                                                                sb.getClass();
                                                                sb.setLength(0);
                                                                buffer.a();
                                                                Log.i("BudsProxy", "createLogFile: Log file path set to: " + budsProxy.s);
                                                                r3 = 0;
                                                                i5 = 0;
                                                            } catch (Exception e) {
                                                                Log.e("BudsProxy", "createLogFile failed at path " + path3, e);
                                                                r3 = 0;
                                                                budsProxy.s = null;
                                                                sb.getClass();
                                                                i5 = 0;
                                                                sb.setLength(0);
                                                                buffer.a();
                                                            }
                                                            if (budsProxy.s == null) {
                                                                Log.e("BudsProxy", "Failed to create log file, aborting collection", r3);
                                                                budsProxy.n(i5);
                                                                BuildersKt.c(budsProxy.b, r3, r3, new BudsProxy$reportLogStateFailed$1(budsProxy, r3), 3);
                                                            } else {
                                                                if (budsProxy.l()) {
                                                                    Log.i("BudsProxy", "Violin model detected (" + budsProxy.i() + "), setting current time before requesting log packets (PDU.OP_SET_CURRENT_TIME)");
                                                                    budsProxy.t();
                                                                }
                                                                Log.i("BudsProxy", "Requesting first log packet (PDU.OP_GET_LOG_COLLECT_DATA)");
                                                                r2 = 0;
                                                                budsProxy.q(1793, null);
                                                                Job job3 = budsProxy.u;
                                                                if (job3 != null) {
                                                                    ((JobSupport) job3).i(null);
                                                                }
                                                                budsProxy.u = BuildersKt.c(budsProxy.b, null, null, new BudsProxy$startLogTimeout$1(budsProxy, null), 3);
                                                            }
                                                        } else {
                                                            r2 = 0;
                                                            Log.w("BudsProxy", "No logs available on device (mLogCount = 0)");
                                                            BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateNotAvailable$1(budsProxy, null), 3);
                                                        }
                                                    } else {
                                                        r2 = 0;
                                                    }
                                                    if (z) {
                                                        logCollectDataConfig = (LogCollectDataConfig) checkPointDataConfig;
                                                        if (logCollectDataConfig.b == 32) {
                                                            job = budsProxy.u;
                                                            if (job != null) {
                                                                ((JobSupport) job).i(r2);
                                                            }
                                                            i3 = budsProxy.t;
                                                            if (i3 == 0) {
                                                                Log.w("BudsProxy", "Received log packet but totalPackets is 0");
                                                                BuildersKt.c(budsProxy.b, r2, r2, new BudsProxy$reportLogStateNotAvailable$1(budsProxy, r2), 3);
                                                                budsProxy.n(0);
                                                            } else {
                                                                bArr = logCollectDataConfig.e;
                                                                if (bArr.length == 0) {
                                                                    Log.w("BudsProxy", "appendLogData: received empty data");
                                                                } else if (budsProxy.p == 1) {
                                                                    try {
                                                                        sb.append(StringsKt.p(bArr));
                                                                    } catch (Exception e2) {
                                                                        Log.e("BudsProxy", "Failed to decode uncompressed log data to string", e2);
                                                                    }
                                                                } else {
                                                                    buffer.getClass();
                                                                    buffer.write(bArr, 0, bArr.length);
                                                                }
                                                                i4 = i25 + 1;
                                                                int i28 = (i4 * 100) / i3;
                                                                StringBuilder sbH = wa.h(i28, i25, "Log collection progress: ", "% (Received packet ", ", total ");
                                                                sbH.append(i3);
                                                                sbH.append(")");
                                                                Log.i("BudsProxy", sbH.toString());
                                                                budsProxy.n(i28);
                                                                if (i4 < i3) {
                                                                    BudsLogger.a("BudsProxy", "Requesting next log packet (index " + i4 + ")");
                                                                    budsProxy.q(1793, null);
                                                                    job2 = budsProxy.u;
                                                                    if (job2 != null) {
                                                                        ((JobSupport) job2).i(null);
                                                                    }
                                                                    budsProxy.u = BuildersKt.c(budsProxy.b, null, null, new BudsProxy$startLogTimeout$1(budsProxy, null), 3);
                                                                } else {
                                                                    Log.i("BudsProxy", "All " + i3 + " log packets received, writing to file");
                                                                    path = budsProxy.s;
                                                                    if (path == null) {
                                                                        BudsLogger.b("BudsProxy", "writeLogFile failed: mLogFile is null", null);
                                                                    } else {
                                                                        try {
                                                                            Log.i("BudsProxy", "Writing logs to file: " + path + " (Type: " + budsProxy.p + ")");
                                                                            realBufferedSinkB = Okio.b(FileSystem.f.M(path, false));
                                                                            try {
                                                                                if (budsProxy.p == 1) {
                                                                                    realBufferedSinkB.M0(sb.toString());
                                                                                } else {
                                                                                    realBufferedSinkB.m1(buffer.T());
                                                                                }
                                                                                try {
                                                                                    realBufferedSinkB.close();
                                                                                    th = null;
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                try {
                                                                                    realBufferedSinkB.close();
                                                                                } catch (Throwable th4) {
                                                                                    ExceptionsKt.a(th3, th4);
                                                                                }
                                                                                th = th3;
                                                                                break;
                                                                            }
                                                                            if (th == null) {
                                                                                throw th;
                                                                            }
                                                                            Log.i("BudsProxy", "writeLogFile: successfully saved firmware logs to " + path);
                                                                            Log.i("BudsProxy", "Log collection completed successfully");
                                                                            BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateCompleted$1(budsProxy, null), 3);
                                                                        } catch (Exception e3) {
                                                                            Log.e("BudsProxy", "writeLogFile failed at path " + path, e3);
                                                                            BudsLogger.b("BudsProxy", "Failed to write log file after receiving all packets", null);
                                                                            budsProxy.n(0);
                                                                            BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateFailed$1(budsProxy, null), 3);
                                                                        }
                                                                    }
                                                                    BudsLogger.b("BudsProxy", "Failed to write log file after receiving all packets", null);
                                                                    budsProxy.n(0);
                                                                    BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateFailed$1(budsProxy, null), 3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    r2 = 0;
                                                    if (z) {
                                                        logCollectDataConfig = (LogCollectDataConfig) checkPointDataConfig;
                                                        if (logCollectDataConfig.b == 32) {
                                                            job = budsProxy.u;
                                                            if (job != null) {
                                                                ((JobSupport) job).i(r2);
                                                            }
                                                            i3 = budsProxy.t;
                                                            if (i3 == 0) {
                                                                Log.w("BudsProxy", "Received log packet but totalPackets is 0");
                                                                BuildersKt.c(budsProxy.b, r2, r2, new BudsProxy$reportLogStateNotAvailable$1(budsProxy, r2), 3);
                                                                budsProxy.n(0);
                                                            } else {
                                                                bArr = logCollectDataConfig.e;
                                                                if (bArr.length == 0) {
                                                                    Log.w("BudsProxy", "appendLogData: received empty data");
                                                                } else if (budsProxy.p == 1) {
                                                                    sb.append(StringsKt.p(bArr));
                                                                } else {
                                                                    buffer.getClass();
                                                                    buffer.write(bArr, 0, bArr.length);
                                                                }
                                                                i4 = i25 + 1;
                                                                int i29 = (i4 * 100) / i3;
                                                                StringBuilder sbH2 = wa.h(i29, i25, "Log collection progress: ", "% (Received packet ", ", total ");
                                                                sbH2.append(i3);
                                                                sbH2.append(")");
                                                                Log.i("BudsProxy", sbH2.toString());
                                                                budsProxy.n(i29);
                                                                if (i4 < i3) {
                                                                    BudsLogger.a("BudsProxy", "Requesting next log packet (index " + i4 + ")");
                                                                    budsProxy.q(1793, null);
                                                                    job2 = budsProxy.u;
                                                                    if (job2 != null) {
                                                                        ((JobSupport) job2).i(null);
                                                                    }
                                                                    budsProxy.u = BuildersKt.c(budsProxy.b, null, null, new BudsProxy$startLogTimeout$1(budsProxy, null), 3);
                                                                } else {
                                                                    Log.i("BudsProxy", "All " + i3 + " log packets received, writing to file");
                                                                    path = budsProxy.s;
                                                                    if (path == null) {
                                                                        BudsLogger.b("BudsProxy", "writeLogFile failed: mLogFile is null", null);
                                                                    } else {
                                                                        Log.i("BudsProxy", "Writing logs to file: " + path + " (Type: " + budsProxy.p + ")");
                                                                        realBufferedSinkB = Okio.b(FileSystem.f.M(path, false));
                                                                        if (budsProxy.p == 1) {
                                                                            realBufferedSinkB.M0(sb.toString());
                                                                        } else {
                                                                            realBufferedSinkB.m1(buffer.T());
                                                                        }
                                                                        realBufferedSinkB.close();
                                                                        th = null;
                                                                        if (th == null) {
                                                                            throw th;
                                                                        }
                                                                        Log.i("BudsProxy", "writeLogFile: successfully saved firmware logs to " + path);
                                                                        Log.i("BudsProxy", "Log collection completed successfully");
                                                                        BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateCompleted$1(budsProxy, null), 3);
                                                                    }
                                                                    BudsLogger.b("BudsProxy", "Failed to write log file after receiving all packets", null);
                                                                    budsProxy.n(0);
                                                                    BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportLogStateFailed$1(budsProxy, null), 3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            budsProxy.u(checkPointDataConfig);
                                            BudsConfigType.Companion companion = BudsConfigType.h;
                                            int b = checkPointDataConfig.getE();
                                            companion.getClass();
                                            BudsConfigType budsConfigTypeA = BudsConfigType.Companion.a(b);
                                            if (checkPointDataConfig.getE() != 35 && budsConfigTypeA != null) {
                                                ConfigInfoManager configInfoManager3 = budsProxy.y;
                                                BudsConfig budsConfigA2 = configInfoManager3 != null ? configInfoManager3.a(budsConfigTypeA) : null;
                                                if (budsConfigA2 != null) {
                                                    checkPointDataConfig = budsConfigA2;
                                                }
                                            }
                                            BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportConfig$1(budsProxy, CollectionsKt.G(checkPointDataConfig), null), 3);
                                            return;
                                    }
                                }
                            }
                            if (bArr2 != null) {
                                switch (i6) {
                                    case 768:
                                    case 775:
                                        equaliserConfig = new EqualiserConfig();
                                        equaliserConfig.b = PduParser.b(PduParser.l(bArr2, 0, 1)) == 1;
                                        break;
                                    case 769:
                                        int iB7 = PduParser.b(PduParser.l(bArr2, 0, 1));
                                        EqualiserConfig equaliserConfig2 = new EqualiserConfig();
                                        equaliserConfig2.c = iB7;
                                        int[] iArr5 = new int[iB7];
                                        for (int i30 = 0; i30 < iB7; i30++) {
                                            iArr5[i30] = PduParser.b(PduParser.l(bArr2, i30 + 2, 1));
                                        }
                                        equaliserConfig2.f = ArraysKt.T(iArr5);
                                        equaliserConfig = equaliserConfig2;
                                        break;
                                    case 770:
                                    case 776:
                                        equaliserConfig = new EqualiserConfig();
                                        equaliserConfig.e = PduParser.b(PduParser.l(bArr2, 0, 1));
                                        break;
                                    case 771:
                                    default:
                                        equaliserConfig = null;
                                        break;
                                    case 772:
                                        equaliserConfig = new EqualiserConfig();
                                        equaliserConfig.d = PduParser.b(PduParser.l(bArr2, 0, 1));
                                        break;
                                    case 773:
                                    case 774:
                                    case 777:
                                        int iB8 = PduParser.b(PduParser.l(bArr2, 0, 1));
                                        float fE = PduParser.e(PduParser.c(PduParser.l(bArr2, 1, 4)));
                                        float fE2 = PduParser.e(PduParser.c(PduParser.l(bArr2, 5, 4)));
                                        int iB9 = PduParser.b(PduParser.l(bArr2, 9, 4));
                                        if (iB9 > 10) {
                                            equaliserConfig = null;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            for (int i31 = 0; i31 < iB9; i31++) {
                                                int i32 = i31 * 16;
                                                int iB10 = PduParser.b(PduParser.l(bArr2, i32 + 13, 4));
                                                float fE3 = PduParser.e(PduParser.c(PduParser.l(bArr2, i32 + 17, 4)));
                                                arrayList3.add(new EqualiserBandUnit(iB9 == 5 ? RangesKt.b(fE3, -10.0f, 10.0f) : RangesKt.b(fE3, -3.0f, 3.0f), PduParser.e(PduParser.c(PduParser.l(bArr2, i32 + 21, 4))), PduParser.e(PduParser.c(PduParser.l(bArr2, i32 + 25, 4))), iB10));
                                            }
                                            UserSetEqualiserUnit userSetEqualiserUnit = new UserSetEqualiserUnit(iB8, fE, fE2, iB9, arrayList3);
                                            equaliserConfig = new EqualiserConfig();
                                            equaliserConfig.g = CollectionsKt.G(userSetEqualiserUnit);
                                        }
                                        break;
                                }
                            } else {
                                equaliserConfig = null;
                            }
                            if (equaliserConfig != null) {
                                switch (i6) {
                                    case 769:
                                        List list = equaliserConfig.f;
                                        int size3 = list.size();
                                        for (int i33 = 0; i33 < size3; i33++) {
                                            if (((Number) list.get(i33)).intValue() == 63) {
                                                budsProxy.q(773, new byte[]{63});
                                                i = 1;
                                            }
                                            break;
                                        }
                                        i = 1;
                                        break;
                                    case 770:
                                    case 776:
                                        i = 2;
                                        break;
                                    case 771:
                                    default:
                                        return;
                                    case 772:
                                        if (!budsProxy.i) {
                                            budsProxy.o();
                                        }
                                        i = 3;
                                        break;
                                    case 773:
                                    case 774:
                                    case 777:
                                        i = 4;
                                        break;
                                    case 775:
                                        i = 0;
                                        break;
                                }
                                ConfigInfoManager configInfoManager4 = budsProxy.y;
                                if (configInfoManager4 != null) {
                                    configInfoManager4.e(i, equaliserConfig);
                                }
                                ConfigInfoManager configInfoManager5 = budsProxy.y;
                                if (configInfoManager5 != null) {
                                    equaliserConfig = configInfoManager5.b();
                                }
                                BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportEqualiserConfig$1(budsProxy, i, equaliserConfig, null), 3);
                                return;
                            }
                            return;
                        }
                    }
                    if (bArr2 != null && i6 == 1030) {
                        int iB11 = PduParser.b(PduParser.l(bArr2, 0, 1));
                        dualConnectionConfig = new DualConnectionConfig(0, 7);
                        dualConnectionConfig.b(new int[]{1, iB11});
                    } else {
                        dualConnectionConfig = null;
                    }
                    if (dualConnectionConfig != null) {
                        ConfigInfoManager configInfoManager6 = budsProxy.y;
                        if (configInfoManager6 != null) {
                            synchronized (configInfoManager6.a) {
                                synchronized (configInfoManager6.a) {
                                    BudsConfig budsConfigA3 = configInfoManager6.a(BudsConfigType.m);
                                    budsConfigA3.getClass();
                                    dualConnectionConfig3 = (DualConnectionConfig) budsConfigA3;
                                }
                                dualConnectionConfig3.b = dualConnectionConfig.b;
                                dualConnectionConfig3.c = dualConnectionConfig.c;
                            }
                        }
                        ConfigInfoManager configInfoManager7 = budsProxy.y;
                        if (configInfoManager7 != null) {
                            synchronized (configInfoManager7.a) {
                                BudsConfig budsConfigA4 = configInfoManager7.a(BudsConfigType.m);
                                budsConfigA4.getClass();
                                dualConnectionConfig2 = (DualConnectionConfig) budsConfigA4;
                            }
                            dualConnectionConfig = dualConnectionConfig2;
                        }
                        BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportDualConnectionConfig$1(budsProxy, dualConnectionConfig, null), 3);
                        return;
                    }
                    return;
                }
                ToggleUnit toggleUnit = (bArr2 != null && bArr2.length >= 3) ? new ToggleUnit(PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.b(PduParser.l(bArr2, 1, 1)), PduParser.b(PduParser.l(bArr2, 2, 1))) : null;
                if (toggleUnit != null) {
                    if (toggleUnit.a != 255) {
                        ConfigInfoManager configInfoManager8 = budsProxy.y;
                        if (configInfoManager8 != null) {
                            configInfoManager8.f(toggleUnit);
                        }
                        BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportToggleUnit$1(budsProxy, toggleUnit, null), 3);
                        return;
                    }
                    int i34 = toggleUnit.b;
                    int i35 = toggleUnit.c;
                    BudsLogger.a("BudsProxy", "check gesture tutorial: index is " + i34 + " config is " + i35);
                    int i36 = budsProxy.o;
                    if (i36 == i35) {
                        if (i36 == 0) {
                            Log.w("BudsProxy", "not in demo mode " + i36);
                        } else if (i36 == 1 ? i34 == 0 || i34 == 1 : i36 == 5 ? i34 == 4 : !(i36 == 6 ? i34 != 5 : i36 == 7 ? i34 != 3 : i36 != 18 || i34 != 6)) {
                            BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportGestureTutorialResult$1(budsProxy, toggleUnit, 0, null), 3);
                            return;
                        }
                    }
                    BuildersKt.c(budsProxy.b, null, null, new BudsProxy$reportGestureTutorialResult$1(budsProxy, toggleUnit, 1, null), 3);
                    return;
                }
                return;
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void a() {
        Log.i("BudsProxy", "Transport is READY, starting protocol initialization");
        this.i = false;
        synchronized (this.n) {
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = null;
        }
        BuildersKt.c(this.b, this.x, null, new BudsProxy$sendInitCommands$1(this, null), 2);
        this.z.a(0);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void b(String str, byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0) {
            return;
        }
        BuildersKt.c(this.b, Dispatchers.a, null, new BudsProxy$reportConfigInfo$1(this, null, bArr), 2);
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void c(BudsBluetoothTransport.State state, int i) {
        state.getClass();
        Log.i("BudsProxy", "Connection state changed: " + state + ", status: " + i);
        BudsBluetoothTransport.State state2 = BudsBluetoothTransport.State.h;
        CoroutineScope coroutineScope = this.b;
        int i2 = 2;
        if (state == state2) {
            this.i = false;
            BuildersKt.c(coroutineScope, null, null, new BudsProxy$reportConnectState$1(this, 2, 0, null), 3);
        } else if (state == BudsBluetoothTransport.State.f) {
            p();
            if (i == 0) {
                i2 = 0;
            } else if (i == 255) {
                i2 = 3;
            } else if (i != 8) {
                i2 = i != 9 ? 1 : 8;
            }
            BuildersKt.c(coroutineScope, null, null, new BudsProxy$reportConnectState$1(this, 0, i2, null), 3);
        }
    }

    @Override // com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport.Listener
    public final void d(int i, String str) {
        BudsLogger.a("BudsProxy", "Data sent to " + str + ", status: " + i);
    }

    public final EqualiserConfig f() {
        ArrayList arrayList = new ArrayList();
        boolean zL = l();
        int i = zL ? 5 : 10;
        int i2 = 0;
        while (i2 < i) {
            List list = EqualiserBandUnit.e;
            List list2 = zL ? EqualiserBandUnit.e : EqualiserBandUnit.f;
            arrayList.add(new EqualiserBandUnit(0.0f, ((Number) ((i2 < 0 || i2 >= list2.size()) ? Float.valueOf(0.0f) : list2.get(i2))).floatValue(), 0.75f, 16777216));
            i2++;
        }
        UserSetEqualiserUnit userSetEqualiserUnit = new UserSetEqualiserUnit(63, -8.0f, -8.0f, i, arrayList);
        EqualiserConfig equaliserConfig = new EqualiserConfig(0, 0, 0, false);
        equaliserConfig.g = CollectionsKt.G(userSetEqualiserUnit);
        equaliserConfig.e = 63;
        return equaliserConfig;
    }

    public final void g() {
        m(769, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public final BudsConfig h(int i, boolean z) {
        BudsConfigType.h.getClass();
        BudsConfigType budsConfigTypeA = BudsConfigType.Companion.a(i);
        if (budsConfigTypeA == null) {
            return null;
        }
        ConfigInfoManager configInfoManager = this.y;
        if (configInfoManager != null) {
            BudsConfig budsConfigA = configInfoManager.a(budsConfigTypeA);
            if (budsConfigTypeA == BudsConfigType.k) {
                if (z) {
                    m(PduParser.g(i, true), null);
                }
                return budsConfigA;
            }
            if (budsConfigA != null) {
                if (!z) {
                    if (budsConfigA instanceof DemoConfig) {
                        if (((DemoConfig) budsConfigA).c == -1) {
                            z = true;
                        }
                    } else if (budsConfigA instanceof NoiseConfig) {
                        NoiseConfig noiseConfig = (NoiseConfig) budsConfigA;
                        int i2 = noiseConfig.b;
                        if (i2 == -1 || (i2 == 1 && noiseConfig.c == -1)) {
                            z = true;
                        }
                    } else if (budsConfigA instanceof AdaptationStatusConfig) {
                        AdaptationStatusConfig adaptationStatusConfig = (AdaptationStatusConfig) budsConfigA;
                        if (adaptationStatusConfig.c == -1 || adaptationStatusConfig.b == -1) {
                            z = true;
                        }
                    } else if (!(budsConfigA instanceof InEarDetectionConfig) ? !((budsConfigA instanceof InEarStatusConfig) || (!(budsConfigA instanceof LogDataTypeConfig) ? budsConfigA.getC() != -1 : ((LogDataTypeConfig) budsConfigA).b != -1)) : ((InEarDetectionConfig) budsConfigA).b == -1) {
                        z = true;
                    }
                }
                if (z) {
                    m(PduParser.g(i, true), null);
                }
                return budsConfigA;
            }
            m(PduParser.g(i, true), null);
        } else {
            m(PduParser.g(i, true), null);
        }
        return (BudsConfig) budsConfigTypeA.g.invoke();
    }

    public final String i() {
        String str;
        ConfigInfoManager configInfoManager = this.y;
        BudsInfo budsInfoC = configInfoManager != null ? configInfoManager.c(BudsInfoType.j) : null;
        HardwareInfo hardwareInfo = budsInfoC instanceof HardwareInfo ? (HardwareInfo) budsInfoC : null;
        String string = (hardwareInfo == null || (str = hardwareInfo.a) == null) ? null : StringsKt.f0(str).toString();
        if (string != null && string.length() != 0) {
            return string;
        }
        String str2 = this.a.e;
        if (str2 != null) {
            return StringsKt.f0(str2).toString();
        }
        return null;
    }

    public final void j(BudsInfo budsInfo) {
        Object next;
        if (this.j) {
            FeatureInfo featureInfo = budsInfo instanceof FeatureInfo ? (FeatureInfo) budsInfo : null;
            if (featureInfo != null) {
                Iterator it = featureInfo.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((FeatureUnit) next).a != 0);
                FeatureUnit featureUnit = (FeatureUnit) next;
                if (featureUnit != null) {
                    FeatureUnit.SUB_FEATURE_INFO[] sub_feature_infoArr = FeatureUnit.SUB_FEATURE_INFO.f;
                    if (((featureUnit.b >> 11) & 1) == 1) {
                        BudsLogger.a("BudsProxy", "list support info and configs");
                        q(11, PduParser.c(PduParser.j(393212)));
                        this.j = false;
                        return;
                    }
                }
            }
        }
        BudsLogger.a("BudsProxy", "continue refresh info and configs");
        for (int i = 0; i < 6; i++) {
            q(B[i], null);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            q(C[i2], null);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            q(D[i3], null);
        }
        this.j = false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x0123  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final void k(BudsPacket.PDU pdu, BudsPacket.PAYLOAD payload) {
        List<BudsInfo> listH;
        int i;
        BudsInfo hardwareInfo;
        String str;
        double d;
        BudsInfo budsInfo;
        int i2 = pdu.a;
        boolean z = false;
        char c = 5;
        if (i2 == 5 || i2 == 9) {
            byte[] bArr = payload.b;
            if (bArr != null && bArr.length >= 3) {
                byte b = bArr[0];
                int i3 = b & 255;
                byte b2 = bArr[1];
                int i4 = b2 & 255;
                byte b3 = bArr[2];
                int i5 = b3 & 255;
                listH = CollectionsKt.H(new ChargeStatus(i5 == 255 ? -1 : (i5 >> 7) & 1, i3 == 255 ? -1 : (i3 >> 7) & 1, i4 == 255 ? -1 : (i4 >> 7) & 1), new BatteryInfo(i3 == 255 ? -1 : Math.min(b & 127, 100), i4 == 255 ? -1 : Math.min(b2 & 127, 100), i5 == 255 ? -1 : Math.min(b3 & 127, 100)));
            } else {
                listH = null;
            }
            if (listH != null) {
                for (BudsInfo budsInfo2 : listH) {
                    v(budsInfo2);
                    BuildersKt.c(this.b, null, null, new BudsProxy$reportInfo$1(this, budsInfo2, null), 3);
                }
                return;
            }
            return;
        }
        byte[] bArr2 = payload.b;
        if (bArr2 != null) {
            int i6 = payload.a;
            if (i6 != 0) {
                int i7 = 10;
                if (i6 == 1) {
                    int iB = PduParser.b(PduParser.l(bArr2, 0, 1));
                    ArrayList arrayList = new ArrayList();
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < iB) {
                        char c2 = c;
                        int iB2 = PduParser.b(PduParser.l(bArr2, i9 + 1, 1));
                        byte b4 = bArr2[i9 + 2];
                        byte b5 = bArr2[i9 + 3];
                        int iB3 = PduParser.b(PduParser.l(bArr2, i9 + 4, 1));
                        int[] iArr = new int[iB3];
                        for (int i10 = 0; i10 < iB3; i10++) {
                            iArr[i10] = PduParser.b(PduParser.l(bArr2, i9 + i10 + 5, 1));
                        }
                        if (iB2 != i7) {
                            i = 17;
                            switch (iB2) {
                                case 0:
                                case 4:
                                    break;
                                case 1:
                                    i = 7;
                                    break;
                                case 2:
                                    i = 11;
                                    break;
                                case 3:
                                    i = 31;
                                    break;
                                case 5:
                                    i = 4;
                                    break;
                                case 6:
                                    i = 2;
                                    break;
                                case 7:
                                    i = 3;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                        } else {
                            i = 3;
                        }
                        long j = 0;
                        for (int i11 = 0; i11 < i && i11 < iB3; i11++) {
                            if (i11 == iArr[i11]) {
                                j |= 1 << i11;
                            }
                        }
                        arrayList.add(new FeatureUnit(j, iB2));
                        i9 = iB3 + 4 + i9;
                        i8++;
                        c = c2;
                        i7 = 10;
                    }
                    hardwareInfo = new FeatureInfo(iB, arrayList);
                } else if (i6 == 3) {
                    String strD = PduParser.d(bArr2);
                    NameInfo nameInfo = new NameInfo();
                    nameInfo.a = strD;
                    hardwareInfo = nameInfo;
                } else if (i6 == 4) {
                    hardwareInfo = new HardwareInfo(PduParser.d(PduParser.l(bArr2, 0, 30)), PduParser.d(PduParser.l(bArr2, 30, 19)), PduParser.d(PduParser.l(bArr2, 49, 19)), PduParser.d(PduParser.l(bArr2, 68, 19)), ArraysKt.J(PduParser.l(bArr2, 87, 4), "", new aa(25), 30), PduParser.d(PduParser.l(bArr2, 91, 3)));
                } else if (i6 == 6) {
                    hardwareInfo = new PrimaryEarbud(PduParser.i(PduParser.l(bArr2, 1, 6)), PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.i(PduParser.l(bArr2, 7, 6)));
                } else if (i6 == 7) {
                    String strD2 = PduParser.d(bArr2);
                    NameInfo nameInfo2 = new NameInfo();
                    nameInfo2.a = strD2;
                    hardwareInfo = nameInfo2;
                } else if (i6 == 8) {
                    hardwareInfo = new PrimaryEarbud(PduParser.i(PduParser.l(bArr2, 1, 6)), PduParser.b(PduParser.l(bArr2, 0, 1)), PduParser.i(PduParser.l(bArr2, 7, 6)));
                } else if (i6 == 10) {
                    hardwareInfo = new ColorInfo(PduParser.b(PduParser.l(bArr2, 0, 1)));
                } else if (i6 != 12) {
                    hardwareInfo = null;
                } else {
                    hardwareInfo = new ChannelIdInfo(PduParser.b(PduParser.l(bArr2, 0, 1)));
                }
            } else {
                String str2 = PduParser.b(PduParser.l(bArr2, 0, 1)) + "." + PduParser.b(PduParser.l(bArr2, 1, 1));
                ProfileVersionInfo profileVersionInfo = new ProfileVersionInfo();
                profileVersionInfo.a = str2;
                hardwareInfo = profileVersionInfo;
            }
        } else {
            hardwareInfo = null;
        }
        switch (i2) {
            case 7:
            case 258:
            case 260:
            case 513:
            case 515:
            case 521:
            case 524:
            case 527:
            case 530:
            case 771:
            case 774:
            case 779:
            case 781:
            case 783:
            case 788:
            case 791:
            case 793:
            case 797:
            case 800:
            case 1024:
            case 1027:
            case 1029:
            case 1031:
            case 1035:
            case 1537:
            case 2560:
                return;
            default:
                if (hardwareInfo != null) {
                    v(hardwareInfo);
                    if (i2 != 6) {
                        BuildersKt.c(this.b, null, null, new BudsProxy$reportInfo$1(this, hardwareInfo, null), 3);
                    }
                    BudsInfoType.Companion companion = BudsInfoType.h;
                    int iA = hardwareInfo.a();
                    companion.getClass();
                    BudsInfoType budsInfoType = (BudsInfoType) BudsInfoType.i.get(Integer.valueOf(iA));
                    int i12 = budsInfoType == null ? -1 : WhenMappings.a[budsInfoType.ordinal()];
                    if (i12 == 1) {
                        if (this.i) {
                            return;
                        }
                        BuildersKt.c(this.b, null, null, new BudsProxy$handleInfoPayload$2(this, null), 3);
                        q(787, null);
                        return;
                    }
                    if (i12 != 2) {
                        if (i12 != 3) {
                            return;
                        }
                        synchronized (this.n) {
                            try {
                                this.z.b(i2);
                                if (this.k) {
                                    this.l = true;
                                    z = true;
                                } else {
                                    this.m = hardwareInfo;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z) {
                            j(hardwareInfo);
                            return;
                        }
                        return;
                    }
                    synchronized (this.n) {
                        try {
                            ProfileVersionInfo profileVersionInfo2 = hardwareInfo instanceof ProfileVersionInfo ? (ProfileVersionInfo) hardwareInfo : null;
                            if (profileVersionInfo2 == null || (str = profileVersionInfo2.a) == null) {
                                str = "";
                            }
                            double d2 = 0.0d;
                            try {
                                d = Double.parseDouble(str);
                            } catch (Exception unused) {
                                d = 0.0d;
                            }
                            BudsLogger.a("BudsProxy", "profile version: " + d);
                            try {
                                d2 = Double.parseDouble(str);
                                break;
                            } catch (Exception unused2) {
                            }
                            this.j = d2 >= 1.8d;
                            this.k = true;
                            budsInfo = this.m;
                            this.m = null;
                            this.z.b(i2);
                            if (budsInfo != null) {
                                this.l = true;
                            } else if (!this.l) {
                                this.z.a(1);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    if (budsInfo != null) {
                        j(budsInfo);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    public final boolean l() {
        String str;
        String str2;
        if (StringsKt.w(i(), "XT2645-1", true)) {
            return true;
        }
        ConfigInfoManager configInfoManager = this.y;
        BudsInfo budsInfoC = configInfoManager != null ? configInfoManager.c(BudsInfoType.k) : null;
        NameInfo nameInfo = budsInfoC instanceof NameInfo ? (NameInfo) budsInfoC : null;
        if (nameInfo == null || (str2 = nameInfo.a) == null) {
            str = this.a.b;
        } else {
            str = StringsKt.B(str2) ? null : str2;
            if (str == null) {
                str = this.a.b;
            }
        }
        return str != null && StringsKt.m(str, "Violin", true);
    }

    public final void m(int i, byte[] bArr) {
        if (!this.i) {
            Log.w("BudsProxy", "fetch config before ready - allowed for prototype");
        }
        q(i, bArr);
    }

    public final void n(int i) {
        BuildersKt.c(this.b, null, null, new BudsProxy$reportLogStateProgress$1(this, i, null), 3);
    }

    public final void o() {
        if (this.i || this.c.getF() != BudsBluetoothTransport.State.h) {
            return;
        }
        BudsLogger.a("BudsProxy", "buds ready to use");
        this.i = true;
        BuildersKt.c(this.b, null, null, new BudsProxy$reportReadyState$1(this, null), 3);
    }

    public final void p() {
        Log.i("BudsProxy", "Resetting BudsProxy internal state");
        Job job = this.z.c;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        ConfigInfoManager configInfoManager = this.y;
        if (configInfoManager != null) {
            synchronized (configInfoManager.a) {
                configInfoManager.b.clear();
                configInfoManager.c.clear();
            }
        }
        this.i = false;
        synchronized (this.n) {
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = null;
        }
        this.f = 0;
        this.g = 0;
        this.h = 0;
    }

    public final void q(int i, byte[] bArr) {
        int i2;
        int i3;
        int length = bArr != null ? bArr.length : 0;
        if (i == 0 || i == 1) {
            i2 = 0;
        } else {
            if (i == 1282) {
                this.h = 0;
                i3 = this.f;
                this.f = i3 + 1;
            } else if (i == 1283) {
                i3 = this.h;
                this.h = i3 + 1;
            } else if (i == 1792) {
                this.g = 0;
                i2 = 0;
            } else if (i != 1793) {
                i3 = this.f;
                this.f = i3 + 1;
            } else {
                i3 = this.g;
                this.g = i3 + 1;
            }
            i2 = i3;
        }
        BudsLogger.a("BudsProxy", "send command: " + new BudsPacket.PDU(i, 128, 0, length, i2, bArr) + " [" + BudsPacket.PDU.Companion.a(i) + "] (mReady=" + this.i + ")");
        byte[] bArr2 = {72, 69, 65, 68};
        byte[] bArr3 = {84, 65, 73, 76};
        byte[] bArrL = PduParser.l(PduParser.j(i), 2, 2);
        byte[] bArrL2 = PduParser.l(PduParser.j(128), 3, 1);
        byte[] bArrL3 = PduParser.l(PduParser.j(0), 3, 1);
        byte[] bArrC = PduParser.c(PduParser.l(PduParser.j(length), 2, 2));
        byte[] bArrC2 = PduParser.c(PduParser.l(PduParser.j(i2), 2, 2));
        byte[] bArr4 = bArr == null ? new byte[0] : bArr;
        int length2 = bArrL.length + bArrL2.length + bArrL3.length + bArrC.length + bArrC2.length + bArr4.length;
        byte[] bArr5 = {(byte) (length2 & 255), (byte) ((length2 >> 8) & 255)};
        byte[] bArrL4 = ArraysKt.L(ArraysKt.L(ArraysKt.L(ArraysKt.L(ArraysKt.L(bArrL, bArrL2), bArrL3), bArrC), bArrC2), bArr4);
        long jH = PduParser.h(ArraysKt.L(ArraysKt.L(bArr2, bArr5), bArrL4));
        byte[] bArr6 = new byte[4];
        for (int i4 = 0; i4 < 4; i4++) {
            bArr6[i4] = (byte) (255 & jH);
            jH >>= 8;
        }
        BuildersKt.c(this.b, this.x, null, new BudsProxy$sendCommand$1(this, null, ArraysKt.L(ArraysKt.L(ArraysKt.L(ArraysKt.L(bArr2, bArr5), bArrL4), bArr6), bArr3)), 2);
    }

    public final int r(BudsConfig budsConfig) {
        byte[] bArr;
        int i;
        BudsConfigType.Companion companion = BudsConfigType.h;
        int b = budsConfig.getE();
        companion.getClass();
        if (BudsConfigType.Companion.a(b) == null) {
            return 1;
        }
        int iG = PduParser.g(budsConfig.getE(), false);
        if (budsConfig instanceof NoiseConfig) {
            NoiseConfig noiseConfig = (NoiseConfig) budsConfig;
            m(513, new byte[]{(byte) noiseConfig.b, (byte) noiseConfig.c});
        } else {
            byte[] bArr2 = null;
            if (budsConfig instanceof SpatialAudioConfig) {
                int i2 = ((SpatialAudioConfig) budsConfig).c;
                if (i2 == 0) {
                    bArr2 = new byte[]{0, 0};
                } else if (i2 == 1) {
                    bArr2 = new byte[]{1, 0};
                } else if (i2 == 2) {
                    bArr2 = new byte[]{1, 1};
                }
                m(779, bArr2);
            } else if (budsConfig instanceof ConversationAwarenessConfig) {
                ConversationAwarenessConfig conversationAwarenessConfig = (ConversationAwarenessConfig) budsConfig;
                int i3 = conversationAwarenessConfig.c;
                int i4 = conversationAwarenessConfig.d;
                if (i4 <= 0 || (i = conversationAwarenessConfig.e) <= 0) {
                    bArr = i4 > 0 ? new byte[]{(byte) i3, (byte) i4} : new byte[]{(byte) i3};
                } else {
                    bArr = new byte[]{(byte) i3, (byte) i4, (byte) i};
                }
                m(530, bArr);
            } else if ((budsConfig instanceof DualConnectionConfig) || (budsConfig instanceof DemoConfig) || (budsConfig instanceof AdaptationStatusConfig) || (budsConfig instanceof HiResConfig) || (budsConfig instanceof GameModeConfig) || (budsConfig instanceof InEarDetectionConfig) || (budsConfig instanceof InEarStatusConfig) || (budsConfig instanceof LeAudioConfig) || (budsConfig instanceof FitConfig) || (budsConfig instanceof VolumeBoostConfig) || (budsConfig instanceof AutoVolumeConfig) || (budsConfig instanceof CaseRecordingConfig) || (budsConfig instanceof BassEnhancementConfig) || (budsConfig instanceof DangerDetectionConfig) || (budsConfig instanceof MaxVolumeProtectionConfig) || (budsConfig instanceof BoostVoiceStronglyConfig) || (budsConfig instanceof LeakageCompensationConfig)) {
                int c = budsConfig.getC();
                if (c == -1) {
                    Log.e("BudsProxy", "unknown value for type " + budsConfig.getE(), null);
                    return 1;
                }
                if (s(budsConfig.getE(), c) != 0) {
                    Log.e("BudsProxy", "fail to set config state", null);
                    return 1;
                }
            } else if (budsConfig instanceof FindDeviceConfig) {
                FindDeviceConfig findDeviceConfig = (FindDeviceConfig) budsConfig;
                m(iG, new byte[]{(byte) findDeviceConfig.b, (byte) findDeviceConfig.c});
            } else if (budsConfig instanceof FmdValuesConfig) {
                FmdValuesConfig fmdValuesConfig = (FmdValuesConfig) budsConfig;
                int i5 = fmdValuesConfig.c;
                int i6 = fmdValuesConfig.d;
                int i7 = fmdValuesConfig.e;
                StringBuilder sbH = wa.h(i5, i6, "set fmd state ", " wakeupInterval ", " advDuration ");
                sbH.append(i7);
                BudsLogger.a("BudsProxy", sbH.toString());
                m(iG, ArraysKt.L(ArraysKt.L(PduParser.j(i5), PduParser.j(i6)), PduParser.j(i7)));
            } else {
                if (!(budsConfig instanceof CheckPointDataConfig)) {
                    Log.e("BudsProxy", e3.e(iG, budsConfig.getE(), "not supported operation ", " for type "), null);
                    return 4;
                }
                m(iG, PduParser.j((int) Clock.System.a().f.getEpochSecond()));
            }
        }
        return u(budsConfig);
    }

    public final int s(int i, int i2) {
        BudsConfigType.h.getClass();
        BudsConfigType budsConfigTypeA = BudsConfigType.Companion.a(i);
        if (budsConfigTypeA != null) {
            BudsConfigType budsConfigType = BudsConfigType.m;
            if (budsConfigTypeA == budsConfigType) {
                ConfigInfoManager configInfoManager = this.y;
                BudsConfig budsConfigA = configInfoManager != null ? configInfoManager.a(budsConfigType) : null;
                DualConnectionConfig dualConnectionConfig = budsConfigA instanceof DualConnectionConfig ? (DualConnectionConfig) budsConfigA : null;
                m(PduParser.g(i, false), new byte[]{(byte) (dualConnectionConfig != null ? dualConnectionConfig.b : 1), (byte) i2});
            } else {
                m(PduParser.g(i, false), new byte[]{(byte) i2});
            }
            ConfigInfoManager configInfoManager2 = this.y;
            if (configInfoManager2 != null) {
                synchronized (configInfoManager2.a) {
                    BudsConfigType budsConfigTypeA2 = BudsConfigType.Companion.a(i);
                    if (budsConfigTypeA2 == null) {
                        return 1;
                    }
                    configInfoManager2.a(budsConfigTypeA2).f(i2);
                    return 0;
                }
            }
        }
        return 1;
    }

    public final void t() {
        int epochSecond = (int) Clock.System.a().f.getEpochSecond();
        BudsLogger.a("BudsProxy", "setCurrentTime: epochSeconds=" + epochSecond);
        q(1280, PduParser.j(epochSecond));
    }

    public final int u(BudsConfig budsConfig) {
        ConfigInfoManager configInfoManager = this.y;
        if (configInfoManager == null) {
            return 1;
        }
        budsConfig.getClass();
        synchronized (configInfoManager.a) {
            BudsConfigType.Companion companion = BudsConfigType.h;
            int b = budsConfig.getE();
            companion.getClass();
            BudsConfigType budsConfigTypeA = BudsConfigType.Companion.a(b);
            if (budsConfigTypeA != null) {
                configInfoManager.a(budsConfigTypeA).e(budsConfig);
            }
        }
        return 0;
    }

    public final int v(BudsInfo budsInfo) {
        ConfigInfoManager configInfoManager = this.y;
        if (configInfoManager == null) {
            return 1;
        }
        budsInfo.getClass();
        synchronized (configInfoManager.a) {
            BudsInfoType.Companion companion = BudsInfoType.h;
            int iA = budsInfo.a();
            companion.getClass();
            BudsInfoType budsInfoType = (BudsInfoType) BudsInfoType.i.get(Integer.valueOf(iA));
            if (budsInfoType != null) {
                configInfoManager.c(budsInfoType).b(budsInfo);
            }
        }
        return 0;
    }
}
