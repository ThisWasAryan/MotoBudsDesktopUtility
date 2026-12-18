package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.p4;
import defpackage.y5;
import io.ktor.util.ContentEncoder;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class CompressedContentKt {
    public static final OutgoingContent a(OutgoingContent outgoingContent, ContentEncoder contentEncoder, CoroutineContext coroutineContext) {
        outgoingContent.getClass();
        contentEncoder.getClass();
        coroutineContext.getClass();
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new CompressedReadChannelResponse(outgoingContent, new p4(outgoingContent, 0), contentEncoder, coroutineContext);
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new CompressedWriteChannelResponse((OutgoingContent.WriteChannelContent) outgoingContent, contentEncoder, coroutineContext);
        }
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return new CompressedReadChannelResponse(outgoingContent, new p4(outgoingContent, 1), contentEncoder, coroutineContext);
        }
        if ((outgoingContent instanceof OutgoingContent.NoContent) || (outgoingContent instanceof OutgoingContent.ProtocolUpgrade)) {
            return null;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return a(((OutgoingContent.ContentWrapper) outgoingContent).a, contentEncoder, coroutineContext);
        }
        y5.d();
        return null;
    }
}
