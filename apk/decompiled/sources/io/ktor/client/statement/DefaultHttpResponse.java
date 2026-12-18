package io.ktor.client.statement;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/statement/DefaultHttpResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DefaultHttpResponse extends HttpResponse {
    public final HttpClientCall f;
    public final CoroutineContext g;
    public final HttpStatusCode h;
    public final HttpProtocolVersion i;
    public final GMTDate j;
    public final GMTDate k;
    public final ByteReadChannel l;
    public final Headers m;

    public DefaultHttpResponse(HttpClientCall httpClientCall, HttpResponseData httpResponseData) {
        httpResponseData.getClass();
        this.f = httpClientCall;
        this.g = httpResponseData.f;
        this.h = httpResponseData.a;
        this.i = httpResponseData.d;
        this.j = httpResponseData.b;
        this.k = httpResponseData.g;
        Object obj = httpResponseData.e;
        ByteReadChannel byteReadChannel = obj instanceof ByteReadChannel ? (ByteReadChannel) obj : null;
        if (byteReadChannel == null) {
            ByteReadChannel.a.getClass();
            byteReadChannel = ByteReadChannel.Companion.b;
        }
        this.l = byteReadChannel;
        this.m = httpResponseData.c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: K0, reason: from getter */
    public final HttpClientCall getF() {
        return this.f;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Headers getJ() {
        return this.m;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ByteReadChannel getL() {
        return this.l;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: d, reason: from getter */
    public final GMTDate getH() {
        return this.j;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e, reason: from getter */
    public final GMTDate getI() {
        return this.k;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HttpStatusCode getF() {
        return this.h;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getJ() {
        return this.g;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HttpProtocolVersion getG() {
        return this.i;
    }
}
