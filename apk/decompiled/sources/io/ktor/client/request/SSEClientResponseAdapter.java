package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/SSEClientResponseAdapter;", "Lio/ktor/client/request/ResponseAdapter;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SSEClientResponseAdapter implements ResponseAdapter {
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r2.equals(io.ktor.http.HttpStatusCode.j) != false) goto L19;
     */
    @Override // io.ktor.client.request.ResponseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.ktor.client.plugins.sse.DefaultClientSSESession a(io.ktor.client.request.HttpRequestData r1, io.ktor.http.HttpStatusCode r2, io.ktor.client.engine.okhttp.OkUtilsKt$fromOkHttp$1 r3, io.ktor.utils.io.ByteReadChannel r4, io.ktor.http.content.OutgoingContent r5, kotlin.coroutines.CoroutineContext r6) throws io.ktor.http.BadContentTypeFormatException {
        /*
            r0 = this;
            r1.getClass()
            r4.getClass()
            r6.getClass()
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = r3.c(r0)
            r3 = 0
            if (r0 == 0) goto L19
            io.ktor.http.ContentType r6 = io.ktor.http.ContentType.e
            io.ktor.http.ContentType r0 = io.ktor.http.ContentType.Companion.a(r0)
            goto L1a
        L19:
            r0 = r3
        L1a:
            io.ktor.util.AttributeKey r6 = io.ktor.client.request.HttpRequestKt.a
            io.ktor.http.content.OutgoingContent r6 = r1.d
            boolean r6 = r6 instanceof io.ktor.client.plugins.sse.SSEClientContent
            if (r6 == 0) goto L5a
            io.ktor.util.Attributes r1 = r1.f
            io.ktor.util.AttributeKey r6 = io.ktor.client.plugins.sse.SSEKt.d
            java.lang.Object r1 = r1.e(r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r6)
            if (r1 != 0) goto L5a
            io.ktor.http.HttpStatusCode r1 = io.ktor.http.HttpStatusCode.i
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L4a
            if (r0 == 0) goto L41
            io.ktor.http.ContentType r0 = r0.d()
            goto L42
        L41:
            r0 = r3
        L42:
            io.ktor.http.ContentType r1 = io.ktor.http.ContentType.Text.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r0 != 0) goto L52
        L4a:
            io.ktor.http.HttpStatusCode r0 = io.ktor.http.HttpStatusCode.j
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L5a
        L52:
            io.ktor.client.plugins.sse.SSEClientContent r5 = (io.ktor.client.plugins.sse.SSEClientContent) r5
            io.ktor.client.plugins.sse.DefaultClientSSESession r0 = new io.ktor.client.plugins.sse.DefaultClientSSESession
            r0.<init>(r5, r4)
            return r0
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.SSEClientResponseAdapter.a(io.ktor.client.request.HttpRequestData, io.ktor.http.HttpStatusCode, io.ktor.client.engine.okhttp.OkUtilsKt$fromOkHttp$1, io.ktor.utils.io.ByteReadChannel, io.ktor.http.content.OutgoingContent, kotlin.coroutines.CoroutineContext):io.ktor.client.plugins.sse.DefaultClientSSESession");
    }
}
