package androidx.work.impl;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import defpackage.z3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/impl/WorkLauncherImpl;", "Landroidx/work/impl/WorkLauncher;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class WorkLauncherImpl implements WorkLauncher {
    public final Processor a;
    public final TaskExecutor b;

    public WorkLauncherImpl(Processor processor, TaskExecutor taskExecutor) {
        processor.getClass();
        taskExecutor.getClass();
        this.a = processor;
        this.b = taskExecutor;
    }

    @Override // androidx.work.impl.WorkLauncher
    public final void a(StartStopToken startStopToken, int i) {
        startStopToken.getClass();
        this.b.d(new StopWorkRunnable(this.a, startStopToken, false, i));
    }

    public final void c(StartStopToken startStopToken, WorkerParameters.RuntimeExtras runtimeExtras) {
        startStopToken.getClass();
        this.b.d(new z3(5, this, startStopToken, runtimeExtras));
    }
}
