package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/ConnectInterceptor;", "Lokhttp3/Interceptor;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class ConnectInterceptor implements Interceptor {
    public static final ConnectInterceptor a = new ConnectInterceptor();

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws IOException {
        ExchangeCodec http1ExchangeCodec;
        RealCall realCall = realInterceptorChain.a;
        synchronized (realCall) {
            if (!realCall.v) {
                throw new IllegalStateException("released");
            }
            if (realCall.s || realCall.r || realCall.u || realCall.t) {
                throw new IllegalStateException("Check failed.");
            }
        }
        ExchangeFinder exchangeFinder = realCall.n;
        exchangeFinder.getClass();
        RealConnection realConnectionA = exchangeFinder.a();
        OkHttpClient okHttpClient = realCall.f;
        realConnectionA.getClass();
        okHttpClient.getClass();
        int i = realInterceptorChain.g;
        BufferedSocket bufferedSocket = realConnectionA.m;
        Http2Connection http2Connection = realConnectionA.n;
        if (http2Connection != null) {
            http1ExchangeCodec = new Http2ExchangeCodec(okHttpClient, realConnectionA, realInterceptorChain, http2Connection);
        } else {
            realConnectionA.j.setSoTimeout(i);
            Timeout g = bufferedSocket.b().getG();
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            g.g(j, timeUnit);
            bufferedSocket.a().getG().g(realInterceptorChain.h, timeUnit);
            http1ExchangeCodec = new Http1ExchangeCodec(okHttpClient, realConnectionA, bufferedSocket);
        }
        Exchange exchange = new Exchange(realCall, realCall.j, exchangeFinder, http1ExchangeCodec);
        realCall.q = exchange;
        realCall.x = exchange;
        synchronized (realCall) {
            realCall.r = true;
            realCall.s = true;
        }
        if (!realCall.w) {
            return RealInterceptorChain.a(realInterceptorChain, 0, exchange, null, 61).b(realInterceptorChain.e);
        }
        y5.j("Canceled");
        return null;
    }
}
