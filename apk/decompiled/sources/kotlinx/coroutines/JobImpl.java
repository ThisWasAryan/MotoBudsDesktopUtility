package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@PublishedApi
public class JobImpl extends JobSupport implements CompletableJob {
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobImpl(Job job) {
        super(true);
        boolean z = true;
        Y(job);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.g;
        ChildHandle childHandle = (ChildHandle) atomicReferenceFieldUpdater.get(this);
        ChildHandleNode childHandleNode = childHandle instanceof ChildHandleNode ? (ChildHandleNode) childHandle : null;
        if (childHandleNode == null) {
            z = false;
            break;
        }
        JobSupport jobSupportL = childHandleNode.l();
        while (!jobSupportL.getH()) {
            ChildHandle childHandle2 = (ChildHandle) atomicReferenceFieldUpdater.get(jobSupportL);
            ChildHandleNode childHandleNode2 = childHandle2 instanceof ChildHandleNode ? (ChildHandleNode) childHandle2 : null;
            if (childHandleNode2 == null) {
                z = false;
                break;
            }
            jobSupportL = childHandleNode2.l();
        }
        this.h = z;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean Q() {
        return true;
    }

    @Override // kotlinx.coroutines.CompletableJob
    public final boolean e() {
        return d0(Unit.a);
    }

    @Override // kotlinx.coroutines.CompletableJob
    public final boolean f(Throwable th) {
        return d0(new CompletedExceptionally(th, false));
    }
}
