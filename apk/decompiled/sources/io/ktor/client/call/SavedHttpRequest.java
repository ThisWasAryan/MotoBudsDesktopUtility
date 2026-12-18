package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/SavedHttpRequest;", "Lio/ktor/client/request/HttpRequest;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SavedHttpRequest implements HttpRequest {
    public final /* synthetic */ HttpRequest f;
    public final SavedHttpCall g;

    public SavedHttpRequest(SavedHttpCall savedHttpCall, HttpRequest httpRequest) {
        this.f = httpRequest;
        this.g = savedHttpCall;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: K0 */
    public final HttpClientCall getF() {
        return this.g;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a */
    public final Headers getL() {
        return this.f.getL();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getAttributes */
    public final Attributes getH() {
        return this.f.getH();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getContent */
    public final OutgoingContent getI() {
        return this.f.getI();
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getM() {
        return this.f.getM();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getMethod */
    public final HttpMethod getF() {
        return this.f.getF();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: getUrl */
    public final Url getG() {
        return this.f.getG();
    }
}
