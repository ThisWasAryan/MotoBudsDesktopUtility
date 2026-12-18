package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/websocket/DelegatingClientWebSocketSession;", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DelegatingClientWebSocketSession implements ClientWebSocketSession, WebSocketSession {
    public final /* synthetic */ WebSocketSession f;

    public DelegatingClientWebSocketSession(HttpClientCall httpClientCall, WebSocketSession webSocketSession) {
        httpClientCall.getClass();
        webSocketSession.getClass();
        this.f = webSocketSession;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final void A1(long j) {
        this.f.A1(j);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: G1 */
    public final long getF() {
        return this.f.getF();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object T(Frame.Close close, Continuation continuation) {
        return this.f.T(close, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final ReceiveChannel c() {
        return this.f.c();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final Object g(Continuation continuation) {
        return this.f.g(continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getK() {
        return this.f.getK();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public final SendChannel r0() {
        return this.f.r0();
    }
}
