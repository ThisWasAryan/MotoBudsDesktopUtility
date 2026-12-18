package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.content.NullBody;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", l = {113, 120}, m = "invokeSuspend", v = 1)
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
    public TypeInfo j;
    public int k;
    public /* synthetic */ PipelineContext l;
    public final /* synthetic */ Function5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformResponseBodyHook$install$1(Function5 function5, Continuation continuation) {
        super(3, continuation);
        this.m = function5;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1(this.m, (Continuation) obj3);
        transformResponseBodyHook$install$1.l = (PipelineContext) obj;
        return transformResponseBodyHook$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1;
        TypeInfo typeInfo;
        PipelineContext pipelineContext = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) pipelineContext.getI();
            TypeInfo typeInfo2 = httpResponseContainer.a;
            Object obj2 = httpResponseContainer.b;
            if (obj2 instanceof ByteReadChannel) {
                TransformResponseBodyContext transformResponseBodyContext = new TransformResponseBodyContext();
                HttpResponse httpResponseE = ((HttpClientCall) pipelineContext.f).e();
                this.l = pipelineContext;
                this.j = typeInfo2;
                this.k = 1;
                transformResponseBodyHook$install$1 = this;
                obj = this.m.d(transformResponseBodyContext, httpResponseE, obj2, typeInfo2, transformResponseBodyHook$install$1);
                if (obj != coroutineSingletons) {
                    typeInfo = typeInfo2;
                }
                return coroutineSingletons;
            }
            return unit;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        typeInfo = this.j;
        ResultKt.b(obj);
        transformResponseBodyHook$install$1 = this;
        if (obj != null) {
            if (!(obj instanceof NullBody) && !typeInfo.a.p(obj)) {
                h9.m("transformResponseBody returned ", obj, " but expected value of type ", typeInfo);
                return null;
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, obj);
            transformResponseBodyHook$install$1.l = null;
            transformResponseBodyHook$install$1.j = null;
            transformResponseBodyHook$install$1.k = 2;
            if (pipelineContext.f(httpResponseContainer2, transformResponseBodyHook$install$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
