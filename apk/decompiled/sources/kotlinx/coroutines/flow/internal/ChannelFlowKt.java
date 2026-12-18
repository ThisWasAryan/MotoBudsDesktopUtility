package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ChannelFlowKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) throws Throwable {
        ChannelFlowKt$withContextUndispatched$1 channelFlowKt$withContextUndispatched$1;
        Object objC;
        Object objInvoke;
        if (continuation instanceof ChannelFlowKt$withContextUndispatched$1) {
            channelFlowKt$withContextUndispatched$1 = (ChannelFlowKt$withContextUndispatched$1) continuation;
            int i = channelFlowKt$withContextUndispatched$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelFlowKt$withContextUndispatched$1.o = i - Integer.MIN_VALUE;
            } else {
                channelFlowKt$withContextUndispatched$1 = new ChannelFlowKt$withContextUndispatched$1(continuation);
            }
        } else {
            channelFlowKt$withContextUndispatched$1 = new ChannelFlowKt$withContextUndispatched$1(continuation);
        }
        Object obj3 = channelFlowKt$withContextUndispatched$1.n;
        Object obj4 = CoroutineSingletons.f;
        int i2 = channelFlowKt$withContextUndispatched$1.o;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj5 = channelFlowKt$withContextUndispatched$1.l;
            CoroutineContext coroutineContext2 = channelFlowKt$withContextUndispatched$1.k;
            try {
                ResultKt.b(obj3);
                objC = obj5;
                coroutineContext = coroutineContext2;
                ThreadContextKt.a(coroutineContext, objC);
                return obj3;
            } catch (Throwable th) {
                objC = obj5;
                coroutineContext = coroutineContext2;
                th = th;
                ThreadContextKt.a(coroutineContext, objC);
                throw th;
            }
        }
        ResultKt.b(obj3);
        objC = ThreadContextKt.c(coroutineContext, obj2);
        try {
            channelFlowKt$withContextUndispatched$1.i = coroutineContext;
            channelFlowKt$withContextUndispatched$1.j = obj;
            channelFlowKt$withContextUndispatched$1.k = coroutineContext;
            channelFlowKt$withContextUndispatched$1.l = objC;
            channelFlowKt$withContextUndispatched$1.o = 1;
            StackFrameContinuation stackFrameContinuation = new StackFrameContinuation(channelFlowKt$withContextUndispatched$1, coroutineContext);
            if (function2 == null) {
                objInvoke = IntrinsicsKt.c(function2, obj, stackFrameContinuation);
            } else {
                TypeIntrinsics.c(2, function2);
                objInvoke = function2.invoke(obj, stackFrameContinuation);
            }
            obj3 = objInvoke;
            if (obj3 == obj4) {
                return obj4;
            }
            ThreadContextKt.a(coroutineContext, objC);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            ThreadContextKt.a(coroutineContext, objC);
            throw th;
        }
    }
}
