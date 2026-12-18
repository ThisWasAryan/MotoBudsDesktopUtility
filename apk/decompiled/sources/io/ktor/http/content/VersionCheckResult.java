package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HttpStatusCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/VersionCheckResult;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class VersionCheckResult {
    public static final VersionCheckResult f;
    public static final VersionCheckResult g;
    public static final /* synthetic */ VersionCheckResult[] h;
    public static final /* synthetic */ EnumEntries i;

    static {
        HttpStatusCode httpStatusCode = HttpStatusCode.h;
        VersionCheckResult versionCheckResult = new VersionCheckResult("OK", 0);
        f = versionCheckResult;
        VersionCheckResult versionCheckResult2 = new VersionCheckResult("NOT_MODIFIED", 1);
        g = versionCheckResult2;
        VersionCheckResult[] versionCheckResultArr = {versionCheckResult, versionCheckResult2, new VersionCheckResult("PRECONDITION_FAILED", 2)};
        h = versionCheckResultArr;
        i = EnumEntriesKt.a(versionCheckResultArr);
    }

    public static VersionCheckResult valueOf(String str) {
        return (VersionCheckResult) Enum.valueOf(VersionCheckResult.class, str);
    }

    public static VersionCheckResult[] values() {
        return (VersionCheckResult[]) h.clone();
    }
}
