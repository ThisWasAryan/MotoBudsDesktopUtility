package com.motorola.motobuds.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.motorola.android.provider.MotorolaSettings;
import defpackage.e3;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/MotoBudsPreferencesManager;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoBudsPreferencesManager {
    public static final String d;
    public final Context a;
    public SharedPreferences b;
    public Map c = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\bY\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0004R\u0014\u0010(\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0004R\u0014\u0010*\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0004R\u0014\u0010,\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0004R\u0014\u0010-\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0004R\u0014\u0010.\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0004R\u0014\u0010/\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0004R\u0014\u00100\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0004R\u0014\u00101\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0004R\u0014\u00102\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0004R\u0014\u00103\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0004R\u0014\u00104\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0004R\u0014\u00105\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0004R\u0014\u00106\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0004R\u0014\u00107\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0004R\u0014\u00108\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0004R\u0014\u00109\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0004R\u0014\u0010:\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0004R\u0014\u0010;\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0004R\u0014\u0010<\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0004R\u0014\u0010=\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010\u0004R\u0014\u0010>\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0004R\u0014\u0010?\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010\u0004R\u0014\u0010@\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0004R\u0014\u0010A\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010\u0004R\u0014\u0010B\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0004R\u0014\u0010C\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010\u0004R\u0014\u0010D\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0004R\u0014\u0010E\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010\u0004R\u0014\u0010F\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0004R\u0014\u0010G\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010\u0004R\u0014\u0010H\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0004R\u0014\u0010I\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010\u0004R\u0014\u0010J\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0004R\u0014\u0010K\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u0010\u0004R\u0014\u0010L\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0004R\u0014\u0010M\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u0010\u0004R\u0014\u0010N\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0004R\u0014\u0010O\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u0010\u0004R\u0014\u0010P\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0004R\u0014\u0010Q\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u0010\u0004R\u0014\u0010R\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0004R\u0014\u0010S\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010\u0004R\u0014\u0010T\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010\u0004R\u0014\u0010U\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010\u0004R\u0014\u0010V\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0004R\u0014\u0010W\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010\u0004R\u0014\u0010X\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bX\u0010\u0004R\u0014\u0010Y\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bY\u0010\u0004R\u0014\u0010Z\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bZ\u0010\u0004¨\u0006["}, d2 = {"Lcom/motorola/motobuds/common/MotoBudsPreferencesManager$Companion;", "", "", "TAG", "Ljava/lang/String;", "SETTINGS_PREF_FILE", "SHOW_LANDING_PAGE", "LAST_USED_BUD_MAC", "LAST_USED_BUD_NAME", "LAST_USED_BUD_MODEL_ID", "APP_ON_FOREGROUND", "MOTO_BUDS_IS_QUANTUM_INSTALLED_AT_LEAST_ONCE", "KEY_QIRA_OOBE_COMPLETED", "KEY_QIRA_OOBE_DISMISSED", "IS_MOTO_AI_SUPPORTED_ON_DEVICE", "IS_MOTO_AI_REGISTERED_ON_DEVICE", "LAST_MOTO_AI_SDK_REGISTER_API_CALL_TIME", "MOTO_AI_CURRENT_SESSION_ID", "LAST_USED_ANC_TYPE", "DEVICE_ADDRESSES_KEY", "OOB_ADDRESSES_KEY", "CDM_DENIED_COUNT", "CTA_DIALOG_AGREED", "ALERT_DIALOG_MUTEX_HI_RES", "ALERT_DIALOG_MUTEX_LOW_LATENCY", "ALERT_DIALOG_MUTEX_LE_AUDIO", "APP_USED", "LAST_CHECK_IN_TIME", "USER_CONSENT_MATRICES", "USER_STATS_GRANTED", "USER_STATS_NOT_GRANTED", "USER_STATS_UNKNOWN", "USER_STATS_TIME", "USER_STATS_COUNT", "LOW_BATTERY_NOTIFICATION_SHOWN", "LOW_BATTERY_TOAST_SHOWN", "KEY_INIT_REVIEW_TIME", "FIRMWARE_UPDATE_COMPLETE", "USER_APP_REVIEW_SHOWN", "USER_APP_REVIEW_SELECTION", "KEY_DISMISS_COUNT", "KEY_LAST_DISMISS_TIME", "TEST_FAIL_FLAG", "CRYSTAL_TALK_TOGGLE_MAP", "APP_VERSION", "NEED_DOLBY_TUNING_STATE_UPDATE", "EQUALIZER_GAINS", "SMART_CONNECT_DOWNLOAD_BANNER", "FIND_MY_DEVICE_STATE_TOGGLE", "OPTIN_DATA_STATE", "USER_EMAIL_DATA", "LAST_SKIP_TIME", "NPS_DIALOG_SHOWN", "NPS_SURVEY_ALLOWED", "APP_LAUNCH_COUNT", "TIME_STAMP", "NPS_SEC_DIALOG_SKIP_TIME", "NPS_SEC_DIALOG_SHOWN", "BUDS_FIRMWARE_DATA_MAP", "LAST_CHECK_IN_TIME_FW_MAP", "ACTIVATION_DATA_STATE", "DATA_COLLECTION_STATE", "TERMS_N_COND_SWITCH_STATE", "PRIVACY_SWITCH_STATE", "HELP_US_SWITCH_STATE", "USER_NOTICE_LAUNCH_STATE", "APP_PERMISSION_LAUNCH_STATE", "NOTIFICATION_PERMISSION_REQUESTED", "NPS_LAUNCH_STATE", "USER_CONSENT_LAUNCH_STATE", "FORCE_INTRO_LAUNCH_STATE", "SHOW_AI_DIALOG", "WELCOME_SCREEN_LAUNCH_STATE", "DEVICE_IS_PAIRED_FROM_IN_APP", "FMD_TOGGLED", "AUDIO_SHARE_TUTORIAL_SHOWN", "AMBIENT_SOUND_ACTIVE_IDS", "AMBIENT_SOUND_MASTER_VOL", "AMBIENT_SOUND_TIMER_DURATION", "BOTH_GESTURES_TOGGLE", "LIVE_TRANSLATION_CARD_DISMISSED", "CDM_PERMISSION_BANNER_DISMISSED", "GESTURE_NOTE_BANNER_DISMISSED", "KEY_IGNORED_VERSION", "KEY_UPDATE_LAST_DISMISSED_TIME", "KEY_UPDATE_DISMISS_COUNT", "KEY_LAST_UPGRADE_CHECK_TIME", "LAST_MY_DEVICES_SYNC_TIME", "PREF_MAX_VOL_PROTECTION", "PREF_BOOST_VOICE_STRONGLY", "PREF_CONVERSATION_AWARENESS", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        d = Logger.Companion.a();
    }

    public MotoBudsPreferencesManager(Context context) {
        this.a = context;
    }

    public final void A(String str) {
        str.getClass();
        Map mapQ = q();
        mapQ.put(str, Boolean.TRUE);
        f().edit().putString("optin_data_state_pref", new Gson().g(mapQ)).apply();
    }

    public final void B(boolean z) {
        e3.x(this, "qira_oobe_setup_completed", z);
    }

    public final void C() {
        e3.x(this, "moto_buds_is_quantum_installed_at_least_once", true);
        try {
            MotorolaSettings.Config.putInt(this.a.getContentResolver(), "moto_buds_is_quantum_installed_at_least_once", 1);
        } catch (Throwable th) {
            Log.e(d, "Error writing setQuantumInstalledAtLeastOnce to MotorolaSettings", th);
        }
    }

    public final void D(boolean z) {
        e3.x(this, "test_fail_flag", z);
    }

    public final void E(String str) {
        f().edit().putString("user_consent_metrics", str).apply();
    }

    public final void F(UpdateType updateType, int i) {
        updateType.getClass();
        f().edit().putInt("dismiss_count_" + updateType.name(), i).apply();
    }

    public final void G(UpdateType updateType, String str) {
        updateType.getClass();
        str.getClass();
        f().edit().putString("ignored_version_" + updateType.name(), str).apply();
    }

    public final boolean a(String str) {
        Boolean bool = (Boolean) this.c.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Map b() {
        Object objC = new Gson().c(f().getString("fmd_toggled", "{}"), new TypeToken(new MotoBudsPreferencesManager$getFmdToggledData$type$1().b));
        objC.getClass();
        return (Map) objC;
    }

    public final String c() {
        return f().getString("last_used_bud_name", "");
    }

    public final String d() {
        String string = f().getString("last_used_bud_mac", null);
        boolean z = Logger.a;
        e3.z("getLastBudsUsedMac: ", string, Logger.Companion.a());
        return string;
    }

    public final long e(UpdateType updateType) {
        return f().getLong("key_last_upgrade_check_time" + updateType.name(), 0L);
    }

    public final SharedPreferences f() {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.f("mSharedPreference");
        throw null;
    }

    public final boolean g(String str) {
        boolean z = f().getBoolean(str, false);
        boolean z2 = Logger.a;
        Log.d(Logger.Companion.a(), "getMutexAlertShown: " + str + " " + z);
        return z;
    }

    public final String h() {
        return f().getString("user_consent_metrics", "user_stats_unknown");
    }

    public final boolean i() {
        return f().getInt("app_version", -1) < 20010128;
    }

    public final boolean j(String str) {
        str.getClass();
        Set<String> stringSet = f().getStringSet("BUDS_MAC_ADDRESSES", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        return stringSet.contains(str);
    }

    public final void k(boolean z) {
        e3.x(this, "is_moto_ai_supported_on_device", z);
    }

    public final boolean l() {
        return f().getBoolean("is_moto_ai_supported_on_device", false);
    }

    public final boolean m(String str) {
        Set<String> stringSet = f().getStringSet("OOB_BUDS_MAC_ADDRESSES", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        return stringSet.contains(str);
    }

    public final boolean n() {
        boolean z;
        boolean z2 = f().getBoolean("moto_buds_is_quantum_installed_at_least_once", false);
        try {
            z = MotorolaSettings.Config.getInt(this.a.getContentResolver(), "moto_buds_is_quantum_installed_at_least_once", 0) == 1;
        } catch (Throwable th) {
            Log.e(d, "Error reading isQuantumInstalledAtLeastOnce from MotorolaSettings", th);
        }
        return z2 || z;
    }

    public final Map o() {
        Object objC = new Gson().c(f().getString("activation_data_state_pref", "{}"), new TypeToken(new MotoBudsPreferencesManager$loadActivationUserDataFromPreferences$type$1().b));
        objC.getClass();
        return (Map) objC;
    }

    public final void p() {
        Object objC = new Gson().c(f().getString("crystal_talk_toggle_map", "{}"), new TypeToken(new MotoBudsPreferencesManager$loadMapFromPreferences$type$1().b));
        objC.getClass();
        this.c = (Map) objC;
    }

    public final Map q() {
        Object objC = new Gson().c(f().getString("optin_data_state_pref", "{}"), new TypeToken(new MotoBudsPreferencesManager$loadNpsUserDataFromPreferences$type$1().b));
        objC.getClass();
        return (Map) objC;
    }

    public final void r(String str) {
        Set<String> stringSet = f().getStringSet("BUDS_MAC_ADDRESSES", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        HashSet hashSet = new HashSet(stringSet);
        hashSet.add(str);
        SharedPreferences.Editor editorEdit = f().edit();
        editorEdit.putStringSet("BUDS_MAC_ADDRESSES", hashSet);
        editorEdit.apply();
    }

    public final void s(String str) {
        str.getClass();
        Set<String> stringSet = f().getStringSet("OOB_BUDS_MAC_ADDRESSES", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        HashSet hashSet = new HashSet(stringSet);
        hashSet.add(str);
        SharedPreferences.Editor editorEdit = f().edit();
        editorEdit.putStringSet("OOB_BUDS_MAC_ADDRESSES", hashSet);
        editorEdit.apply();
    }

    public final void t(int i) {
        f().edit().putInt("ambient_sound_timer_duration", i).apply();
    }

    public final void u(String str, boolean z) {
        this.c.put(str, Boolean.valueOf(z));
        f().edit().putString("crystal_talk_toggle_map", new Gson().g(this.c)).apply();
    }

    public final void v(UpdateType updateType, long j) {
        updateType.getClass();
        f().edit().putLong("dismissed_time_" + updateType.name(), j).apply();
    }

    public final void w(String str) {
        str.getClass();
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "setLastUsedBudMac: ".concat(str));
        f().edit().putString("last_used_bud_mac", str).apply();
    }

    public final void x(String str) {
        Set<String> stringSet = f().getStringSet("live_translation_card_dismissed", null);
        if (stringSet == null) {
            stringSet = EmptySet.f;
        }
        HashSet hashSet = new HashSet(stringSet);
        hashSet.add(str);
        SharedPreferences.Editor editorEdit = f().edit();
        editorEdit.putStringSet("live_translation_card_dismissed", hashSet);
        editorEdit.apply();
    }

    public final void y(String str) {
        e3.x(this, str, true);
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "setMutexAlertShown: " + str + " true");
    }

    public final void z(boolean z) {
        e3.x(this, "nps_survey_allowed", z);
    }
}
