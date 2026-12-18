package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.ContentEncoder;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/CompressedWriteChannelResponse;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class CompressedWriteChannelResponse extends OutgoingContent.WriteChannelContent {
    public final OutgoingContent.WriteChannelContent a;
    public final ContentEncoder b;
    public final CoroutineContext c;
    public final Lazy d;

    public CompressedWriteChannelResponse(OutgoingContent.WriteChannelContent writeChannelContent, ContentEncoder contentEncoder, CoroutineContext coroutineContext) {
        writeChannelContent.getClass();
        contentEncoder.getClass();
        coroutineContext.getClass();
        this.a = writeChannelContent;
        this.b = contentEncoder;
        this.c = coroutineContext;
        this.d = LazyKt.a(LazyThreadSafetyMode.g, new a(this, 1));
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a */
    public final Long getC() {
        Long c = this.a.getC();
        if (c == null) {
            return null;
        }
        Long lD = this.b.d(c.longValue());
        if (lD == null || lD.longValue() < 0) {
            return null;
        }
        return lD;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b */
    public final ContentType getB() {
        return this.a.getB();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c */
    public final Headers getE() {
        return (Headers) this.d.getValue();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d */
    public final HttpStatusCode getD() {
        return this.a.getD();
    }

    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public final Object e(ByteWriteChannel byteWriteChannel, Continuation continuation) throws Throwable {
        Object objF = BuildersKt.f(this.c, new CompressedWriteChannelResponse$writeTo$2(this, byteWriteChannel, null), continuation);
        return objF == CoroutineSingletons.f ? objF : Unit.a;
    }
}
