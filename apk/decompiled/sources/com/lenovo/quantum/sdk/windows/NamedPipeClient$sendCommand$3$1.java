package com.lenovo.quantum.sdk.windows;

import defpackage.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class NamedPipeClient$sendCommand$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CompletableDeferred $jobId;
    public final /* synthetic */ long $requestId;
    public int label;
    public final /* synthetic */ NamedPipeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NamedPipeClient$sendCommand$3$1(CompletableDeferred completableDeferred, NamedPipeClient namedPipeClient, long j, Continuation continuation) {
        super(2, continuation);
        this.$jobId = completableDeferred;
        this.this$0 = namedPipeClient;
        this.$requestId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NamedPipeClient$sendCommand$3$1(this.$jobId, this.this$0, this.$requestId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NamedPipeClient$sendCommand$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            CompletableDeferred completableDeferred = this.$jobId;
            this.label = 1;
            obj = completableDeferred.b0(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        this.this$0.requestIdToJobId.remove(new Long(this.$requestId));
        return new Long(jLongValue);
    }
}
