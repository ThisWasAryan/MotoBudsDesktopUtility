package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/CompositionContext;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class CompositionContext {
    public abstract void a(CompositionImpl compositionImpl, ComposableLambdaImpl composableLambdaImpl);

    public abstract void b(MovableContentStateReference movableContentStateReference);

    /* JADX INFO: renamed from: d */
    public abstract boolean getB();

    /* JADX INFO: renamed from: e */
    public abstract boolean getC();

    public PersistentCompositionLocalMap f() {
        return CompositionContextKt.a;
    }

    /* JADX INFO: renamed from: g */
    public abstract int getA();

    public abstract CoroutineContext h();

    /* JADX INFO: renamed from: i */
    public CompositionObserverHolder getD() {
        return null;
    }

    public abstract void j(MovableContentStateReference movableContentStateReference);

    public abstract void k(CompositionImpl compositionImpl);

    public abstract void l(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState);

    public MovableContentState m(MovableContentStateReference movableContentStateReference) {
        return null;
    }

    public abstract void p(CompositionImpl compositionImpl);

    public abstract void s(CompositionImpl compositionImpl);

    public void c() {
    }

    public void q() {
    }

    public void n(Set set) {
    }

    public void o(ComposerImpl composerImpl) {
    }

    public void r(Composer composer) {
    }
}
