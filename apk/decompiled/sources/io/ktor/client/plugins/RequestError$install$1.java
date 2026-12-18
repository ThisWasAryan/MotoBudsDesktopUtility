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
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.RequestError$install$1", f = "HttpCallValidator.kt", l = {165, 167}, m = "invokeSuspend", v = 1)
final class RequestError$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ PipelineContext k;
    public final /* synthetic */ Function3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestError$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.l = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        RequestError$install$1 requestError$install$1 = new RequestError$install$1(this.l, (Continuation) obj3);
        requestError$install$1.k = (PipelineContext) obj;
        return requestError$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        if (r6 == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r7 == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            io.ktor.util.pipeline.PipelineContext r0 = r6.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r6.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1f
            if (r2 == r5) goto L19
            if (r2 != r4) goto L13
            kotlin.ResultKt.b(r7)
            goto L45
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L19:
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L1d
            goto L49
        L1d:
            r7 = move-exception
            goto L2d
        L1f:
            kotlin.ResultKt.b(r7)
            r6.k = r0     // Catch: java.lang.Throwable -> L1d
            r6.j = r5     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r6 = r0.e(r6)     // Catch: java.lang.Throwable -> L1d
            if (r6 != r1) goto L49
            goto L44
        L2d:
            java.lang.Object r0 = r0.f
            io.ktor.client.request.HttpRequestBuilder r0 = (io.ktor.client.request.HttpRequestBuilder) r0
            org.slf4j.Logger r2 = io.ktor.client.plugins.HttpCallValidatorKt.a
            io.ktor.client.plugins.HttpCallValidatorKt$HttpRequest$1 r2 = new io.ktor.client.plugins.HttpCallValidatorKt$HttpRequest$1
            r2.<init>()
            r6.k = r3
            r6.j = r4
            kotlin.jvm.functions.Function3 r0 = r6.l
            java.lang.Object r7 = r0.g(r2, r7, r6)
            if (r7 != r1) goto L45
        L44:
            return r1
        L45:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 != 0) goto L4c
        L49:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L4c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.RequestError$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
