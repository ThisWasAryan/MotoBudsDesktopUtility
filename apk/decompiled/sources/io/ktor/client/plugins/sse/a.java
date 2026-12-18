package io.ktor.client.plugins.sse;

import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponsePipeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        Logger logger = SSEKt.a;
        clientPluginBuilder.getClass();
        SSEConfig sSEConfig = (SSEConfig) clientPluginBuilder.b;
        clientPluginBuilder.a(AfterRender.a, new SSEKt$SSE$2$1(clientPluginBuilder, sSEConfig.a, sSEConfig.b, null));
        clientPluginBuilder.a.j.g(HttpResponsePipeline.i, new SSEKt$SSE$2$2(3, null));
        return Unit.a;
    }
}
