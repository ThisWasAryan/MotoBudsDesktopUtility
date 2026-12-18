package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/LoggedContent;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LoggedContent extends OutgoingContent.ReadChannelContent {
    public final ByteReadChannel a;
    public final ContentType b;
    public final Long c;
    public final HttpStatusCode d;
    public final Headers e;

    public LoggedContent(OutgoingContent outgoingContent, ByteReadChannel byteReadChannel) {
        outgoingContent.getClass();
        byteReadChannel.getClass();
        this.a = byteReadChannel;
        this.b = outgoingContent.getB();
        this.c = outgoingContent.getC();
        this.d = outgoingContent.getD();
        this.e = outgoingContent.getE();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getC() {
        return this.c;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ContentType getB() {
        return this.b;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Headers getE() {
        return this.e;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HttpStatusCode getD() {
        return this.d;
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ByteReadChannel getA() {
        return this.a;
    }
}
