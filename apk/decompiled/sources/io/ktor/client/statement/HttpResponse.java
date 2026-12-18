package io.ktor.client.statement;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.call.HttpClientCall;
import io.ktor.http.HttpMessage;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "Lio/ktor/http/HttpMessage;", "Lkotlinx/coroutines/CoroutineScope;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class HttpResponse implements HttpMessage, CoroutineScope {
    public abstract HttpClientCall K0();

    public abstract ByteReadChannel b();

    public abstract GMTDate d();

    public abstract GMTDate e();

    public abstract HttpStatusCode f();

    public abstract HttpProtocolVersion h();

    public final String toString() {
        return "HttpResponse[" + K0().d().getUrl() + ", " + f() + ']';
    }
}
