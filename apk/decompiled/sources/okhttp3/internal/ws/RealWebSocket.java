package okhttp3.internal.ws;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.qa;
import defpackage.wa;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.BufferedSocketKt$asBufferedSocket$1;
import okhttp3.internal.connection.RealCall;
import okio.Buffer;
import okio.ByteString;
import okio.Socket;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket;", "Lokhttp3/WebSocket;", "Lokhttp3/internal/ws/WebSocketReader$FrameCallback;", "Lokhttp3/internal/concurrent/Lockable;", "Message", "Close", "WriterTask", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback, Lockable {
    public static final List C = CollectionsKt.G(Protocol.HTTP_1_1);
    public int A;
    public boolean B;
    public final WebSocketListener f;
    public final Random g;
    public final long h;
    public WebSocketExtensions i;
    public final long j;
    public final long k;
    public final String l;
    public RealCall m;
    public Task n;
    public WebSocketReader o;
    public WebSocketWriter p;
    public final TaskQueue q;
    public String r;
    public BufferedSocketKt$asBufferedSocket$1 s;
    public final ArrayDeque t;
    public final ArrayDeque u;
    public long v;
    public boolean w;
    public int x;
    public String y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Close;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Close {
        public final int a;
        public final ByteString b;
        public final long c;

        public Close(int i, long j, ByteString byteString) {
            this.a = i;
            this.b = byteString;
            this.c = j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Companion;", "", "", "Lokhttp3/Protocol;", "ONLY_HTTP1", "Ljava/util/List;", "", "MAX_QUEUE_SIZE", "J", "CANCEL_AFTER_CLOSE_MILLIS", "DEFAULT_MINIMUM_DEFLATE_SIZE", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$Message;", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Message {
        public final int a;
        public final ByteString b;

        public Message(int i, ByteString byteString) {
            this.a = i;
            this.b = byteString;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokhttp3/internal/ws/RealWebSocket$WriterTask;", "Lokhttp3/internal/concurrent/Task;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public final class WriterTask extends Task {
        public WriterTask() {
            super(l.p(new StringBuilder(), RealWebSocket.this.r, " writer"), true);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            RealWebSocket realWebSocket = RealWebSocket.this;
            try {
                return realWebSocket.n() ? 0L : -1L;
            } catch (IOException e) {
                RealWebSocket.j(realWebSocket, e, null, 2);
                return -1L;
            }
        }
    }

    public RealWebSocket(TaskRunner taskRunner, Request request, WebSocketListener webSocketListener, Random random, long j, long j2, long j3) {
        taskRunner.getClass();
        request.getClass();
        webSocketListener.getClass();
        this.f = webSocketListener;
        this.g = random;
        this.h = j;
        this.i = null;
        this.j = j2;
        this.k = j3;
        this.q = taskRunner.d();
        this.t = new ArrayDeque();
        this.u = new ArrayDeque();
        this.x = -1;
        String str = request.b;
        if (!"GET".equals(str)) {
            j.v(l.j("Request must be GET: ", str));
            throw null;
        }
        ByteString byteString = ByteString.i;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.l = ByteString.Companion.c(bArr).a();
    }

    public static void j(RealWebSocket realWebSocket, Exception exc, Response response, int i) {
        WebSocketWriter webSocketWriter;
        if ((i & 2) != 0) {
            response = null;
        }
        boolean z = (i & 4) == 0;
        realWebSocket.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (realWebSocket) {
            try {
                if (realWebSocket.z) {
                    return;
                }
                realWebSocket.z = true;
                BufferedSocketKt$asBufferedSocket$1 bufferedSocketKt$asBufferedSocket$1 = realWebSocket.s;
                WebSocketWriter webSocketWriter2 = realWebSocket.p;
                objectRef.f = webSocketWriter2;
                realWebSocket.p = null;
                if (!z && webSocketWriter2 != null) {
                    TaskQueue.c(realWebSocket.q, realWebSocket.r + " writer close", 0L, new qa(5, objectRef), 2);
                }
                realWebSocket.q.f();
                try {
                    realWebSocket.f.d(realWebSocket, exc, response);
                } finally {
                    if (bufferedSocketKt$asBufferedSocket$1 != null) {
                        bufferedSocketKt$asBufferedSocket$1.cancel();
                    }
                    if (z && (webSocketWriter = (WebSocketWriter) objectRef.f) != null) {
                        _UtilCommonKt.b(webSocketWriter);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.WebSocket
    public final boolean a(ByteString byteString) {
        return m(2, byteString);
    }

    @Override // okhttp3.WebSocket
    public final boolean b(String str) {
        ByteString byteString = ByteString.i;
        return m(1, ByteString.Companion.b(str));
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void c(ByteString byteString) {
        byteString.getClass();
        this.f.f(this, byteString);
    }

    @Override // okhttp3.WebSocket
    public final void cancel() {
        RealCall realCall = this.m;
        realCall.getClass();
        realCall.cancel();
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void d(String str) {
        this.f.e(this, str);
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void e(ByteString byteString) {
        try {
            byteString.getClass();
            if (!this.z && (!this.w || !this.u.isEmpty())) {
                this.t.add(byteString);
                l();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.WebSocket
    public final boolean f(int i, String str) {
        ByteString byteStringB;
        long j = this.k;
        synchronized (this) {
            try {
                String strA = WebSocketProtocol.a(i);
                if (strA != null) {
                    throw new IllegalArgumentException(strA.toString());
                }
                if (str != null) {
                    ByteString byteString = ByteString.i;
                    byteStringB = ByteString.Companion.b(str);
                    if (byteStringB.f.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                } else {
                    byteStringB = null;
                }
                if (!this.z && !this.w) {
                    this.w = true;
                    this.u.add(new Close(i, j, byteStringB));
                    l();
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void g(ByteString byteString) {
        byteString.getClass();
        this.B = false;
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void h(int i, String str) {
        if (i == -1) {
            j.x("Failed requirement.");
            return;
        }
        synchronized (this) {
            if (this.x != -1) {
                throw new IllegalStateException("already closed");
            }
            this.x = i;
            this.y = str;
        }
        this.f.b(this, i, str);
    }

    public final Socket i(Response response) throws ProtocolException {
        Headers headers = response.k;
        int i = response.i;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(l.o(sb, response.h, '\''));
        }
        String strB = headers.b("Connection");
        if (strB == null) {
            strB = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strB)) {
            throw new ProtocolException(wa.c('\'', "Expected 'Connection' header value 'Upgrade' but was '", strB));
        }
        String strB2 = headers.b("Upgrade");
        if (strB2 == null) {
            strB2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strB2)) {
            throw new ProtocolException(wa.c('\'', "Expected 'Upgrade' header value 'websocket' but was '", strB2));
        }
        String strB3 = headers.b("Sec-WebSocket-Accept");
        String str = strB3 != null ? strB3 : null;
        ByteString byteString = ByteString.i;
        String strA = ByteString.Companion.b(this.l + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c("SHA-1").a();
        if (Intrinsics.a(strA, str)) {
            Socket socket = response.m;
            if (socket != null) {
                return socket;
            }
            throw new ProtocolException("Web Socket socket missing: bad interceptor?");
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + str + '\'');
    }

    public final void k() {
        int i;
        String str;
        WebSocketReader webSocketReader;
        boolean z;
        synchronized (this) {
            try {
                i = this.x;
                str = this.y;
                webSocketReader = this.o;
                this.o = null;
                if (this.w && this.u.isEmpty()) {
                    WebSocketWriter webSocketWriter = this.p;
                    if (webSocketWriter != null) {
                        this.p = null;
                        TaskQueue.c(this.q, this.r + " writer close", 0L, new qa(4, webSocketWriter), 2);
                    }
                    this.q.f();
                }
                z = (this.z || this.p != null || this.x == -1) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            WebSocketListener webSocketListener = this.f;
            str.getClass();
            webSocketListener.a(this, i, str);
        }
        if (webSocketReader != null) {
            _UtilCommonKt.b(webSocketReader);
        }
    }

    public final void l() {
        TimeZone timeZone = _UtilJvmKt.a;
        Task task = this.n;
        if (task != null) {
            this.q.d(task, 0L);
        }
    }

    public final synchronized boolean m(int i, ByteString byteString) {
        if (!this.z && !this.w) {
            long j = this.v;
            byte[] bArr = byteString.f;
            if (((long) bArr.length) + j > 16777216) {
                f(1001, null);
                return false;
            }
            this.v = j + ((long) bArr.length);
            this.u.add(new Message(i, byteString));
            l();
            return true;
        }
        return false;
    }

    public final boolean n() {
        String str;
        int i;
        WebSocketWriter webSocketWriter;
        String strA;
        synchronized (this) {
            try {
                boolean z = false;
                if (this.z) {
                    return false;
                }
                WebSocketWriter webSocketWriter2 = this.p;
                Object objPoll = this.t.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.u.poll();
                    if (objPoll2 instanceof Close) {
                        i = this.x;
                        str = this.y;
                        if (i != -1) {
                            webSocketWriter = this.p;
                            this.p = null;
                            if (webSocketWriter != null && this.o == null) {
                                z = true;
                            }
                            this.q.f();
                        } else {
                            long j = ((Close) objPoll2).c;
                            TaskQueue.c(this.q, this.r + " cancel", TimeUnit.MILLISECONDS.toNanos(j), new qa(3, this), 4);
                            webSocketWriter = null;
                        }
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        str = null;
                        i = -1;
                        webSocketWriter = null;
                    }
                    obj = objPoll2;
                } else {
                    str = null;
                    i = -1;
                    webSocketWriter = null;
                }
                try {
                    if (objPoll != null) {
                        webSocketWriter2.getClass();
                        webSocketWriter2.a(10, (ByteString) objPoll);
                    } else if (obj instanceof Message) {
                        webSocketWriter2.getClass();
                        webSocketWriter2.c(((Message) obj).a, ((Message) obj).b);
                        synchronized (this) {
                            this.v -= (long) ((Message) obj).b.f.length;
                        }
                    } else {
                        if (!(obj instanceof Close)) {
                            throw new AssertionError();
                        }
                        webSocketWriter2.getClass();
                        int i2 = ((Close) obj).a;
                        ByteString byteString = ((Close) obj).b;
                        ByteString byteStringI = ByteString.i;
                        if (i2 != 0 || byteString != null) {
                            if (i2 != 0 && (strA = WebSocketProtocol.a(i2)) != null) {
                                throw new IllegalArgumentException(strA.toString());
                            }
                            Buffer buffer = new Buffer();
                            buffer.x0(i2);
                            if (byteString != null) {
                                buffer.g0(byteString);
                            }
                            byteStringI = buffer.I(buffer.g);
                        }
                        try {
                            webSocketWriter2.a(8, byteStringI);
                            webSocketWriter2.m = true;
                            if (z) {
                                WebSocketListener webSocketListener = this.f;
                                str.getClass();
                                webSocketListener.a(this, i, str);
                            }
                        } catch (Throwable th) {
                            webSocketWriter2.m = true;
                            throw th;
                        }
                    }
                    if (webSocketWriter != null) {
                        _UtilCommonKt.b(webSocketWriter);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (webSocketWriter != null) {
                        _UtilCommonKt.b(webSocketWriter);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
