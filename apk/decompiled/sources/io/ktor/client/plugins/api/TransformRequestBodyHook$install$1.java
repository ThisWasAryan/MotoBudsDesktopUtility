package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.api.TransformRequestBodyHook$install$1", f = "KtorCallContexts.kt", l = {87, 88}, m = "invokeSuspend", v = 1)
final class TransformRequestBodyHook$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public final /* synthetic */ Function5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformRequestBodyHook$install$1(Function5 function5, Continuation continuation) {
        super(3, continuation);
        this.l = function5;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        TransformRequestBodyHook$install$1 transformRequestBodyHook$install$1 = new TransformRequestBodyHook$install$1(this.l, (Continuation) obj3);
        transformRequestBodyHook$install$1.k = (PipelineContext) obj;
        return transformRequestBodyHook$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r0.f(r12, r10) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            io.ktor.util.pipeline.PipelineContext r0 = r11.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r11.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1e
            if (r2 == r5) goto L19
            if (r2 != r4) goto L13
            kotlin.ResultKt.b(r12)
            goto L58
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            return r3
        L19:
            kotlin.ResultKt.b(r12)
            r10 = r11
            goto L49
        L1e:
            kotlin.ResultKt.b(r12)
            io.ktor.client.plugins.api.TransformRequestBodyContext r6 = new io.ktor.client.plugins.api.TransformRequestBodyContext
            r6.<init>()
            java.lang.Object r7 = r0.f
            java.lang.Object r8 = r0.getI()
            java.lang.Object r12 = r0.f
            io.ktor.client.request.HttpRequestBuilder r12 = (io.ktor.client.request.HttpRequestBuilder) r12
            io.ktor.util.Attributes r12 = r12.f
            io.ktor.util.AttributeKey r2 = io.ktor.client.request.RequestBodyKt.a
            java.lang.Object r12 = r12.e(r2)
            r9 = r12
            io.ktor.util.reflect.TypeInfo r9 = (io.ktor.util.reflect.TypeInfo) r9
            r11.k = r0
            r11.j = r5
            kotlin.jvm.functions.Function5 r5 = r11.l
            r10 = r11
            java.lang.Object r12 = r5.d(r6, r7, r8, r9, r10)
            if (r12 != r1) goto L49
            goto L57
        L49:
            io.ktor.http.content.OutgoingContent r12 = (io.ktor.http.content.OutgoingContent) r12
            if (r12 == 0) goto L58
            r10.k = r3
            r10.j = r4
            java.lang.Object r11 = r0.f(r12, r10)
            if (r11 != r1) goto L58
        L57:
            return r1
        L58:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformRequestBodyHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
