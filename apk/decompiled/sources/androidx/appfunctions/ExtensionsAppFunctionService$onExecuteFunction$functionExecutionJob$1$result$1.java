package androidx.appfunctions;

import androidx.appfunctions.metadata.AppFunctionMetadata;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/appfunctions/ExecuteAppFunctionResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1", f = "ExtensionsAppFunctionService.kt", l = {94}, m = "invokeSuspend", v = 1)
final class ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExecuteAppFunctionResponse>, Object> {
    public int j;
    public final /* synthetic */ ExtensionsAppFunctionService k;
    public final /* synthetic */ com.android.extensions.appfunctions.ExecuteAppFunctionRequest l;
    public final /* synthetic */ AppFunctionMetadata m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1(ExtensionsAppFunctionService extensionsAppFunctionService, com.android.extensions.appfunctions.ExecuteAppFunctionRequest executeAppFunctionRequest, AppFunctionMetadata appFunctionMetadata, Continuation continuation) {
        super(2, continuation);
        this.k = extensionsAppFunctionService;
        this.l = executeAppFunctionRequest;
        this.m = appFunctionMetadata;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExtensionsAppFunctionService$onExecuteFunction$functionExecutionJob$1$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        ExecuteAppFunctionRequest executeAppFunctionRequestA = ExecuteAppFunctionRequest.Companion.a(this.l, this.m);
        this.j = 1;
        Object objExecuteFunction = this.k.executeFunction(executeAppFunctionRequestA, this);
        return objExecuteFunction == coroutineSingletons ? coroutineSingletons : objExecuteFunction;
    }
}
