package okhttp3;

import android.net.http.X509TrustManagerExtensions;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import defpackage.yb;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.ProxySelector;
import java.net.SocketTimeoutException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.BufferedSocketKt$asBufferedSocket$1;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.RealWebSocket.WriterTask;
import okhttp3.internal.ws.WebSocketWriter;
import okio.ByteString;
import okio.Sink;
import okio.Socket;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/OkHttpClient;", "Lokhttp3/Call$Factory;", "Lokhttp3/WebSocket$Factory;", "Builder", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class OkHttpClient implements Call.Factory, WebSocket.Factory {
    public static final List D = _UtilJvmKt.k(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});
    public static final List E = _UtilJvmKt.k(new ConnectionSpec[]{ConnectionSpec.g, ConnectionSpec.h});
    public final RouteDatabase A;
    public final TaskRunner B;
    public final ConnectionPool C;
    public final Dispatcher a;
    public final List b;
    public final List c;
    public final yb d;
    public final boolean e;
    public final boolean f;
    public final Authenticator g;
    public final boolean h;
    public final boolean i;
    public final CookieJar j;
    public final Dns k;
    public final ProxySelector l;
    public final Authenticator m;
    public final SocketFactory n;
    public final SSLSocketFactory o;
    public final X509TrustManager p;
    public final List q;
    public final List r;
    public final OkHostnameVerifier s;
    public final CertificatePinner t;
    public final CertificateChainCleaner u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final long z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/OkHttpClient$Builder;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public long A;
        public RouteDatabase B;
        public TaskRunner C;
        public ConnectionPool b;
        public yb e;
        public boolean f;
        public boolean g;
        public Authenticator h;
        public boolean i;
        public boolean j;
        public CookieJar k;
        public Dns l;
        public ProxySelector m;
        public Authenticator n;
        public SocketFactory o;
        public SSLSocketFactory p;
        public X509TrustManager q;
        public List r;
        public List s;
        public OkHostnameVerifier t;
        public CertificatePinner u;
        public CertificateChainCleaner v;
        public int w;
        public int x;
        public int y;
        public int z;
        public Dispatcher a = new Dispatcher();
        public final ArrayList c = new ArrayList();
        public final ArrayList d = new ArrayList();

        public Builder() {
            TimeZone timeZone = _UtilJvmKt.a;
            this.e = new yb(21);
            this.f = true;
            this.g = true;
            Authenticator authenticator = Authenticator.a;
            this.h = authenticator;
            this.i = true;
            this.j = true;
            this.k = CookieJar.a;
            this.l = Dns.a;
            this.n = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            socketFactory.getClass();
            this.o = socketFactory;
            this.r = OkHttpClient.E;
            this.s = OkHttpClient.D;
            this.t = OkHostnameVerifier.a;
            this.u = CertificatePinner.c;
            this.w = 10000;
            this.x = 10000;
            this.y = 10000;
            this.z = 60000;
            this.A = 1024L;
        }

        public final void a(List list) {
            list.getClass();
            ArrayList arrayList = new ArrayList(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(protocol) && !arrayList.contains(Protocol.HTTP_1_1)) {
                h9.w(arrayList, "protocols must contain h2_prior_knowledge or http/1.1: ");
                return;
            }
            if (arrayList.contains(protocol) && arrayList.size() > 1) {
                h9.w(arrayList, "protocols containing h2_prior_knowledge cannot use other protocols: ");
                return;
            }
            if (arrayList.contains(Protocol.HTTP_1_0)) {
                h9.w(arrayList, "protocols must not contain http/1.0: ");
                return;
            }
            if (arrayList.contains(null)) {
                j.x("protocols must not contain null");
                return;
            }
            arrayList.remove(Protocol.SPDY_3);
            if (!arrayList.equals(this.s)) {
                this.B = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
            this.s = listUnmodifiableList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/OkHttpClient$Companion;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public OkHttpClient(Builder builder) throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        this.a = builder.a;
        this.b = _UtilJvmKt.j(builder.c);
        this.c = _UtilJvmKt.j(builder.d);
        this.d = builder.e;
        this.e = builder.f;
        this.f = builder.g;
        this.g = builder.h;
        this.h = builder.i;
        this.i = builder.j;
        this.j = builder.k;
        this.k = builder.l;
        ProxySelector proxySelector = builder.m;
        if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
            proxySelector = NullProxySelector.a;
        }
        this.l = proxySelector;
        this.m = builder.n;
        this.n = builder.o;
        List list = builder.r;
        this.q = list;
        this.r = builder.s;
        this.s = builder.t;
        this.v = builder.w;
        this.w = builder.x;
        this.x = builder.y;
        this.y = builder.z;
        this.z = builder.A;
        RouteDatabase routeDatabase = builder.B;
        this.A = routeDatabase == null ? new RouteDatabase() : routeDatabase;
        TaskRunner taskRunner = builder.C;
        this.B = taskRunner == null ? TaskRunner.q : taskRunner;
        ConnectionPool connectionPool = builder.b;
        if (connectionPool == null) {
            connectionPool = new ConnectionPool(5);
            builder.b = connectionPool;
        }
        this.C = connectionPool;
        if (list != null && list.isEmpty()) {
            this.o = null;
            this.u = null;
            this.p = null;
            this.t = CertificatePinner.c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.o = null;
                this.u = null;
                this.p = null;
                this.t = CertificatePinner.c;
                break;
            }
            if (((ConnectionSpec) it.next()).a) {
                SSLSocketFactory sSLSocketFactory = builder.p;
                if (sSLSocketFactory != null) {
                    this.o = sSLSocketFactory;
                    CertificateChainCleaner certificateChainCleaner = builder.v;
                    certificateChainCleaner.getClass();
                    this.u = certificateChainCleaner;
                    X509TrustManager x509TrustManager = builder.q;
                    x509TrustManager.getClass();
                    this.p = x509TrustManager;
                    CertificatePinner certificatePinner = builder.u;
                    certificatePinner.getClass();
                    this.t = Intrinsics.a(certificatePinner.b, certificateChainCleaner) ? certificatePinner : new CertificatePinner(certificatePinner.a, certificateChainCleaner);
                    break;
                }
                Android10Platform android10Platform = Platform.a;
                Platform.a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                        this.p = x509TrustManager2;
                        Android10Platform android10Platform2 = Platform.a;
                        android10Platform2.getClass();
                        try {
                            SSLContext sSLContextD = android10Platform2.d();
                            sSLContextD.init(null, new TrustManager[]{x509TrustManager2}, null);
                            SSLSocketFactory socketFactory = sSLContextD.getSocketFactory();
                            socketFactory.getClass();
                            this.o = socketFactory;
                            Android10Platform android10Platform3 = Platform.a;
                            android10Platform3.getClass();
                            try {
                                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager2);
                            } catch (IllegalArgumentException unused) {
                                x509TrustManagerExtensions = null;
                            }
                            CertificateChainCleaner androidCertificateChainCleaner = x509TrustManagerExtensions != null ? new AndroidCertificateChainCleaner(x509TrustManager2, x509TrustManagerExtensions) : null;
                            androidCertificateChainCleaner = androidCertificateChainCleaner == null ? new BasicCertificateChainCleaner(android10Platform3.c(x509TrustManager2)) : androidCertificateChainCleaner;
                            this.u = androidCertificateChainCleaner;
                            CertificatePinner certificatePinner2 = builder.u;
                            certificatePinner2.getClass();
                            this.t = Intrinsics.a(certificatePinner2.b, androidCertificateChainCleaner) ? certificatePinner2 : new CertificatePinner(certificatePinner2.a, androidCertificateChainCleaner);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                h9.g("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        X509TrustManager x509TrustManager3 = this.p;
        CertificateChainCleaner certificateChainCleaner2 = this.u;
        SSLSocketFactory sSLSocketFactory2 = this.o;
        List list2 = this.c;
        List list3 = this.b;
        list3.getClass();
        if (list3.contains(null)) {
            h9.t(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            h9.t(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.q;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ConnectionSpec) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        j.m("sslSocketFactory == null");
                        throw null;
                    }
                    if (certificateChainCleaner2 == null) {
                        j.m("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager3 != null) {
                        return;
                    }
                    j.m("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            j.m("Check failed.");
            throw null;
        }
        if (certificateChainCleaner2 != null) {
            j.m("Check failed.");
            throw null;
        }
        if (x509TrustManager3 != null) {
            j.m("Check failed.");
            throw null;
        }
        if (Intrinsics.a(this.t, CertificatePinner.c)) {
            return;
        }
        j.m("Check failed.");
        throw null;
    }

    @Override // okhttp3.Call.Factory
    public final RealCall a(Request request) {
        request.getClass();
        return new RealCall(this, request, false);
    }

    @Override // okhttp3.WebSocket.Factory
    public final RealWebSocket b(Request request, WebSocketListener webSocketListener) {
        request.getClass();
        webSocketListener.getClass();
        final RealWebSocket realWebSocket = new RealWebSocket(this.B, request, webSocketListener, new Random(), 0L, this.z, this.y);
        if (request.c.b("Sec-WebSocket-Extensions") != null) {
            RealWebSocket.j(realWebSocket, new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null, 6);
            return realWebSocket;
        }
        Builder builderC = c();
        TimeZone timeZone = _UtilJvmKt.a;
        builderC.e = new yb(21);
        builderC.a(RealWebSocket.C);
        OkHttpClient okHttpClient = new OkHttpClient(builderC);
        Request.Builder builderA = request.a();
        builderA.a("Upgrade", "websocket");
        builderA.a("Connection", "Upgrade");
        builderA.a("Sec-WebSocket-Key", realWebSocket.l);
        builderA.a("Sec-WebSocket-Version", "13");
        builderA.a("Sec-WebSocket-Extensions", "permessage-deflate");
        final Request request2 = new Request(builderA);
        RealCall realCall = new RealCall(okHttpClient, request2, true);
        realWebSocket.m = realCall;
        realCall.d(new Callback() { // from class: okhttp3.internal.ws.RealWebSocket$connect$1
            @Override // okhttp3.Callback
            public final void b(Call call, Response response) {
                Source sourceB;
                Sink sinkA;
                int iIntValue;
                String strK;
                try {
                    Socket socketI = realWebSocket.i(response);
                    Headers headers = response.k;
                    int size = headers.size();
                    int i = 0;
                    int i2 = 0;
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    Integer numD0 = null;
                    Integer numD1 = null;
                    while (i2 < size) {
                        if (headers.c(i2).equalsIgnoreCase("Sec-WebSocket-Extensions")) {
                            String strG = headers.g(i2);
                            int i3 = i;
                            while (i3 < strG.length()) {
                                headers = headers;
                                int iE = _UtilCommonKt.e(strG, ',', i3, i, 4);
                                int iD = _UtilCommonKt.d(strG, ';', i3, iE);
                                int iH = _UtilCommonKt.h(strG, i3, iD);
                                String strSubstring = strG.substring(iH, _UtilCommonKt.i(strG, iH, iD));
                                i3 = iD + 1;
                                if (strSubstring.equalsIgnoreCase("permessage-deflate")) {
                                    if (z) {
                                        z4 = true;
                                    }
                                    while (true) {
                                        i3 = i3;
                                        while (true) {
                                            if (i3 >= iE) {
                                                break;
                                            }
                                            int iD2 = _UtilCommonKt.d(strG, ';', i3, iE);
                                            int iD3 = _UtilCommonKt.d(strG, '=', i3, iD2);
                                            int iH2 = _UtilCommonKt.h(strG, i3, iD3);
                                            String strSubstring2 = strG.substring(iH2, _UtilCommonKt.i(strG, iH2, iD3));
                                            if (iD3 < iD2) {
                                                int iH3 = _UtilCommonKt.h(strG, iD3 + 1, iD2);
                                                strK = StringsKt.K(strG.substring(iH3, _UtilCommonKt.i(strG, iH3, iD2)));
                                            } else {
                                                strK = null;
                                            }
                                            i3 = iD2 + 1;
                                            if (strSubstring2.equalsIgnoreCase("client_max_window_bits")) {
                                                if (numD0 != null) {
                                                    z4 = true;
                                                }
                                                numD0 = strK != null ? StringsKt.d0(strK) : null;
                                                if (numD0 != null) {
                                                }
                                                z4 = true;
                                            } else if (strSubstring2.equalsIgnoreCase("client_no_context_takeover")) {
                                                if (z2) {
                                                    z4 = true;
                                                }
                                                if (strK != null) {
                                                    z4 = true;
                                                }
                                                z2 = true;
                                            } else {
                                                if (strSubstring2.equalsIgnoreCase("server_max_window_bits")) {
                                                    if (numD1 != null) {
                                                        z4 = true;
                                                    }
                                                    numD1 = strK != null ? StringsKt.d0(strK) : null;
                                                    if (numD1 != null) {
                                                    }
                                                } else if (strSubstring2.equalsIgnoreCase("server_no_context_takeover")) {
                                                    if (z3) {
                                                        z4 = true;
                                                    }
                                                    if (strK != null) {
                                                        z4 = true;
                                                    }
                                                    z3 = true;
                                                }
                                                z4 = true;
                                            }
                                        }
                                    }
                                    i = 0;
                                    z = true;
                                } else {
                                    i3 = i3;
                                    i = 0;
                                    z4 = true;
                                }
                            }
                        }
                        i2++;
                        headers = headers;
                        i = 0;
                    }
                    realWebSocket.i = new WebSocketExtensions(z, numD0, z2, numD1, z3, z4);
                    if (z4 || numD0 != null || (numD1 != null && (8 > (iIntValue = numD1.intValue()) || iIntValue >= 16))) {
                        RealWebSocket realWebSocket2 = realWebSocket;
                        synchronized (realWebSocket2) {
                            realWebSocket2.u.clear();
                            realWebSocket2.f(1010, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    }
                    String str = _UtilJvmKt.b + " WebSocket " + request2.a.f();
                    final RealWebSocket realWebSocket3 = realWebSocket;
                    BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$1 = new BufferedSocketKt$asBufferedSocket$1(socketI);
                    WebSocketExtensions webSocketExtensions = realWebSocket3.i;
                    webSocketExtensions.getClass();
                    synchronized (realWebSocket3) {
                        try {
                            realWebSocket3.r = str;
                            realWebSocket3.s = bufferedSocketKt$asBufferedSocket$1;
                            realWebSocket3.p = new WebSocketWriter(bufferedSocketKt$asBufferedSocket$1.h, realWebSocket3.g, webSocketExtensions.a, webSocketExtensions.c, realWebSocket3.j);
                            realWebSocket3.n = realWebSocket3.new WriterTask();
                            long j = realWebSocket3.h;
                            if (j != 0) {
                                final long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                                TaskQueue taskQueue = realWebSocket3.q;
                                String strConcat = str.concat(" ping");
                                final Function0 function0 = new Function0() { // from class: vb
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        WebSocketWriter webSocketWriter;
                                        RealWebSocket realWebSocket4 = realWebSocket3;
                                        long j2 = nanos;
                                        List list = RealWebSocket.C;
                                        synchronized (realWebSocket4) {
                                            try {
                                                if (!realWebSocket4.z && (webSocketWriter = realWebSocket4.p) != null) {
                                                    int i4 = realWebSocket4.B ? realWebSocket4.A : -1;
                                                    realWebSocket4.A++;
                                                    realWebSocket4.B = true;
                                                    if (i4 != -1) {
                                                        StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                                        sb.append(realWebSocket4.h);
                                                        sb.append("ms (after ");
                                                        RealWebSocket.j(realWebSocket4, new SocketTimeoutException(wa.g(sb, i4 - 1, " successful ping/pongs)")), null, 2);
                                                    } else {
                                                        try {
                                                            ByteString byteString = ByteString.i;
                                                            byteString.getClass();
                                                            webSocketWriter.a(9, byteString);
                                                        } catch (IOException e) {
                                                            RealWebSocket.j(realWebSocket4, e, null, 2);
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        return Long.valueOf(j2);
                                    }
                                };
                                taskQueue.getClass();
                                taskQueue.d(new Task(strConcat) { // from class: okhttp3.internal.concurrent.TaskQueue$schedule$2
                                    @Override // okhttp3.internal.concurrent.Task
                                    public final long a() {
                                        return ((Number) function0.invoke()).longValue();
                                    }
                                }, nanos);
                            }
                            if (!realWebSocket3.u.isEmpty()) {
                                realWebSocket3.l();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    realWebSocket3.o = new WebSocketReader(bufferedSocketKt$asBufferedSocket$1.g, realWebSocket3, webSocketExtensions.a, webSocketExtensions.e);
                    RealWebSocket realWebSocket4 = realWebSocket;
                    try {
                        realWebSocket4.f.h(realWebSocket4, response);
                        while (realWebSocket4.x == -1) {
                            WebSocketReader webSocketReader = realWebSocket4.o;
                            webSocketReader.getClass();
                            webSocketReader.a();
                        }
                    } catch (Exception e) {
                        RealWebSocket.j(realWebSocket4, e, null, 6);
                    } finally {
                        realWebSocket4.k();
                    }
                } catch (IOException e2) {
                    RealWebSocket.j(realWebSocket, e2, response, 4);
                    _UtilCommonKt.b(response);
                    Socket socket = response.m;
                    if (socket != null && (sinkA = socket.a()) != null) {
                        _UtilCommonKt.b(sinkA);
                    }
                    Socket socket2 = response.m;
                    if (socket2 == null || (sourceB = socket2.b()) == null) {
                        return;
                    }
                    _UtilCommonKt.b(sourceB);
                }
            }

            @Override // okhttp3.Callback
            public final void c(Call call, IOException iOException) {
                RealWebSocket.j(realWebSocket, iOException, null, 6);
            }
        });
        return realWebSocket;
    }

    public final Builder c() {
        Builder builder = new Builder();
        builder.a = this.a;
        builder.b = this.C;
        CollectionsKt.i(builder.c, this.b);
        CollectionsKt.i(builder.d, this.c);
        builder.e = this.d;
        builder.f = this.e;
        builder.g = this.f;
        builder.h = this.g;
        builder.i = this.h;
        builder.j = this.i;
        builder.k = this.j;
        builder.l = this.k;
        builder.m = this.l;
        builder.n = this.m;
        builder.o = this.n;
        builder.p = this.o;
        builder.q = this.p;
        builder.r = this.q;
        builder.s = this.r;
        builder.t = this.s;
        builder.u = this.t;
        builder.v = this.u;
        builder.w = this.v;
        builder.x = this.w;
        builder.y = this.x;
        builder.z = this.y;
        builder.A = this.z;
        builder.B = this.A;
        builder.C = this.B;
        return builder;
    }

    public OkHttpClient() {
        this(new Builder());
    }
}
