package io.ktor.http.content;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/TextContent;", "Lio/ktor/http/content/OutgoingContent$ByteArrayContent;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class TextContent extends OutgoingContent.ByteArrayContent {
    public final String a;
    public final ContentType b;
    public final byte[] c;

    public TextContent(String str, ContentType contentType) {
        str.getClass();
        contentType.getClass();
        this.a = str;
        this.b = contentType;
        Charset charsetA = ContentTypesKt.a(contentType);
        this.c = StringsKt.b(str, charsetA == null ? Charsets.a : charsetA);
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: a */
    public final Long getC() {
        return Long.valueOf(this.c.length);
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ContentType getB() {
        return this.b;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: d */
    public final HttpStatusCode getD() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
    /* JADX INFO: renamed from: e, reason: from getter */
    public final byte[] getC() {
        return this.c;
    }

    public final String toString() {
        return "TextContent[" + this.b + "] \"" + kotlin.text.StringsKt.a0(30, this.a) + '\"';
    }
}
