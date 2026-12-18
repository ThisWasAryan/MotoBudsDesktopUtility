package com.lenovo.quantum.sdk.windows;

import com.lenovo.quantum.sdk.QTCallback;
import defpackage.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class NamedPipeClient$connectService$1$1$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ QTCallback $callback;
    public final /* synthetic */ Object $platformContext;
    public int label;
    public final /* synthetic */ NamedPipeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NamedPipeClient$connectService$1$1$2(NamedPipeClient namedPipeClient, QTCallback qTCallback, Object obj, Continuation continuation) {
        super(2, continuation);
        this.this$0 = namedPipeClient;
        this.$callback = qTCallback;
        this.$platformContext = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NamedPipeClient$connectService$1$1$2(this.this$0, this.$callback, this.$platformContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NamedPipeClient$connectService$1$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            NamedPipeClient namedPipeClient = this.this$0;
            QTCallback qTCallback = this.$callback;
            this.label = 1;
            if (NamedPipeClient.access$pollForReceive(namedPipeClient, qTCallback, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        this.this$0.disconnectFromService(this.$platformContext);
        return Unit.a;
    }
}
