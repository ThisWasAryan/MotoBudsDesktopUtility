package androidx.activity.compose;

import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/activity/compose/PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1", "Landroidx/activity/OnBackPressedCallback;", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 extends OnBackPressedCallback {
    public OnBackInstance d;

    @Override // androidx.activity.OnBackPressedCallback
    public final void d() {
        OnBackInstance onBackInstance = this.d;
        if (onBackInstance != null) {
            onBackInstance.a();
        }
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void e() {
        OnBackInstance onBackInstance = this.d;
        if (onBackInstance != null && !onBackInstance.a) {
            onBackInstance.a();
            this.d = null;
        }
        this.d.getClass();
        OnBackInstance onBackInstance2 = this.d;
        if (onBackInstance2 != null) {
            onBackInstance2.b.o(null);
        }
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void f(BackEventCompat backEventCompat) {
        backEventCompat.getClass();
        OnBackInstance onBackInstance = this.d;
        if (onBackInstance != null) {
            onBackInstance.b.t(backEventCompat);
        }
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void g(BackEventCompat backEventCompat) {
        backEventCompat.getClass();
        OnBackInstance onBackInstance = this.d;
        if (onBackInstance != null) {
            onBackInstance.a();
        }
        throw null;
    }
}
