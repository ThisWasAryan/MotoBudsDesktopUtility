package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import kotlin.Metadata;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.Util;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/client/plugins/logging/LoggerJvmKt$DEFAULT$1", "Lio/ktor/client/plugins/logging/Logger;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LoggerJvmKt$DEFAULT$1 implements Logger {
    public final org.slf4j.Logger a;

    public LoggerJvmKt$DEFAULT$1() {
        Class clsA;
        int i = LoggerFactory.a;
        org.slf4j.Logger loggerB = LoggerFactory.b(HttpClient.class.getName());
        if (LoggerFactory.d && (clsA = Util.a()) != null && !clsA.isAssignableFrom(HttpClient.class)) {
            Reporter.f("Detected logger name mismatch. Given name: \"" + loggerB.getName() + "\"; computed name: \"" + clsA.getName() + "\".");
            Reporter.f("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        this.a = loggerB;
    }
}
