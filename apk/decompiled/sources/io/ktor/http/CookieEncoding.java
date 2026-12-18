package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/CookieEncoding;", "", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CookieEncoding {
    public static final CookieEncoding f;
    public static final CookieEncoding g;
    public static final /* synthetic */ CookieEncoding[] h;
    public static final /* synthetic */ EnumEntries i;

    static {
        CookieEncoding cookieEncoding = new CookieEncoding("RAW", 0);
        f = cookieEncoding;
        CookieEncoding cookieEncoding2 = new CookieEncoding("DQUOTES", 1);
        CookieEncoding cookieEncoding3 = new CookieEncoding("URI_ENCODING", 2);
        g = cookieEncoding3;
        CookieEncoding[] cookieEncodingArr = {cookieEncoding, cookieEncoding2, cookieEncoding3, new CookieEncoding("BASE64_ENCODING", 3)};
        h = cookieEncodingArr;
        i = EnumEntriesKt.a(cookieEncodingArr);
    }

    public static CookieEncoding valueOf(String str) {
        return (CookieEncoding) Enum.valueOf(CookieEncoding.class, str);
    }

    public static CookieEncoding[] values() {
        return (CookieEncoding[]) h.clone();
    }
}
