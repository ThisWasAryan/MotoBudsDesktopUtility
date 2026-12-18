package com.motorola.otalib.cdsservice.utils;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.PlatformActualsKt;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/otalib/cdsservice/utils/OTALogger;", "", "LogWriter", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class OTALogger {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/cdsservice/utils/OTALogger$LogWriter;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public interface LogWriter {
    }

    public static void a(String str, String str2) {
        com.motorola.otalib.platform.OTALogger.d(b(str), str2);
    }

    public static String b(String str) {
        Context context = PlatformActualsKt.a;
        String packageName = context != null ? context.getPackageName() : null;
        return (packageName == null || StringsKt.B(packageName) || StringsKt.m(str, "+", false)) ? str : e3.l(str, "+", packageName);
    }
}
