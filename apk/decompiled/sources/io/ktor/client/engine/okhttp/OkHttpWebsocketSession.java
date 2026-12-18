package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.plugins.websocket.WebSocketException;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.http.HttpStatusCode;
import io.ktor.websocket.ChannelConfig;
import io.ktor.websocket.ChannelOverflow;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import io.ktor.websocket.FrameType;
import io.ktor.websocket.NonDisposableHandle;
import io.ktor.websocket.WebSocketChannelsConfig;
import io.ktor.websocket.WebSocketChannelsConfigKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.ws.RealWebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpWebsocketSession;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lokhttp3/WebSocketListener;", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OkHttpWebsocketSession extends WebSocketListener implements DefaultWebSocketSession {
    public final WebSocket.Factory f;
    public final CoroutineContext g;
    public final CompletableDeferred h;
    public final CompletableDeferred i;
    public final Channel j;
    public final Channel k;
    public final CompletableDeferred l;
    public final Job m;

    public OkHttpWebsocketSession(OkHttpClient okHttpClient, OkHttpClient okHttpClient2, Request request, CoroutineContext coroutineContext, WebSockets webSockets) {
        okHttpClient.getClass();
        okHttpClient2.getClass();
        request.getClass();
        coroutineContext.getClass();
        webSockets.getClass();
        this.f = okHttpClient2;
        this.g = coroutineContext;
        this.h = CompletableDeferredKt.a(null);
        this.i = CompletableDeferredKt.a(null);
        WebSocketChannelsConfig webSocketChannelsConfig = webSockets.c;
        ChannelConfig channelConfig = webSocketChannelsConfig.a;
        channelConfig.getClass();
        ChannelOverflow[] channelOverflowArr = ChannelOverflow.f;
        if (channelConfig.a != Integer.MAX_VALUE) {
            j.x("OkHttp does not support SUSPEND overflow strategy for incoming channel");
            throw null;
        }
        Channel.Factory factory = Channel.e;
        this.j = WebSocketChannelsConfigKt.a(factory, channelConfig);
        this.k = WebSocketChannelsConfigKt.a(factory, webSocketChannelsConfig.b);
        this.l = CompletableDeferredKt.a(null);
        this.m = BuildersKt.c(this, null, null, new OkHttpWebsocketSession$writeJob$1(this, request, null), 3);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void A1(long j) {
        throw new WebSocketException("Max frame size switch is not supported in OkHttp engine.", null);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: G1 */
    public final long getF() {
        return Long.MAX_VALUE;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public final void T0(List list) {
        if (list.isEmpty()) {
            return;
        }
        j.x("Extensions are not supported.");
    }

    @Override // okhttp3.WebSocketListener
    public final void a(RealWebSocket realWebSocket, int i, String str) {
        Object objValueOf;
        realWebSocket.getClass();
        str.getClass();
        short s = (short) i;
        this.l.b1(new CloseReason(s, str));
        this.j.o(null);
        StringBuilder sb = new StringBuilder("WebSocket session closed with code ");
        CloseReason.Codes.g.getClass();
        CloseReason.Codes codes = (CloseReason.Codes) CloseReason.Codes.h.get(Short.valueOf(s));
        if (codes == null || (objValueOf = codes.toString()) == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        sb.append('.');
        CancellationException cancellationException = new CancellationException(sb.toString());
        this.k.o(cancellationException);
        ((JobSupport) this.m).B(cancellationException);
    }

    @Override // okhttp3.WebSocketListener
    public final void b(RealWebSocket realWebSocket, int i, String str) {
        short s = (short) i;
        this.l.b1(new CloseReason(s, str));
        this.k.t(new Frame.Close(new CloseReason(s, str)));
        this.j.o(null);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final ReceiveChannel c() {
        return this.j;
    }

    @Override // okhttp3.WebSocketListener
    public final void d(RealWebSocket realWebSocket, Exception exc, Response response) {
        realWebSocket.getClass();
        Integer numValueOf = response != null ? Integer.valueOf(response.i) : null;
        int i = HttpStatusCode.q.f;
        Channel channel = this.k;
        Channel channel2 = this.j;
        CompletableDeferred completableDeferred = this.i;
        if (numValueOf != null && numValueOf.intValue() == i) {
            completableDeferred.b1(response);
            channel2.o(null);
            channel.o(null);
        } else {
            completableDeferred.f(exc);
            this.l.f(exc);
            channel2.o(exc);
            channel.o(exc);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void e(RealWebSocket realWebSocket, String str) {
        byte[] bytes = str.getBytes(Charsets.a);
        bytes.getClass();
        this.j.t(new Frame.Text(true, FrameType.k, bytes, NonDisposableHandle.f, false, false, false));
    }

    @Override // okhttp3.WebSocketListener
    public final void f(RealWebSocket realWebSocket, ByteString byteString) {
        byteString.getClass();
        this.j.t(new Frame.Binary(true, byteString.t(), false, false, false));
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object g(Continuation continuation) {
        return Unit.a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.g;
    }

    @Override // okhttp3.WebSocketListener
    public final void h(WebSocket webSocket, Response response) {
        this.i.b1(response);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final SendChannel r0() {
        return this.k;
    }
}
