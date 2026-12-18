package kotlinx.coroutines.channels;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002R\u0013\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/ChannelSegment;", "E", "Lkotlinx/coroutines/internal/Segment;", "Lkotlinx/atomicfu/AtomicArray;", "", "data", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ChannelSegment<E> extends Segment<ChannelSegment<E>> {
    public final BufferedChannel j;
    public final /* synthetic */ AtomicReferenceArray k;

    public ChannelSegment(long j, ChannelSegment channelSegment, BufferedChannel bufferedChannel, int i) {
        super(j, channelSegment, i);
        this.j = bufferedChannel;
        this.k = new AtomicReferenceArray(BufferedChannelKt.b * 2);
    }

    @Override // kotlinx.coroutines.internal.Segment
    public final int g() {
        return BufferedChannelKt.b;
    }

    @Override // kotlinx.coroutines.internal.Segment
    public final void h(int i, CoroutineContext coroutineContext) {
        BufferedChannel bufferedChannel;
        int i2 = BufferedChannelKt.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.k.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof Waiter;
            bufferedChannel = this.j;
            if (z2 || (objL instanceof WaiterEB)) {
                if (k(objL, i, z ? BufferedChannelKt.j : BufferedChannelKt.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        bufferedChannel.getClass();
                        Function1 function1 = bufferedChannel.g;
                        if (function1 != null) {
                            OnUndeliveredElementKt.a(function1, obj, coroutineContext);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == BufferedChannelKt.j || objL == BufferedChannelKt.k) {
                    break;
                }
                if (objL != BufferedChannelKt.g && objL != BufferedChannelKt.f) {
                    if (objL == BufferedChannelKt.i || objL == BufferedChannelKt.d || objL == BufferedChannelKt.l) {
                        return;
                    }
                    j.B(objL, "unexpected state: ");
                    return;
                }
            }
        }
        n(i, null);
        if (z) {
            bufferedChannel.getClass();
            Function1 function2 = bufferedChannel.g;
            if (function2 != null) {
                OnUndeliveredElementKt.a(function2, obj, coroutineContext);
            }
        }
    }

    public final boolean k(Object obj, int i, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.k;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.k.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            BufferedChannel bufferedChannel = this.j;
            bufferedChannel.getClass();
            bufferedChannel.S((this.h * ((long) BufferedChannelKt.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.k.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.k.set((i * 2) + 1, obj);
    }
}
