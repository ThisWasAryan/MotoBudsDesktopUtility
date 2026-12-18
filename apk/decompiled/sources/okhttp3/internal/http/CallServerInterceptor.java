package okhttp3.internal.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.UnreadableResponseBody;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ConnectionShutdownException;
import okio.RealBufferedSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class CallServerInterceptor implements Interceptor {
    public static final CallServerInterceptor a = new CallServerInterceptor();

    /* JADX WARN: Code duplicated, block: B:100:0x0198 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a6 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b0 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:122:0x020e A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0216  */
    /* JADX WARN: Code duplicated, block: B:127:0x021e A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0267 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:143:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0170 A[Catch: IOException -> 0x013d, TryCatch #7 {IOException -> 0x013d, blocks: (B:78:0x012e, B:80:0x0137, B:83:0x0140, B:95:0x018c, B:100:0x0198, B:106:0x01a6, B:107:0x01ad, B:109:0x01b0, B:112:0x01bc, B:118:0x01ca, B:120:0x01fd, B:122:0x020e, B:125:0x0218, B:132:0x022d, B:135:0x023a, B:136:0x025e, B:127:0x021e, B:119:0x01e8, B:91:0x0167, B:93:0x0170, B:94:0x0173), top: B:153:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws Throwable {
        Response.Builder builderE;
        IOException iOException;
        Response.Builder builderE2;
        boolean z;
        ?? r15;
        Response responseA;
        int i;
        ResponseBody responseBody;
        boolean z2;
        String str;
        Response responseA2;
        Request request;
        String strB;
        String strB2;
        boolean z3;
        Response.Builder builder;
        Exchange exchange = realInterceptorChain.d;
        exchange.getClass();
        ExchangeCodec exchangeCodec = exchange.d;
        EventListener eventListener = exchange.b;
        RealCall realCall = exchange.a;
        Request request2 = realInterceptorChain.e;
        RequestBody requestBody = request2.d;
        Headers headers = request2.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = false;
        ?? r16 = 1;
        boolean z5 = true;
        boolean z6 = HttpMethod.a(request2.b) && requestBody != null;
        String str2 = "Connection";
        boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(headers.b("Connection"));
        try {
            try {
                eventListener.w(realCall);
                exchangeCodec.b(request2);
                eventListener.v(realCall, request2);
                if (z6) {
                    try {
                        try {
                            if ("100-continue".equalsIgnoreCase(headers.b("Expect"))) {
                                try {
                                    exchangeCodec.f();
                                    builderE = exchange.e(true);
                                    try {
                                        eventListener.B(realCall);
                                        builder = builderE;
                                        z5 = false;
                                    } catch (IOException e) {
                                        e = e;
                                        r16 = "upgrade";
                                        if (e instanceof ConnectionShutdownException) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } catch (IOException e2) {
                                    eventListener.u(realCall, e2);
                                    exchange.f(e2);
                                    throw e2;
                                }
                            } else {
                                z5 = true;
                                builder = null;
                            }
                            if (builder == null) {
                                try {
                                    if (requestBody.c()) {
                                        try {
                                            exchangeCodec.f();
                                            requestBody.e(new RealBufferedSink(exchange.b(request2, true)));
                                        } catch (IOException e3) {
                                            eventListener.u(realCall, e3);
                                            exchange.f(e3);
                                            throw e3;
                                        }
                                    } else {
                                        RealBufferedSink realBufferedSink = new RealBufferedSink(exchange.b(request2, false));
                                        requestBody.e(realBufferedSink);
                                        realBufferedSink.close();
                                    }
                                    str2 = "Connection";
                                    r16 = "upgrade";
                                } catch (IOException e4) {
                                    e = e4;
                                    str2 = "Connection";
                                    r16 = "upgrade";
                                    builderE = builder;
                                    if ((e instanceof ConnectionShutdownException) || !exchange.f) {
                                        throw e;
                                    }
                                    Response.Builder builder2 = builderE;
                                    iOException = e;
                                    builderE2 = builder2;
                                    r15 = r16;
                                    z = z5;
                                    if (builderE2 == null) {
                                        try {
                                            builderE2 = exchange.e(false);
                                            builderE2.getClass();
                                            if (z) {
                                                eventListener.B(realCall);
                                                z = false;
                                            }
                                        } catch (IOException e5) {
                                            if (iOException == null) {
                                                throw e5;
                                            }
                                            ExceptionsKt.a(iOException, e5);
                                            throw iOException;
                                        }
                                    }
                                    builderE2.a = request2;
                                    builderE2.e = exchange.c().k;
                                    builderE2.l = jCurrentTimeMillis;
                                    builderE2.m = System.currentTimeMillis();
                                    responseA = builderE2.a();
                                    i = responseA.i;
                                    while (true) {
                                        responseBody = responseA.l;
                                        if (i != 100) {
                                            break;
                                        }
                                        Response.Builder builderE3 = exchange.e(false);
                                        builderE3.getClass();
                                        if (z) {
                                            eventListener.B(realCall);
                                        }
                                        builderE3.a = request2;
                                        builderE3.e = exchange.c().k;
                                        builderE3.l = jCurrentTimeMillis;
                                        builderE3.m = System.currentTimeMillis();
                                        responseA = builderE3.a();
                                        i = responseA.i;
                                    }
                                    eventListener.A(realCall, responseA);
                                    if (i == 101) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        if (exchange.c().n != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (!z3) {
                                            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                                        }
                                    }
                                    if (z2) {
                                        str = str2;
                                        strB2 = responseA.k.b(str);
                                        if (strB2 == null) {
                                            strB2 = null;
                                        }
                                        if (r15.equalsIgnoreCase(strB2)) {
                                            z4 = true;
                                        }
                                    } else {
                                        str = str2;
                                    }
                                    if (zEqualsIgnoreCase) {
                                        RealResponseBody realResponseBodyD = exchange.d(responseA);
                                        Response.Builder builderA = responseA.a();
                                        builderA.g = realResponseBodyD;
                                        builderA.o = new CallServerInterceptor$intercept$1();
                                        responseA2 = builderA.a();
                                    } else {
                                        RealResponseBody realResponseBodyD2 = exchange.d(responseA);
                                        Response.Builder builderA2 = responseA.a();
                                        builderA2.g = realResponseBodyD2;
                                        builderA2.o = new CallServerInterceptor$intercept$1();
                                        responseA2 = builderA2.a();
                                    }
                                    request = responseA2.f;
                                    request.getClass();
                                    if ("close".equalsIgnoreCase(request.c.b(str))) {
                                        exchangeCodec.getB().e();
                                    } else {
                                        strB = responseA2.k.b(str);
                                        if (strB == null) {
                                            strB = null;
                                        }
                                        if ("close".equalsIgnoreCase(strB)) {
                                            exchangeCodec.getB().e();
                                        }
                                    }
                                    if (i == 204) {
                                        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseA2.l.getH());
                                    }
                                    throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseA2.l.getH());
                                    return responseA2;
                                }
                            } else {
                                str2 = "Connection";
                                r16 = "upgrade";
                                try {
                                    realCall.j(exchange, true, false, false, false, null);
                                    if (!(exchange.c().n != null)) {
                                        exchangeCodec.getB().e();
                                    }
                                } catch (IOException e6) {
                                    e = e6;
                                    builderE = builder;
                                    if (e instanceof ConnectionShutdownException) {
                                        throw e;
                                    }
                                    throw e;
                                }
                            }
                            builderE = builder;
                            r16 = r16;
                            z5 = z5;
                        } catch (IOException e7) {
                            e = e7;
                            builderE = null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        str2 = "Connection";
                        r16 = "upgrade";
                        builderE = null;
                        z5 = true;
                        if (e instanceof ConnectionShutdownException) {
                            throw e;
                        }
                        throw e;
                    }
                } else {
                    str2 = "Connection";
                    r16 = "upgrade";
                    realCall.j(exchange, true, false, false, false, null);
                    builderE = null;
                    z5 = true;
                }
                if (requestBody != null) {
                    try {
                        if (!requestBody.c()) {
                            try {
                                exchangeCodec.a();
                            } catch (IOException e9) {
                                eventListener.u(realCall, e9);
                                exchange.f(e9);
                                throw e9;
                            }
                        }
                        builderE2 = builderE;
                        iOException = null;
                        r15 = r16;
                        z = z5;
                    } catch (IOException e10) {
                        e = e10;
                        if (e instanceof ConnectionShutdownException) {
                            throw e;
                        }
                        throw e;
                    }
                } else {
                    exchangeCodec.a();
                    builderE2 = builderE;
                    iOException = null;
                    r15 = r16;
                    z = z5;
                }
                while (true) {
                    responseBody = responseA.l;
                    if (i != 100 && (102 > i || i >= 200)) {
                        break;
                    }
                    Response.Builder builderE4 = exchange.e(false);
                    builderE4.getClass();
                    if (z) {
                        eventListener.B(realCall);
                    }
                    builderE4.a = request2;
                    builderE4.e = exchange.c().k;
                    builderE4.l = jCurrentTimeMillis;
                    builderE4.m = System.currentTimeMillis();
                    responseA = builderE4.a();
                    i = responseA.i;
                }
            } catch (IOException e11) {
                eventListener.u(realCall, e11);
                exchange.f(e11);
                throw e11;
            }
        } catch (IOException e12) {
            e = e12;
        }
        if (builderE2 == null) {
            builderE2 = exchange.e(false);
            builderE2.getClass();
            if (z) {
                eventListener.B(realCall);
                z = false;
            }
        }
        builderE2.a = request2;
        builderE2.e = exchange.c().k;
        builderE2.l = jCurrentTimeMillis;
        builderE2.m = System.currentTimeMillis();
        responseA = builderE2.a();
        i = responseA.i;
        eventListener.A(realCall, responseA);
        if (i == 101) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (exchange.c().n != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
            }
        }
        if (z2) {
            str = str2;
            strB2 = responseA.k.b(str);
            if (strB2 == null) {
                strB2 = null;
            }
            if (r15.equalsIgnoreCase(strB2)) {
                z4 = true;
            }
        } else {
            str = str2;
        }
        if (zEqualsIgnoreCase || !z4) {
            RealResponseBody realResponseBodyD3 = exchange.d(responseA);
            Response.Builder builderA3 = responseA.a();
            builderA3.g = realResponseBodyD3;
            builderA3.o = new CallServerInterceptor$intercept$1();
            responseA2 = builderA3.a();
        } else {
            Response.Builder builderA4 = responseA.a();
            builderA4.g = new UnreadableResponseBody(responseBody.getG(), responseBody.getH());
            builderA4.h = exchange.g();
            responseA2 = builderA4.a();
        }
        request = responseA2.f;
        request.getClass();
        if ("close".equalsIgnoreCase(request.c.b(str))) {
            exchangeCodec.getB().e();
        } else {
            strB = responseA2.k.b(str);
            if (strB == null) {
                strB = null;
            }
            if ("close".equalsIgnoreCase(strB)) {
                exchangeCodec.getB().e();
            }
        }
        if ((i == 204 && i != 205) || responseA2.l.getH() <= 0) {
            return responseA2;
        }
        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + responseA2.l.getH());
    }
}
