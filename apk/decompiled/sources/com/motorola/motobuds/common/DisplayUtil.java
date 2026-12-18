package com.motorola.motobuds.common;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/DisplayUtil;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DisplayUtil {
    public static boolean a(Context context) {
        context.getClass();
        Set set = Utils.a;
        if (Utils.v(context)) {
            return false;
        }
        return Utils.z(context);
    }

    public static boolean b(Context context) {
        WindowStateManager.WindowState windowState;
        if (!a(context)) {
            return false;
        }
        try {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        } catch (Throwable unused) {
            windowState = null;
        }
        if (windowState == null || !windowState.o) {
            return context.getResources().getConfiguration().smallestScreenWidthDp >= 550 || context.getResources().getConfiguration().screenWidthDp >= 550;
        }
        return true;
    }

    public static final boolean c(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        return ((configuration.fontScale > 1.0f ? 1 : (configuration.fontScale == 1.0f ? 0 : -1)) > 0) || (configuration.densityDpi > DisplayMetrics.DENSITY_DEVICE_STABLE || configuration.smallestScreenWidthDp < 380 || configuration.screenHeightDp < 380);
    }
}
