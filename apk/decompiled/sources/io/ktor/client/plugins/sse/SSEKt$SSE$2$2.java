package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2", f = "SSE.kt", l = {127, 130, 155}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class SSEKt$SSE$2$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
    public TypeInfo j;
    public Object k;
    public HttpResponse l;
    public int m;
    public /* synthetic */ PipelineContext n;
    public /* synthetic */ HttpResponseContainer o;

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        SSEKt$SSE$2$2 sSEKt$SSE$2$2 = new SSEKt$SSE$2$2(3, (Continuation) obj3);
        sSEKt$SSE$2$2.n = (PipelineContext) obj;
        sSEKt$SSE$2$2.o = (HttpResponseContainer) obj2;
        return sSEKt$SSE$2$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        HttpResponse httpResponseE;
        TypeInfo typeInfo;
        Object obj3;
        PipelineContext pipelineContext = this.n;
        HttpResponseContainer httpResponseContainer = this.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.m;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                HttpResponse httpResponse = this.l;
                Object obj4 = this.k;
                typeInfo = this.j;
                ResultKt.b(obj);
                httpResponseE = httpResponse;
                obj2 = obj4;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.b(obj);
                        return unit;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj3 = this.k;
                ResultKt.b(obj);
            }
            throw new SSEClientException((HttpResponse) obj, null, "Expected " + Reflection.a(SSESession.class).j() + " content but was " + obj3, 2);
        }
        ResultKt.b(obj);
        TypeInfo typeInfo2 = httpResponseContainer.a;
        obj2 = httpResponseContainer.b;
        httpResponseE = ((HttpClientCall) pipelineContext.f).e();
        if (Intrinsics.a(httpResponseE.getF().d().getH().e(BuildersKt.a), Boolean.TRUE)) {
            this.n = pipelineContext;
            this.o = null;
            this.j = typeInfo2;
            this.k = obj2;
            this.l = httpResponseE;
            this.m = 1;
            if (SSEKt.a(httpResponseE, this) != coroutineSingletons) {
                typeInfo = typeInfo2;
            }
            return coroutineSingletons;
        }
        Logger logger = SSEKt.a;
        if (LoggerJvmKt.a(logger)) {
            logger.j("Skipping non SSE response from " + httpResponseE.getF().d().getG());
            return unit;
        }
        return unit;
        if (obj2 instanceof SSESession) {
            Logger logger2 = SSEKt.a;
            if (LoggerJvmKt.a(logger2)) {
                logger2.j("Receive SSE session from " + HttpResponseKt.b(httpResponseE).getG() + ": " + obj2);
            }
            Function2 function2 = (Function2) HttpResponseKt.b(httpResponseE).getH().e(BuildersKt.e);
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, function2 != null ? new ClientSSESessionWithDeserialization((HttpClientCall) pipelineContext.f, new SSEKt$SSE$2$2$clientSSESession$1$1((SSESession) obj2, function2)) : new ClientSSESession((HttpClientCall) pipelineContext.f, (SSESession) obj2));
            this.n = null;
            this.o = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = 3;
            if (pipelineContext.f(httpResponseContainer2, this) != coroutineSingletons) {
                return unit;
            }
        } else {
            this.n = null;
            this.o = null;
            this.j = null;
            this.k = obj2;
            this.l = null;
            this.m = 2;
            obj = SSEKt.b(httpResponseE, this);
            if (obj != coroutineSingletons) {
                obj3 = obj2;
                throw new SSEClientException((HttpResponse) obj, null, "Expected " + Reflection.a(SSESession.class).j() + " content but was " + obj3, 2);
            }
        }
        return coroutineSingletons;
    }
}
