package okhttp3.internal.connection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Socket;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/connection/Exchange;", "", "RequestBodySink", "ResponseBodySource", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class Exchange {
    public final RealCall a;
    public final EventListener b;
    public final ExchangeFinder c;
    public final ExchangeCodec d;
    public boolean e;
    public boolean f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/Exchange$RequestBodySink;", "Lokio/ForwardingSink;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class RequestBodySink extends ForwardingSink {
        public final long g;
        public final boolean h;
        public boolean i;
        public long j;
        public boolean k;
        public boolean l;
        public final /* synthetic */ Exchange m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(Exchange exchange, Sink sink, long j, boolean z) {
            super(sink);
            sink.getClass();
            this.m = exchange;
            this.g = j;
            this.h = z;
            this.k = z;
        }

        @Override // okio.ForwardingSink, okio.Sink
        public final void X0(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            if (this.l) {
                j.m("closed");
                return;
            }
            long j2 = this.g;
            if (j2 != -1 && this.j + j > j2) {
                StringBuilder sbI = wa.i(j2, "expected ", " bytes but received ");
                sbI.append(this.j + j);
                throw new ProtocolException(sbI.toString());
            }
            try {
                if (this.k) {
                    this.k = false;
                    Exchange exchange = this.m;
                    exchange.b.t(exchange.a);
                }
                this.f.X0(buffer, j);
                this.j += j;
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                iOExceptionA.getClass();
                throw iOExceptionA;
            }
        }

        public final IOException a(IOException iOException) {
            if (this.i) {
                return iOException;
            }
            this.i = true;
            return Exchange.a(this.m, this.j, this.h, iOException, 4);
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.l) {
                return;
            }
            this.l = true;
            long j = this.g;
            if (j != -1 && this.j != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                iOExceptionA.getClass();
                throw iOExceptionA;
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                iOExceptionA.getClass();
                throw iOExceptionA;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/connection/Exchange$ResponseBodySource;", "Lokio/ForwardingSource;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ResponseBodySource extends ForwardingSource {
        public final long g;
        public final boolean h;
        public long i;
        public boolean j;
        public boolean k;
        public boolean l;
        public final /* synthetic */ Exchange m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(Exchange exchange, Source source, long j, boolean z) {
            super(source);
            source.getClass();
            this.m = exchange;
            this.g = j;
            this.h = z;
            this.j = true;
            if (j == 0) {
                a(null);
            }
        }

        public final IOException a(IOException iOException) {
            if (this.k) {
                return iOException;
            }
            this.k = true;
            Exchange exchange = this.m;
            if (iOException == null && this.j) {
                this.j = false;
                exchange.b.y(exchange.a);
            }
            return Exchange.a(exchange, this.i, this.h, iOException, 8);
        }

        @Override // okio.ForwardingSource, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.l) {
                return;
            }
            this.l = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                iOExceptionA.getClass();
                throw iOExceptionA;
            }
        }

        @Override // okio.ForwardingSource, okio.Source
        public final long p1(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            if (this.l) {
                j.m("closed");
                return 0L;
            }
            try {
                long jP1 = this.f.p1(buffer, j);
                boolean z = this.j;
                Exchange exchange = this.m;
                if (z) {
                    this.j = false;
                    exchange.b.y(exchange.a);
                }
                if (jP1 == -1) {
                    a(null);
                    return -1L;
                }
                long j2 = this.i + jP1;
                long j3 = this.g;
                if (j3 == -1 || j2 <= j3) {
                    this.i = j2;
                    if (exchange.d.c()) {
                        a(null);
                    }
                    return jP1;
                }
                throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
            } catch (IOException e) {
                IOException iOExceptionA = a(e);
                iOExceptionA.getClass();
                throw iOExceptionA;
            }
        }
    }

    public Exchange(RealCall realCall, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        eventListener.getClass();
        exchangeFinder.getClass();
        this.a = realCall;
        this.b = eventListener;
        this.c = exchangeFinder;
        this.d = exchangeCodec;
    }

    public static IOException a(Exchange exchange, long j, boolean z, IOException iOException, int i) {
        RealCall realCall = exchange.a;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (i & 4) == 0;
        boolean z5 = (i & 8) == 0;
        EventListener eventListener = exchange.b;
        if (iOException != null) {
            exchange.f(iOException);
        }
        if (z5) {
            if (iOException != null) {
                eventListener.u(realCall, iOException);
            } else {
                eventListener.s(realCall, j);
            }
        }
        if (z4) {
            if (iOException != null) {
                eventListener.z(realCall, iOException);
            } else {
                eventListener.x(realCall, j);
            }
        }
        if (!z5 || z) {
            z2 = false;
        }
        if (z4 && !z) {
            z3 = true;
        }
        return realCall.j(exchange, z2, z3, (z4 && z) ? z2 : false, (z5 && z) ? z2 : z3, iOException);
    }

    public final Sink b(Request request, boolean z) {
        request.getClass();
        this.e = z;
        RequestBody requestBody = request.d;
        requestBody.getClass();
        long jA = requestBody.a();
        this.b.t(this.a);
        return new RequestBodySink(this, this.d.j(request, jA), jA, false);
    }

    public final RealConnection c() {
        ExchangeCodec.Carrier carrierI = this.d.getB();
        RealConnection realConnection = carrierI instanceof RealConnection ? (RealConnection) carrierI : null;
        if (realConnection != null) {
            return realConnection;
        }
        j.m("no connection for CONNECT tunnels");
        return null;
    }

    public final RealResponseBody d(Response response) throws IOException {
        Exchange exchange;
        ExchangeCodec exchangeCodec = this.d;
        try {
            String strB = response.k.b("Content-Type");
            if (strB == null) {
                strB = null;
            }
            long jH = exchangeCodec.h(response);
            exchange = this;
            try {
                return new RealResponseBody(strB, jH, new RealBufferedSource(new ResponseBodySource(exchange, exchangeCodec.d(response), jH, false)));
            } catch (IOException e) {
                e = e;
                IOException iOException = e;
                exchange.b.z(exchange.a, iOException);
                exchange.f(iOException);
                throw iOException;
            }
        } catch (IOException e2) {
            e = e2;
            exchange = this;
        }
    }

    public final Response.Builder e(boolean z) throws IOException {
        try {
            Response.Builder builderE = this.d.e(z);
            if (builderE == null) {
                return builderE;
            }
            builderE.n = this;
            return builderE;
        } catch (IOException e) {
            this.b.z(this.a, e);
            f(e);
            throw e;
        }
    }

    public final void f(IOException iOException) {
        this.f = true;
        this.d.getB().b(this.a, iOException);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [okhttp3.internal.connection.Exchange$upgradeToSocket$1] */
    public final Exchange$upgradeToSocket$1 g() throws SocketException {
        RealCall realCall = this.a;
        if (realCall.p) {
            j.m("Check failed.");
            return null;
        }
        realCall.p = true;
        realCall.k.j();
        synchronized (realCall) {
            if (realCall.x == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (realCall.t || realCall.u) {
                throw new IllegalStateException("Check failed.");
            }
            if (realCall.r) {
                throw new IllegalStateException("Check failed.");
            }
            if (!realCall.s) {
                throw new IllegalStateException("Check failed.");
            }
            realCall.s = false;
            realCall.t = true;
            realCall.u = true;
        }
        ExchangeCodec.Carrier carrierI = this.d.getB();
        carrierI.getClass();
        RealConnection realConnection = (RealConnection) carrierI;
        realConnection.j.setSoTimeout(0);
        realConnection.e();
        return new Socket() { // from class: okhttp3.internal.connection.Exchange$upgradeToSocket$1
            public final Exchange.RequestBodySink f;
            public final Exchange.ResponseBodySource g;

            {
                ExchangeCodec exchangeCodec = this.h.d;
                this.f = new Exchange.RequestBodySink(this.h, exchangeCodec.g().a(), -1L, true);
                this.g = new Exchange.ResponseBodySource(this.h, exchangeCodec.g().b(), -1L, true);
            }

            @Override // okio.Socket
            public final Sink a() {
                return this.f;
            }

            @Override // okio.Socket
            public final Source b() {
                return this.g;
            }

            @Override // okio.Socket
            public final void cancel() {
                this.h.d.cancel();
            }
        };
    }
}
