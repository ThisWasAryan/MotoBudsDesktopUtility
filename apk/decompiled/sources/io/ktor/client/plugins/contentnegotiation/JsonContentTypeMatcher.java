package io.ktor.client.plugins.contentnegotiation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypeMatcher;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/contentnegotiation/JsonContentTypeMatcher;", "Lio/ktor/http/ContentTypeMatcher;", "ktor-client-content-negotiation"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JsonContentTypeMatcher implements ContentTypeMatcher {
    public static final JsonContentTypeMatcher a = new JsonContentTypeMatcher();

    @Override // io.ktor.http.ContentTypeMatcher
    public final boolean a(ContentType contentType) {
        contentType.getClass();
        if (!contentType.b(ContentType.Application.a)) {
            String string = contentType.d().toString();
            string.getClass();
            if (!StringsKt.Q(string, "application/", true) || !StringsKt.t(string, "+json", true)) {
                return false;
            }
        }
        return true;
    }
}
