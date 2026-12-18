package com.motorola.buds.core.metrics;

import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.utils.PlatformContextHolder;
import com.motorola.buds.core.utils.TimeUtilsKt;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.metrics.MetricsApi;
import defpackage.l;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/metrics/MetricsPlatformProxy;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsPlatformProxy {
    public String a;
    public String b;

    public static String a() {
        String str;
        String str2;
        try {
            PackageInfo packageInfo = PlatformContextHolder.a().getPackageManager().getPackageInfo(PlatformContextHolder.a().getPackageName(), 0);
            String str3 = packageInfo.versionName;
            if (str3 == null || (str = (String) CollectionsKt.w(StringsKt.O(str3, new char[]{'-'}))) == null) {
                str = "1.0.0";
            }
            BudsLogger.a("MetricsPlatformProxy", "App version: ".concat(str));
            String str4 = packageInfo.versionName;
            return (str4 == null || (str2 = (String) CollectionsKt.w(StringsKt.O(str4, new char[]{'-'}))) == null) ? "1.0.0" : str2;
        } catch (Exception unused) {
        }
    }

    public static boolean b(Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jA = TimeUtilsKt.a();
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            boolean z2 = z;
            while (it.hasNext()) {
                try {
                    MetricsApi.INSTANCE.getInstance().insertMetric(PlatformContextHolder.a(), str, new JSONObject((String) it.next()), jCurrentTimeMillis, jA, "4.0");
                } catch (Exception e) {
                    Log.e("MetricsPlatformProxy", l.l("Failed to insert metric for tag ", str, ": ", e.getMessage()), null);
                    z2 = false;
                }
            }
            z = z2;
        }
        return z;
    }
}
