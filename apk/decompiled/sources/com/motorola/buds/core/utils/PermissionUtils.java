package com.motorola.buds.core.utils;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/utils/PermissionUtils;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class PermissionUtils {
    public static final String[] b = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
    public static final String[] c = {"android.permission.POST_NOTIFICATIONS"};
    public static final String[] d = {"com.motorola.motoaudio.permission.ACCESS_AUDIO_SETTINGS", "com.dolby.permission.DOLBY_UPDATE_BROADCAST"};
    public static final String[] e = {"com.motorola.motoaudio.permission.ACCESS_AUDIO_SETTINGS", "android.permission.MODIFY_AUDIO_SETTINGS"};
    public final Context a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/utils/PermissionUtils$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public PermissionUtils(Context context) {
        this.a = context;
    }

    public final boolean a(String[] strArr) {
        Context context = this.a;
        if (context == null) {
            Log.w("PermissionUtils", "Cannot check permissions: Context is null");
            return false;
        }
        for (String str : strArr) {
            if (ContextCompat.a(context, str) != 0) {
                Log.i("PermissionUtils", "Permission Denied for ".concat(str));
                return false;
            }
            Log.i("PermissionUtils", "Permission Granted for ".concat(str));
        }
        return true;
    }
}
