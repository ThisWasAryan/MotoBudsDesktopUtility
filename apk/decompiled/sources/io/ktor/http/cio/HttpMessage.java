package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.cio.internals.CharArrayBuilder;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/HttpMessage;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class HttpMessage implements Closeable {
    public final HttpHeadersMap f;
    public final CharArrayBuilder g;

    public HttpMessage(HttpHeadersMap httpHeadersMap, CharArrayBuilder charArrayBuilder) {
        charArrayBuilder.getClass();
        this.f = httpHeadersMap;
        this.g = charArrayBuilder;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g.h();
        this.f.d();
    }
}
