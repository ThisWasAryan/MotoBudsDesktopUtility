package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.http.Headers;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class DelegatedCallKt {
    public static final DelegatedCall a(HttpClientCall httpClientCall, Headers headers, Function1 function1) {
        httpClientCall.getClass();
        headers.getClass();
        HttpClient httpClient = httpClientCall.f;
        httpClient.getClass();
        DelegatedCall delegatedCall = new DelegatedCall(httpClient);
        delegatedCall.g = new DelegatedRequest(delegatedCall, httpClientCall.d());
        delegatedCall.h = new DelegatedResponse(delegatedCall, httpClientCall.e(), function1, headers);
        return delegatedCall;
    }
}
