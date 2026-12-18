package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final /* synthetic */ class LazyActorCoroutine$onSend$1 extends FunctionReferenceImpl implements Function3<LazyActorCoroutine<?>, SelectInstance<?>, Object, Unit> {
    static {
        new LazyActorCoroutine$onSend$1(3, LazyActorCoroutine.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        LazyActorCoroutine lazyActorCoroutine = (LazyActorCoroutine) obj;
        int i = LazyActorCoroutine.j;
        lazyActorCoroutine.getClass();
        CancellableKt.b(null, lazyActorCoroutine);
        BufferedChannel bufferedChannel = lazyActorCoroutine.i;
        bufferedChannel.getClass();
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.n;
        TypeIntrinsics.c(3, bufferedChannel$onSend$1);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.n;
        TypeIntrinsics.c(3, bufferedChannel$onSend$2);
        new SelectClause2Impl(bufferedChannel, bufferedChannel$onSend$1, bufferedChannel$onSend$2).b.g(lazyActorCoroutine, (SelectInstance) obj2, obj3);
        return Unit.a;
    }
}
