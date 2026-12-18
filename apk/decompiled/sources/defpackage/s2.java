package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.BudsInfoType;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckPointDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FindDeviceConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FitConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogDataTypeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.BatteryInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.HardwareInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.budslib.kmp.sdk.constant.infos.ProfileVersionInfo;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s2 implements Function0 {
    public final /* synthetic */ int f;

    public /* synthetic */ s2(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                BudsConfigType.Companion companion = BudsConfigType.h;
                return new CheckPointDataConfig(34, 0, null, null, 30);
            case 1:
                BudsConfigType.Companion companion2 = BudsConfigType.h;
                return new CheckPointDataConfig(35, 0, null, null, 30);
            case 2:
                BudsConfigType.Companion companion3 = BudsConfigType.h;
                return new AudioSharingConfig();
            case 3:
                BudsConfigType.Companion companion4 = BudsConfigType.h;
                return new GameModeConfig();
            case 4:
                BudsConfigType.Companion companion5 = BudsConfigType.h;
                return new DangerDetectionConfig(-1, -1);
            case 5:
                BudsConfigType.Companion companion6 = BudsConfigType.h;
                return new LogDataTypeConfig();
            case 6:
                BudsConfigType.Companion companion7 = BudsConfigType.h;
                return new MaxVolumeProtectionConfig();
            case 7:
                BudsConfigType.Companion companion8 = BudsConfigType.h;
                return new FitConfig(15);
            case 8:
                BudsConfigType.Companion companion9 = BudsConfigType.h;
                return new BoostVoiceStronglyConfig();
            case 9:
                BudsConfigType.Companion companion10 = BudsConfigType.h;
                return new ConversationAwarenessConfig();
            case 10:
                BudsConfigType.Companion companion11 = BudsConfigType.h;
                return new LeakageCompensationConfig();
            case 11:
                BudsConfigType.Companion companion12 = BudsConfigType.h;
                return new FitConfig(7);
            case 12:
                BudsConfigType.Companion companion13 = BudsConfigType.h;
                return new InEarDetectionConfig();
            case 13:
                BudsConfigType.Companion companion14 = BudsConfigType.h;
                return new InEarStatusConfig();
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                BudsConfigType.Companion companion15 = BudsConfigType.h;
                int[] iArr = new int[7];
                for (int i = 0; i < 7; i++) {
                    iArr[i] = -1;
                }
                int[] iArr2 = new int[7];
                for (int i2 = 0; i2 < 7; i2++) {
                    iArr2[i2] = -1;
                }
                return new ToggleConfigs(iArr, iArr2);
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                BudsConfigType.Companion companion16 = BudsConfigType.h;
                return new FindDeviceConfig();
            case 16:
                BudsConfigType.Companion companion17 = BudsConfigType.h;
                return new SpatialAudioConfig(0, 3);
            case 17:
                BudsConfigType.Companion companion18 = BudsConfigType.h;
                return new LeAudioConfig();
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                BudsConfigType.Companion companion19 = BudsConfigType.h;
                return new DualConnectionConfig(0, 7);
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                BudsConfigType.Companion companion20 = BudsConfigType.h;
                return new DualConnectionConfig(0, 7);
            case 20:
                BudsConfigType.Companion companion21 = BudsConfigType.h;
                return new EqualiserConfig(0, 0, 0, false);
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                BudsConfigType.Companion companion22 = BudsConfigType.h;
                return new EqualiserConfig(0, 0, 0, false);
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                BudsConfigType.Companion companion23 = BudsConfigType.h;
                return new EqualiserConfig(0, 0, 0, false);
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                BudsConfigType.Companion companion24 = BudsConfigType.h;
                return new EqualiserConfig(0, 0, 0, false);
            case 24:
                String str = BudsDetailedInfoActivity.t0;
                return new Handler(Looper.getMainLooper());
            case 25:
                BudsInfoType.Companion companion25 = BudsInfoType.h;
                ProfileVersionInfo profileVersionInfo = new ProfileVersionInfo();
                profileVersionInfo.a = "";
                return profileVersionInfo;
            case 26:
                BudsInfoType.Companion companion26 = BudsInfoType.h;
                return new HardwareInfo(null, 63, null);
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                BudsInfoType.Companion companion27 = BudsInfoType.h;
                return new BatteryInfo(0, 0, 0);
            case 28:
                BudsInfoType.Companion companion28 = BudsInfoType.h;
                return new PrimaryEarbud(0, 7);
            default:
                BudsInfoType.Companion companion29 = BudsInfoType.h;
                return new ChargeStatus(0, 0, 0);
        }
    }
}
