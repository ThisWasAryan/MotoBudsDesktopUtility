package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/SavedHttpResponse;", "Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SavedHttpResponse extends HttpResponse {
    public final SavedHttpCall f;
    public final byte[] g;
    public final HttpStatusCode h;
    public final HttpProtocolVersion i;
    public final GMTDate j;
    public final GMTDate k;
    public final Headers l;
    public final CoroutineContext m;

    public SavedHttpResponse(SavedHttpCall savedHttpCall, byte[] bArr, HttpResponse httpResponse) {
        bArr.getClass();
        this.f = savedHttpCall;
        this.g = bArr;
        this.h = httpResponse.getH();
        this.i = httpResponse.getI();
        this.j = httpResponse.getJ();
        this.k = httpResponse.getK();
        this.l = httpResponse.getL();
        this.m = httpResponse.getM();
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: K0 */
    public final HttpClientCall getF() {
        return this.f;
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Headers getL() {
        return this.l;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: b */
    public final ByteReadChannel getL() {
        return ByteChannelCtorKt.a(this.g);
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: d, reason: from getter */
    public final GMTDate getJ() {
        return this.j;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: e, reason: from getter */
    public final GMTDate getK() {
        return this.k;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HttpStatusCode getH() {
        return this.h;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getM() {
        return this.m;
    }

    @Override // io.ktor.client.statement.HttpResponse
    /* JADX INFO: renamed from: h, reason: from getter */
    public final HttpProtocolVersion getI() {
        return this.i;
    }
}
