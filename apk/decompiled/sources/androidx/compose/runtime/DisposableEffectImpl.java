package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/DisposableEffectImpl;", "Landroidx/compose/runtime/RememberObserver;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DisposableEffectImpl implements RememberObserver {
    public final Function1 f;
    public DisposableEffectResult g;

    public DisposableEffectImpl(Function1 function1) {
        this.f = function1;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void c() {
        DisposableEffectResult disposableEffectResult = this.g;
        if (disposableEffectResult != null) {
            disposableEffectResult.b();
        }
        this.g = null;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void d() {
        this.g = (DisposableEffectResult) this.f.i(EffectsKt.a);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void b() {
    }
}
