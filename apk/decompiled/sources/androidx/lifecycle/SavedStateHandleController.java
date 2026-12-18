package androidx.lifecycle;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.SavedStateRegistry;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/LifecycleEventObserver;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SavedStateHandleController implements LifecycleEventObserver, AutoCloseable {
    public final String f;
    public final SavedStateHandle g;
    public boolean h;

    public SavedStateHandleController(String str, SavedStateHandle savedStateHandle) {
        this.f = str;
        this.g = savedStateHandle;
    }

    public final void a(Lifecycle lifecycle, SavedStateRegistry savedStateRegistry) {
        savedStateRegistry.getClass();
        lifecycle.getClass();
        if (this.h) {
            j.m("Already attached to lifecycleOwner");
            return;
        }
        this.h = true;
        lifecycle.a(this);
        savedStateRegistry.c(this.f, this.g.b.e);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.h = false;
            lifecycleOwner.getK().c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
