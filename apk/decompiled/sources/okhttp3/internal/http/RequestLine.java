package okhttp3.internal.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http/RequestLine;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class RequestLine {
    public static String a(HttpUrl httpUrl) {
        httpUrl.getClass();
        String strB = httpUrl.b();
        String strD = httpUrl.d();
        if (strD == null) {
            return strB;
        }
        return strB + '?' + strD;
    }
}
