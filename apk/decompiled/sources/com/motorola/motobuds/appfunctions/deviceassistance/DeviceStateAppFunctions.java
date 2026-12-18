package com.motorola.motobuds.appfunctions.deviceassistance;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItem;
import com.google.android.appfunctions.schema.devicestate.v1.DeviceStateItemMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.GetDeviceStateMetadata;
import com.google.android.appfunctions.schema.devicestate.v1.GetUncategorizedDeviceState;
import com.google.android.appfunctions.schema.devicestate.v1.LocalizedString;
import com.google.android.appfunctions.schema.devicestate.v1.SetDeviceStateItem;
import com.motorola.motobuds.R;
import com.motorola.motobuds.appfunctions.TwsBudsInterface;
import defpackage.u4;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/appfunctions/deviceassistance/DeviceStateAppFunctions;", "Lcom/google/android/appfunctions/schema/devicestate/v1/GetUncategorizedDeviceState;", "Lcom/google/android/appfunctions/schema/devicestate/v1/GetDeviceStateMetadata;", "Lcom/google/android/appfunctions/schema/devicestate/v1/SetDeviceStateItem;", "Companion", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DeviceStateAppFunctions implements GetUncategorizedDeviceState, GetDeviceStateMetadata, SetDeviceStateItem {
    public static final Map c = MapsKt.g(new Pair("motobuds.eq_preset", Integer.valueOf(R.string.err_not_connected_equalizer)), new Pair("motobuds.volume_boost_enabled", Integer.valueOf(R.string.err_not_connected_volume_boost)), new Pair("motobuds.dual_connection_enabled", Integer.valueOf(R.string.err_not_connected_dual_connection)), new Pair("motobuds.in_ear_detection_enabled", Integer.valueOf(R.string.err_not_connected_in_ear_detection)), new Pair("motobuds.anc_mode", Integer.valueOf(R.string.err_not_connected_noise_control)), new Pair("motobuds.crystal_talk_enabled", Integer.valueOf(R.string.err_not_connected_crystal_talk)));
    public static final Map d = MapsKt.g(new Pair("motobuds.eq_preset", Integer.valueOf(R.string.err_unavailable_equalizer)), new Pair("motobuds.volume_boost_enabled", Integer.valueOf(R.string.err_unavailable_volume_boost)), new Pair("motobuds.dual_connection_enabled", Integer.valueOf(R.string.err_unavailable_dual_connection)), new Pair("motobuds.in_ear_detection_enabled", Integer.valueOf(R.string.err_unavailable_in_ear_detection)), new Pair("motobuds.anc_mode", Integer.valueOf(R.string.err_unavailable_noise_control)), new Pair("motobuds.crystal_talk_enabled", Integer.valueOf(R.string.err_unavailable_crystal_talk)));
    public final Context a;
    public final TwsBudsInterface b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\rR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0004R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#¨\u0006%"}, d2 = {"Lcom/motorola/motobuds/appfunctions/deviceassistance/DeviceStateAppFunctions$Companion;", "", "", "TAG", "Ljava/lang/String;", "KEY_IN_EAR_DETECTION", "KEY_DUAL_CONNECTION", "KEY_CRYSTAL_TALK", "KEY_ANC_MODE", "KEY_EQ_PRESET", "KEY_VOLUME_BOOST", "", "TYPE_IN_EAR_DETECTION", "I", "TYPE_DUAL_CONNECTION_STATE", "TYPE_VOLUME_BOOST", "TYPE_CRYSTAL_TALK", "CONFIG_OFF", "CONFIG_ON", "ANC_MODE_OFF", "ANC_MODE_NOISE_CANCELLATION", "ANC_MODE_TRANSPARENCY", "ANC_TYPE_NONE", "ANC_TYPE_SMART", "ANC_TYPE_AWARE", "ANC_TYPE_QUIET", "EQ_PRESET_OFF", "EQ_PRESET_BRILLIANT_TREBLE", "EQ_PRESET_BASS_BOOST", "EQ_PRESET_VOCAL_BOOST", "EQ_PRESET_FLAT", "DEFAULT_LOCALE", "INTENT_URI_BUDS", "", "NOT_CONNECTED_MESSAGE_MAP", "Ljava/util/Map;", "UNAVAILABLE_MESSAGE_MAP", "appFunction_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DeviceStateAppFunctions(Context context, TwsBudsInterface twsBudsInterface) {
        twsBudsInterface.getClass();
        this.a = context;
        this.b = twsBudsInterface;
    }

    public static final String a(DeviceStateAppFunctions deviceStateAppFunctions) {
        try {
            LocaleList locales = deviceStateAppFunctions.a.getResources().getConfiguration().getLocales();
            locales.getClass();
            String languageTag = !locales.isEmpty() ? locales.get(0).toLanguageTag() : "en-US";
            languageTag.getClass();
            return languageTag;
        } catch (Resources.NotFoundException | NullPointerException unused) {
            return "en-US";
        }
    }

    public static DeviceStateItemMetadata c(DeviceStateAppFunctions deviceStateAppFunctions, String str, String str2, String str3, List list, String str4, boolean z) {
        Integer numValueOf;
        String strI0 = StringsKt.i0("\n            {\n                \"type\": \"Selection\",\n                \"valueType\": \"STRING\",\n                \"values\": " + CollectionsKt.D(list, null, "[", "]", new u4(7), 25) + "\n            }\n        ");
        if (str.equals("motobuds.anc_mode")) {
            numValueOf = Integer.valueOf(R.string.noise_control_name);
        } else {
            numValueOf = str.equals("motobuds.eq_preset") ? Integer.valueOf(R.string.equalizer_name) : null;
        }
        String strE = numValueOf != null ? deviceStateAppFunctions.e(numValueOf.intValue()) : str2;
        if (numValueOf != null) {
            String string = deviceStateAppFunctions.a.getString(numValueOf.intValue());
            if (string != null) {
                str2 = string;
            }
        }
        return new DeviceStateItemMetadata(str, str4, new LocalizedString(strE, str2), "MUST_PROVIDE_UNDO", Boolean.valueOf(z), strI0, str3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    public final DeviceStateItem b(String str, String str2, String str3) {
        Integer numValueOf;
        switch (str) {
            case "motobuds.dual_connection_enabled":
                numValueOf = Integer.valueOf(R.string.dual_connection_name);
                break;
            case "motobuds.volume_boost_enabled":
                numValueOf = Integer.valueOf(R.string.volume_boost_name);
                break;
            case "motobuds.in_ear_detection_enabled":
                numValueOf = Integer.valueOf(R.string.in_ear_detection_name);
                break;
            case "motobuds.crystal_talk_enabled":
                numValueOf = Integer.valueOf(R.string.crystal_talk_name);
                break;
            case "motobuds.eq_preset":
                numValueOf = Integer.valueOf(R.string.equalizer_preset_display_name);
                break;
            case "motobuds.anc_mode":
                numValueOf = Integer.valueOf(R.string.active_noise_cancellation_display_name);
                break;
            default:
                numValueOf = null;
                break;
        }
        String strE = numValueOf != null ? e(numValueOf.intValue()) : str2;
        if (numValueOf != null) {
            String string = this.a.getString(numValueOf.intValue());
            if (string != null) {
                str2 = string;
            }
        }
        return new DeviceStateItem(str, "", new LocalizedString(strE, str2), str3, null, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    public final DeviceStateItemMetadata d(String str, String str2, String str3, String str4, boolean z, String str5) {
        Integer numValueOf;
        String string;
        switch (str) {
            case "motobuds.dual_connection_enabled":
                numValueOf = Integer.valueOf(R.string.dual_connection_name);
                break;
            case "motobuds.volume_boost_enabled":
                numValueOf = Integer.valueOf(R.string.volume_boost_name);
                break;
            case "motobuds.in_ear_detection_enabled":
                numValueOf = Integer.valueOf(R.string.in_ear_detection_name);
                break;
            case "motobuds.crystal_talk_enabled":
                numValueOf = Integer.valueOf(R.string.crystal_talk_name);
                break;
            default:
                numValueOf = null;
                break;
        }
        String strE = numValueOf != null ? e(numValueOf.intValue()) : str2;
        if (numValueOf != null) {
            string = this.a.getString(numValueOf.intValue());
            if (string == null) {
                string = str2;
            }
        } else {
            string = str2;
        }
        return new DeviceStateItemMetadata(str, str4, new LocalizedString(strE, string), str5, Boolean.valueOf(z), "{\n    \"type\": \"Toggle\",\n    \"valueType\": \"BOOLEAN\"\n}", str3);
    }

    public final String e(int i) {
        Context context = this.a;
        try {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.ENGLISH);
            String string = context.createConfigurationContext(configuration).getString(i);
            string.getClass();
            return string;
        } catch (Exception unused) {
            String string2 = context.getString(i);
            string2.getClass();
            return string2;
        }
    }
}
