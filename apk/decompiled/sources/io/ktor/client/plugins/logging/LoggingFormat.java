package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/LoggingFormat;", "", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LoggingFormat {
    public static final LoggingFormat f;
    public static final LoggingFormat g;
    public static final /* synthetic */ LoggingFormat[] h;
    public static final /* synthetic */ EnumEntries i;

    static {
        LoggingFormat loggingFormat = new LoggingFormat("Default", 0);
        f = loggingFormat;
        LoggingFormat loggingFormat2 = new LoggingFormat("OkHttp", 1);
        g = loggingFormat2;
        LoggingFormat[] loggingFormatArr = {loggingFormat, loggingFormat2};
        h = loggingFormatArr;
        i = EnumEntriesKt.a(loggingFormatArr);
    }

    public static LoggingFormat valueOf(String str) {
        return (LoggingFormat) Enum.valueOf(LoggingFormat.class, str);
    }

    public static LoggingFormat[] values() {
        return (LoggingFormat[]) h.clone();
    }
}
