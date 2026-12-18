package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.aa;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttp;", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lio/ktor/client/engine/okhttp/OkHttpConfig;", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class OkHttp implements HttpClientEngineFactory<OkHttpConfig> {
    public static final OkHttp a = new OkHttp();

    @Override // io.ktor.client.engine.HttpClientEngineFactory
    public final HttpClientEngine a(Function1 function1) {
        function1.getClass();
        OkHttpConfig okHttpConfig = new OkHttpConfig();
        okHttpConfig.a = new aa(21);
        function1.i(okHttpConfig);
        return new OkHttpEngine(okHttpConfig);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof OkHttp);
    }

    public final int hashCode() {
        return -1133440277;
    }

    public final String toString() {
        return "OkHttp";
    }
}
