package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/DelegatedResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DelegatedResponse extends HttpResponse {
    public final DelegatedCall f;
    public final HttpResponse g;
    public final Function1 h;
    public final Headers i;
    public final CoroutineContext j;

    public DelegatedResponse(DelegatedCall delegatedCall, HttpResponse httpResponse, Function1 function1, Headers headers) {
        headers.getClass();
        this.f = delegatedCall;
        this.g = httpResponse;
        this.h = function1;
        this.i = headers;
        this.j = httpResponse.getJ();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: K0 */
    public final HttpClientCall getF() {
        return this.f;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Headers getI() {
        return this.i;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b */
    public final ByteReadChannel getL() {
        return (ByteReadChannel) this.h.i(this.g);
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: d */
    public final GMTDate getH() {
        return this.g.getH();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e */
    public final GMTDate getI() {
        return this.g.getI();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f */
    public final HttpStatusCode getF() {
        return this.g.getF();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getJ() {
        return this.j;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: h */
    public final HttpProtocolVersion getG() {
        return this.g.getG();
    }
}
