package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.CharArrayBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/Request;", "Lio/ktor/http/cio/HttpMessage;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class Request extends HttpMessage {
    public final CharSequence h;
    public final CharSequence i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Request(HttpMethod httpMethod, CharSequence charSequence, CharSequence charSequence2, HttpHeadersMap httpHeadersMap, CharArrayBuilder charArrayBuilder) {
        super(httpHeadersMap, charArrayBuilder);
        httpMethod.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charArrayBuilder.getClass();
        this.h = charSequence;
        this.i = charSequence2;
    }
}
