package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.SSEClientResponseAdapter;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/ktor/http/content/OutgoingContent;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$1", f = "SSE.kt", l = {}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class SSEKt$SSE$2$1 extends SuspendLambda implements Function3<HttpRequestBuilder, OutgoingContent, Continuation<? super OutgoingContent>, Object> {
    public /* synthetic */ HttpRequestBuilder j;
    public /* synthetic */ OutgoingContent k;
    public final /* synthetic */ ClientPluginBuilder l;
    public final /* synthetic */ long m;
    public final /* synthetic */ SSEBufferPolicy n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSEKt$SSE$2$1(ClientPluginBuilder clientPluginBuilder, long j, SSEBufferPolicy sSEBufferPolicy, Continuation continuation) {
        super(3, continuation);
        this.l = clientPluginBuilder;
        this.m = j;
        this.n = sSEBufferPolicy;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j = this.m;
        SSEBufferPolicy sSEBufferPolicy = this.n;
        SSEKt$SSE$2$1 sSEKt$SSE$2$1 = new SSEKt$SSE$2$1(this.l, j, sSEBufferPolicy, (Continuation) obj3);
        sSEKt$SSE$2$1.j = (HttpRequestBuilder) obj;
        sSEKt$SSE$2$1.k = (OutgoingContent) obj2;
        return sSEKt$SSE$2$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpRequestBuilder httpRequestBuilder = this.j;
        OutgoingContent outgoingContent = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        AttributeKey attributeKey = BuildersKt.a;
        Logger logger = SSEKt.a;
        Attributes attributes = httpRequestBuilder.f;
        if (!Intrinsics.a(attributes.e(attributeKey), Boolean.TRUE)) {
            return outgoingContent;
        }
        Logger logger2 = SSEKt.a;
        if (LoggerJvmKt.a(logger2)) {
            logger2.j("Sending SSE request to " + httpRequestBuilder.a);
        }
        httpRequestBuilder.d(SSECapability.a, Unit.a);
        Duration duration = (Duration) attributes.e(BuildersKt.b);
        Boolean bool = (Boolean) attributes.e(BuildersKt.c);
        Boolean bool2 = (Boolean) attributes.e(BuildersKt.d);
        SSEBufferPolicy sSEBufferPolicy = (SSEBufferPolicy) attributes.e(BuildersKt.f);
        attributes.g(HttpRequestKt.a, new SSEClientResponseAdapter());
        attributes.g(SSEKt.c, this.l.a);
        ContentType b = outgoingContent.getB();
        if (b != null) {
            HttpMessagePropertiesKt.e(httpRequestBuilder, b);
        }
        long j = duration != null ? duration.f : this.m;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        if (sSEBufferPolicy == null) {
            sSEBufferPolicy = this.n;
        }
        return new SSEClientContent(j, zBooleanValue, zBooleanValue2, sSEBufferPolicy, getJ(), httpRequestBuilder, outgoingContent);
    }
}
