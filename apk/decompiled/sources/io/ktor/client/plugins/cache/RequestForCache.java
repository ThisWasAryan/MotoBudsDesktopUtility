package io.ktor.client.plugins.cache;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/RequestForCache;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class RequestForCache implements HttpRequest {
    public final HttpMethod f;
    public final Url g;
    public final Attributes h;
    public final OutgoingContent i;
    public final Headers j;

    public RequestForCache(HttpRequestData httpRequestData) {
        this.f = httpRequestData.b;
        this.g = httpRequestData.a;
        this.h = httpRequestData.f;
        this.i = httpRequestData.d;
        this.j = httpRequestData.c;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: K0 */
    public final HttpClientCall getF() {
        throw new IllegalStateException("This request has no call");
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Headers getJ() {
        return this.j;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes, reason: from getter */
    public final Attributes getH() {
        return this.h;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent, reason: from getter */
    public final OutgoingContent getI() {
        return this.i;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod, reason: from getter */
    public final HttpMethod getF() {
        return this.f;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl, reason: from getter */
    public final Url getG() {
        return this.g;
    }
}
