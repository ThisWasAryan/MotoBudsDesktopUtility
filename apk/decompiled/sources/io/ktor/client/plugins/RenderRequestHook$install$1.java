package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.RenderRequestHook$install$1", f = "HttpPlainText.kt", l = {159, 160}, m = "invokeSuspend", v = 1)
final class RenderRequestHook$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Function3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderRequestHook$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.m = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        RenderRequestHook$install$1 renderRequestHook$install$1 = new RenderRequestHook$install$1(this.m, (Continuation) obj3);
        renderRequestHook$install$1.k = (PipelineContext) obj;
        renderRequestHook$install$1.l = obj2;
        return renderRequestHook$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r0.f(r8, r7) == r2) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            io.ktor.util.pipeline.PipelineContext r0 = r7.k
            java.lang.Object r1 = r7.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r7.j
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L1f
            if (r3 == r5) goto L1b
            if (r3 != r4) goto L15
            kotlin.ResultKt.b(r8)
            goto L44
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r6
        L1b:
            kotlin.ResultKt.b(r8)
            goto L33
        L1f:
            kotlin.ResultKt.b(r8)
            java.lang.Object r8 = r0.f
            r7.k = r0
            r7.l = r6
            r7.j = r5
            kotlin.jvm.functions.Function3 r3 = r7.m
            java.lang.Object r8 = r3.g(r8, r1, r7)
            if (r8 != r2) goto L33
            goto L43
        L33:
            io.ktor.http.content.OutgoingContent r8 = (io.ktor.http.content.OutgoingContent) r8
            if (r8 == 0) goto L44
            r7.k = r6
            r7.l = r6
            r7.j = r4
            java.lang.Object r7 = r0.f(r8, r7)
            if (r7 != r2) goto L44
        L43:
            return r2
        L44:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.RenderRequestHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
