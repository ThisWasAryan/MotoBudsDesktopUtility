package okhttp3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/EventListener;", "", "Factory", "Companion", "AggregateEventListener", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class EventListener {
    public static final EventListener$Companion$NONE$1 a = new EventListener$Companion$NONE$1();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/EventListener$AggregateEventListener;", "Lokhttp3/EventListener;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class AggregateEventListener extends EventListener {
        @Override // okhttp3.EventListener
        public final void A(Call call, Response response) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void B(Call call) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void C(RealCall realCall, IOException iOException) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void D(Call call, Response response) {
            call.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void E(Call call, Handshake handshake) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void F(Call call) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void a(Call call, Response response) {
            call.getClass();
            response.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void b(Call call, Response response) {
            call.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void c(RealCall realCall) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void d(RealCall realCall, IOException iOException) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void e(RealCall realCall) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void f(RealCall realCall) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void g(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            inetSocketAddress.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void h(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, IOException iOException) {
            inetSocketAddress.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void i(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            inetSocketAddress.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void j(Call call, Connection connection) {
            connection.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void k(Call call, Connection connection) {
            connection.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void l(RealCall realCall, Dispatcher dispatcher) {
            dispatcher.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void m(RealCall realCall, Dispatcher dispatcher) {
            dispatcher.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void n(RealCall realCall, String str, List list) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void o(RealCall realCall, String str) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void p(RealCall realCall, Response response) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void q(RealCall realCall, HttpUrl httpUrl, List list) {
            httpUrl.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void r(RealCall realCall, HttpUrl httpUrl) {
            httpUrl.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void s(Call call, long j) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void t(Call call) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void u(Call call, IOException iOException) {
            iOException.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void v(Call call, Request request) {
            request.getClass();
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void w(Call call) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void x(Call call, long j) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void y(Call call) {
            throw null;
        }

        @Override // okhttp3.EventListener
        public final void z(Call call, IOException iOException) {
            iOException.getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/EventListener$Companion;", "", "Lokhttp3/EventListener;", "NONE", "Lokhttp3/EventListener;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lokhttp3/EventListener$Factory;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public interface Factory {
    }

    public void D(Call call, Response response) {
        call.getClass();
    }

    public void a(Call call, Response response) {
        call.getClass();
        response.getClass();
    }

    public void b(Call call, Response response) {
        call.getClass();
    }

    public void g(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        inetSocketAddress.getClass();
    }

    public void h(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, IOException iOException) {
        inetSocketAddress.getClass();
    }

    public void i(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        inetSocketAddress.getClass();
    }

    public void j(Call call, Connection connection) {
        connection.getClass();
    }

    public void k(Call call, Connection connection) {
        connection.getClass();
    }

    public void l(RealCall realCall, Dispatcher dispatcher) {
        dispatcher.getClass();
    }

    public void m(RealCall realCall, Dispatcher dispatcher) {
        dispatcher.getClass();
    }

    public void q(RealCall realCall, HttpUrl httpUrl, List list) {
        httpUrl.getClass();
    }

    public void r(RealCall realCall, HttpUrl httpUrl) {
        httpUrl.getClass();
    }

    public void u(Call call, IOException iOException) {
        iOException.getClass();
    }

    public void v(Call call, Request request) {
        request.getClass();
    }

    public void z(Call call, IOException iOException) {
        iOException.getClass();
    }

    public void B(Call call) {
    }

    public void F(Call call) {
    }

    public void c(RealCall realCall) {
    }

    public void e(RealCall realCall) {
    }

    public void f(RealCall realCall) {
    }

    public void t(Call call) {
    }

    public void w(Call call) {
    }

    public void y(Call call) {
    }

    public void A(Call call, Response response) {
    }

    public void C(RealCall realCall, IOException iOException) {
    }

    public void E(Call call, Handshake handshake) {
    }

    public void d(RealCall realCall, IOException iOException) {
    }

    public void o(RealCall realCall, String str) {
    }

    public void p(RealCall realCall, Response response) {
    }

    public void s(Call call, long j) {
    }

    public void x(Call call, long j) {
    }

    public void n(RealCall realCall, String str, List list) {
    }
}
