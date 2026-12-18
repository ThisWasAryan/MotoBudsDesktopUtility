package com.motorola.budslib.kmp.sdk.constant;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit;", "", "Companion", "SUB_FEATURE_INFO", "SUB_FEATURE_GESTURE", "SUB_FEATURE_ANC", "SUB_FEATURE_SOUND", "SUB_FEATURE_CONNECTION", "SUB_FEATURE_CHECKPOINT", "SUB_FEATURE_FMD", "SUB_FEATURE_LOGCOLLECT", "SUB_FEATURE_AUDIO_SHARING", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class FeatureUnit {
    public final int a;
    public final long b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "COMMON_INFO", "I", "AUDIO_GESTURE", "ANC_CONTROL", "SOUND_CONFIGURATION", "AUDIO_CONNECTION", "CHECKPOINT_DATA", "FMD_VALUES_CONFIG", "LOGCOLLECT_DATA", "AUDIO_SHARING", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_ANC;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_ANC {
        public static final /* synthetic */ SUB_FEATURE_ANC[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_ANC EF5;

        static {
            SUB_FEATURE_ANC[] sub_feature_ancArr = {new SUB_FEATURE_ANC("GET_CURRENT_ANC_MODE", 0), new SUB_FEATURE_ANC("SET_CURRENT_ANC_MODE", 1), new SUB_FEATURE_ANC("GET_ADAPTATION_STATUS", 2), new SUB_FEATURE_ANC("SET_ADAPTATION_STATUS", 3), new SUB_FEATURE_ANC("MODE_CHANGED", 4), new SUB_FEATURE_ANC("ADAPTATION_STATUS_CHANGED", 5), new SUB_FEATURE_ANC("SET_EAR_CANAL_STATUS", 6), new SUB_FEATURE_ANC("EAR_CANAL_STATUS_INDICATION", 7), new SUB_FEATURE_ANC("GET_DANGER_DETECTION_STATE", 8), new SUB_FEATURE_ANC("SET_DANGER_DETECTION_STATE", 9), new SUB_FEATURE_ANC("DANGER_DETECTION_STATE_CHANGED", 10), new SUB_FEATURE_ANC("SUB_FEATURE_ANC_LEN", 11)};
            f = sub_feature_ancArr;
            g = EnumEntriesKt.a(sub_feature_ancArr);
        }

        public static SUB_FEATURE_ANC valueOf(String str) {
            return (SUB_FEATURE_ANC) Enum.valueOf(SUB_FEATURE_ANC.class, str);
        }

        public static SUB_FEATURE_ANC[] values() {
            return (SUB_FEATURE_ANC[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_AUDIO_SHARING;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_AUDIO_SHARING {
        public static final /* synthetic */ SUB_FEATURE_AUDIO_SHARING[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_AUDIO_SHARING EF5;

        static {
            SUB_FEATURE_AUDIO_SHARING[] sub_feature_audio_sharingArr = {new SUB_FEATURE_AUDIO_SHARING("AUDIO_SHARING_CONTROL", 0), new SUB_FEATURE_AUDIO_SHARING("GET_AUDIO_SHARING_STATE", 1), new SUB_FEATURE_AUDIO_SHARING("AUDIO_SHARING_NOTIFICATION", 2), new SUB_FEATURE_AUDIO_SHARING("SUB_FEATURE_AUDIO_SHARING_LEN", 3)};
            f = sub_feature_audio_sharingArr;
            g = EnumEntriesKt.a(sub_feature_audio_sharingArr);
        }

        public static SUB_FEATURE_AUDIO_SHARING valueOf(String str) {
            return (SUB_FEATURE_AUDIO_SHARING) Enum.valueOf(SUB_FEATURE_AUDIO_SHARING.class, str);
        }

        public static SUB_FEATURE_AUDIO_SHARING[] values() {
            return (SUB_FEATURE_AUDIO_SHARING[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_CHECKPOINT;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_CHECKPOINT {
        public static final /* synthetic */ SUB_FEATURE_CHECKPOINT[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_CHECKPOINT EF5;

        static {
            SUB_FEATURE_CHECKPOINT[] sub_feature_checkpointArr = {new SUB_FEATURE_CHECKPOINT("GET_CURRENT_TIME", 0), new SUB_FEATURE_CHECKPOINT("CHECKPOINT_NOTIFICATION", 1), new SUB_FEATURE_CHECKPOINT("GET_CHECKPOINT_STATUS", 2), new SUB_FEATURE_CHECKPOINT("GET_CHECKPOINT", 3), new SUB_FEATURE_CHECKPOINT("SUB_FEATURE_CHECKPOINT_LEN", 4)};
            f = sub_feature_checkpointArr;
            g = EnumEntriesKt.a(sub_feature_checkpointArr);
        }

        public static SUB_FEATURE_CHECKPOINT valueOf(String str) {
            return (SUB_FEATURE_CHECKPOINT) Enum.valueOf(SUB_FEATURE_CHECKPOINT.class, str);
        }

        public static SUB_FEATURE_CHECKPOINT[] values() {
            return (SUB_FEATURE_CHECKPOINT[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_CONNECTION;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_CONNECTION {
        public static final /* synthetic */ SUB_FEATURE_CONNECTION[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_CONNECTION EF5;

        static {
            SUB_FEATURE_CONNECTION[] sub_feature_connectionArr = {new SUB_FEATURE_CONNECTION("FIT_STATUS", 0), new SUB_FEATURE_CONNECTION("FIT_STATUS_INDICATION", 1), new SUB_FEATURE_CONNECTION("GET_IN_EAR_DETECTION_STATE", 2), new SUB_FEATURE_CONNECTION("SET_IN_EAR_DETECTION_STATE", 3), new SUB_FEATURE_CONNECTION("IN_EAR_STATUS_INDICATION", 4), new SUB_FEATURE_CONNECTION("FIND_MY_DEVICE", 5), new SUB_FEATURE_CONNECTION("GET_DUAL_CONNECTION_STATE", 6), new SUB_FEATURE_CONNECTION("SET_DUAL_CONNECTION_STATE", 7), new SUB_FEATURE_CONNECTION("GET_DUAL_CONNECTION_PAIRED_DEVICE_LIST", 8), new SUB_FEATURE_CONNECTION("DUAL_CONNECTION_DEVICE_INDICATION", 9), new SUB_FEATURE_CONNECTION("GET_LE_AUDIO_STATE", 10), new SUB_FEATURE_CONNECTION("SET_LE_AUDIO_STATE", 11), new SUB_FEATURE_CONNECTION("IN_CASE_STATUS_INDICATION", 12), new SUB_FEATURE_CONNECTION("IN_EAR_DETECTION_STATE_NOTIFICATION", 13), new SUB_FEATURE_CONNECTION("FIND_MY_DEVICE_STATE_NOTIFICATION", 14), new SUB_FEATURE_CONNECTION("DUAL_CONNECTION_STATE_CHANGED_NOTIFICATION", 15), new SUB_FEATURE_CONNECTION("LE_AUDIO_STATE_CHANGED_NOTIFICATION", 16), new SUB_FEATURE_CONNECTION("SUB_FEATURE_CONNECTION_LEN", 17)};
            f = sub_feature_connectionArr;
            g = EnumEntriesKt.a(sub_feature_connectionArr);
        }

        public static SUB_FEATURE_CONNECTION valueOf(String str) {
            return (SUB_FEATURE_CONNECTION) Enum.valueOf(SUB_FEATURE_CONNECTION.class, str);
        }

        public static SUB_FEATURE_CONNECTION[] values() {
            return (SUB_FEATURE_CONNECTION[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_FMD;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_FMD {
        public static final /* synthetic */ SUB_FEATURE_FMD[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_FMD EF5;

        static {
            SUB_FEATURE_FMD[] sub_feature_fmdArr = {new SUB_FEATURE_FMD("GET_FMD_CONFIG_VALUES", 0), new SUB_FEATURE_FMD("SET_FMD_CONFIG_VALUES", 1), new SUB_FEATURE_FMD("SUB_FEATURE_FMD_LEN", 2)};
            f = sub_feature_fmdArr;
            g = EnumEntriesKt.a(sub_feature_fmdArr);
        }

        public static SUB_FEATURE_FMD valueOf(String str) {
            return (SUB_FEATURE_FMD) Enum.valueOf(SUB_FEATURE_FMD.class, str);
        }

        public static SUB_FEATURE_FMD[] values() {
            return (SUB_FEATURE_FMD[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_GESTURE;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_GESTURE {
        public static final /* synthetic */ SUB_FEATURE_GESTURE[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_GESTURE EF5;

        static {
            SUB_FEATURE_GESTURE[] sub_feature_gestureArr = {new SUB_FEATURE_GESTURE("SUPPORT_TOGGLE_CONFIGURATION", 0), new SUB_FEATURE_GESTURE("GET_TOGGLE_CONFIGURATION", 1), new SUB_FEATURE_GESTURE("SET_TOGGLE_CONFIGURATION", 2), new SUB_FEATURE_GESTURE("GET_DEMO_STATE", 3), new SUB_FEATURE_GESTURE("SET_DEMO_STATE", 4), new SUB_FEATURE_GESTURE("TOGGLE_CONFIGURATION_CHANGED", 5), new SUB_FEATURE_GESTURE("DEMO_STATE_CHANGED", 6), new SUB_FEATURE_GESTURE("SUB_FEATURE_GESTURE_LEN", 7)};
            f = sub_feature_gestureArr;
            g = EnumEntriesKt.a(sub_feature_gestureArr);
        }

        public static SUB_FEATURE_GESTURE valueOf(String str) {
            return (SUB_FEATURE_GESTURE) Enum.valueOf(SUB_FEATURE_GESTURE.class, str);
        }

        public static SUB_FEATURE_GESTURE[] values() {
            return (SUB_FEATURE_GESTURE[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_INFO;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_INFO {
        public static final /* synthetic */ SUB_FEATURE_INFO[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_INFO EF5;

        static {
            SUB_FEATURE_INFO[] sub_feature_infoArr = {new SUB_FEATURE_INFO("PROFILE_VERSION", 0), new SUB_FEATURE_INFO("SUPPORT_FEATURE", 1), new SUB_FEATURE_INFO("SUPPORT_CONFIGURATIONS", 2), new SUB_FEATURE_INFO("GET_DEVICE_NAME", 3), new SUB_FEATURE_INFO("GET_SERIAL_NUMBER", 4), new SUB_FEATURE_INFO("GET_EARBUDS_BATTERY_LEVEL", 5), new SUB_FEATURE_INFO("GET_PRIMARY_EARBUD", 6), new SUB_FEATURE_INFO("SET_DEVICE_NAME", 7), new SUB_FEATURE_INFO("PRIMARY_EARBUD_CHANGED", 8), new SUB_FEATURE_INFO("BATTERY_LEVEL_CHANGED", 9), new SUB_FEATURE_INFO("EARBUDS_COLOR", 10), new SUB_FEATURE_INFO("LIST_INFO_CONFIGS", 11), new SUB_FEATURE_INFO("GET_CHANNEL_ID", 12), new SUB_FEATURE_INFO("SET_SUPPORT_CONFIGURATIONS", 13), new SUB_FEATURE_INFO("SUPPORT_CONFIGURATIONS_CHANGED", 14), new SUB_FEATURE_INFO("READ_RANDOM_NONCE", 15), new SUB_FEATURE_INFO("READ_ACCOUNT_KEY", 16), new SUB_FEATURE_INFO("SUB_FEATURE_INFO_LEN", 17)};
            f = sub_feature_infoArr;
            g = EnumEntriesKt.a(sub_feature_infoArr);
        }

        public static SUB_FEATURE_INFO valueOf(String str) {
            return (SUB_FEATURE_INFO) Enum.valueOf(SUB_FEATURE_INFO.class, str);
        }

        public static SUB_FEATURE_INFO[] values() {
            return (SUB_FEATURE_INFO[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_LOGCOLLECT;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_LOGCOLLECT {
        public static final /* synthetic */ SUB_FEATURE_LOGCOLLECT[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_LOGCOLLECT EF5;

        static {
            SUB_FEATURE_LOGCOLLECT[] sub_feature_logcollectArr = {new SUB_FEATURE_LOGCOLLECT("GET_LOGCOLLECT_STATUS", 0), new SUB_FEATURE_LOGCOLLECT("GET_LOGCOLLECT", 1), new SUB_FEATURE_LOGCOLLECT("GET_LOG_DATA_TYPE", 2), new SUB_FEATURE_LOGCOLLECT("SUB_FEATURE_LOGCOLLECT_LEN", 3)};
            f = sub_feature_logcollectArr;
            g = EnumEntriesKt.a(sub_feature_logcollectArr);
        }

        public static SUB_FEATURE_LOGCOLLECT valueOf(String str) {
            return (SUB_FEATURE_LOGCOLLECT) Enum.valueOf(SUB_FEATURE_LOGCOLLECT.class, str);
        }

        public static SUB_FEATURE_LOGCOLLECT[] values() {
            return (SUB_FEATURE_LOGCOLLECT[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/constant/FeatureUnit$SUB_FEATURE_SOUND;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SUB_FEATURE_SOUND {
        public static final /* synthetic */ SUB_FEATURE_SOUND[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        SUB_FEATURE_SOUND EF5;

        static {
            SUB_FEATURE_SOUND[] sub_feature_soundArr = {new SUB_FEATURE_SOUND("GET_EQ_STATE", 0), new SUB_FEATURE_SOUND("GET_AVAILABLE_EQ_SETS", 1), new SUB_FEATURE_SOUND("GET_EQ_SET", 2), new SUB_FEATURE_SOUND("SET_EQ_SET", 3), new SUB_FEATURE_SOUND("GET_USER_SET_NUMBER_OF_BANDS", 4), new SUB_FEATURE_SOUND("GET_USER_SET_CONFIGURATION", 5), new SUB_FEATURE_SOUND("SET_USER_SET_CONFIGURATION", 6), new SUB_FEATURE_SOUND("EQ_STATE_CHANGED", 7), new SUB_FEATURE_SOUND("EQ_SET_CHANGED", 8), new SUB_FEATURE_SOUND("EQ_USER_BANDS_CHANGED", 9), new SUB_FEATURE_SOUND("GET_SPATIAL_AUDIO_STATE", 10), new SUB_FEATURE_SOUND("SET_SPATIAL_AUDIO_STATE", 11), new SUB_FEATURE_SOUND("GET_HI_RES_MODE", 12), new SUB_FEATURE_SOUND("SET_HI_REA_MODE", 13), new SUB_FEATURE_SOUND("GET_GAME_MODE", 14), new SUB_FEATURE_SOUND("SET_GAME_MODE", 15), new SUB_FEATURE_SOUND("SPATIAL_AUDIO_STATE_CHANGED", 16), new SUB_FEATURE_SOUND("HI_RES_MODE_STATE_CHANGED", 17), new SUB_FEATURE_SOUND("GAME_MODE_STATE_CHANGED", 18), new SUB_FEATURE_SOUND("GET_VOLUME_BOOST_STATE", 19), new SUB_FEATURE_SOUND("SET_VOLUME_BOOST_STATE", 20), new SUB_FEATURE_SOUND("VOLUME_BOOST_STATE_CHANGED", 21), new SUB_FEATURE_SOUND("GET_AUTO_VOLUME_STATE", 22), new SUB_FEATURE_SOUND("SET_AUTO_VOLUME_STATE", 23), new SUB_FEATURE_SOUND("GET_CASE_RECORDING_STATE", 24), new SUB_FEATURE_SOUND("SET_CASE_RECORDING_STATE", 25), new SUB_FEATURE_SOUND("AUTO_VOLUME_STATE_CHANGED", 26), new SUB_FEATURE_SOUND("CASE_RECORDING_STATE_CHANGED", 27), new SUB_FEATURE_SOUND("GET_BASS_ENHANCEMENT_STATE", 28), new SUB_FEATURE_SOUND("SET_BASS_ENHANCEMENT_STATE", 29), new SUB_FEATURE_SOUND("BASS_ENHANCEMENT_STATE_CHANGED_NOTIFICATION", 30), new SUB_FEATURE_SOUND("SUB_FEATURE_SOUND_LEN", 31)};
            f = sub_feature_soundArr;
            g = EnumEntriesKt.a(sub_feature_soundArr);
        }

        public static SUB_FEATURE_SOUND valueOf(String str) {
            return (SUB_FEATURE_SOUND) Enum.valueOf(SUB_FEATURE_SOUND.class, str);
        }

        public static SUB_FEATURE_SOUND[] values() {
            return (SUB_FEATURE_SOUND[]) f.clone();
        }
    }

    public FeatureUnit(long j, int i) {
        this.a = i;
        this.b = j;
    }
}
