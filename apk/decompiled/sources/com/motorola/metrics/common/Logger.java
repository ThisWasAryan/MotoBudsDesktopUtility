package com.motorola.metrics.common;

import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/metrics/common/Logger;", "", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Logger {
    public static final boolean a;
    public static final Pattern b;

    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    static {
        boolean z;
        boolean z2;
        if (Intrinsics.a(Build.TYPE, "user")) {
            try {
                Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
                method.getClass();
                Object objInvoke = method.invoke(null, "log.tag.MMDebug", "false");
                objInvoke.getClass();
                z2 = Boolean.parseBoolean((String) objInvoke);
            } catch (Exception unused) {
                Log.e(a(), "Error Reading System Property");
                z2 = false;
            }
            z = z2;
        }
        a = z;
        b = Pattern.compile("(\\$\\d+)+$");
    }

    public static String a() {
        String className = Thread.currentThread().getStackTrace()[3].getClassName();
        Matcher matcher = b.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll("");
        }
        className.getClass();
        return "[MM]".concat(className.substring(StringsKt.D(className, '.', 0, 6) + 1));
    }
}
