package defpackage;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xc implements Executor {
    public final /* synthetic */ Choreographer f;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f.postFrameCallback(new ib(runnable));
    }
}
