package io.ktor.http;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ContentTypesKt {
    public static final Set a = ArraysKt.Z(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});

    public static final Charset a(ContentType contentType) {
        contentType.getClass();
        String strA = contentType.a("charset");
        if (strA == null) {
            return null;
        }
        try {
            Charset charset = Charsets.a;
            Charset charsetForName = Charset.forName(strA);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final ContentType b(ContentType contentType, Charset charset) {
        contentType.getClass();
        charset.getClass();
        String lowerCase = contentType.c.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!lowerCase.equals("text")) {
            return contentType;
        }
        String strName = charset.name();
        strName.getClass();
        return contentType.c(strName);
    }
}
