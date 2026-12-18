package okhttp3.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okhttp"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class UnreadableResponseBodyKt {
    public static final Response a(Response response) {
        response.getClass();
        Response.Builder builderA = response.a();
        ResponseBody responseBody = response.l;
        builderA.g = new UnreadableResponseBody(responseBody.getG(), responseBody.getH());
        return builderA.a();
    }
}
