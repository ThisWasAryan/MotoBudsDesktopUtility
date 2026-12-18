package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/logging/CommonLogBodyFilter;", "Lio/ktor/client/plugins/logging/LogBodyFilter;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public interface CommonLogBodyFilter extends LogBodyFilter {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class DefaultImpls {
    }

    @Override // io.ktor.client.plugins.logging.LogBodyFilter
    default Object a(Long l, ContentType contentType, Headers headers, ByteReadChannel byteReadChannel, Continuation continuation) {
        return c(l, contentType, headers, byteReadChannel, (ContinuationImpl) continuation);
    }

    @Override // io.ktor.client.plugins.logging.LogBodyFilter
    default Object b(Long l, ContentType contentType, Headers headers, ByteReadChannel byteReadChannel, Continuation continuation) {
        return c(l, contentType, headers, byteReadChannel, (ContinuationImpl) continuation);
    }

    Object c(Long l, ContentType contentType, Headers headers, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl);
}
