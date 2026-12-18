package com.motorola.otalib.platform;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/platform/OTALogger;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OTALogger {
    public static void a(String str, String str2) {
        Object failure;
        str.getClass();
        String strE = e(str);
        try {
            failure = Integer.valueOf(Log.d(strE, str2));
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        c(strE, "D", str2, thA);
    }

    public static void b(String str, String str2) {
        Object failure;
        str.getClass();
        String strE = e(str);
        try {
            failure = Integer.valueOf(Log.e(strE, str2));
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        c(strE, "E", str2, thA);
    }

    public static void c(String str, String str2, String str3, Throwable th) {
        try {
            Log.e(str, "[" + str2 + "] logging fallback due to logger failure: " + str3, th);
        } catch (Throwable th2) {
            new Result.Failure(th2);
        }
    }

    public static void d(String str, String str2) {
        Object failure;
        str.getClass();
        String strE = e(str);
        try {
            failure = Integer.valueOf(Log.i(strE, str2));
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        c(strE, "I", str2, thA);
    }

    public static String e(String str) {
        Context context = PlatformActualsKt.a;
        String packageName = context != null ? context.getPackageName() : null;
        return (packageName == null || StringsKt.B(packageName) || StringsKt.m(str, "+", false)) ? str : e3.l(str, "+", packageName);
    }

    public static void f(String str, String str2) {
        Object failure;
        Object failure2;
        str.getClass();
        String strE = e(str);
        try {
            strE.getClass();
            try {
                failure2 = Boolean.valueOf(Log.isLoggable(e(strE), 2));
            } catch (Throwable th) {
                failure2 = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure2);
            if (thA != null) {
                c(strE, "VERBOSE_CHECK", "Log.isLoggable failed", thA);
                failure2 = Boolean.FALSE;
            }
            if (((Boolean) failure2).booleanValue()) {
                Log.v(strE, str2);
            }
            failure = Unit.a;
        } catch (Throwable th2) {
            failure = new Result.Failure(th2);
        }
        Throwable thA2 = Result.a(failure);
        if (thA2 == null) {
            return;
        }
        c(strE, "V", str2, thA2);
    }

    public static void g(String str, String str2) {
        Object failure;
        str.getClass();
        String strE = e(str);
        try {
            failure = Integer.valueOf(Log.w(strE, str2));
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        c(strE, "W", str2, thA);
    }
}
