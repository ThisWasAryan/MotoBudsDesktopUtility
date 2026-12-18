package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.engine.okhttp.OkUtilsKt$fromOkHttp$1;
import io.ktor.client.plugins.sse.DefaultClientSSESession;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lio/ktor/client/request/ResponseAdapter;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface ResponseAdapter {
    DefaultClientSSESession a(HttpRequestData httpRequestData, HttpStatusCode httpStatusCode, OkUtilsKt$fromOkHttp$1 okUtilsKt$fromOkHttp$1, ByteReadChannel byteReadChannel, OutgoingContent outgoingContent, CoroutineContext coroutineContext);
}
