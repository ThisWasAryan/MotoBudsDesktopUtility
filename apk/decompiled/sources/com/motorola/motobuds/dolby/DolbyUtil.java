package com.motorola.motobuds.dolby;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.budslib.kmp.sdk.constant.configs.SpatialAudioConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import java.util.Iterator;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/dolby/DolbyUtil;", "", "Companion", "STATUS", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class DolbyUtil {
    public static final String b;
    public static final List c;
    public DeviceClientImpl a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/motorola/motobuds/dolby/DolbyUtil$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "VERSION_UNKNOWN", "I", "VERSION_NOT_SET", "sVersion", "DOLBY_UI_PACKAGE_NAME", "BOSE_AUDIO_EFFECTS_PACKAGE_NAME", "BO_AUDIO_EFFECTS_PACKAGE_NAME", "DOLBY_DAX_SERVICE_NAME", "ACTION_SHOW_PROFILES_LIST", "EXTRA_ENTRY_POINT", "ENTRY_POINT_CONNECTED_DEVICES", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/dolby/DolbyUtil$STATUS;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class STATUS {
        public static final STATUS f;
        public static final STATUS g;
        public static final STATUS h;
        public static final STATUS i;
        public static final /* synthetic */ STATUS[] j;
        public static final /* synthetic */ EnumEntries k;

        /* JADX INFO: Fake field, exist only in values array */
        STATUS EF0;

        static {
            STATUS status = new STATUS("HEAD_TRACKING_NOT_SUPPORTED", 0);
            STATUS status2 = new STATUS("SPATIAL_AUDIO_NOT_SUPPORTED", 1);
            f = status2;
            STATUS status3 = new STATUS("SPATIAL_AUDIO_SUPPORTED_OFF", 2);
            g = status3;
            STATUS status4 = new STATUS("SPATIAL_AUDIO_ON_HEAD_TRACKING_OFF", 3);
            h = status4;
            STATUS status5 = new STATUS("SPATIAL_AUDIO_ON_HEAD_TRACKING_ON", 4);
            i = status5;
            STATUS[] statusArr = {status, status2, status3, status4, status5};
            j = statusArr;
            k = EnumEntriesKt.a(statusArr);
        }

        public static STATUS valueOf(String str) {
            return (STATUS) Enum.valueOf(STATUS.class, str);
        }

        public static STATUS[] values() {
            return (STATUS[]) j.clone();
        }
    }

    static {
        boolean z = Logger.a;
        b = Logger.Companion.a();
        c = CollectionsKt.H("com.motorola.motoboaudioeffects", "com.motorola.motoaudioeffects", "com.motorola.dolby.dolbyui");
    }

    public static String a(Context context) {
        Object next;
        Iterator it = c.iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            boolean z = false;
            if (str != null && !StringsKt.B(str)) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
                    applicationInfo.getClass();
                    z = applicationInfo.enabled;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            if (z) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    public static Intent b(Context context) {
        Intent intent = new Intent("com.motorola.dolby.dolbyui.SHOW_PROFILES_LIST");
        String strA = a(context);
        if (strA == null) {
            strA = "com.motorola.dolby.dolbyui";
        }
        intent.setPackage(strA);
        intent.setFlags(268435456);
        if (!strA.equals("com.motorola.motoboaudioeffects") && !strA.equals("com.motorola.motoaudioeffects")) {
            return intent;
        }
        intent.putExtra("extra_entry_point", "connected_devices");
        return intent;
    }

    public static boolean c(Context context, Intent intent) {
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        boolean z = packageManager.queryIntentActivities(intent, 65536).size() > 0;
        Log.d(b, "isIntentCallable: " + intent + " = " + z);
        return z;
    }

    public final void d(String str, boolean z, boolean z2) {
        int i;
        str.getClass();
        if (z && z2) {
            i = 2;
        } else {
            i = z ? 1 : 0;
        }
        Log.d(b, "setBudsConfigs: setting spatial audio state=" + i);
        SpatialAudioConfig spatialAudioConfig = new SpatialAudioConfig(i, 1);
        DeviceClientImpl deviceClientImpl = this.a;
        if (deviceClientImpl != null) {
            deviceClientImpl.C(str, spatialAudioConfig);
        } else {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
    }
}
