package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Route;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.FlowControlListener;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/http2/Http2Connection$Listener;", "Lokhttp3/Connection;", "Lokhttp3/internal/http/ExchangeCodec$Carrier;", "Lokhttp3/internal/concurrent/Lockable;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealConnection extends Http2Connection.Listener implements Connection, ExchangeCodec.Carrier, Lockable {
    public final TaskRunner g;
    public final Route h;
    public final Socket i;
    public final Socket j;
    public final Handshake k;
    public final Protocol l;
    public final BufferedSocket m;
    public Http2Connection n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public final ArrayList u;
    public long v;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/connection/RealConnection$Companion;", "", "", "IDLE_CONNECTION_HEALTHY_NS", "J", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public RealConnection(TaskRunner taskRunner, RealConnectionPool realConnectionPool, Route route, Socket socket, Socket socket2, Handshake handshake, Protocol protocol, BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$1) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        route.getClass();
        socket.getClass();
        socket2.getClass();
        protocol.getClass();
        bufferedSocketKt$asBufferedSocket$1.getClass();
        this.g = taskRunner;
        this.h = route;
        this.i = socket;
        this.j = socket2;
        this.k = handshake;
        this.l = protocol;
        this.m = bufferedSocketKt$asBufferedSocket$1;
        this.t = 1;
        this.u = new ArrayList();
        this.v = Long.MAX_VALUE;
    }

    public static void d(OkHttpClient okHttpClient, Route route, IOException iOException) {
        okHttpClient.getClass();
        route.getClass();
        iOException.getClass();
        if (route.b.type() != Proxy.Type.DIRECT) {
            Address address = route.a;
            address.g.connectFailed(address.h.g(), route.b.address(), iOException);
        }
        RouteDatabase routeDatabase = okHttpClient.A;
        synchronized (routeDatabase) {
            routeDatabase.a.add(route);
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void a(Http2Connection http2Connection, Settings settings) {
        settings.getClass();
        synchronized (this) {
            this.t = (settings.a & 8) != 0 ? settings.b[3] : Integer.MAX_VALUE;
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void b(RealCall realCall, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(this.n != null) || (iOException instanceof ConnectionShutdownException)) {
                        this.o = true;
                        if (this.r == 0) {
                            if (iOException != null) {
                                d(realCall.f, this.h, iOException);
                            }
                            this.q++;
                        }
                    }
                } else if (((StreamResetException) iOException).f == ErrorCode.REFUSED_STREAM) {
                    int i = this.s + 1;
                    this.s = i;
                    if (i > 1) {
                        this.o = true;
                        this.q++;
                    }
                } else if (((StreamResetException) iOException).f != ErrorCode.CANCEL || !realCall.w) {
                    this.o = true;
                    this.q++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void c(Http2Stream http2Stream) {
        http2Stream.e(ErrorCode.REFUSED_STREAM, null);
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void cancel() {
        _UtilJvmKt.c(this.i);
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    public final void e() {
        synchronized (this) {
            this.o = true;
        }
    }

    public final boolean f(Address address, List list) {
        HttpUrl httpUrl = address.h;
        TimeZone timeZone = _UtilJvmKt.a;
        if (this.u.size() < this.t && !this.o) {
            Route route = this.h;
            Address address2 = route.a;
            Address address3 = route.a;
            if (address2.a(address)) {
                String str = httpUrl.d;
                String str2 = httpUrl.d;
                if (!Intrinsics.a(str, address3.h.d)) {
                    if (this.n != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Route route2 = (Route) it.next();
                            Proxy.Type type = route2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && route.b.type() == type2 && Intrinsics.a(route.c, route2.c)) {
                                if (address.d != OkHostnameVerifier.a) {
                                    break;
                                }
                                TimeZone timeZone2 = _UtilJvmKt.a;
                                HttpUrl httpUrl2 = address3.h;
                                if (httpUrl.e != httpUrl2.e) {
                                    break;
                                }
                                boolean zA = Intrinsics.a(str2, httpUrl2.d);
                                Handshake handshake = this.k;
                                if (!zA) {
                                    if (!this.p && handshake != null) {
                                        List listA = handshake.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (!OkHostnameVerifier.c(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    CertificatePinner certificatePinner = address.e;
                                    certificatePinner.getClass();
                                    handshake.getClass();
                                    List listA2 = handshake.a();
                                    str2.getClass();
                                    listA2.getClass();
                                    Iterator it2 = certificatePinner.a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    ((CertificatePinner.Pin) it2.next()).getClass();
                                    StringsKt.S(null, "**.", false);
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // okhttp3.internal.http.ExchangeCodec.Carrier
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Route getH() {
        return this.h;
    }

    public final boolean h(boolean z) {
        long j;
        TimeZone timeZone = _UtilJvmKt.a;
        long jNanoTime = System.nanoTime();
        if (this.i.isClosed() || this.j.isClosed() || this.j.isInputShutdown() || this.j.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.n;
        if (http2Connection != null) {
            synchronized (http2Connection) {
                if (http2Connection.k) {
                    return false;
                }
                return http2Connection.s >= http2Connection.r || jNanoTime < http2Connection.t;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.v;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.j;
        BufferedSource bufferedSourceB = this.m.b();
        socket.getClass();
        bufferedSourceB.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !bufferedSourceB.o();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final void i() throws SocketException {
        this.v = System.nanoTime();
        Protocol protocol = this.l;
        if (protocol == Protocol.HTTP_2 || protocol == Protocol.H2_PRIOR_KNOWLEDGE) {
            this.j.setSoTimeout(0);
            Object obj = ConnectionListener.a;
            FlowControlListener flowControlListener = obj instanceof FlowControlListener ? (FlowControlListener) obj : null;
            if (flowControlListener == null) {
                flowControlListener = FlowControlListener.None.a;
            }
            Http2Connection.Builder builder = new Http2Connection.Builder(this.g);
            BufferedSocket bufferedSocket = this.m;
            String str = this.h.a.h.d;
            bufferedSocket.getClass();
            str.getClass();
            builder.b = bufferedSocket;
            builder.c = _UtilJvmKt.b + ' ' + str;
            builder.d = this;
            builder.f = flowControlListener;
            Http2Connection http2Connection = new Http2Connection(builder);
            this.n = http2Connection;
            Settings settings = Http2Connection.E;
            this.t = (settings.a & 8) != 0 ? settings.b[3] : Integer.MAX_VALUE;
            Http2Writer http2Writer = http2Connection.B;
            synchronized (http2Writer) {
                try {
                    if (http2Writer.i) {
                        throw new IOException("closed");
                    }
                    Logger logger = Http2Writer.k;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(_UtilJvmKt.d(">> CONNECTION " + Http2.a.e(), new Object[0]));
                    }
                    http2Writer.f.m1(Http2.a);
                    http2Writer.f.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Http2Writer http2Writer2 = http2Connection.B;
            Settings settings2 = http2Connection.v;
            http2Writer2.getClass();
            settings2.getClass();
            synchronized (http2Writer2) {
                try {
                    if (http2Writer2.i) {
                        throw new IOException("closed");
                    }
                    http2Writer2.d(0, Integer.bitCount(settings2.a) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        boolean z = true;
                        if (((1 << i) & settings2.a) == 0) {
                            z = false;
                        }
                        if (z) {
                            http2Writer2.f.writeShort(i);
                            http2Writer2.f.writeInt(settings2.b[i]);
                        }
                    }
                    http2Writer2.f.flush();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iA = http2Connection.v.a();
            if (iA != 65535) {
                http2Connection.B.k(iA - 65535, 0);
            }
            TaskQueue.c(http2Connection.l.d(), http2Connection.h, 0L, http2Connection.C, 6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        Route route = this.h;
        sb.append(route.a.h.d);
        sb.append(':');
        sb.append(route.a.h.e);
        sb.append(", proxy=");
        sb.append(route.b);
        sb.append(" hostAddress=");
        sb.append(route.c);
        sb.append(" cipherSuite=");
        Handshake handshake = this.k;
        sb.append(handshake != null ? handshake.b : "none");
        sb.append(" protocol=");
        sb.append(this.l);
        sb.append('}');
        return sb.toString();
    }
}
