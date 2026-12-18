package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.p3;
import defpackage.wa;
import defpackage.y5;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.NaturalOrderComparator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.ByteString;
import okio.Timeout;
import okio.internal.DefaultSocket;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/connection/ConnectPlan;", "Lokhttp3/internal/connection/RoutePlanner$Plan;", "Lokhttp3/internal/http/ExchangeCodec$Carrier;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConnectPlan implements RoutePlanner.Plan, ExchangeCodec.Carrier {
    public RealConnection A;
    public final TaskRunner f;
    public final RealConnectionPool g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final RealCall m;
    public final RealRoutePlanner n;
    public final Route o;
    public final List p;
    public final int q;
    public final Request r;
    public final int s;
    public final boolean t;
    public volatile boolean u;
    public Socket v;
    public Socket w;
    public Handshake x;
    public Protocol y;
    public BufferedSocketKt$asBufferedSocket$1 z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lokhttp3/internal/connection/ConnectPlan$Companion;", "", "", "NPE_THROW_WITH_NULL", "Ljava/lang/String;", "", "MAX_TUNNEL_ATTEMPTS", "I", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public ConnectPlan(TaskRunner taskRunner, RealConnectionPool realConnectionPool, int i, int i2, int i3, int i4, boolean z, RealCall realCall, RealRoutePlanner realRoutePlanner, Route route, List list, int i5, Request request, int i6, boolean z2) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        route.getClass();
        this.f = taskRunner;
        this.g = realConnectionPool;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
        this.l = z;
        this.m = realCall;
        this.n = realRoutePlanner;
        this.o = route;
        this.p = list;
        this.q = i5;
        this.r = request;
        this.s = i6;
        this.t = z2;
    }

    public static ConnectPlan k(ConnectPlan connectPlan, int i, Request request, int i2, boolean z, int i3) {
        return new ConnectPlan(connectPlan.f, connectPlan.g, connectPlan.h, connectPlan.i, connectPlan.j, connectPlan.k, connectPlan.l, connectPlan.m, connectPlan.n, connectPlan.o, connectPlan.p, (i3 & 1) != 0 ? connectPlan.q : i, (i3 & 2) != 0 ? connectPlan.r : request, (i3 & 4) != 0 ? connectPlan.s : i2, (i3 & 8) != 0 ? connectPlan.t : z);
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public final RoutePlanner.Plan a() {
        return new ConnectPlan(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    /* JADX INFO: renamed from: c */
    public final RealConnection getF() {
        RouteDatabase routeDatabase = this.m.f.A;
        Route route = this.o;
        synchronized (routeDatabase) {
            route.getClass();
            routeDatabase.a.remove(route);
        }
        RealConnection realConnection = this.A;
        realConnection.getClass();
        this.o.getClass();
        ReusePlan reusePlanF = this.n.f(this, this.p);
        if (reusePlanF != null) {
            return reusePlanF.f;
        }
        synchronized (realConnection) {
            RealConnectionPool realConnectionPool = this.g;
            realConnectionPool.getClass();
            TimeZone timeZone = _UtilJvmKt.a;
            realConnectionPool.e.add(realConnection);
            realConnectionPool.c.d(realConnectionPool.d, 0L);
            this.m.b(realConnection);
        }
        RealCall realCall = this.m;
        realCall.j.j(realCall, realConnection);
        return realConnection;
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan, okhttp3.internal.http.ExchangeCodec.Carrier
    public final void cancel() {
        this.u = true;
        Socket socket = this.v;
        if (socket != null) {
            _UtilJvmKt.c(socket);
        }
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public final RoutePlanner.ConnectResult d() {
        Socket socket;
        Socket socket2;
        RealConnectionPool realConnectionPool = this.g;
        Route route = this.o;
        RealCall realCall = this.m;
        CopyOnWriteArrayList copyOnWriteArrayList = realCall.y;
        if (this.v != null) {
            j.m("TCP already connected");
            return null;
        }
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                realCall.j.i(realCall, route.c, route.b);
                realConnectionPool.getClass();
                h();
                z = true;
                RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(this, null, null, 6);
                copyOnWriteArrayList.remove(this);
                return connectResult;
            } catch (IOException e) {
                Address address = route.a;
                if (route.b.type() != Proxy.Type.DIRECT) {
                    Address address2 = route.a;
                    address2.g.connectFailed(address2.h.g(), route.b.address(), e);
                }
                realCall.j.h(realCall, route.c, route.b, e);
                realConnectionPool.getClass();
                RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(this, null, e, 2);
                copyOnWriteArrayList.remove(this);
                if (!z && (socket = this.v) != null) {
                    _UtilJvmKt.c(socket);
                }
                return connectResult2;
            }
        } catch (Throwable th) {
            copyOnWriteArrayList.remove(this);
            if (!z && (socket2 = this.v) != null) {
                _UtilJvmKt.c(socket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x015c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0167  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054 A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_ENTER, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0066 A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_LEAVE, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[Catch: all -> 0x0037, IOException -> 0x003a, TRY_ENTER, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[Catch: all -> 0x0037, IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:9:0x002a, B:11:0x0032, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5), top: B:124:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6 A[Catch: all -> 0x0037, IOException -> 0x012b, TRY_ENTER, TryCatch #6 {all -> 0x0037, blocks: (B:7:0x0026, B:9:0x002a, B:11:0x0032, B:24:0x004d, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:36:0x0094, B:52:0x00c9, B:54:0x00ce, B:56:0x00d1, B:58:0x00df, B:60:0x00ea, B:62:0x00ef, B:85:0x012e, B:87:0x013a, B:90:0x013f, B:93:0x0144, B:95:0x0148, B:98:0x0151, B:101:0x0156, B:105:0x015d, B:75:0x011c, B:76:0x0121, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5, B:46:0x00b6, B:50:0x00c5, B:49:0x00c3), top: B:133:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3 A[Catch: all -> 0x0037, IOException -> 0x012b, TryCatch #6 {all -> 0x0037, blocks: (B:7:0x0026, B:9:0x002a, B:11:0x0032, B:24:0x004d, B:27:0x0054, B:29:0x0058, B:31:0x0062, B:33:0x0066, B:35:0x0070, B:36:0x0094, B:52:0x00c9, B:54:0x00ce, B:56:0x00d1, B:58:0x00df, B:60:0x00ea, B:62:0x00ef, B:85:0x012e, B:87:0x013a, B:90:0x013f, B:93:0x0144, B:95:0x0148, B:98:0x0151, B:101:0x0156, B:105:0x015d, B:75:0x011c, B:76:0x0121, B:40:0x00a6, B:41:0x00a9, B:42:0x00aa, B:43:0x00b1, B:44:0x00b2, B:45:0x00b5, B:46:0x00b6, B:50:0x00c5, B:49:0x00c3), top: B:133:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea A[Catch: all -> 0x0037, IOException -> 0x0116, TRY_LEAVE, TryCatch #3 {IOException -> 0x0116, blocks: (B:58:0x00df, B:60:0x00ea), top: B:129:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public final RoutePlanner.ConnectResult f() throws Throwable {
        ConnectPlan connectPlanL;
        ConnectPlan connectPlan;
        Socket socket;
        List list;
        Protocol protocol;
        ConnectPlan connectPlan2;
        TaskRunner taskRunner;
        RealConnectionPool realConnectionPool;
        Route route;
        Socket socket2;
        Handshake handshake;
        Protocol protocol2;
        BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$1;
        BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$2;
        BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$3;
        RealConnectionPool realConnectionPool2 = this.g;
        RealCall realCall = this.m;
        EventListener eventListener = realCall.j;
        CopyOnWriteArrayList copyOnWriteArrayList = realCall.y;
        Socket socket3 = this.v;
        InetSocketAddress inetSocketAddress = null;
        if (socket3 == null) {
            j.x("TCP not connected");
            return null;
        }
        if (isReady()) {
            j.m("already connected");
            return null;
        }
        Route route2 = this.o;
        Address address = route2.a;
        Proxy proxy = route2.b;
        InetSocketAddress inetSocketAddress2 = route2.c;
        Address address2 = route2.a;
        List list2 = address.j;
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                if (this.r != null) {
                    try {
                        RoutePlanner.ConnectResult connectResultJ = j();
                        if (connectResultJ.b != null || connectResultJ.c != null) {
                            copyOnWriteArrayList.remove(this);
                            Socket socket4 = this.w;
                            if (socket4 != null) {
                                _UtilJvmKt.c(socket4);
                            }
                            _UtilJvmKt.c(socket3);
                            return connectResultJ;
                        }
                        if (address2.c != null) {
                            bufferedSocketKt$asBufferedSocket$2 = this.z;
                            if (bufferedSocketKt$asBufferedSocket$2 != null) {
                                Intrinsics.f("socket");
                                throw null;
                            }
                            if (bufferedSocketKt$asBufferedSocket$2.g.g.o()) {
                                bufferedSocketKt$asBufferedSocket$3 = this.z;
                                if (bufferedSocketKt$asBufferedSocket$3 != null) {
                                    Intrinsics.f("socket");
                                    throw null;
                                }
                                if (bufferedSocketKt$asBufferedSocket$3.h.g.o()) {
                                    eventListener.F(realCall);
                                    SSLSocketFactory sSLSocketFactory = address2.c;
                                    HttpUrl httpUrl = address2.h;
                                    Socket socketCreateSocket = sSLSocketFactory.createSocket(socket3, httpUrl.d, httpUrl.e, true);
                                    socketCreateSocket.getClass();
                                    SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                                    ConnectPlan connectPlanM = m(list2, sSLSocket);
                                    ConnectionSpec connectionSpec = (ConnectionSpec) list2.get(connectPlanM.s);
                                    connectPlanL = connectPlanM.l(list2, sSLSocket);
                                    try {
                                        connectionSpec.a(sSLSocket, connectPlanM.t);
                                        i(sSLSocket, connectionSpec);
                                        eventListener.E(realCall, this.x);
                                        connectPlan2 = connectPlanL;
                                    } catch (IOException e) {
                                        e = e;
                                        inetSocketAddress = inetSocketAddress2;
                                    }
                                }
                            }
                            throw new IOException("TLS tunnel buffered too many bytes!");
                        }
                        this.w = socket3;
                        list = address2.i;
                        protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                        if (list.contains(protocol)) {
                            protocol = Protocol.HTTP_1_1;
                        }
                        this.y = protocol;
                        connectPlan2 = null;
                        try {
                            taskRunner = this.f;
                            try {
                                realConnectionPool = this.g;
                                try {
                                    route = this.o;
                                    socket2 = this.w;
                                    socket2.getClass();
                                    handshake = this.x;
                                    try {
                                        protocol2 = this.y;
                                        protocol2.getClass();
                                        bufferedSocketKt$asBufferedSocket$1 = this.z;
                                        try {
                                            if (bufferedSocketKt$asBufferedSocket$1 != null) {
                                                Intrinsics.f("socket");
                                                throw null;
                                            }
                                            realConnectionPool2.getClass();
                                            inetSocketAddress = inetSocketAddress2;
                                            RealConnection realConnection = new RealConnection(taskRunner, realConnectionPool, route, socket3, socket2, handshake, protocol2, bufferedSocketKt$asBufferedSocket$1);
                                            this.A = realConnection;
                                            realConnection.i();
                                            eventListener.g(realCall, inetSocketAddress, proxy, this.y);
                                            try {
                                                RoutePlanner.ConnectResult connectResult = new RoutePlanner.ConnectResult(this, null, null, 6);
                                                copyOnWriteArrayList.remove(this);
                                                return connectResult;
                                            } catch (IOException e2) {
                                                e = e2;
                                                connectPlanL = connectPlan2;
                                                z = true;
                                            } catch (Throwable th) {
                                                th = th;
                                                z = true;
                                                copyOnWriteArrayList.remove(this);
                                                if (!z) {
                                                    Socket socket5 = this.w;
                                                    if (socket5 != null) {
                                                        _UtilJvmKt.c(socket5);
                                                    }
                                                    _UtilJvmKt.c(socket3);
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e3) {
                                            e = e3;
                                            connectPlanL = connectPlan2;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        inetSocketAddress = inetSocketAddress2;
                                    }
                                } catch (IOException e5) {
                                    e = e5;
                                    inetSocketAddress = inetSocketAddress2;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                inetSocketAddress = inetSocketAddress2;
                            }
                        } catch (IOException e7) {
                            e = e7;
                            inetSocketAddress = inetSocketAddress2;
                        }
                        connectPlanL = connectPlan2;
                    } catch (IOException e8) {
                        e = e8;
                        connectPlanL = null;
                        inetSocketAddress = inetSocketAddress2;
                        realCall.j.h(realCall, inetSocketAddress, proxy, e);
                        realConnectionPool2.getClass();
                        if (this.l) {
                            connectPlan = null;
                        } else {
                            connectPlan = null;
                        }
                        RoutePlanner.ConnectResult connectResult2 = new RoutePlanner.ConnectResult(this, connectPlan, e);
                        copyOnWriteArrayList.remove(this);
                        if (!z) {
                            socket = this.w;
                            if (socket != null) {
                                _UtilJvmKt.c(socket);
                            }
                            _UtilJvmKt.c(socket3);
                        }
                        return connectResult2;
                    }
                } else {
                    if (address2.c != null) {
                        bufferedSocketKt$asBufferedSocket$2 = this.z;
                        if (bufferedSocketKt$asBufferedSocket$2 != null) {
                            Intrinsics.f("socket");
                            throw null;
                        }
                        if (bufferedSocketKt$asBufferedSocket$2.g.g.o()) {
                            bufferedSocketKt$asBufferedSocket$3 = this.z;
                            if (bufferedSocketKt$asBufferedSocket$3 != null) {
                                Intrinsics.f("socket");
                                throw null;
                            }
                            if (bufferedSocketKt$asBufferedSocket$3.h.g.o()) {
                                eventListener.F(realCall);
                                SSLSocketFactory sSLSocketFactory2 = address2.c;
                                HttpUrl httpUrl2 = address2.h;
                                Socket socketCreateSocket2 = sSLSocketFactory2.createSocket(socket3, httpUrl2.d, httpUrl2.e, true);
                                socketCreateSocket2.getClass();
                                SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket2;
                                ConnectPlan connectPlanM2 = m(list2, sSLSocket2);
                                ConnectionSpec connectionSpec2 = (ConnectionSpec) list2.get(connectPlanM2.s);
                                connectPlanL = connectPlanM2.l(list2, sSLSocket2);
                                connectionSpec2.a(sSLSocket2, connectPlanM2.t);
                                i(sSLSocket2, connectionSpec2);
                                eventListener.E(realCall, this.x);
                                connectPlan2 = connectPlanL;
                            }
                        }
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    this.w = socket3;
                    list = address2.i;
                    protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (list.contains(protocol)) {
                        protocol = Protocol.HTTP_1_1;
                    }
                    this.y = protocol;
                    connectPlan2 = null;
                    taskRunner = this.f;
                    realConnectionPool = this.g;
                    route = this.o;
                    socket2 = this.w;
                    socket2.getClass();
                    handshake = this.x;
                    protocol2 = this.y;
                    protocol2.getClass();
                    bufferedSocketKt$asBufferedSocket$1 = this.z;
                    if (bufferedSocketKt$asBufferedSocket$1 != null) {
                        Intrinsics.f("socket");
                        throw null;
                    }
                    realConnectionPool2.getClass();
                    inetSocketAddress = inetSocketAddress2;
                    RealConnection realConnection2 = new RealConnection(taskRunner, realConnectionPool, route, socket3, socket2, handshake, protocol2, bufferedSocketKt$asBufferedSocket$1);
                    this.A = realConnection2;
                    realConnection2.i();
                    eventListener.g(realCall, inetSocketAddress, proxy, this.y);
                    RoutePlanner.ConnectResult connectResult3 = new RoutePlanner.ConnectResult(this, null, null, 6);
                    copyOnWriteArrayList.remove(this);
                    return connectResult3;
                    connectPlanL = connectPlan2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e9) {
            e = e9;
            inetSocketAddress = inetSocketAddress2;
            connectPlanL = null;
        }
        realCall.j.h(realCall, inetSocketAddress, proxy, e);
        realConnectionPool2.getClass();
        if (this.l || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException) || !(e instanceof SSLException))) {
            connectPlan = null;
        } else {
            connectPlan = connectPlanL;
        }
        RoutePlanner.ConnectResult connectResult4 = new RoutePlanner.ConnectResult(this, connectPlan, e);
        copyOnWriteArrayList.remove(this);
        if (!z) {
            socket = this.w;
            if (socket != null) {
                _UtilJvmKt.c(socket);
            }
            _UtilJvmKt.c(socket3);
        }
        return connectResult4;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Route getO() {
        return this.o;
    }

    public final void h() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.o.b.type();
        int i = type == null ? -1 : WhenMappings.a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.o.a.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.o.b);
        }
        this.v = socketCreateSocket;
        if (this.u) {
            y5.j("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.k);
        try {
            Android10Platform android10Platform = Platform.a;
            Android10Platform android10Platform2 = Platform.a;
            InetSocketAddress inetSocketAddress = this.o.c;
            int i2 = this.j;
            android10Platform2.getClass();
            inetSocketAddress.getClass();
            socketCreateSocket.connect(inetSocketAddress, i2);
            try {
                this.z = new BufferedSocketKt$asBufferedSocket$1(new DefaultSocket(socketCreateSocket));
            } catch (NullPointerException e) {
                if (Intrinsics.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.o.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void i(SSLSocket sSLSocket, ConnectionSpec connectionSpec) {
        Protocol protocolA;
        Object obj;
        Object obj2;
        Address address = this.o.a;
        try {
            int i = 0;
            String strC = null;
            if (connectionSpec.b) {
                Android10Platform android10Platform = Platform.a;
                Android10Platform android10Platform2 = Platform.a;
                String str = address.h.d;
                List list = address.i;
                android10Platform2.getClass();
                list.getClass();
                ArrayList arrayList = android10Platform2.c;
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList.get(i2);
                        i2++;
                    }
                } while (!((SocketAdapter) obj2).b(sSLSocket));
                SocketAdapter socketAdapter = (SocketAdapter) obj2;
                if (socketAdapter != null) {
                    socketAdapter.d(sSLSocket, str, list);
                }
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            Handshake handshakeA = Handshake.Companion.a(session);
            HostnameVerifier hostnameVerifier = address.d;
            hostnameVerifier.getClass();
            boolean zVerify = hostnameVerifier.verify(address.h.d, session);
            int i3 = 2;
            if (!zVerify) {
                List listA = handshakeA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + address.h.d + " not verified (no certificates)");
                }
                Object obj3 = listA.get(0);
                obj3.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj3;
                StringBuilder sb = new StringBuilder();
                sb.append("\n            |Hostname ");
                sb.append(address.h.d);
                sb.append(" not verified:\n            |    certificate: ");
                CertificatePinner certificatePinner = CertificatePinner.c;
                StringBuilder sb2 = new StringBuilder("sha256/");
                ByteString byteString = ByteString.i;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                encoded.getClass();
                sb2.append(ByteString.Companion.c(encoded).c("SHA-256").a());
                sb.append(sb2.toString());
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(CollectionsKt.P(OkHostnameVerifier.a(x509Certificate, 7), OkHostnameVerifier.a(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(StringsKt.j0(sb.toString()));
            }
            CertificatePinner certificatePinner2 = address.e;
            certificatePinner2.getClass();
            this.x = new Handshake(handshakeA.a, handshakeA.b, handshakeA.c, new p3(i3, certificatePinner2, handshakeA, address));
            address.h.d.getClass();
            Iterator it = certificatePinner2.a.iterator();
            if (it.hasNext()) {
                ((CertificatePinner.Pin) it.next()).getClass();
                StringsKt.S(null, "**.", false);
                throw null;
            }
            if (connectionSpec.b) {
                Android10Platform android10Platform3 = Platform.a;
                Android10Platform android10Platform4 = Platform.a;
                android10Platform4.getClass();
                ArrayList arrayList2 = android10Platform4.c;
                int size2 = arrayList2.size();
                do {
                    if (i >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList2.get(i);
                        i++;
                    }
                } while (!((SocketAdapter) obj).b(sSLSocket));
                SocketAdapter socketAdapter2 = (SocketAdapter) obj;
                if (socketAdapter2 != null) {
                    strC = socketAdapter2.c(sSLSocket);
                }
            }
            this.w = sSLSocket;
            this.z = new BufferedSocketKt$asBufferedSocket$1(new DefaultSocket(sSLSocket));
            if (strC != null) {
                Protocol.g.getClass();
                protocolA = Protocol.Companion.a(strC);
            } else {
                protocolA = Protocol.HTTP_1_1;
            }
            this.y = protocolA;
            Android10Platform android10Platform5 = Platform.a;
            Platform.a.getClass();
        } catch (Throwable th) {
            Android10Platform android10Platform6 = Platform.a;
            Platform.a.getClass();
            _UtilJvmKt.c(sSLSocket);
            throw th;
        }
    }

    @Override // okhttp3.internal.connection.RoutePlanner.Plan
    public final boolean isReady() {
        return this.y != null;
    }

    public final RoutePlanner.ConnectResult j() throws IOException {
        Request request;
        Request request2 = this.r;
        request2.getClass();
        Route route = this.o;
        Address address = route.a;
        Proxy proxy = route.b;
        InetSocketAddress inetSocketAddress = route.c;
        String str = "CONNECT " + _UtilJvmKt.i(address.h, true) + " HTTP/1.1";
        while (true) {
            BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$1 = this.z;
            if (bufferedSocketKt$asBufferedSocket$1 == null) {
                Intrinsics.f("socket");
                throw null;
            }
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, bufferedSocketKt$asBufferedSocket$1);
            BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$2 = this.z;
            if (bufferedSocketKt$asBufferedSocket$2 == null) {
                Intrinsics.f("socket");
                throw null;
            }
            Timeout g = bufferedSocketKt$asBufferedSocket$2.g.f.getG();
            long j = this.h;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            g.g(j, timeUnit);
            BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$3 = this.z;
            if (bufferedSocketKt$asBufferedSocket$3 == null) {
                Intrinsics.f("socket");
                throw null;
            }
            bufferedSocketKt$asBufferedSocket$3.h.f.getG().g(this.i, timeUnit);
            http1ExchangeCodec.m(request2.c, str);
            http1ExchangeCodec.a();
            Response.Builder builderE = http1ExchangeCodec.e(false);
            builderE.getClass();
            builderE.a = request2;
            Response responseA = builderE.a();
            int i = responseA.i;
            http1ExchangeCodec.l(responseA);
            if (i == 200) {
                request = null;
                break;
            }
            if (i != 407) {
                y5.j(wa.e(i, "Unexpected response code for CONNECT: "));
                return null;
            }
            Request requestA = route.a.f.a(route, responseA);
            if (requestA == null) {
                y5.j("Failed to authenticate with proxy");
                return null;
            }
            String strB = responseA.k.b("Connection");
            if (strB == null) {
                strB = null;
            }
            if ("close".equalsIgnoreCase(strB)) {
                request = requestA;
                break;
            }
            request2 = requestA;
        }
        if (request == null) {
            return new RoutePlanner.ConnectResult(this, null, null, 6);
        }
        Socket socket = this.v;
        if (socket != null) {
            _UtilJvmKt.c(socket);
        }
        int i2 = this.q + 1;
        RealCall realCall = this.m;
        if (i2 < 21) {
            realCall.j.g(realCall, inetSocketAddress, proxy, null);
            return new RoutePlanner.ConnectResult(this, k(this, i2, request, 0, false, 12), null, 4);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        realCall.j.h(realCall, inetSocketAddress, proxy, protocolException);
        this.g.getClass();
        return new RoutePlanner.ConnectResult(this, null, protocolException, 2);
    }

    public final ConnectPlan l(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        list.getClass();
        int i = this.s;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            ConnectionSpec connectionSpec = (ConnectionSpec) list.get(i2);
            connectionSpec.getClass();
            if (connectionSpec.a && (((strArr = connectionSpec.d) == null || _UtilCommonKt.f(strArr, sSLSocket.getEnabledProtocols(), NaturalOrderComparator.f)) && ((strArr2 = connectionSpec.c) == null || _UtilCommonKt.f(strArr2, sSLSocket.getEnabledCipherSuites(), CipherSuite.c)))) {
                return k(this, 0, null, i2, i != -1, 3);
            }
        }
        return null;
    }

    public final ConnectPlan m(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        list.getClass();
        if (this.s != -1) {
            return this;
        }
        ConnectPlan connectPlanL = l(list, sSLSocket);
        if (connectPlanL != null) {
            return connectPlanL;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.t);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void e() {
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void b(RealCall realCall, IOException iOException) {
    }
}
