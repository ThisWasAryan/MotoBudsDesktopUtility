package kotlinx.coroutines.stream;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002R\u000b\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/stream/StreamFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/atomicfu/AtomicBoolean;", "consumed", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class StreamFlow<T> implements Flow<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object b(FlowCollector flowCollector, Continuation continuation) {
        StreamFlow$collect$1 streamFlow$collect$1;
        if (continuation instanceof StreamFlow$collect$1) {
            streamFlow$collect$1 = (StreamFlow$collect$1) continuation;
            int i = streamFlow$collect$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                streamFlow$collect$1.m = i - Integer.MIN_VALUE;
            } else {
                streamFlow$collect$1 = new StreamFlow$collect$1(this, continuation);
            }
        } else {
            streamFlow$collect$1 = new StreamFlow$collect$1(this, continuation);
        }
        Object obj = streamFlow$collect$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = streamFlow$collect$1.m;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                if (f.compareAndSet(this, 0, 1)) {
                    throw null;
                }
                j.m("Stream.consumeAsFlow can be collected only once");
                return null;
            }
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Iterator it = streamFlow$collect$1.j;
            FlowCollector flowCollector2 = streamFlow$collect$1.i;
            ResultKt.b(obj);
            while (it.hasNext()) {
                Object next = it.next();
                streamFlow$collect$1.i = flowCollector2;
                streamFlow$collect$1.j = it;
                streamFlow$collect$1.m = 1;
                if (flowCollector2.emit(next, streamFlow$collect$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
