package com.lenovo.quantum.sdk.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0086\bø\u0001\u0000\u001a$\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0086\bø\u0001\u0000\u001a$\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0086\bø\u0001\u0000\u001a$\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0086\bø\u0001\u0000\u001a2\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u0086\bø\u0001\u0000\u001a$\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"logD", "", "tag", "", "desc", "Lkotlin/Function0;", "logI", "logW", "logE", "throwable", "", "logV", "sdk_release"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class LoggerKt {
    public static final void logD(@NotNull String str, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger logger = Logger.INSTANCE;
        if (logger.getDEBUG()) {
            logger.d(str, (String) function0.invoke());
        }
    }

    public static /* synthetic */ void logD$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        str.getClass();
        function0.getClass();
        Logger logger = Logger.INSTANCE;
        if (logger.getDEBUG()) {
            logger.d(str, (String) function0.invoke());
        }
    }

    public static final void logE(@NotNull String str, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.e(str, (String) function0.invoke());
    }

    public static /* synthetic */ void logE$default(String str, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.lenovo.quantum.sdk.logging.LoggerKt.logE.1
                @Override // kotlin.jvm.functions.Function0
                public final Void invoke() {
                    return null;
                }
            };
        }
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.e(str, (String) function0.invoke(), th);
    }

    public static final void logI(@NotNull String str, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.i(str, (String) function0.invoke());
    }

    public static /* synthetic */ void logI$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.i(str, (String) function0.invoke());
    }

    public static final void logV(@NotNull String str, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger logger = Logger.INSTANCE;
        if (logger.getVERBOSE()) {
            logger.v(str, (String) function0.invoke());
        }
    }

    public static /* synthetic */ void logV$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        str.getClass();
        function0.getClass();
        Logger logger = Logger.INSTANCE;
        if (logger.getVERBOSE()) {
            logger.v(str, (String) function0.invoke());
        }
    }

    public static final void logW(@NotNull String str, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.w(str, (String) function0.invoke());
    }

    public static /* synthetic */ void logW$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.w(str, (String) function0.invoke());
    }

    public static final void logE(@NotNull String str, @Nullable Throwable th, @NotNull Function0<String> function0) {
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.e(str, (String) function0.invoke(), th);
    }

    public static /* synthetic */ void logE$default(String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Logger.INSTANCE.getTag();
        }
        str.getClass();
        function0.getClass();
        Logger.INSTANCE.e(str, (String) function0.invoke());
    }
}
