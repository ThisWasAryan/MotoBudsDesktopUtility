package okhttp3.internal.http1;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.BufferedSocket;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec;", "Lokhttp3/internal/http/ExchangeCodec;", "KnownLengthSink", "ChunkedSink", "AbstractSource", "FixedLengthSource", "ChunkedSource", "UnknownLengthSource", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Http1ExchangeCodec implements ExchangeCodec {
    public static final Headers f;
    public final OkHttpClient a;
    public final ExchangeCodec.Carrier b;
    public final BufferedSocket c;
    public int d;
    public final HeadersReader e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b¢\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokio/Source;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public abstract class AbstractSource implements Source {
        public final HttpUrl f;
        public final ForwardingTimeout g;
        public boolean h;
        public final /* synthetic */ Http1ExchangeCodec i;

        public AbstractSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            httpUrl.getClass();
            this.i = http1ExchangeCodec;
            this.f = httpUrl;
            this.g = new ForwardingTimeout(http1ExchangeCodec.c.b().getG());
        }

        public final void a(Headers headers) {
            OkHttpClient okHttpClient;
            CookieJar cookieJar;
            headers.getClass();
            Http1ExchangeCodec http1ExchangeCodec = this.i;
            int i = http1ExchangeCodec.d;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                throw new IllegalStateException("state: " + http1ExchangeCodec.d);
            }
            ForwardingTimeout forwardingTimeout = this.g;
            Timeout timeout = forwardingTimeout.e;
            forwardingTimeout.e = Timeout.d;
            timeout.a();
            timeout.b();
            http1ExchangeCodec.d = 6;
            if (headers.size() <= 0 || (okHttpClient = http1ExchangeCodec.a) == null || (cookieJar = okHttpClient.j) == null) {
                return;
            }
            HttpHeaders.d(cookieJar, this.f, headers);
        }

        @Override // okio.Source
        public long p1(Buffer buffer, long j) throws IOException {
            Http1ExchangeCodec http1ExchangeCodec = this.i;
            buffer.getClass();
            try {
                return http1ExchangeCodec.c.b().p1(buffer, j);
            } catch (IOException e) {
                http1ExchangeCodec.b.e();
                a(Http1ExchangeCodec.f);
                throw e;
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSink;", "Lokio/Sink;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ChunkedSink implements Sink {
        public final ForwardingTimeout f;
        public boolean g;

        public ChunkedSink() {
            this.f = new ForwardingTimeout(Http1ExchangeCodec.this.c.a().getG());
        }

        @Override // okio.Sink
        public final void X0(Buffer buffer, long j) {
            buffer.getClass();
            if (this.g) {
                j.m("closed");
                return;
            }
            if (j == 0) {
                return;
            }
            BufferedSink bufferedSinkA = Http1ExchangeCodec.this.c.a();
            bufferedSinkA.Z0(j);
            bufferedSinkA.M0("\r\n");
            bufferedSinkA.X0(buffer, j);
            bufferedSinkA.M0("\r\n");
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            Http1ExchangeCodec.this.c.a().M0("0\r\n\r\n");
            ForwardingTimeout forwardingTimeout = this.f;
            Timeout timeout = forwardingTimeout.e;
            forwardingTimeout.e = Timeout.d;
            timeout.a();
            timeout.b();
            Http1ExchangeCodec.this.d = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public final synchronized void flush() {
            if (this.g) {
                return;
            }
            Http1ExchangeCodec.this.c.a().flush();
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ChunkedSource extends AbstractSource {
        public long j;
        public boolean k;
        public final /* synthetic */ Http1ExchangeCodec l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super(http1ExchangeCodec, httpUrl);
            httpUrl.getClass();
            this.l = http1ExchangeCodec;
            this.j = -1L;
            this.k = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zG;
            if (this.h) {
                return;
            }
            if (this.k) {
                TimeZone timeZone = _UtilJvmKt.a;
                TimeUnit.MILLISECONDS.getClass();
                try {
                    zG = _UtilJvmKt.g(this, 100);
                } catch (IOException unused) {
                    zG = false;
                }
                if (!zG) {
                    this.l.b.e();
                    a(Http1ExchangeCodec.f);
                }
            }
            this.h = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
        
            if (r16.k == false) goto L37;
         */
        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long p1(okio.Buffer r17, long r18) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 294
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http1.Http1ExchangeCodec.ChunkedSource.p1(okio.Buffer, long):long");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$Companion;", "", "", "NO_CHUNK_YET", "J", "", "STATE_IDLE", "I", "STATE_OPEN_REQUEST_BODY", "STATE_WRITING_REQUEST_BODY", "STATE_READ_RESPONSE_HEADERS", "STATE_OPEN_RESPONSE_BODY", "STATE_READING_RESPONSE_BODY", "STATE_CLOSED", "Lokhttp3/Headers;", "TRAILERS_RESPONSE_BODY_TRUNCATED", "Lokhttp3/Headers;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$FixedLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class FixedLengthSource extends AbstractSource {
        public long j;
        public final /* synthetic */ Http1ExchangeCodec k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedLengthSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl, long j) {
            super(http1ExchangeCodec, httpUrl);
            httpUrl.getClass();
            this.k = http1ExchangeCodec;
            this.j = j;
            if (j == 0) {
                a(Headers.g);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zG;
            if (this.h) {
                return;
            }
            if (this.j != 0) {
                TimeZone timeZone = _UtilJvmKt.a;
                TimeUnit.MILLISECONDS.getClass();
                try {
                    zG = _UtilJvmKt.g(this, 100);
                } catch (IOException unused) {
                    zG = false;
                }
                if (!zG) {
                    this.k.b.e();
                    a(Http1ExchangeCodec.f);
                }
            }
            this.h = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public final long p1(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            if (j < 0) {
                j.v(e3.f(j, "byteCount < 0: "));
                return 0L;
            }
            if (this.h) {
                j.m("closed");
                return 0L;
            }
            long j2 = this.j;
            if (j2 == 0) {
                return -1L;
            }
            long jP1 = super.p1(buffer, Math.min(j2, j));
            if (jP1 == -1) {
                this.k.b.e();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(Http1ExchangeCodec.f);
                throw protocolException;
            }
            long j3 = this.j - jP1;
            this.j = j3;
            if (j3 == 0) {
                a(Headers.g);
            }
            return jP1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$KnownLengthSink;", "Lokio/Sink;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class KnownLengthSink implements Sink {
        public final ForwardingTimeout f;
        public boolean g;

        public KnownLengthSink() {
            this.f = new ForwardingTimeout(Http1ExchangeCodec.this.c.a().getG());
        }

        @Override // okio.Sink
        public final void X0(Buffer buffer, long j) {
            buffer.getClass();
            if (this.g) {
                j.m("closed");
            } else {
                _UtilCommonKt.a(buffer.g, 0L, j);
                Http1ExchangeCodec.this.c.a().X0(buffer, j);
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            Headers headers = Http1ExchangeCodec.f;
            ForwardingTimeout forwardingTimeout = this.f;
            Timeout timeout = forwardingTimeout.e;
            forwardingTimeout.e = Timeout.d;
            timeout.a();
            timeout.b();
            Http1ExchangeCodec.this.d = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
            if (this.g) {
                return;
            }
            Http1ExchangeCodec.this.c.a().flush();
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: q */
        public final Timeout getG() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/http1/Http1ExchangeCodec$UnknownLengthSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec$AbstractSource;", "Lokhttp3/internal/http1/Http1ExchangeCodec;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class UnknownLengthSource extends AbstractSource {
        public boolean j;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.h) {
                return;
            }
            if (!this.j) {
                a(Http1ExchangeCodec.f);
            }
            this.h = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public final long p1(Buffer buffer, long j) throws IOException {
            buffer.getClass();
            if (j < 0) {
                j.v(e3.f(j, "byteCount < 0: "));
                return 0L;
            }
            if (this.h) {
                j.m("closed");
                return 0L;
            }
            if (this.j) {
                return -1L;
            }
            long jP1 = super.p1(buffer, j);
            if (jP1 != -1) {
                return jP1;
            }
            this.j = true;
            a(Headers.g);
            return -1L;
        }
    }

    static {
        Headers headers = Headers.g;
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            j.x("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                j.x("Headers cannot be null");
                return;
            }
            strArr2[i2] = StringsKt.f0(strArr[i2]).toString();
        }
        int iA = ProgressionUtilKt.a(0, strArr2.length - 1, 2);
        if (iA >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                _HeadersCommonKt.b(str);
                _HeadersCommonKt.c(str2, str);
                if (i == iA) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        f = new Headers(strArr2);
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, ExchangeCodec.Carrier carrier, BufferedSocket bufferedSocket) {
        bufferedSocket.getClass();
        this.a = okHttpClient;
        this.b = carrier;
        this.c = bufferedSocket;
        this.e = new HeadersReader(bufferedSocket.b());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        this.c.a().flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(Request request) {
        request.getClass();
        Proxy.Type type = this.b.getO().b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(request.b);
        sb.append(' ');
        HttpUrl httpUrl = request.a;
        if (Intrinsics.a(httpUrl.a, "https") || type != Proxy.Type.HTTP) {
            sb.append(RequestLine.a(httpUrl));
        } else {
            sb.append(httpUrl);
        }
        sb.append(" HTTP/1.1");
        m(request.c, sb.toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final boolean c() {
        return this.d == 6;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.b.cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Source d(Response response) {
        Request request = response.f;
        if (!HttpHeaders.a(response)) {
            return k(request.a, 0L);
        }
        String strB = response.k.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            HttpUrl httpUrl = request.a;
            if (this.d == 4) {
                this.d = 5;
                return new ChunkedSource(this, httpUrl);
            }
            h9.r(this.d, "state: ");
            return null;
        }
        long jE = _UtilJvmKt.e(response);
        if (jE != -1) {
            return k(request.a, jE);
        }
        HttpUrl httpUrl2 = request.a;
        if (this.d != 4) {
            h9.r(this.d, "state: ");
            return null;
        }
        this.d = 5;
        this.b.e();
        httpUrl2.getClass();
        return new UnknownLengthSource(this, httpUrl2);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder e(boolean z) throws IOException {
        HeadersReader headersReader = this.e;
        int i = this.d;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            h9.r(this.d, "state: ");
            return null;
        }
        try {
            String strU0 = headersReader.a.u0(headersReader.b);
            headersReader.b -= (long) strU0.length();
            StatusLine statusLineA = StatusLine.Companion.a(strU0);
            int i2 = statusLineA.b;
            Response.Builder builder = new Response.Builder();
            Protocol protocol = statusLineA.a;
            protocol.getClass();
            builder.b = protocol;
            builder.c = i2;
            String str = statusLineA.c;
            str.getClass();
            builder.d = str;
            Headers.Builder builder2 = new Headers.Builder();
            while (true) {
                String strU1 = headersReader.a.u0(headersReader.b);
                headersReader.b -= (long) strU1.length();
                if (strU1.length() == 0) {
                    break;
                }
                int iY = StringsKt.y(strU1, ':', 1, 4);
                if (iY != -1) {
                    _HeadersCommonKt.a(builder2, strU1.substring(0, iY), strU1.substring(iY + 1));
                } else if (strU1.charAt(0) == ':') {
                    _HeadersCommonKt.a(builder2, "", strU1.substring(1));
                } else {
                    _HeadersCommonKt.a(builder2, "", strU1);
                }
            }
            builder.f = builder2.a().e();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.d = 3;
                return builder;
            }
            if (102 > i2 || i2 >= 200) {
                this.d = 4;
                return builder;
            }
            this.d = 3;
            return builder;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.getO().a.h.f()), e);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void f() {
        this.c.a().flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Socket g() {
        return this.c;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long h(Response response) {
        if (!HttpHeaders.a(response)) {
            return 0L;
        }
        String strB = response.k.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            return -1L;
        }
        return _UtilJvmKt.e(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    /* JADX INFO: renamed from: i, reason: from getter */
    public final ExchangeCodec.Carrier getB() {
        return this.b;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Sink j(Request request, long j) throws ProtocolException {
        request.getClass();
        RequestBody requestBody = request.d;
        if (requestBody != null && requestBody.c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(request.c.b("Transfer-Encoding"))) {
            if (this.d == 1) {
                this.d = 2;
                return new ChunkedSink();
            }
            h9.r(this.d, "state: ");
            return null;
        }
        if (j == -1) {
            j.m("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.d == 1) {
            this.d = 2;
            return new KnownLengthSink();
        }
        h9.r(this.d, "state: ");
        return null;
    }

    public final Source k(HttpUrl httpUrl, long j) {
        if (this.d == 4) {
            this.d = 5;
            return new FixedLengthSource(this, httpUrl, j);
        }
        h9.r(this.d, "state: ");
        return null;
    }

    public final void l(Response response) {
        long jE = _UtilJvmKt.e(response);
        if (jE == -1) {
            return;
        }
        Source sourceK = k(response.f.a, jE);
        _UtilJvmKt.g(sourceK, Integer.MAX_VALUE);
        ((FixedLengthSource) sourceK).close();
    }

    public final void m(Headers headers, String str) {
        headers.getClass();
        if (this.d != 0) {
            h9.r(this.d, "state: ");
            return;
        }
        BufferedSocket bufferedSocket = this.c;
        bufferedSocket.a().M0(str).M0("\r\n");
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            bufferedSocket.a().M0(headers.c(i)).M0(": ").M0(headers.g(i)).M0("\r\n");
        }
        bufferedSocket.a().M0("\r\n");
        this.d = 1;
    }
}
