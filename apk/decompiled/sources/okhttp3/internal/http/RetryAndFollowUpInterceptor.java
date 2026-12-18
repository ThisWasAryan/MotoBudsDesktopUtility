package okhttp3.internal.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.UnreadableResponseBodyKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.FastFallbackExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RealRoutePlanner;
import okhttp3.internal.connection.RoutePlanner;
import okhttp3.internal.connection.SequentialExchangeFinder;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.tls.OkHostnameVerifier;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor;", "Lokhttp3/Interceptor;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public final OkHttpClient a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor$Companion;", "", "", "MAX_FOLLOW_UPS", "I", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        this.a = okHttpClient;
    }

    public static int d(Response response, int i) {
        String strB = response.k.b("Retry-After");
        if (strB == null) {
            strB = null;
        }
        if (strB == null) {
            return i;
        }
        if (!new Regex("\\d+").f(strB)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws Throwable {
        List list;
        int i;
        boolean z;
        Response responseA;
        boolean z2;
        SSLSocketFactory sSLSocketFactory;
        OkHostnameVerifier okHostnameVerifier;
        CertificatePinner certificatePinner;
        Request request = realInterceptorChain.e;
        RealCall realCall = realInterceptorChain.a;
        List listO = EmptyList.f;
        boolean z3 = false;
        boolean z4 = true;
        Request requestB = request;
        int i2 = 0;
        boolean z5 = true;
        Response response = null;
        while (true) {
            requestB.getClass();
            if (realCall.q != null) {
                j.m("Check failed.");
                return null;
            }
            synchronized (realCall) {
                if (realCall.s) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                }
                if (realCall.r || realCall.u || realCall.t) {
                    throw new IllegalStateException("Check failed.");
                }
            }
            if (z5) {
                List list2 = listO;
                OkHttpClient okHttpClient = realCall.f;
                TaskRunner taskRunner = okHttpClient.B;
                RealConnectionPool realConnectionPool = realCall.i;
                int i3 = okHttpClient.w;
                int i4 = okHttpClient.x;
                i = realInterceptorChain.f;
                int i5 = realInterceptorChain.g;
                boolean z6 = okHttpClient.e;
                boolean z7 = okHttpClient.f;
                HttpUrl httpUrl = requestB.a;
                httpUrl.getClass();
                if (Intrinsics.a(httpUrl.a, "https")) {
                    SSLSocketFactory sSLSocketFactory2 = okHttpClient.o;
                    if (sSLSocketFactory2 == null) {
                        j.m("CLEARTEXT-only client");
                        return null;
                    }
                    OkHostnameVerifier okHostnameVerifier2 = okHttpClient.s;
                    certificatePinner = okHttpClient.t;
                    okHostnameVerifier = okHostnameVerifier2;
                    sSLSocketFactory = sSLSocketFactory2;
                } else {
                    sSLSocketFactory = null;
                    okHostnameVerifier = null;
                    certificatePinner = null;
                }
                list = list2;
                RealRoutePlanner realRoutePlanner = new RealRoutePlanner(taskRunner, realConnectionPool, i3, i4, i, i5, z6, z7, new Address(httpUrl.d, httpUrl.e, okHttpClient.k, okHttpClient.n, sSLSocketFactory, okHostnameVerifier, certificatePinner, okHttpClient.m, okHttpClient.r, okHttpClient.q, okHttpClient.l), realCall.f.A, realCall, requestB);
                OkHttpClient okHttpClient2 = realCall.f;
                realCall.n = okHttpClient2.f ? new FastFallbackExchangeFinder(realRoutePlanner, okHttpClient2.B) : new SequentialExchangeFinder(realRoutePlanner);
            } else {
                list = listO;
            }
            try {
                if (realCall.w) {
                    throw new IOException("Canceled");
                }
                try {
                    Response.Builder builderA = realInterceptorChain.b(requestB).a();
                    builderA.a = requestB;
                    if (response != null) {
                        try {
                            responseA = UnreadableResponseBodyKt.a(response);
                        } catch (Throwable th) {
                            th = th;
                            z = 1;
                        }
                    } else {
                        responseA = null;
                    }
                    builderA.k = responseA;
                    Response responseA2 = builderA.a();
                    Exchange exchange = realCall.q;
                    requestB = b(responseA2, exchange);
                    if (requestB == null) {
                        if (exchange != null && exchange.e) {
                            if (realCall.p) {
                                throw new IllegalStateException("Check failed.");
                            }
                            realCall.p = true;
                            realCall.k.j();
                        }
                        try {
                            realCall.j.p(realCall, responseA2);
                            realCall.h(false);
                            return responseA2;
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                        i = 1;
                        try {
                            RequestBody requestBody = requestB.d;
                            if (requestBody == null || !requestBody.d()) {
                                _UtilCommonKt.b(responseA2.l);
                                int i6 = i2 + 1;
                                EventListener eventListener = realCall.j;
                                if (i6 > 20) {
                                    eventListener.p(realCall, responseA2);
                                    throw new ProtocolException("Too many follow-up requests: " + i6);
                                }
                                eventListener.p(realCall, responseA2);
                                realCall.h(true);
                                response = responseA2;
                                i2 = i6;
                                z3 = false;
                                z5 = true;
                                z4 = true;
                                listO = list;
                            } else {
                                try {
                                    realCall.j.p(realCall, responseA2);
                                    realCall.h(false);
                                    return responseA2;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            z = i;
                        }
                    }
                    z = z2;
                } catch (IOException e) {
                    i = 1;
                    boolean zC = c(e, realCall, requestB);
                    realCall.j.C(realCall, e);
                    if (!zC) {
                        byte[] bArr = _UtilCommonKt.a;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ExceptionsKt.a(e, (Exception) it.next());
                        }
                        throw e;
                    }
                    listO = CollectionsKt.O(e, list);
                    realCall.h(true);
                    z5 = false;
                    z3 = false;
                    z4 = true;
                }
                realCall.h(z);
                throw th;
            } catch (Throwable th5) {
                th = th5;
                i = 1;
            }
            z = i;
            realCall.h(z);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0146  */
    /* JADX WARN: Code duplicated, block: B:113:0x014d  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:99:0x0127  */
    public final Request b(Response response, Exchange exchange) throws ProtocolException {
        OkHttpClient okHttpClient;
        String strB;
        Request request;
        HttpUrl.Builder builder;
        HttpUrl httpUrlA;
        Request.Builder builderA;
        boolean z;
        RequestBody requestBody;
        Response response2;
        Route route = exchange != null ? exchange.c().h : null;
        int i = response.i;
        Request request2 = response.f;
        String str = request2.b;
        if (i == 307 || i == 308) {
            okHttpClient = this.a;
            if (okHttpClient.h) {
                strB = response.k.b("Location");
                if (strB == null) {
                    strB = null;
                }
                request = response.f;
                if (strB != null) {
                    HttpUrl httpUrl = request.a;
                    httpUrl.getClass();
                    try {
                        builder = new HttpUrl.Builder();
                        builder.b(httpUrl, strB);
                    } catch (IllegalArgumentException unused) {
                        builder = null;
                    }
                    if (builder != null) {
                        httpUrlA = builder.a();
                    } else {
                        httpUrlA = null;
                    }
                    if (httpUrlA != null && (Intrinsics.a(httpUrlA.a, request.a.a) || okHttpClient.i)) {
                        builderA = request.a();
                        if (HttpMethod.a(str)) {
                            int i2 = response.i;
                            z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                            if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                                builderA.b(str, z ? request.d : null);
                            } else {
                                builderA.b("GET", null);
                            }
                            if (!z) {
                                builderA.c.b("Transfer-Encoding");
                                builderA.c.b("Content-Length");
                                builderA.c.b("Content-Type");
                            }
                        }
                        if (!_UtilJvmKt.a(request.a, httpUrlA)) {
                            builderA.c.b("Authorization");
                        }
                        builderA.a = httpUrlA;
                        return new Request(builderA);
                    }
                }
            }
        } else {
            if (i == 401) {
                this.a.g.getClass();
                return null;
            }
            if (i == 421) {
                RequestBody requestBody2 = request2.d;
                if ((requestBody2 == null || !requestBody2.d()) && exchange != null && !Intrinsics.a(exchange.c.b().getI().h.d, exchange.d.getB().getO().a.h.d)) {
                    RealConnection realConnectionC = exchange.c();
                    synchronized (realConnectionC) {
                        realConnectionC.p = true;
                    }
                    return response.f;
                }
            } else if (i == 503) {
                Response response3 = response.p;
                if ((response3 == null || response3.i != 503) && d(response, Integer.MAX_VALUE) == 0) {
                    return response.f;
                }
            } else {
                if (i == 407) {
                    route.getClass();
                    if (route.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    this.a.m.getClass();
                    return null;
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            okHttpClient = this.a;
                            if (okHttpClient.h) {
                                strB = response.k.b("Location");
                                if (strB == null) {
                                    strB = null;
                                }
                                request = response.f;
                                if (strB != null) {
                                    HttpUrl httpUrl2 = request.a;
                                    httpUrl2.getClass();
                                    builder = new HttpUrl.Builder();
                                    builder.b(httpUrl2, strB);
                                    if (builder != null) {
                                        httpUrlA = builder.a();
                                    } else {
                                        httpUrlA = null;
                                    }
                                    if (httpUrlA != null) {
                                        builderA = request.a();
                                        if (HttpMethod.a(str)) {
                                            int i3 = response.i;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                builderA.b(str, z ? request.d : null);
                                            } else {
                                                builderA.b(str, z ? request.d : null);
                                            }
                                            if (!z) {
                                                builderA.c.b("Transfer-Encoding");
                                                builderA.c.b("Content-Length");
                                                builderA.c.b("Content-Type");
                                            }
                                        }
                                        if (!_UtilJvmKt.a(request.a, httpUrlA)) {
                                            builderA.c.b("Authorization");
                                        }
                                        builderA.a = httpUrlA;
                                        return new Request(builderA);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (this.a.e && (((requestBody = request2.d) == null || !requestBody.d()) && (((response2 = response.p) == null || response2.i != 408) && d(response, 0) <= 0))) {
                    return response.f;
                }
            }
        }
        return null;
    }

    public final boolean c(IOException iOException, RealCall realCall, Request request) {
        RequestBody requestBody;
        boolean z = iOException instanceof ConnectionShutdownException;
        if (!this.a.e) {
            return false;
        }
        if ((!z && (((requestBody = request.d) != null && requestBody.d()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        Exchange exchange = realCall.x;
        if (exchange == null || !exchange.f) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.n;
        exchangeFinder.getClass();
        RoutePlanner routePlannerB = exchangeFinder.b();
        Exchange exchange2 = realCall.x;
        return routePlannerB.a(exchange2 != null ? exchange2.c() : null);
    }
}
