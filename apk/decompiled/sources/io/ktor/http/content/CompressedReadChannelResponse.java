package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.ContentEncoder;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/CompressedReadChannelResponse;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class CompressedReadChannelResponse extends OutgoingContent.ReadChannelContent {
    public final OutgoingContent a;
    public final Function0 b;
    public final ContentEncoder c;
    public final CoroutineContext d;
    public final Lazy e;

    public CompressedReadChannelResponse(OutgoingContent outgoingContent, Function0 function0, ContentEncoder contentEncoder, CoroutineContext coroutineContext) {
        outgoingContent.getClass();
        contentEncoder.getClass();
        coroutineContext.getClass();
        this.a = outgoingContent;
        this.b = function0;
        this.c = contentEncoder;
        this.d = coroutineContext;
        this.e = LazyKt.a(LazyThreadSafetyMode.g, new a(this, 0));
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a */
    public final Long getC() {
        Long c = this.a.getC();
        if (c == null) {
            return null;
        }
        Long lD = this.c.d(c.longValue());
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
        return (Headers) this.e.getValue();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d */
    public final HttpStatusCode getD() {
        return this.a.getD();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    /* JADX INFO: renamed from: e */
    public final ByteReadChannel getA() {
        return this.c.b((ByteReadChannel) this.b.invoke(), this.d);
    }
}
