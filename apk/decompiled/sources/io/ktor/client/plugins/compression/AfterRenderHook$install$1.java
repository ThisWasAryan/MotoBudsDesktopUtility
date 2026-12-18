package io.ktor.client.plugins.compression;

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
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.compression.AfterRenderHook$install$1", f = "ContentEncoding.kt", l = {218, 219}, m = "invokeSuspend", v = 1)
final class AfterRenderHook$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public final /* synthetic */ Function3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfterRenderHook$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.l = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        AfterRenderHook$install$1 afterRenderHook$install$1 = new AfterRenderHook$install$1(this.l, (Continuation) obj3);
        afterRenderHook$install$1.k = (PipelineContext) obj;
        return afterRenderHook$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r0.f(r7, r6) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            io.ktor.util.pipeline.PipelineContext r0 = r6.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r6.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1d
            if (r2 == r5) goto L19
            if (r2 != r4) goto L13
            kotlin.ResultKt.b(r7)
            goto L47
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L19:
            kotlin.ResultKt.b(r7)
            goto L38
        L1d:
            kotlin.ResultKt.b(r7)
            java.lang.Object r7 = r0.f
            java.lang.Object r2 = r0.getI()
            r2.getClass()
            io.ktor.http.content.OutgoingContent r2 = (io.ktor.http.content.OutgoingContent) r2
            r6.k = r0
            r6.j = r5
            kotlin.jvm.functions.Function3 r5 = r6.l
            java.lang.Object r7 = r5.g(r7, r2, r6)
            if (r7 != r1) goto L38
            goto L46
        L38:
            io.ktor.http.content.OutgoingContent r7 = (io.ktor.http.content.OutgoingContent) r7
            if (r7 == 0) goto L47
            r6.k = r3
            r6.j = r4
            java.lang.Object r6 = r0.f(r7, r6)
            if (r6 != r1) goto L47
        L46:
            return r1
        L47:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.compression.AfterRenderHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
