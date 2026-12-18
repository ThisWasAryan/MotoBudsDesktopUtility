package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.sse.ServerSentEvent;
import io.ktor.utils.io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lio/ktor/sse/ServerSentEvent;", "cause", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.DefaultClientSSESession$_incoming$3", f = "DefaultClientSSESession.kt", l = {}, m = "invokeSuspend", v = 1)
final class DefaultClientSSESession$_incoming$3 extends SuspendLambda implements Function3<FlowCollector<? super ServerSentEvent>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Throwable j;
    public final /* synthetic */ DefaultClientSSESession k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession$_incoming$3(DefaultClientSSESession defaultClientSSESession, Continuation continuation) {
        super(3, continuation);
        this.k = defaultClientSSESession;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        DefaultClientSSESession$_incoming$3 defaultClientSSESession$_incoming$3 = new DefaultClientSSESession$_incoming$3(this.k, (Continuation) obj3);
        defaultClientSSESession$_incoming$3.j = (Throwable) obj2;
        Unit unit = Unit.a;
        defaultClientSSESession$_incoming$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = DefaultClientSSESession.r;
        DefaultClientSSESession defaultClientSSESession = this.k;
        if (atomicIntegerFieldUpdater.compareAndSet(defaultClientSSESession, 0, 1)) {
            JobKt.b(defaultClientSSESession.g);
            ByteReadChannelKt.a(defaultClientSSESession.f);
            JobKt.b(defaultClientSSESession.p);
        }
        if (th == null || (th instanceof CancellationException)) {
            return Unit.a;
        }
        throw new SSEClientException(null, th, th.getMessage(), 1);
    }
}
