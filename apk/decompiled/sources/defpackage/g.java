package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AsrConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckPointDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DemoConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EarCanalConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.FmdValuesConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LogCollectDataConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MotoAiCmuConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MotoAiConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.QuickRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.metrics.models.BlackList;
import com.motorola.metrics.models.BlackListedVersion;
import com.motorola.metrics.models.BlackListedVersion$$serializer;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.otalib.platform.AndroidBackgroundDownloader;
import com.motorola.otalib.platform.AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1;
import io.ktor.util.date.DateJvmKt;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Function0 {
    public final /* synthetic */ int f;

    public /* synthetic */ g(int i) {
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f) {
            case 0:
                TimeZone timeZone = DateJvmKt.a;
                return Long.valueOf(System.currentTimeMillis());
            case 1:
                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$1 = AndroidBackgroundDownloader.g;
                return AndroidBackgroundDownloader.Companion.a(false);
            case 2:
                AndroidBackgroundDownloader$Companion$largeBufferSocketFactory$1 androidBackgroundDownloader$Companion$largeBufferSocketFactory$2 = AndroidBackgroundDownloader.g;
                return AndroidBackgroundDownloader.Companion.a(true);
            case 3:
                return new ScrollState(0);
            case 4:
                return SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
            case 5:
                return new ScrollState(0);
            case 6:
                int i = AudioSharerFragment.x0;
                return SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
            case 7:
                int i2 = AudioSharerFragment.x0;
                return SnapshotIntStateKt.a(0);
            case 8:
                String str = BaseActivity.N;
                return new Handler(Looper.getMainLooper());
            case 9:
                BlackList.Companion companion = BlackList.INSTANCE;
                return new ArrayListSerializer(BlackListedVersion$$serializer.INSTANCE);
            case 10:
                BlackListedVersion.Companion companion2 = BlackListedVersion.INSTANCE;
                return new ArrayListSerializer(StringSerializer.a);
            case 11:
                BudsConfigType.Companion companion3 = BudsConfigType.h;
                return new DemoConfig();
            case 12:
                BudsConfigType.Companion companion4 = BudsConfigType.h;
                return new EarCanalConfig();
            case 13:
                BudsConfigType.Companion companion5 = BudsConfigType.h;
                return new NoiseConfig(-1, -1);
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                BudsConfigType.Companion companion6 = BudsConfigType.h;
                return new InCaseConfig();
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                BudsConfigType.Companion companion7 = BudsConfigType.h;
                return new VolumeBoostConfig();
            case 16:
                BudsConfigType.Companion companion8 = BudsConfigType.h;
                return new CrystalTalkConfig();
            case 17:
                BudsConfigType.Companion companion9 = BudsConfigType.h;
                return new AsrConfig();
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                BudsConfigType.Companion companion10 = BudsConfigType.h;
                return new FmdValuesConfig();
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                BudsConfigType.Companion companion11 = BudsConfigType.h;
                return new AutoVolumeConfig();
            case 20:
                BudsConfigType.Companion companion12 = BudsConfigType.h;
                return new QuickRecordingConfig();
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                BudsConfigType.Companion companion13 = BudsConfigType.h;
                return new CaseRecordingConfig();
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                BudsConfigType.Companion companion14 = BudsConfigType.h;
                return new HiResConfig();
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                BudsConfigType.Companion companion15 = BudsConfigType.h;
                return new MotoAiConfig();
            case 24:
                BudsConfigType.Companion companion16 = BudsConfigType.h;
                return new MotoAiCmuConfig();
            case 25:
                BudsConfigType.Companion companion17 = BudsConfigType.h;
                return new AdaptationStatusConfig();
            case 26:
                BudsConfigType.Companion companion18 = BudsConfigType.h;
                return new BassEnhancementConfig();
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                BudsConfigType.Companion companion19 = BudsConfigType.h;
                return new LogCollectDataConfig(31, 14);
            case 28:
                BudsConfigType.Companion companion20 = BudsConfigType.h;
                return new LogCollectDataConfig(0, 15);
            default:
                BudsConfigType.Companion companion21 = BudsConfigType.h;
                return new CheckPointDataConfig(33, 0, null, null, 30);
        }
    }
}
