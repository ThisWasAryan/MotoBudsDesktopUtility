package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HttpRequestData {
    public final Url a;
    public final HttpMethod b;
    public final HeadersImpl c;
    public final OutgoingContent d;
    public final Job e;
    public final Attributes f;
    public final Set g;

    public HttpRequestData(Url url, HttpMethod httpMethod, HeadersImpl headersImpl, OutgoingContent outgoingContent, Job job, Attributes attributes) {
        Set setKeySet;
        httpMethod.getClass();
        job.getClass();
        attributes.getClass();
        this.a = url;
        this.b = httpMethod;
        this.c = headersImpl;
        this.d = outgoingContent;
        this.e = job;
        this.f = attributes;
        Map map = (Map) attributes.e(HttpClientEngineCapabilityKt.a);
        this.g = (map == null || (setKeySet = map.keySet()) == null) ? EmptySet.f : setKeySet;
    }

    public final Object a() {
        Map map = (Map) this.f.e(HttpClientEngineCapabilityKt.a);
        if (map != null) {
            return map.get(HttpTimeoutCapability.a);
        }
        return null;
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.a + ", method=" + this.b + ')';
    }
}
