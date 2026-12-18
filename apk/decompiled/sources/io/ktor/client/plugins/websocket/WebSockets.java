package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import io.ktor.websocket.WebSocketChannelsConfig;
import io.ktor.websocket.WebSocketExtensionsConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets;", "", "Config", "Plugin", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WebSockets {
    public static final Plugin d = new Plugin();
    public static final AttributeKey e;
    public final long a;
    public final WebSocketExtensionsConfig b;
    public final WebSocketChannelsConfig c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @KtorDsl
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets$Config;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Config {
        public final WebSocketExtensionsConfig a = new WebSocketExtensionsConfig();
        public final WebSocketChannelsConfig b = new WebSocketChannelsConfig();
        public final long c = 2147483647L;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/websocket/WebSockets$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/websocket/WebSockets$Config;", "Lio/ktor/client/plugins/websocket/WebSockets;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Plugin implements HttpClientPlugin<Config, WebSockets> {
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final void a(Object obj, HttpClient httpClient) {
            WebSockets webSockets = (WebSockets) obj;
            webSockets.getClass();
            httpClient.getClass();
            boolean zContains = httpClient.f.getK().contains(WebSocketExtensionsCapability.a);
            httpClient.i.g(HttpRequestPipeline.j, new WebSockets$Plugin$install$1(webSockets, null, zContains));
            httpClient.j.g(HttpResponsePipeline.i, new WebSockets$Plugin$install$2(webSockets, null, zContains));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public final Object b(Function1 function1) {
            Config config = new Config();
            function1.i(config);
            return new WebSockets(config.c, config.a, config.b);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: getKey */
        public final AttributeKey getC() {
            return WebSockets.e;
        }
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(WebSockets.class);
        try {
            typeReferenceB = Reflection.b(WebSockets.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        e = new AttributeKey("Websocket", new TypeInfo(classReferenceA, typeReferenceB));
    }

    public WebSockets(long j, WebSocketExtensionsConfig webSocketExtensionsConfig, WebSocketChannelsConfig webSocketChannelsConfig) {
        webSocketExtensionsConfig.getClass();
        webSocketChannelsConfig.getClass();
        this.a = j;
        this.b = webSocketExtensionsConfig;
        this.c = webSocketChannelsConfig;
    }
}
