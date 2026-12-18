package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpMessagePropertiesKt {
    public static final List a(HttpMessage httpMessage) {
        List listA;
        httpMessage.getClass();
        String strC = httpMessage.getL().c("Cache-Control");
        return (strC == null || (listA = HttpHeaderValueParserKt.a(strC)) == null) ? EmptyList.f : listA;
    }

    public static final Long b(HttpMessage httpMessage) {
        httpMessage.getClass();
        String strC = httpMessage.getL().c("Content-Length");
        if (strC != null) {
            return StringsKt.e0(strC);
        }
        return null;
    }

    public static final ContentType c(HttpMessage httpMessage) {
        httpMessage.getClass();
        String strC = httpMessage.getL().c("Content-Type");
        if (strC == null) {
            return null;
        }
        ContentType contentType = ContentType.e;
        return ContentType.Companion.a(strC);
    }

    public static final ContentType d(HttpMessageBuilder httpMessageBuilder) {
        httpMessageBuilder.getClass();
        String strH = httpMessageBuilder.getC().h("Content-Type");
        if (strH == null) {
            return null;
        }
        ContentType contentType = ContentType.e;
        return ContentType.Companion.a(strH);
    }

    public static final void e(HttpRequestBuilder httpRequestBuilder, ContentType contentType) {
        httpRequestBuilder.getClass();
        contentType.getClass();
        httpRequestBuilder.c.i("Content-Type", contentType.toString());
    }
}
