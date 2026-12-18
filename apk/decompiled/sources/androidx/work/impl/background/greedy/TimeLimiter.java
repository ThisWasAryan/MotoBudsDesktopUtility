package androidx.work.impl.background.greedy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.RunnableScheduler;
import androidx.work.impl.DefaultRunnableScheduler;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.WorkLauncherImpl;
import defpackage.q;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/background/greedy/TimeLimiter;", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TimeLimiter {
    public final RunnableScheduler a;
    public final WorkLauncherImpl b;
    public final Object c;
    public final LinkedHashMap d;

    public TimeLimiter(DefaultRunnableScheduler defaultRunnableScheduler, WorkLauncherImpl workLauncherImpl) {
        defaultRunnableScheduler.getClass();
        this.a = defaultRunnableScheduler;
        this.b = workLauncherImpl;
        this.c = new Object();
        this.d = new LinkedHashMap();
    }

    public final void a(StartStopToken startStopToken) {
        Runnable runnable;
        startStopToken.getClass();
        synchronized (this.c) {
            runnable = (Runnable) this.d.remove(startStopToken);
        }
        if (runnable != null) {
            this.a.b(runnable);
        }
    }

    public final void b(StartStopToken startStopToken) {
        startStopToken.getClass();
        q qVar = new q(this, 21, startStopToken);
        synchronized (this.c) {
        }
        this.a.a(qVar, 5400000L);
    }
}
