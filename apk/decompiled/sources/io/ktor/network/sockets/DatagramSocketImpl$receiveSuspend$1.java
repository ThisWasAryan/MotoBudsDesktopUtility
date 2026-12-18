package io.ktor.network.sockets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.util.PoolsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.network.sockets.DatagramSocketImpl", f = "DatagramSocketImpl.kt", l = {90}, m = "receiveSuspend", v = 1)
final class DatagramSocketImpl$receiveSuspend$1 extends ContinuationImpl {
    public DatagramSocketImpl i;
    public /* synthetic */ Object j;
    public final /* synthetic */ DatagramSocketImpl k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl$receiveSuspend$1(DatagramSocketImpl datagramSocketImpl, Continuation continuation) {
        super(continuation);
        this.k = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        int i = DatagramSocketImpl.i;
        DatagramSocketImpl datagramSocketImpl = this.k;
        datagramSocketImpl.getClass();
        int i2 = this.l;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.l = i2 - Integer.MIN_VALUE;
        } else {
            this = new DatagramSocketImpl$receiveSuspend$1(datagramSocketImpl, this);
        }
        Object obj2 = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.l;
        if (i3 == 0) {
            ResultKt.b(obj2);
            datagramSocketImpl.a(SelectInterest.READ, true);
            this.i = datagramSocketImpl;
            this.l = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DatagramSocketImpl datagramSocketImpl2 = this.i;
        ResultKt.b(obj2);
        try {
            datagramSocketImpl2.getClass();
            throw null;
        } catch (Throwable unused) {
            PoolsKt.a.v1(null);
            throw null;
        }
    }
}
