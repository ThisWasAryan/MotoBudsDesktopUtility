package okhttp3.internal.connection;

import android.security.NetworkSecurityPolicy;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import okhttp3.Address;
import okhttp3.ConnectionSpec;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Android10Platform;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/RealRoutePlanner;", "Lokhttp3/internal/connection/RoutePlanner;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealRoutePlanner implements RoutePlanner {
    public final TaskRunner a;
    public final RealConnectionPool b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final Address i;
    public final RouteDatabase j;
    public final RealCall k;
    public final boolean l;
    public RouteSelector.Selection m;
    public RouteSelector n;
    public Route o;
    public final ArrayDeque p;

    public RealRoutePlanner(TaskRunner taskRunner, RealConnectionPool realConnectionPool, int i, int i2, int i3, int i4, boolean z, boolean z2, Address address, RouteDatabase routeDatabase, RealCall realCall, Request request) {
        taskRunner.getClass();
        realConnectionPool.getClass();
        routeDatabase.getClass();
        this.a = taskRunner;
        this.b = realConnectionPool;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = z;
        this.h = z2;
        this.i = address;
        this.j = routeDatabase;
        this.k = realCall;
        this.l = !Intrinsics.a(request.b, "GET");
        this.p = new ArrayDeque();
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    public final boolean a(RealConnection realConnection) {
        RouteSelector routeSelector;
        Route route;
        if (this.p.isEmpty() && this.o == null) {
            if (realConnection != null) {
                synchronized (realConnection) {
                    route = null;
                    if (realConnection.q == 0 && realConnection.o && _UtilJvmKt.a(realConnection.h.a.h, this.i.h)) {
                        route = realConnection.h;
                    }
                }
                if (route != null) {
                    this.o = route;
                    return true;
                }
            }
            RouteSelector.Selection selection = this.m;
            if ((selection == null || selection.b >= selection.a.size()) && (routeSelector = this.n) != null) {
                return routeSelector.a();
            }
        }
        return true;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Address getI() {
        return this.i;
    }

    @Override // okhttp3.internal.connection.RoutePlanner
    public final boolean c(HttpUrl httpUrl) {
        httpUrl.getClass();
        HttpUrl httpUrl2 = this.i.h;
        return httpUrl.e == httpUrl2.e && Intrinsics.a(httpUrl.d, httpUrl2.d);
    }

    public final RoutePlanner.Plan d() throws IOException {
        Socket socketL;
        ReusePlan reusePlan;
        ConnectPlan connectPlanE;
        String hostAddress;
        int port;
        List listN;
        boolean zContains;
        RealConnection realConnection = this.k.o;
        if (realConnection == null) {
            reusePlan = null;
        } else {
            boolean zH = realConnection.h(this.l);
            synchronized (realConnection) {
                boolean z = realConnection.o;
                try {
                    if (zH) {
                        socketL = (z || !c(realConnection.h.a.h)) ? this.k.l() : null;
                    } else {
                        realConnection.o = true;
                        socketL = this.k.l();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.k.o == null) {
                if (socketL != null) {
                    _UtilJvmKt.c(socketL);
                }
                RealCall realCall = this.k;
                realCall.j.k(realCall, realConnection);
                reusePlan = null;
            } else {
                if (socketL != null) {
                    j.m("Check failed.");
                    return null;
                }
                reusePlan = new ReusePlan(realConnection);
            }
        }
        if (reusePlan != null) {
            return reusePlan;
        }
        ReusePlan reusePlanF = f(null, null);
        if (reusePlanF != null) {
            return reusePlanF;
        }
        if (!this.p.isEmpty()) {
            return (RoutePlanner.Plan) this.p.removeFirst();
        }
        Route route = this.o;
        if (route != null) {
            this.o = null;
            connectPlanE = e(route, null);
        } else {
            RouteSelector.Selection selection = this.m;
            if (selection == null || selection.b >= selection.a.size()) {
                RouteSelector routeSelector = this.n;
                if (routeSelector == null) {
                    routeSelector = new RouteSelector(this.i, this.j, this.k, this.h);
                    this.n = routeSelector;
                }
                if (!routeSelector.a()) {
                    y5.j("exhausted all routes");
                    return null;
                }
                if (!routeSelector.a()) {
                    y5.n();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (routeSelector.f < routeSelector.e.size()) {
                    Address address = routeSelector.a;
                    if (routeSelector.f >= routeSelector.e.size()) {
                        throw new SocketException("No route to " + address.h.d + "; exhausted proxy configurations: " + routeSelector.e);
                    }
                    List list = routeSelector.e;
                    int i = routeSelector.f;
                    routeSelector.f = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    RealCall realCall2 = routeSelector.c;
                    ArrayList arrayList2 = new ArrayList();
                    routeSelector.g = arrayList2;
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        HttpUrl httpUrl = address.h;
                        hostAddress = httpUrl.d;
                        port = httpUrl.e;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            h9.w(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address2 = inetSocketAddress.getAddress();
                        if (address2 == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address2.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                    } else {
                        Regex regex = _HostnamesCommonKt.a;
                        hostAddress.getClass();
                        if (_HostnamesCommonKt.a.f(hostAddress)) {
                            listN = CollectionsKt.G(InetAddress.getByName(hostAddress));
                        } else {
                            realCall2.j.o(realCall2, hostAddress);
                            List listA = address.a.a(hostAddress);
                            if (listA.isEmpty()) {
                                throw new UnknownHostException(address.a + " returned no addresses for " + hostAddress);
                            }
                            realCall2.j.n(realCall2, hostAddress, listA);
                            listN = listA;
                        }
                        if (routeSelector.d && listN.size() >= 2) {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : listN) {
                                if (((InetAddress) obj) instanceof Inet6Address) {
                                    arrayList3.add(obj);
                                } else {
                                    arrayList4.add(obj);
                                }
                            }
                            if (!arrayList3.isEmpty() && !arrayList4.isEmpty()) {
                                byte[] bArr = _UtilCommonKt.a;
                                Iterator it = arrayList3.iterator();
                                Iterator it2 = arrayList4.iterator();
                                ListBuilder listBuilderR = CollectionsKt.r();
                                while (true) {
                                    if (!it.hasNext() && !it2.hasNext()) {
                                        break;
                                    }
                                    if (it.hasNext()) {
                                        listBuilderR.add(it.next());
                                    }
                                    if (it2.hasNext()) {
                                        listBuilderR.add(it2.next());
                                    }
                                }
                                listN = CollectionsKt.n(listBuilderR);
                            }
                        }
                        Iterator it3 = listN.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new InetSocketAddress((InetAddress) it3.next(), port));
                        }
                    }
                    Iterator it4 = routeSelector.g.iterator();
                    while (it4.hasNext()) {
                        Route route2 = new Route(routeSelector.a, proxy, (InetSocketAddress) it4.next());
                        RouteDatabase routeDatabase = routeSelector.b;
                        synchronized (routeDatabase) {
                            zContains = routeDatabase.a.contains(route2);
                        }
                        if (zContains) {
                            routeSelector.h.add(route2);
                        } else {
                            arrayList.add(route2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    CollectionsKt.i(arrayList, routeSelector.h);
                    routeSelector.h.clear();
                }
                RouteSelector.Selection selection2 = new RouteSelector.Selection(arrayList);
                this.m = selection2;
                if (this.k.w) {
                    y5.j("Canceled");
                    return null;
                }
                if (selection2.b >= arrayList.size()) {
                    y5.n();
                    return null;
                }
                int i2 = selection2.b;
                selection2.b = i2 + 1;
                connectPlanE = e((Route) arrayList.get(i2), arrayList);
            } else {
                int i3 = selection.b;
                ArrayList arrayList5 = selection.a;
                if (i3 >= arrayList5.size()) {
                    y5.n();
                    return null;
                }
                int i4 = selection.b;
                selection.b = i4 + 1;
                connectPlanE = e((Route) arrayList5.get(i4), null);
            }
        }
        ReusePlan reusePlanF2 = f(connectPlanE, connectPlanE.p);
        return reusePlanF2 != null ? reusePlanF2 : connectPlanE;
    }

    public final ConnectPlan e(Route route, ArrayList arrayList) throws UnknownServiceException {
        route.getClass();
        Address address = route.a;
        if (address.c == null) {
            if (!address.j.contains(ConnectionSpec.h)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = route.a.h.d;
            Android10Platform android10Platform = Platform.a;
            Platform.a.getClass();
            str.getClass();
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str)) {
                throw new UnknownServiceException(l.k("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (address.i.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        Request request = null;
        if (route.b.type() == Proxy.Type.HTTP) {
            Address address2 = route.a;
            if (address2.c != null || address2.i.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                Request.Builder builder = new Request.Builder();
                HttpUrl httpUrl = route.a.h;
                httpUrl.getClass();
                builder.a = httpUrl;
                builder.b("CONNECT", null);
                Address address3 = route.a;
                builder.a("Host", _UtilJvmKt.i(address3.h, true));
                builder.a("Proxy-Connection", "Keep-Alive");
                builder.a("User-Agent", "okhttp/5.3.2");
                request = new Request(builder);
                Response.Builder builder2 = new Response.Builder();
                builder2.a = request;
                builder2.b = Protocol.HTTP_1_1;
                builder2.c = 407;
                builder2.d = "Preemptive Authenticate";
                builder2.l = -1L;
                builder2.m = -1L;
                Headers.Builder builder3 = builder2.f;
                builder3.getClass();
                _HeadersCommonKt.b("Proxy-Authenticate");
                _HeadersCommonKt.c("OkHttp-Preemptive", "Proxy-Authenticate");
                builder3.b("Proxy-Authenticate");
                _HeadersCommonKt.a(builder3, "Proxy-Authenticate", "OkHttp-Preemptive");
                Request requestA = address3.f.a(route, builder2.a());
                if (requestA != null) {
                    request = requestA;
                }
            }
        }
        return new ConnectPlan(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.k, this, route, arrayList, 0, request, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:14:0x0034, B:22:0x0041, B:25:0x0048), top: B:53:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #1 {all -> 0x003f, blocks: (B:14:0x0034, B:22:0x0041, B:25:0x0048), top: B:53:0x0034 }] */
    public final ReusePlan f(ConnectPlan connectPlan, List list) {
        RealConnection realConnection;
        boolean z;
        Socket socketL;
        RealConnectionPool realConnectionPool = this.b;
        boolean z2 = this.l;
        Address address = this.i;
        RealCall realCall = this.k;
        boolean z3 = connectPlan != null && connectPlan.isReady();
        realConnectionPool.getClass();
        Iterator it = realConnectionPool.e.iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                realConnection = null;
                break;
            }
            realConnection = (RealConnection) it.next();
            realConnection.getClass();
            synchronized (realConnection) {
                if (z3) {
                    try {
                        if (!(realConnection.n != null)) {
                            z = false;
                        } else if (realConnection.f(address, list)) {
                            realCall.b(realConnection);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (realConnection.f(address, list)) {
                    z = false;
                } else {
                    realCall.b(realConnection);
                    z = true;
                }
            }
            if (z) {
                if (realConnection.h(z2)) {
                    break;
                }
                synchronized (realConnection) {
                    realConnection.o = true;
                    socketL = realCall.l();
                }
                if (socketL != null) {
                    _UtilJvmKt.c(socketL);
                }
            }
        }
        if (realConnection == null) {
            return null;
        }
        if (connectPlan != null) {
            this.o = connectPlan.o;
            Socket socket = connectPlan.w;
            if (socket != null) {
                _UtilJvmKt.c(socket);
            }
        }
        RealCall realCall2 = this.k;
        realCall2.j.j(realCall2, realConnection);
        return new ReusePlan(realConnection);
    }
}
