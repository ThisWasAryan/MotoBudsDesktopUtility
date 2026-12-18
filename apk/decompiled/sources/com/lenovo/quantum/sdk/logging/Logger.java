package com.lenovo.quantum.sdk.logging;

import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\tJ)\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\r\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/lenovo/quantum/sdk/logging/Logger;", "", "", "getTag", "()Ljava/lang/String;", "tag", "message", "", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "v", "i", "w", "e", "", "throwable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "a", "Z", "getDEBUG", "()Z", "DEBUG", "VERBOSE", "getVERBOSE", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class Logger {

    @NotNull
    public static final Logger INSTANCE = new Logger();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final boolean DEBUG;
    public static final Pattern b;

    static {
        String str = Build.TAGS;
        str.getClass();
        boolean z = false;
        if (StringsKt.m(str, "release-keys", false) && !StringsKt.m(str, "intcfg", false) && !StringsKt.m(str, "bldfcfg", false)) {
            z = true;
        }
        DEBUG = !z;
        b = Pattern.compile("(\\$\\d+)+$");
    }

    public final void d(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
        if (DEBUG) {
            Log.d(tag, message);
        }
    }

    public final void e(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
        Log.e(tag, message);
    }

    public final boolean getDEBUG() {
        return DEBUG;
    }

    @NotNull
    public final String getTag() {
        if (!DEBUG) {
            return "QuantumCore";
        }
        String className = Thread.currentThread().getStackTrace()[3].getClassName();
        Matcher matcher = b.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll("");
        }
        className.getClass();
        return "QC.".concat(className.substring(StringsKt.D(className, '.', 0, 6) + 1));
    }

    public final boolean getVERBOSE() {
        return false;
    }

    public final void i(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
        Log.i(tag, message);
    }

    public final void v(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
    }

    public final void w(@NotNull String tag, @NotNull String message) {
        tag.getClass();
        message.getClass();
        Log.w(tag, message);
    }

    public final void e(@NotNull String tag, @Nullable String message, @Nullable Throwable throwable) {
        tag.getClass();
        Log.e(tag, message, throwable);
    }
}
