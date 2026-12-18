package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/CoroutineDispatcher;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class EventLoop extends CoroutineDispatcher {
    public static final /* synthetic */ int k = 0;
    public long h;
    public boolean i;
    public ArrayDeque j;

    public final void A1(boolean z) {
        this.h = (z ? 4294967296L : 1L) + this.h;
        if (z) {
            return;
        }
        this.i = true;
    }

    public long G1() {
        return !K1() ? Long.MAX_VALUE : 0L;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher K0(int i, String str) {
        LimitedDispatcherKt.a(i);
        return this;
    }

    public final boolean K1() {
        ArrayDeque arrayDeque = this.j;
        if (arrayDeque == null) {
            return false;
        }
        DispatchedTask dispatchedTask = (DispatchedTask) (arrayDeque.isEmpty() ? null : arrayDeque.removeFirst());
        if (dispatchedTask == null) {
            return false;
        }
        dispatchedTask.run();
        return true;
    }

    public final void T0(boolean z) {
        long j = this.h - (z ? 4294967296L : 1L);
        this.h = j;
        if (j <= 0 && this.i) {
            shutdown();
        }
    }

    public final void f1(DispatchedTask dispatchedTask) {
        ArrayDeque arrayDeque = this.j;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            this.j = arrayDeque;
        }
        arrayDeque.addLast(dispatchedTask);
    }

    public void shutdown() {
    }
}
