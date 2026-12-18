package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ProduceKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ProducerScope producerScope, Function0 function0, Continuation continuation) {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (continuation instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) continuation;
            int i = produceKt$awaitClose$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.l = i - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(continuation);
            }
        } else {
            produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(continuation);
        }
        Object obj = produceKt$awaitClose$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = produceKt$awaitClose$1.l;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                if (produceKt$awaitClose$1.getJ().F(Job.Key.f) != producerScope) {
                    j.m("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                produceKt$awaitClose$1.i = producerScope;
                produceKt$awaitClose$1.j = function0;
                produceKt$awaitClose$1.l = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(produceKt$awaitClose$1));
                cancellableContinuationImpl.r();
                producerScope.r(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        Unit unit = Unit.a;
                        cancellableContinuationImpl2.resumeWith(unit);
                        return unit;
                    }
                });
                if (cancellableContinuationImpl.q() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function0 = produceKt$awaitClose$1.j;
                ResultKt.b(obj);
            }
            function0.invoke();
            return Unit.a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    public static final ReceiveChannel b(CoroutineScope coroutineScope, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function2 function2) {
        ProducerCoroutine producerCoroutine = new ProducerCoroutine(CoroutineContextKt.b(coroutineScope, coroutineContext), ChannelKt.a(i, 4, bufferOverflow));
        producerCoroutine.B0(coroutineStart, producerCoroutine, function2);
        return producerCoroutine;
    }

    public static ReceiveChannel c(CoroutineScope coroutineScope, int i, Function2 function2, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        BufferOverflow bufferOverflow = BufferOverflow.f;
        CoroutineStart coroutineStart = CoroutineStart.f;
        return b(coroutineScope, EmptyCoroutineContext.f, i, bufferOverflow, coroutineStart, function2);
    }
}
