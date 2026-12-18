package androidx.room;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.q;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/TransactionExecutor;", "Ljava/util/concurrent/Executor;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TransactionExecutor implements Executor {
    public final Executor f;
    public final ArrayDeque g;
    public Runnable h;
    public final Object i;

    public TransactionExecutor(Executor executor) {
        executor.getClass();
        this.f = executor;
        this.g = new ArrayDeque();
        this.i = new Object();
    }

    public final void a() {
        synchronized (this.i) {
            Object objPoll = this.g.poll();
            Runnable runnable = (Runnable) objPoll;
            this.h = runnable;
            if (objPoll != null) {
                this.f.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.i) {
            this.g.offer(new q(runnable, 22, this));
            if (this.h == null) {
                a();
            }
        }
    }
}
