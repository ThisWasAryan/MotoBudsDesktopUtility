package io.ktor.client.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.client.utils.ByteChannelUtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/content/ObservableContent;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ObservableContent extends OutgoingContent.ReadChannelContent {
    public final OutgoingContent a;
    public final CoroutineContext b;
    public final ProgressListener c;

    public ObservableContent(OutgoingContent outgoingContent, CoroutineContext coroutineContext, ProgressListener progressListener) {
        outgoingContent.getClass();
        coroutineContext.getClass();
        this.a = outgoingContent;
        this.b = coroutineContext;
        this.c = progressListener;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a */
    public final Long getC() {
        return this.a.getC();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b */
    public final ContentType getB() {
        return this.a.getB();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c */
    public final Headers getE() {
        return this.a.getE();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d */
    public final HttpStatusCode getD() {
        return this.a.getD();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    /* JADX INFO: renamed from: e */
    public final ByteReadChannel getA() {
        OutgoingContent outgoingContent = this.a;
        return ByteChannelUtilsKt.a(f(outgoingContent), this.b, outgoingContent.getC(), this.c);
    }

    public final ByteReadChannel f(OutgoingContent outgoingContent) {
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return f(((OutgoingContent.ContentWrapper) outgoingContent).a);
        }
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return ByteChannelCtorKt.a(((OutgoingContent.ByteArrayContent) outgoingContent).getC());
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            throw new UnsupportedContentTypeException(outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            ByteReadChannel.a.getClass();
            return ByteReadChannel.Companion.b;
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return ((OutgoingContent.ReadChannelContent) outgoingContent).getA();
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return ByteWriteChannelOperationsKt.j(GlobalScope.f, this.b, new ObservableContent$getContent$1(outgoingContent, null)).a;
        }
        y5.d();
        return null;
    }
}
