package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements LifecycleEventObserver {
    public final /* synthetic */ OnBackPressedDispatcher f;
    public final /* synthetic */ ComponentActivity g;

    public /* synthetic */ b(OnBackPressedDispatcher onBackPressedDispatcher, ComponentActivity componentActivity) {
        this.f = onBackPressedDispatcher;
        this.g = componentActivity;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = ComponentActivity.y;
        if (event == Lifecycle.Event.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = ComponentActivity.Api33Impl.a.a(this.g);
            onBackInvokedDispatcherA.getClass();
            OnBackPressedDispatcher onBackPressedDispatcher = this.f;
            onBackPressedDispatcher.e = onBackInvokedDispatcherA;
            onBackPressedDispatcher.d(onBackPressedDispatcher.g);
        }
    }
}
