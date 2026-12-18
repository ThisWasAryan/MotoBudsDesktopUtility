package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/DefaultHttpRequest;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public class DefaultHttpRequest implements HttpRequest {
    public final HttpClientCall f;
    public final HttpMethod g;
    public final Url h;
    public final OutgoingContent i;
    public final HeadersImpl j;
    public final Attributes k;

    public DefaultHttpRequest(HttpClientCall httpClientCall, HttpRequestData httpRequestData) {
        httpRequestData.getClass();
        this.f = httpClientCall;
        this.g = httpRequestData.b;
        this.h = httpRequestData.a;
        this.i = httpRequestData.d;
        this.j = httpRequestData.c;
        this.k = httpRequestData.f;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: K0, reason: from getter */
    public final HttpClientCall getF() {
        return this.f;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a */
    public final Headers getL() {
        return this.j;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes, reason: from getter */
    public final Attributes getH() {
        return this.k;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent, reason: from getter */
    public final OutgoingContent getI() {
        return this.i;
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getM() {
        return this.f.getM();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod, reason: from getter */
    public final HttpMethod getF() {
        return this.g;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl, reason: from getter */
    public final Url getG() {
        return this.h;
    }
}
