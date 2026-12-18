package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/ClientSSESessionWithDeserialization;", "Lio/ktor/client/plugins/sse/SSESessionWithDeserialization;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ClientSSESessionWithDeserialization implements SSESessionWithDeserialization {
    public final /* synthetic */ SSEKt$SSE$2$2$clientSSESession$1$1 f;
    public final HttpClientCall g;

    public ClientSSESessionWithDeserialization(HttpClientCall httpClientCall, SSEKt$SSE$2$2$clientSSESession$1$1 sSEKt$SSE$2$2$clientSSESession$1$1) {
        httpClientCall.getClass();
        this.f = sSEKt$SSE$2$2$clientSSESession$1$1;
        this.g = httpClientCall;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return this.f.g;
    }
}
