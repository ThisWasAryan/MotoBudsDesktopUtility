package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.v5;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.utils.EmptyContent;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.StringValuesKt;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/http/HttpMessageBuilder;", "Companion", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HttpRequestBuilder implements HttpMessageBuilder {
    public final URLBuilder a = new URLBuilder();
    public HttpMethod b = HttpMethod.b;
    public final HeadersBuilder c = new HeadersBuilder();
    public Object d = EmptyContent.a;
    public Job e = SupervisorKt.b();
    public final Attributes f = AttributesJvmKt.a();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/request/HttpRequestBuilder$Companion;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    @Override // io.ktor.http.HttpMessageBuilder
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HeadersBuilder getC() {
        return this.c;
    }

    public final HttpRequestData b() {
        Url urlB = this.a.b();
        HttpMethod httpMethod = this.b;
        HeadersImpl headersImplL = this.c.l();
        Object obj = this.d;
        OutgoingContent outgoingContent = obj instanceof OutgoingContent ? (OutgoingContent) obj : null;
        if (outgoingContent != null) {
            return new HttpRequestData(urlB, httpMethod, headersImplL, outgoingContent, this.e, this.f);
        }
        j.w(this.d, "No request transformation found: ");
        return null;
    }

    public final void c(TypeInfo typeInfo) {
        Attributes attributes = this.f;
        if (typeInfo != null) {
            attributes.g(RequestBodyKt.a, typeInfo);
        } else {
            attributes.b(RequestBodyKt.a);
        }
    }

    public final void d(HttpClientEngineCapability httpClientEngineCapability, Object obj) {
        ((Map) this.f.f(HttpClientEngineCapabilityKt.a, new v5(16))).put(httpClientEngineCapability, obj);
    }

    public final void e(HttpRequestBuilder httpRequestBuilder) {
        httpRequestBuilder.getClass();
        this.b = httpRequestBuilder.b;
        this.d = httpRequestBuilder.d;
        Attributes attributes = httpRequestBuilder.f;
        c((TypeInfo) attributes.e(RequestBodyKt.a));
        URLBuilder uRLBuilder = httpRequestBuilder.a;
        URLBuilder uRLBuilder2 = this.a;
        URLUtilsKt.c(uRLBuilder2, uRLBuilder);
        List list = uRLBuilder2.h;
        list.getClass();
        uRLBuilder2.h = list;
        StringValuesKt.a(this.c, httpRequestBuilder.c);
        Attributes attributes2 = this.f;
        attributes2.getClass();
        attributes.getClass();
        for (AttributeKey attributeKey : attributes.a()) {
            attributeKey.getClass();
            attributes2.g(attributeKey, attributes.d(attributeKey));
        }
    }
}
