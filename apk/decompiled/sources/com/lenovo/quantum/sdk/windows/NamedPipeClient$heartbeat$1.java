package com.lenovo.quantum.sdk.windows;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class NamedPipeClient$heartbeat$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Mutex L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NamedPipeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NamedPipeClient$heartbeat$1(NamedPipeClient namedPipeClient, Continuation continuation) {
        super(continuation);
        this.this$0 = namedPipeClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NamedPipeClient.access$heartbeat(this.this$0, this);
    }
}
