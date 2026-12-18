package com.motorola.budslib.kmp;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/BudsLogger;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsLogger {
    public static void a(String str, String str2) {
        str.getClass();
        if (Log.isLoggable(StringsKt.a0(23, str), 3)) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, Exception exc) {
        str.getClass();
        Log.e(str, str2, exc);
    }

    public static void d(String str, String str2) {
        str.getClass();
        Log.i(str, str2);
    }
}
