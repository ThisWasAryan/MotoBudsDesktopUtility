package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.InternalAPI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/sse/SSEClientContent;", "Lio/ktor/http/content/OutgoingContent$ContentWrapper;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SSEClientContent extends OutgoingContent.ContentWrapper {
    public final long b;
    public final boolean c;
    public final boolean d;
    public final SSEBufferPolicy e;
    public final CoroutineContext f;
    public final HttpRequestBuilder g;
    public final HeadersImpl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSEClientContent(long j, boolean z, boolean z2, SSEBufferPolicy sSEBufferPolicy, CoroutineContext coroutineContext, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent) {
        super(outgoingContent);
        sSEBufferPolicy.getClass();
        coroutineContext.getClass();
        httpRequestBuilder.getClass();
        outgoingContent.getClass();
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = sSEBufferPolicy;
        this.f = coroutineContext;
        this.g = httpRequestBuilder;
        HeadersBuilder headersBuilder = new HeadersBuilder();
        headersBuilder.f(outgoingContent.getE());
        ContentType contentType = ContentType.Text.b;
        Set set = HeaderValueWithParametersKt.a;
        contentType.getClass();
        headersBuilder.d("Accept", contentType.toString());
        headersBuilder.d("Cache-Control", "no-store");
        this.h = headersBuilder.l();
    }

    @Override // io.ktor.http.content.OutgoingContent.ContentWrapper, io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c */
    public final Headers getE() {
        return this.h;
    }

    @Override // io.ktor.http.content.OutgoingContent.ContentWrapper
    public final SSEClientContent e(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        return new SSEClientContent(this.b, this.c, this.d, this.e, this.f, this.g, outgoingContent);
    }

    public final String toString() {
        return "SSEClientContent";
    }
}
