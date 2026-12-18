package io.ktor.client.plugins.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.URLProtocol;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.websocket.WebSocketExtension;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$1", f = "WebSockets.kt", l = {219}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class WebSockets$Plugin$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ WebSockets m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$1(WebSockets webSockets, Continuation continuation, boolean z) {
        super(3, continuation);
        this.l = z;
        this.m = webSockets;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z = this.l;
        WebSockets$Plugin$install$1 webSockets$Plugin$install$1 = new WebSockets$Plugin$install$1(this.m, (Continuation) obj3, z);
        webSockets$Plugin$install$1.k = (PipelineContext) obj;
        return webSockets$Plugin$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        Object obj2 = pipelineContext.f;
        URLProtocol uRLProtocolD = ((HttpRequestBuilder) obj2).a.d();
        uRLProtocolD.getClass();
        String str = uRLProtocolD.f;
        if (str.equals("ws") || str.equals("wss")) {
            Logger logger = WebSocketsKt.c;
            if (LoggerJvmKt.a(logger)) {
                logger.j("Sending WebSocket request " + ((HttpRequestBuilder) obj2).a);
            }
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj2;
            httpRequestBuilder.d(WebSocketCapability.a, unit);
            boolean z = this.l;
            WebSockets webSockets = this.m;
            if (z) {
                ArrayList arrayList = webSockets.b.a;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    arrayList2.add((WebSocketExtension) ((Function0) obj3).invoke());
                }
                httpRequestBuilder.f.g(WebSocketsKt.a, arrayList2);
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj4 = arrayList2.get(i2);
                    i2++;
                    ((WebSocketExtension) obj4).getClass();
                    CollectionsKt.i(arrayList3, null);
                }
                if (!arrayList3.isEmpty()) {
                    UtilsKt.a(httpRequestBuilder, "Sec-WebSocket-Extensions", CollectionsKt.D(arrayList3, ",", null, null, null, 62));
                }
            }
            Attributes attributes = httpRequestBuilder.f;
            AttributeKey attributeKey = WebSocketsKt.b;
            attributes.getClass();
            attributeKey.getClass();
            webSockets.getClass();
            attributes.g(attributeKey, webSockets);
            WebSocketContent webSocketContent = new WebSocketContent();
            this.k = null;
            this.j = 1;
            if (pipelineContext.f(webSocketContent, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            Logger logger2 = WebSocketsKt.c;
            if (LoggerJvmKt.a(logger2)) {
                logger2.j("Skipping WebSocket plugin for non-websocket request: " + ((HttpRequestBuilder) obj2).a);
                return unit;
            }
        }
        return unit;
    }
}
