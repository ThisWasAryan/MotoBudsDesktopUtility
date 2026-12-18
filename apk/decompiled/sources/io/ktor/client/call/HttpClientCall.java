package io.ktor.client.call;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.HttpClient;
import io.ktor.client.request.DefaultHttpRequest;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.statement.DefaultHttpResponse;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/call/HttpClientCall;", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class HttpClientCall implements CoroutineScope {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i;
    public static final AttributeKey j;
    public final HttpClient f;
    public HttpRequest g;
    public HttpResponse h;

    @NotNull
    private volatile /* synthetic */ int received;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/call/HttpClientCall$Companion;", "", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(Object.class);
        try {
            typeReferenceB = Reflection.b(Object.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        j = new AttributeKey("CustomResponse", new TypeInfo(classReferenceA, typeReferenceB));
        i = AtomicIntegerFieldUpdater.newUpdater(HttpClientCall.class, "received");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpClientCall(HttpClient httpClient, HttpRequestData httpRequestData, HttpResponseData httpResponseData) {
        this(httpClient);
        httpClient.getClass();
        httpRequestData.getClass();
        httpResponseData.getClass();
        this.g = new DefaultHttpRequest(this, httpRequestData);
        this.h = new DefaultHttpResponse(this, httpResponseData);
        Attributes attributes = getAttributes();
        AttributeKey attributeKey = j;
        attributes.b(attributeKey);
        Object obj = httpResponseData.e;
        if (obj instanceof ByteReadChannel) {
            return;
        }
        getAttributes().g(attributeKey, obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        if (r8 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.ktor.util.reflect.TypeInfo r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.HttpClientCall.a(io.ktor.util.reflect.TypeInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public boolean getK() {
        return false;
    }

    public final HttpRequest d() {
        HttpRequest httpRequest = this.g;
        if (httpRequest != null) {
            return httpRequest;
        }
        Intrinsics.f(JsonConstants.KEY_REQUEST);
        throw null;
    }

    public final HttpResponse e() {
        HttpResponse httpResponse = this.h;
        if (httpResponse != null) {
            return httpResponse;
        }
        Intrinsics.f(JsonConstants.KEY_RESPONSE);
        throw null;
    }

    public final Attributes getAttributes() {
        return d().getK();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getG() {
        return e().getG();
    }

    public final String toString() {
        return "HttpClientCall[" + d().getH() + ", " + e().getH() + ']';
    }

    public HttpClientCall(HttpClient httpClient) {
        httpClient.getClass();
        this.f = httpClient;
        this.received = 0;
    }
}
