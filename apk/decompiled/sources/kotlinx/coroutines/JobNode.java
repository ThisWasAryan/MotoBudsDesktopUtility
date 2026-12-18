package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/Incomplete;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public abstract class JobNode extends LockFreeLinkedListNode implements DisposableHandle, Incomplete {
    public JobSupport i;

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: a */
    public final boolean getF() {
        return true;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public final void b() {
        JobSupport jobSupportL = l();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.f;
            Object obj = atomicReferenceFieldUpdater.get(jobSupportL);
            if (obj instanceof JobNode) {
                if (obj != this) {
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(jobSupportL, obj, JobSupportKt.g)) {
                    if (atomicReferenceFieldUpdater.get(jobSupportL) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof Incomplete) || ((Incomplete) obj).getF() == null) {
                return;
            }
            k();
            return;
        }
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: c */
    public final NodeList getF() {
        return null;
    }

    public Job getParent() {
        return l();
    }

    public final JobSupport l() {
        JobSupport jobSupport = this.i;
        if (jobSupport != null) {
            return jobSupport;
        }
        Intrinsics.f("job");
        throw null;
    }

    public abstract boolean m();

    public abstract void n(Throwable th);

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        return getClass().getSimpleName() + '@' + DebugStringsKt.a(this) + "[job@" + DebugStringsKt.a(l()) + ']';
    }
}
