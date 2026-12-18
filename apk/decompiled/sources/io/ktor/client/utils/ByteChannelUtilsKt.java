package io.ktor.client.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.content.ProgressListener;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteChannelUtilsKt {
    public static final ByteReadChannel a(ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, Long l, ProgressListener progressListener) {
        byteReadChannel.getClass();
        coroutineContext.getClass();
        return ByteWriteChannelOperationsKt.j(GlobalScope.f, coroutineContext, new ByteChannelUtilsKt$observable$1(byteReadChannel, progressListener, l, null)).a;
    }
}
