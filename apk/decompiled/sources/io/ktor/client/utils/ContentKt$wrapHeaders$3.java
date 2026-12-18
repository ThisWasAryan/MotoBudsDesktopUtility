package io.ktor.client.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/client/utils/ContentKt$wrapHeaders$3", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ContentKt$wrapHeaders$3 extends OutgoingContent.WriteChannelContent {
    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a */
    public final Long getC() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b */
    public final ContentType getB() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c */
    public final Headers getE() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d */
    public final HttpStatusCode getD() {
        throw null;
    }

    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public final Object e(ByteWriteChannel byteWriteChannel, Continuation continuation) {
        throw null;
    }
}
