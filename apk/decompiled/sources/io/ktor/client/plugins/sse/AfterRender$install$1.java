package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.AfterRender$install$1", f = "SSE.kt", l = {183, 183}, m = "invokeSuspend", v = 1)
final class AfterRender$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public PipelineContext j;
    public int k;
    public /* synthetic */ PipelineContext l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Function3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfterRender$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.n = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        AfterRender$install$1 afterRender$install$1 = new AfterRender$install$1(this.n, (Continuation) obj3);
        afterRender$install$1.l = (PipelineContext) obj;
        afterRender$install$1.m = obj2;
        return afterRender$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext = this.l;
        Object obj2 = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            if (obj2 instanceof OutgoingContent) {
                Object obj3 = pipelineContext.f;
                this.l = null;
                this.m = null;
                this.j = pipelineContext;
                this.k = 1;
                obj = this.n.g(obj3, obj2, this);
                if (obj != coroutineSingletons) {
                }
            }
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pipelineContext = this.j;
        ResultKt.b(obj);
        this.l = null;
        this.m = null;
        this.j = null;
        this.k = 2;
        return pipelineContext.f(obj, this) == coroutineSingletons ? coroutineSingletons : unit;
    }
}
