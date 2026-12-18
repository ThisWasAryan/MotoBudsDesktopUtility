package com.motorola.buds.core.utils;

import android.app.UiModeManager;
import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DeviceTypeUtilKt {
    public static final int a() {
        try {
            Context contextA = PlatformContextHolder.a();
            Object systemService = contextA.getSystemService("uimode");
            systemService.getClass();
            if (((UiModeManager) systemService).getCurrentModeType() == 4) {
                return 2;
            }
            return (contextA.getResources().getConfiguration().screenLayout & 15) >= 3 ? 1 : 0;
        } catch (Exception unused) {
            return -1;
        }
    }
}
