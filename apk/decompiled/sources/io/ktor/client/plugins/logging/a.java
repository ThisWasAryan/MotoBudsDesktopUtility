package io.ktor.client.plugins.logging;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.NOPLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = LoggerJvmKt.a;
        LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1 = new LoggerJvmKt$DEFAULT$1();
        try {
            Class<?> cls = Class.forName("android.util.Log");
            if (!(LoggerFactory.c().b() instanceof NOPLoggerFactory)) {
                return new MessageLengthLimitingLogger(loggerJvmKt$DEFAULT$1);
            }
            LogcatLogger logcatLogger = new LogcatLogger();
            try {
                cls.getDeclaredMethod("i", String.class, String.class);
            } catch (Throwable unused) {
            }
            return new MessageLengthLimitingLogger(logcatLogger);
        } catch (ClassNotFoundException unused2) {
            return new MessageLengthLimitingLogger(loggerJvmKt$DEFAULT$1);
        }
    }
}
