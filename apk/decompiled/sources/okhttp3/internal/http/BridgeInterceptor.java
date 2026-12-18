package okhttp3.internal.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilJvmKt;
import okio.GzipSource;
import okio.RealBufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http/BridgeInterceptor;", "Lokhttp3/Interceptor;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BridgeInterceptor implements Interceptor {
    public final CookieJar a;

    public BridgeInterceptor(CookieJar cookieJar) {
        cookieJar.getClass();
        this.a = cookieJar;
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) {
        ResponseBody responseBody;
        Request request = realInterceptorChain.e;
        Request.Builder builderA = request.a();
        HttpUrl httpUrl = request.a;
        Headers headers = request.c;
        RequestBody requestBody = request.d;
        if (requestBody != null) {
            MediaType b = requestBody.getB();
            if (b != null) {
                builderA.a("Content-Type", b.a);
            }
            long jA = requestBody.a();
            if (jA != -1) {
                builderA.a("Content-Length", String.valueOf(jA));
                builderA.c.b("Transfer-Encoding");
            } else {
                builderA.a("Transfer-Encoding", "chunked");
                builderA.c.b("Content-Length");
            }
        }
        boolean z = false;
        if (headers.b("Host") == null) {
            builderA.a("Host", _UtilJvmKt.i(httpUrl, false));
        }
        if (headers.b("Connection") == null) {
            builderA.a("Connection", "Keep-Alive");
        }
        if (headers.b("Accept-Encoding") == null && headers.b("Range") == null) {
            builderA.a("Accept-Encoding", "gzip");
            z = true;
        }
        CookieJar cookieJar = this.a;
        cookieJar.b(httpUrl);
        if (headers.b("User-Agent") == null) {
            builderA.a("User-Agent", "okhttp/5.3.2");
        }
        Request request2 = new Request(builderA);
        Response responseB = realInterceptorChain.b(request2);
        Headers headers2 = responseB.k;
        HttpHeaders.d(cookieJar, request2.a, headers2);
        Response.Builder builderA2 = responseB.a();
        builderA2.a = request2;
        if (z) {
            String strB = headers2.b("Content-Encoding");
            if (strB == null) {
                strB = null;
            }
            if ("gzip".equalsIgnoreCase(strB) && HttpHeaders.a(responseB) && (responseBody = responseB.l) != null) {
                GzipSource gzipSource = new GzipSource(responseBody.I1());
                Headers.Builder builderE = headers2.e();
                builderE.b("Content-Encoding");
                builderE.b("Content-Length");
                builderA2.f = builderE.a().e();
                String strB2 = headers2.b("Content-Type");
                builderA2.g = new RealResponseBody(strB2 != null ? strB2 : null, -1L, new RealBufferedSource(gzipSource));
            }
        }
        return builderA2.a();
    }
}
