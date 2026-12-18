package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zze implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzf g;

    public zze(zzf zzfVar, Task task) {
        this.g = zzfVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzf zzfVar = this.g;
        zzw zzwVar = zzfVar.h;
        try {
            Task task = (Task) zzfVar.g.c(this.f);
            if (task == null) {
                zzfVar.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.b;
            task.e(executor, zzfVar);
            task.d(executor, zzfVar);
            task.a(executor, zzfVar);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zzwVar.o((Exception) e.getCause());
            } else {
                zzwVar.o(e);
            }
        } catch (Exception e2) {
            zzwVar.o(e2);
        }
    }
}
