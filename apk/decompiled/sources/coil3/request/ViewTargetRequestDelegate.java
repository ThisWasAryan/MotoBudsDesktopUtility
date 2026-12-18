package coil3.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import coil3.RealImageLoader;
import coil3.target.ViewTarget;
import coil3.util.LifecyclesKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/request/ViewTargetRequestDelegate;", "Lcoil3/request/RequestDelegate;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ViewTargetRequestDelegate implements RequestDelegate, DefaultLifecycleObserver {
    public final RealImageLoader f;
    public final ImageRequest g;
    public final ViewTarget h;
    public final Lifecycle i;
    public final Job j;

    public ViewTargetRequestDelegate(RealImageLoader realImageLoader, ImageRequest imageRequest, ViewTarget viewTarget, Lifecycle lifecycle, Job job) {
        this.f = realImageLoader;
        this.g = imageRequest;
        this.h = viewTarget;
        this.i = lifecycle;
        this.j = job;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void F(LifecycleOwner lifecycleOwner) {
        ViewTargetRequestManagerKt.a(this.h.d()).a();
    }

    public final void a() {
        this.j.i(null);
        ViewTarget viewTarget = this.h;
        boolean z = viewTarget instanceof LifecycleObserver;
        Lifecycle lifecycle = this.i;
        if (z && lifecycle != null) {
            lifecycle.c((LifecycleObserver) viewTarget);
        }
        if (lifecycle != null) {
            lifecycle.c(this);
        }
    }

    @Override // coil3.request.RequestDelegate
    public final Object g(Continuation continuation) {
        Object objA;
        Lifecycle lifecycle = this.i;
        return (lifecycle == null || (objA = LifecyclesKt.a(lifecycle, (ContinuationImpl) continuation)) != CoroutineSingletons.f) ? Unit.a : objA;
    }

    @Override // coil3.request.RequestDelegate
    public final void h() {
        ViewTarget viewTarget = this.h;
        if (viewTarget.d().isAttachedToWindow()) {
            return;
        }
        ViewTargetRequestManager viewTargetRequestManagerA = ViewTargetRequestManagerKt.a(viewTarget.d());
        ViewTargetRequestDelegate viewTargetRequestDelegate = viewTargetRequestManagerA.i;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.a();
        }
        viewTargetRequestManagerA.i = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // coil3.request.RequestDelegate
    public final void start() {
        Lifecycle lifecycle = this.i;
        if (lifecycle != null) {
            lifecycle.a(this);
        }
        ViewTarget viewTarget = this.h;
        if ((viewTarget instanceof LifecycleObserver) && lifecycle != null) {
            LifecycleObserver lifecycleObserver = (LifecycleObserver) viewTarget;
            lifecycle.c(lifecycleObserver);
            lifecycle.a(lifecycleObserver);
        }
        ViewTargetRequestManager viewTargetRequestManagerA = ViewTargetRequestManagerKt.a(viewTarget.d());
        ViewTargetRequestDelegate viewTargetRequestDelegate = viewTargetRequestManagerA.i;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.a();
        }
        viewTargetRequestManagerA.i = this;
    }
}
