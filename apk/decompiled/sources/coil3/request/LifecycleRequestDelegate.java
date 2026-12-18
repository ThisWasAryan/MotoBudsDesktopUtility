package coil3.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil3.util.LifecyclesKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/request/LifecycleRequestDelegate;", "Lcoil3/request/RequestDelegate;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class LifecycleRequestDelegate implements RequestDelegate, DefaultLifecycleObserver {
    public final Lifecycle f;
    public final Job g;

    public LifecycleRequestDelegate(Lifecycle lifecycle, Job job) {
        this.f = lifecycle;
        this.g = job;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void F(LifecycleOwner lifecycleOwner) {
        this.g.i(null);
    }

    @Override // coil3.request.RequestDelegate
    public final void e() {
        this.f.c(this);
    }

    @Override // coil3.request.RequestDelegate
    public final Object g(Continuation continuation) throws Throwable {
        Object objA = LifecyclesKt.a(this.f, (ContinuationImpl) continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    @Override // coil3.request.RequestDelegate
    public final void start() {
        this.f.a(this);
    }
}
