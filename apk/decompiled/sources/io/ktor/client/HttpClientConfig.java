package io.ktor.client;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.q1;
import defpackage.u4;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.util.AttributeKey;
import io.ktor.util.PlatformUtils;
import io.ktor.utils.io.KtorDsl;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/HttpClientConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "T", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpClientConfig<T extends HttpClientEngineConfig> {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final u4 d = new u4(24);
    public boolean e = true;
    public boolean f = true;

    public HttpClientConfig() {
        int i = PlatformUtils.a;
    }

    public final void a(HttpClientPlugin httpClientPlugin, Function1 function1) {
        httpClientPlugin.getClass();
        AttributeKey c = httpClientPlugin.getC();
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.put(httpClientPlugin.getC(), new q1((Function1) linkedHashMap.get(c), 19, function1));
        AttributeKey c2 = httpClientPlugin.getC();
        LinkedHashMap linkedHashMap2 = this.a;
        if (linkedHashMap2.containsKey(c2)) {
            return;
        }
        linkedHashMap2.put(httpClientPlugin.getC(), new c(26, httpClientPlugin));
    }
}
