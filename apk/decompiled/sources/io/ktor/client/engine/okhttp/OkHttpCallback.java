package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancelledContinuation;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpCallback;", "Lokhttp3/Callback;", "ktor-client-okhttp"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class OkHttpCallback implements Callback {
    public final HttpRequestData f;
    public final CancellableContinuationImpl g;

    public OkHttpCallback(HttpRequestData httpRequestData, CancellableContinuationImpl cancellableContinuationImpl) {
        httpRequestData.getClass();
        this.f = httpRequestData;
        this.g = cancellableContinuationImpl;
    }

    @Override // okhttp3.Callback
    public final void b(Call call, Response response) {
        if (call.getW()) {
            return;
        }
        this.g.resumeWith(response);
    }

    @Override // okhttp3.Callback
    public final void c(Call call, IOException iOException) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = CancellableContinuationImpl.l;
        CancellableContinuationImpl cancellableContinuationImpl = this.g;
        if (atomicReferenceFieldUpdater.get(cancellableContinuationImpl) instanceof CancelledContinuation) {
            return;
        }
        if (iOException instanceof StreamAdapterIOException) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            HttpRequestData httpRequestData = this.f;
            if (message == null || !StringsKt.m(message, "connect", true)) {
                iOException = HttpTimeoutKt.a(httpRequestData, iOException);
            } else {
                Logger logger = HttpTimeoutKt.a;
                httpRequestData.getClass();
                StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
                sb.append(httpRequestData.a);
                sb.append(", connect_timeout=");
                HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) httpRequestData.a();
                if (httpTimeoutConfig == null || (obj = httpTimeoutConfig.b) == null) {
                    obj = "unknown";
                }
                sb.append(obj);
                sb.append(" ms]");
                iOException = new ConnectTimeoutException(sb.toString(), iOException);
            }
        }
        cancellableContinuationImpl.resumeWith(new Result.Failure(iOException));
    }
}
