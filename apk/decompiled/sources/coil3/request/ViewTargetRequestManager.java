package coil3.request;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/ViewTargetRequestManager;", "Landroid/view/View$OnAttachStateChangeListener;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ViewTargetRequestManager implements View.OnAttachStateChangeListener {
    public final View f;
    public ViewTargetDisposable g;
    public Job h;
    public ViewTargetRequestDelegate i;
    public boolean j;

    public ViewTargetRequestManager(View view) {
        this.f = view;
    }

    public final synchronized void a() {
        try {
            Job job = this.h;
            if (job != null) {
                job.i(null);
            }
            GlobalScope globalScope = GlobalScope.f;
            DefaultScheduler defaultScheduler = Dispatchers.a;
            this.h = BuildersKt.c(globalScope, MainDispatcherLoader.a.T0(), null, new ViewTargetRequestManager$dispose$1(this, null), 2);
            this.g = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.i;
        if (viewTargetRequestDelegate == null) {
            return;
        }
        this.j = true;
        viewTargetRequestDelegate.f.a(viewTargetRequestDelegate.g);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.i;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.a();
        }
    }
}
