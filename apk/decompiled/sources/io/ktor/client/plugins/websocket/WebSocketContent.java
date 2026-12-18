package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.util.CryptoKt;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSocketContent;", "Lio/ktor/client/request/ClientUpgradeContent;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class WebSocketContent extends ClientUpgradeContent {
    public final HeadersImpl b;

    public WebSocketContent() {
        String strA = Base64.a(Base64.e, CryptoKt.a());
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.d("Upgrade", "websocket");
        headersBuilder.d("Connection", "Upgrade");
        headersBuilder.d("Sec-WebSocket-Key", strA);
        headersBuilder.d("Sec-WebSocket-Version", "13");
        this.b = headersBuilder.l();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c */
    public final Headers getE() {
        return this.b;
    }

    public final String toString() {
        return "WebSocketContent";
    }
}
