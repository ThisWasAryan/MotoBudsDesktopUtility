package coil3.request;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/request/ViewTargetDisposable;", "Lcoil3/request/Disposable;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ViewTargetDisposable implements Disposable {
    public final View a;
    public volatile Deferred b;

    public ViewTargetDisposable(View view, Deferred deferred) {
        this.a = view;
        this.b = deferred;
    }

    @Override // coil3.request.Disposable
    public final void b() {
        boolean z;
        ViewTargetRequestManager viewTargetRequestManagerA = ViewTargetRequestManagerKt.a(this.a);
        synchronized (viewTargetRequestManagerA) {
            z = this != viewTargetRequestManagerA.g;
        }
        if (z) {
            return;
        }
        ViewTargetRequestManagerKt.a(this.a).a();
    }
}
