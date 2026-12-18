package io.ktor.network.selector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/network/selector/LockFreeMPSCQueue;", "", "E", "ktor-network"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LockFreeMPSCQueue<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(LockFreeMPSCQueue.class, Object.class, "curRef");

    @NotNull
    private volatile /* synthetic */ Object curRef;

    public final boolean a() {
        return ((LockFreeMPSCQueueCore) this.curRef).a();
    }

    public final Object b() {
        while (true) {
            LockFreeMPSCQueueCore lockFreeMPSCQueueCore = (LockFreeMPSCQueueCore) this.curRef;
            Object objC = lockFreeMPSCQueueCore.c();
            if (objC != LockFreeMPSCQueueCore.f) {
                return objC;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            LockFreeMPSCQueueCore lockFreeMPSCQueueCoreB = lockFreeMPSCQueueCore.b();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, lockFreeMPSCQueueCore, lockFreeMPSCQueueCoreB) && atomicReferenceFieldUpdater.get(this) == lockFreeMPSCQueueCore) {
            }
        }
    }
}
