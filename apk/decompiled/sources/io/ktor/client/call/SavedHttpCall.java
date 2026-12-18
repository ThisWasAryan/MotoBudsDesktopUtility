package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpMessagePropertiesKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/SavedHttpCall;", "Lio/ktor/client/call/HttpClientCall;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SavedHttpCall extends HttpClientCall {
    public final boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedHttpCall(HttpClient httpClient, HttpRequest httpRequest, HttpResponse httpResponse, byte[] bArr) {
        super(httpClient);
        httpClient.getClass();
        bArr.getClass();
        this.g = new SavedHttpRequest(this, httpRequest);
        this.h = new SavedHttpResponse(this, bArr, httpResponse);
        UtilsKt.a(HttpMessagePropertiesKt.b(httpResponse), bArr.length, httpRequest.getF());
        this.k = true;
    }

    @Override // io.ktor.client.call.HttpClientCall
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getK() {
        return this.k;
    }
}
