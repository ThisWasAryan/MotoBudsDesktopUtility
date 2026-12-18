package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/sse/SSEClientException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SSEClientException extends IllegalStateException {
    public final HttpResponse f;
    public final Throwable g;
    public final String h;

    public /* synthetic */ SSEClientException(HttpResponse httpResponse, Throwable th, String str, int i) {
        this((i & 1) != 0 ? null : httpResponse, (i & 2) != 0 ? null : th, str);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.g;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.h;
    }

    public SSEClientException(HttpResponse httpResponse, Throwable th, String str) {
        this.f = httpResponse;
        this.g = th;
        this.h = str;
    }
}
