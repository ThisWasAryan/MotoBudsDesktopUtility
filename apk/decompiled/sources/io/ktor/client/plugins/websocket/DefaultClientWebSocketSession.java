package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", "Lio/ktor/websocket/DefaultWebSocketSession;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DefaultClientWebSocketSession implements ClientWebSocketSession, DefaultWebSocketSession {
    public final /* synthetic */ DefaultWebSocketSession f;

    public DefaultClientWebSocketSession(HttpClientCall httpClientCall, DefaultWebSocketSession defaultWebSocketSession) {
        httpClientCall.getClass();
        this.f = defaultWebSocketSession;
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

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public final void T0(List list) {
        this.f.T0(list);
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
