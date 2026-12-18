package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/client/plugins/sse/SSEKt$SSE$2$2$clientSSESession$1$1", "Lio/ktor/client/plugins/sse/SSESessionWithDeserialization;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SSEKt$SSE$2$2$clientSSESession$1$1 implements SSESessionWithDeserialization {
    public final Function2 f;
    public final CoroutineContext g;
    public final /* synthetic */ SSESession h;

    public SSEKt$SSE$2$2$clientSSESession$1$1(SSESession sSESession, Function2 function2) {
        this.h = sSESession;
        sSESession.c();
        this.f = function2;
        this.g = sSESession.getG();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getG() {
        return this.g;
    }
}
