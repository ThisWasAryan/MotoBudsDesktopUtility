package com.motorola.budslib.kmp.server.utils;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AsrConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckPointDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DemoConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FmdValuesConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogCollectDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogDataTypeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MotoAiCmuConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MotoAiConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.QuickRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import defpackage.aa;
import defpackage.d8;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/server/utils/PduParser;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PduParser {
    public static byte[] a(int i, AudioSharingConfig audioSharingConfig) {
        audioSharingConfig.getClass();
        int i2 = audioSharingConfig.d;
        byte[] bArrS = StringsKt.s(audioSharingConfig.e);
        byte[] bArr = audioSharingConfig.f;
        return ArraysKt.L(ArraysKt.L(ArraysKt.L(ArraysKt.L(ArraysKt.L(new byte[]{(byte) i}, new byte[]{(byte) ((i2 >> 16) & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255)}), new byte[]{(byte) bArrS.length}), bArrS), new byte[]{(byte) bArr.length}), bArr);
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += (bArr[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[(bArr.length - i) - 1];
        }
        return bArr2;
    }

    public static String d(byte[] bArr) {
        bArr.getClass();
        int iC = ArraysKt.C(bArr, (byte) 0);
        return iC != -1 ? StringsKt.p(ArraysKt.r(bArr, 0, iC)) : StringsKt.p(bArr);
    }

    public static float e(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (bArr[i2] & 255);
        }
        return Float.intBitsToFloat(i);
    }

    public static String f(byte[] bArr) {
        return bArr == null ? "" : ArraysKt.J(bArr, "", new aa(24), 30);
    }

    public static int g(int i, boolean z) {
        switch (i) {
            case 0:
                return z ? 259 : 260;
            case 1:
                return z ? 512 : 513;
            case 2:
                return z ? 514 : 515;
            case 3:
                return 1024;
            case 4:
            case 6:
            case 12:
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
            case 16:
            case 17:
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
            case 20:
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
            case 26:
            case 28:
            case 29:
            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
            default:
                Log.e("PduParser", "configTypeToOpcode: unknown type " + i + " (isGet=" + z + ")", null);
                return 65535;
            case 5:
                return z ? 1026 : 1027;
            case 7:
                return 1029;
            case 8:
                return z ? 778 : 779;
            case 9:
                return z ? 1034 : 1035;
            case 10:
                return z ? 780 : 781;
            case 11:
                return z ? 782 : 783;
            case 13:
                return z ? 1030 : 1031;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                return 518;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                return z ? 787 : 788;
            case 24:
                return z ? 1536 : 1537;
            case 25:
                return z ? 790 : 791;
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                return z ? 792 : 793;
            case 30:
                return z ? 796 : 797;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return 1792;
            case 32:
                return 1793;
            case 33:
                return 1280;
            case 34:
                return 1282;
            case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                return 1283;
            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                return z ? 520 : 521;
            case 38:
                return 1794;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return z ? 523 : 524;
            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                return z ? 526 : 527;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                return z ? 529 : 530;
            case 42:
                return z ? 799 : 800;
        }
    }

    public static long h(byte[] bArr) {
        long j = 4294967295L;
        for (byte b : bArr) {
            long j2 = ((((long) b) & 255) ^ j) & 255;
            for (int i = 0; i < 8; i++) {
                j2 = (j2 & 1) == 1 ? (j2 >>> 1) ^ 3988292384L : j2 >>> 1;
            }
            j = (j >>> 8) ^ j2;
        }
        return j ^ 4294967295L;
    }

    public static String i(byte[] bArr) {
        return bArr.length != 6 ? "" : CollectionsKt.D(new IntProgression(5, 0, -1), ":", null, null, new d8(16, bArr), 30);
    }

    public static byte[] j(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static ArrayList k(BudsPacket.PAYLOAD payload) {
        byte[] bArr = payload.b;
        if (bArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iB = b(l(bArr, 0, 1));
        for (int i = 0; i < iB; i++) {
            int i2 = i * 3;
            int iB2 = b(l(bArr, i2 + 1, 1));
            int iB3 = b(l(bArr, i2 + 2, 1));
            int iB4 = b(l(bArr, i2 + 3, 1));
            switch (iB2) {
                case 0:
                    AdaptationStatusConfig adaptationStatusConfig = new AdaptationStatusConfig();
                    adaptationStatusConfig.b = iB3;
                    adaptationStatusConfig.c = iB4;
                    arrayList.add(adaptationStatusConfig);
                    break;
                case 1:
                    SpatialAudioConfig spatialAudioConfig = new SpatialAudioConfig(0, 3);
                    spatialAudioConfig.b(new int[]{iB3, iB4});
                    arrayList.add(spatialAudioConfig);
                    break;
                case 2:
                    HiResConfig hiResConfig = new HiResConfig();
                    hiResConfig.b(new int[]{iB3, iB4});
                    arrayList.add(hiResConfig);
                    break;
                case 3:
                    GameModeConfig gameModeConfig = new GameModeConfig();
                    gameModeConfig.b(new int[]{iB3, iB4});
                    arrayList.add(gameModeConfig);
                    break;
                case 4:
                    InEarDetectionConfig inEarDetectionConfig = new InEarDetectionConfig();
                    inEarDetectionConfig.b(new int[]{iB4});
                    arrayList.add(inEarDetectionConfig);
                    break;
                case 5:
                    DualConnectionConfig dualConnectionConfig = new DualConnectionConfig(0, 7);
                    dualConnectionConfig.b(new int[]{iB3, iB4});
                    arrayList.add(dualConnectionConfig);
                    break;
                case 6:
                    LeAudioConfig leAudioConfig = new LeAudioConfig();
                    leAudioConfig.b(new int[]{iB3, iB4});
                    arrayList.add(leAudioConfig);
                    break;
                case 7:
                    DemoConfig demoConfig = new DemoConfig();
                    demoConfig.b(new int[]{iB3, iB4});
                    arrayList.add(demoConfig);
                    break;
                case 8:
                    VolumeBoostConfig volumeBoostConfig = new VolumeBoostConfig();
                    volumeBoostConfig.b(new int[]{iB3, iB4});
                    arrayList.add(volumeBoostConfig);
                    break;
                case 9:
                    CrystalTalkConfig crystalTalkConfig = new CrystalTalkConfig();
                    crystalTalkConfig.b(new int[]{iB3, iB4});
                    arrayList.add(crystalTalkConfig);
                    break;
                case 10:
                    AsrConfig asrConfig = new AsrConfig();
                    asrConfig.b(new int[]{iB3, iB4});
                    arrayList.add(asrConfig);
                    break;
                case 11:
                    FmdValuesConfig fmdValuesConfig = new FmdValuesConfig();
                    fmdValuesConfig.b = iB3;
                    fmdValuesConfig.c = iB4;
                    arrayList.add(fmdValuesConfig);
                    break;
                case 12:
                    AutoVolumeConfig autoVolumeConfig = new AutoVolumeConfig();
                    autoVolumeConfig.b(new int[]{iB3, iB4});
                    arrayList.add(autoVolumeConfig);
                    break;
                case 13:
                    QuickRecordingConfig quickRecordingConfig = new QuickRecordingConfig();
                    quickRecordingConfig.b(new int[]{iB3, iB4});
                    arrayList.add(quickRecordingConfig);
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    CaseRecordingConfig caseRecordingConfig = new CaseRecordingConfig();
                    caseRecordingConfig.b(new int[]{iB3, iB4});
                    arrayList.add(caseRecordingConfig);
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    MotoAiConfig motoAiConfig = new MotoAiConfig();
                    motoAiConfig.b(new int[]{iB3, iB4});
                    arrayList.add(motoAiConfig);
                    break;
                case 16:
                    MotoAiCmuConfig motoAiCmuConfig = new MotoAiCmuConfig();
                    motoAiCmuConfig.b(new int[]{iB3, iB4});
                    arrayList.add(motoAiCmuConfig);
                    break;
                case 17:
                    BassEnhancementConfig bassEnhancementConfig = new BassEnhancementConfig();
                    bassEnhancementConfig.b(new int[]{iB3, iB4});
                    arrayList.add(bassEnhancementConfig);
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    LogCollectDataConfig logCollectDataConfig = new LogCollectDataConfig(31, 14);
                    logCollectDataConfig.b(new int[]{iB3, iB4});
                    arrayList.add(logCollectDataConfig);
                    LogCollectDataConfig logCollectDataConfig2 = new LogCollectDataConfig(0, 15);
                    logCollectDataConfig2.b(new int[]{iB3, iB4});
                    arrayList.add(logCollectDataConfig2);
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    CheckPointDataConfig checkPointDataConfig = new CheckPointDataConfig(33, 0, null, null, 30);
                    checkPointDataConfig.b(new int[]{iB3, iB4});
                    arrayList.add(checkPointDataConfig);
                    CheckPointDataConfig checkPointDataConfig2 = new CheckPointDataConfig(34, 0, null, null, 30);
                    checkPointDataConfig2.b(new int[]{iB3, iB4});
                    arrayList.add(checkPointDataConfig2);
                    CheckPointDataConfig checkPointDataConfig3 = new CheckPointDataConfig(35, 0, null, null, 30);
                    checkPointDataConfig3.b(new int[]{iB3, iB4});
                    arrayList.add(checkPointDataConfig3);
                    break;
                case 20:
                    AudioSharingConfig audioSharingConfig = new AudioSharingConfig();
                    audioSharingConfig.b(new int[]{iB3, iB4});
                    arrayList.add(audioSharingConfig);
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    DangerDetectionConfig dangerDetectionConfig = new DangerDetectionConfig(-1, -1);
                    dangerDetectionConfig.b(new int[]{iB3, iB4});
                    arrayList.add(dangerDetectionConfig);
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    LogDataTypeConfig logDataTypeConfig = new LogDataTypeConfig();
                    logDataTypeConfig.b(new int[]{iB4});
                    arrayList.add(logDataTypeConfig);
                    break;
                case 24:
                    MaxVolumeProtectionConfig maxVolumeProtectionConfig = new MaxVolumeProtectionConfig();
                    maxVolumeProtectionConfig.b(new int[]{iB3, iB4});
                    arrayList.add(maxVolumeProtectionConfig);
                    break;
                case 25:
                    BoostVoiceStronglyConfig boostVoiceStronglyConfig = new BoostVoiceStronglyConfig();
                    boostVoiceStronglyConfig.b(new int[]{iB3, iB4});
                    arrayList.add(boostVoiceStronglyConfig);
                    break;
                case 26:
                    ConversationAwarenessConfig conversationAwarenessConfig = new ConversationAwarenessConfig();
                    conversationAwarenessConfig.b(new int[]{iB3, iB4});
                    arrayList.add(conversationAwarenessConfig);
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    LeakageCompensationConfig leakageCompensationConfig = new LeakageCompensationConfig();
                    leakageCompensationConfig.b(new int[]{iB3, iB4});
                    arrayList.add(leakageCompensationConfig);
                    break;
            }
        }
        BudsLogger.a("PduParser", "payloadToConfigs parsed " + arrayList.size() + " configs: " + arrayList);
        return arrayList;
    }

    public static byte[] l(byte[] bArr, int i, int i2) {
        int i3;
        bArr.getClass();
        byte[] bArr2 = new byte[i2];
        if (i < bArr.length && (i3 = i2 + i) <= bArr.length) {
            ArraysKt.k(0, i, i3, bArr, bArr2);
        }
        return bArr2;
    }

    public static byte[] m(String str) {
        String strM = StringsKt.M(StringsKt.M(str, ",", ""), " ", "");
        int length = strM.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = strM.substring(i2, i2 + 2);
            CharsKt.b(16);
            bArr[i] = (byte) Integer.parseInt(strSubstring, 16);
        }
        return bArr;
    }
}
