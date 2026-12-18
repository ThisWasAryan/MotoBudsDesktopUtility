package androidx.appfunctions.service;

import android.content.Context;
import androidx.appfunctions.AppFunctionContext;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.ExecuteAppFunctionRequest;
import androidx.appfunctions.service.internal.AggregatedAppFunctionInvoker;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Map;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.appfunctions.service.AppFunctionServiceDelegate$unsafeInvokeFunction$result$1", f = "AppFunctionServiceDelegate.kt", l = {142}, m = "invokeSuspend", v = 1)
final class AppFunctionServiceDelegate$unsafeInvokeFunction$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public int j;
    public final /* synthetic */ AppFunctionServiceDelegate k;
    public final /* synthetic */ ExecuteAppFunctionRequest l;
    public final /* synthetic */ Map m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppFunctionServiceDelegate$unsafeInvokeFunction$result$1(AppFunctionServiceDelegate appFunctionServiceDelegate, ExecuteAppFunctionRequest executeAppFunctionRequest, Map map, Continuation continuation) {
        super(2, continuation);
        this.k = appFunctionServiceDelegate;
        this.l = executeAppFunctionRequest;
        this.m = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppFunctionServiceDelegate$unsafeInvokeFunction$result$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppFunctionServiceDelegate$unsafeInvokeFunction$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AppFunctionFunctionNotFoundException {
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
        final AppFunctionServiceDelegate appFunctionServiceDelegate = this.k;
        AggregatedAppFunctionInvoker aggregatedAppFunctionInvoker = appFunctionServiceDelegate.c;
        AppFunctionContext appFunctionContext = new AppFunctionContext() { // from class: androidx.appfunctions.service.AppFunctionServiceDelegate$buildAppFunctionContext$1
            @Override // androidx.appfunctions.AppFunctionContext
            public final Context getContext() {
                Context context = appFunctionServiceDelegate.e;
                context.getClass();
                return context;
            }
        };
        String str = this.l.b;
        this.j = 1;
        Object objUnsafeInvoke = aggregatedAppFunctionInvoker.unsafeInvoke(appFunctionContext, str, this.m, this);
        return objUnsafeInvoke == coroutineSingletons ? coroutineSingletons : objUnsafeInvoke;
    }
}
