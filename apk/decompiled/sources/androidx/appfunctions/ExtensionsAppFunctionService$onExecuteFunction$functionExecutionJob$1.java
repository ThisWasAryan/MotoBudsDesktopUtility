package androidx.appfunctions;

import android.os.OutcomeReceiver;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1", f = "ExtensionsAppFunctionService.kt", l = {86, 93}, m = "invokeSuspend", v = 1)
public final class ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ ExtensionsAppFunctionService k;
    public final /* synthetic */ com.android.extensions.appfunctions.ExecuteAppFunctionRequest l;
    public final /* synthetic */ String m;
    public final /* synthetic */ OutcomeReceiver n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1(ExtensionsAppFunctionService extensionsAppFunctionService, com.android.extensions.appfunctions.ExecuteAppFunctionRequest executeAppFunctionRequest, String str, OutcomeReceiver outcomeReceiver, Continuation continuation) {
        super(2, continuation);
        this.k = extensionsAppFunctionService;
        this.l = executeAppFunctionRequest;
        this.m = str;
        this.n = outcomeReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r8 == r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "No function found with identifier: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r7.j
            r3 = 0
            r4 = 2
            r5 = 1
            androidx.appfunctions.ExtensionsAppFunctionService r6 = r7.k
            if (r2 == 0) goto L21
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L17
            kotlin.ResultKt.b(r8)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            goto L55
        L15:
            r8 = move-exception
            goto L7c
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r3
        L1d:
            kotlin.ResultKt.b(r8)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            goto L39
        L21:
            kotlin.ResultKt.b(r8)
            r8 = r6
            android.content.Context r8 = (android.content.Context) r8     // Catch: androidx.appfunctions.AppFunctionException -> L15
            com.android.extensions.appfunctions.ExecuteAppFunctionRequest r2 = r7.l     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.String r2 = r2.getFunctionIdentifier()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r2.getClass()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r7.j = r5     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.Object r8 = androidx.appfunctions.internal.AppFunctionMetadataUtils.a(r8, r2, r7)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            if (r8 != r1) goto L39
            goto L54
        L39:
            androidx.appfunctions.metadata.AppFunctionMetadata r8 = (androidx.appfunctions.metadata.AppFunctionMetadata) r8     // Catch: androidx.appfunctions.AppFunctionException -> L15
            if (r8 == 0) goto L58
            kotlin.Lazy r0 = androidx.appfunctions.internal.Dispatchers.a     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.Object r0 = r0.getValue()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0     // Catch: androidx.appfunctions.AppFunctionException -> L15
            androidx.appfunctions.ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1 r2 = new androidx.appfunctions.ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1     // Catch: androidx.appfunctions.AppFunctionException -> L15
            com.android.extensions.appfunctions.ExecuteAppFunctionRequest r5 = r7.l     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r2.<init>(r6, r5, r8, r3)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r7.j = r4     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.f(r0, r2, r7)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            if (r8 != r1) goto L55
        L54:
            return r1
        L55:
            androidx.appfunctions.ExecuteAppFunctionResponse r8 = (androidx.appfunctions.ExecuteAppFunctionResponse) r8     // Catch: androidx.appfunctions.AppFunctionException -> L15
            goto L82
        L58:
            androidx.appfunctions.AppFunctionFunctionNotFoundException r8 = new androidx.appfunctions.AppFunctionFunctionNotFoundException     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r1.<init>(r0)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            com.android.extensions.appfunctions.ExecuteAppFunctionRequest r0 = r7.l     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.String r0 = r0.getFunctionIdentifier()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r1.append(r0)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.String r0 = " in package: "
            r1.append(r0)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.String r0 = r6.getPackageName()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r1.append(r0)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            java.lang.String r0 = r1.toString()     // Catch: androidx.appfunctions.AppFunctionException -> L15
            r8.<init>(r0)     // Catch: androidx.appfunctions.AppFunctionException -> L15
            throw r8     // Catch: androidx.appfunctions.AppFunctionException -> L15
        L7c:
            androidx.appfunctions.ExecuteAppFunctionResponse$Error r0 = new androidx.appfunctions.ExecuteAppFunctionResponse$Error
            r0.<init>(r8)
            r8 = r0
        L82:
            boolean r0 = r8 instanceof androidx.appfunctions.ExecuteAppFunctionResponse.Success
            android.os.OutcomeReceiver r1 = r7.n
            if (r0 == 0) goto La2
            androidx.appfunctions.ExecuteAppFunctionResponse$Success r8 = (androidx.appfunctions.ExecuteAppFunctionResponse.Success) r8
            android.content.Context r6 = (android.content.Context) r6
            androidx.appfunctions.AppFunctionData r0 = r8.a
            q1 r2 = new q1
            r3 = 15
            java.lang.String r7 = r7.m
            r2.<init>(r6, r3, r7)
            r0.t(r2)
            com.android.extensions.appfunctions.ExecuteAppFunctionResponse r7 = r8.b()
            r1.onResult(r7)
            goto Lb3
        La2:
            boolean r7 = r8 instanceof androidx.appfunctions.ExecuteAppFunctionResponse.Error
            if (r7 == 0) goto Lb6
            androidx.appfunctions.ExecuteAppFunctionResponse$Error r8 = (androidx.appfunctions.ExecuteAppFunctionResponse.Error) r8
            androidx.appfunctions.AppFunctionException r7 = r8.a
            com.android.extensions.appfunctions.AppFunctionException r7 = r7.a()
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            r1.onError(r7)
        Lb3:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        Lb6:
            defpackage.y5.d()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appfunctions.ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
