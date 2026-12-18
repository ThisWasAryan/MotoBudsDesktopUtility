package com.lenovo.quantum.sdk.windows;

import defpackage.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class NamedPipeClient$connectService$1$1$4 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ NamedPipeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NamedPipeClient$connectService$1$1$4(NamedPipeClient namedPipeClient, Continuation continuation) {
        super(2, continuation);
        this.this$0 = namedPipeClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NamedPipeClient$connectService$1$1$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NamedPipeClient$connectService$1$1$4(this.this$0, (Continuation) obj2).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            NamedPipeClient namedPipeClient = this.this$0;
            this.label = 1;
            if (NamedPipeClient.access$heartbeat(namedPipeClient, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return Unit.a;
    }
}
