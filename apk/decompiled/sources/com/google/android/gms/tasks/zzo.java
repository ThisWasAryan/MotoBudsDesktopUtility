package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzo implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzp g;

    public zzo(zzp zzpVar, Task task) {
        this.g = zzpVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzp zzpVar = this.g;
        zzw zzwVar = zzpVar.h;
        try {
            Task taskA = zzpVar.g.a(this.f.i());
            Executor executor = TaskExecutors.b;
            taskA.e(executor, zzpVar);
            taskA.d(executor, zzpVar);
            taskA.a(executor, zzpVar);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zzpVar.c((Exception) e.getCause());
            } else {
                zzwVar.o(e);
            }
        } catch (CancellationException unused) {
            zzpVar.b();
        } catch (Exception e2) {
            zzwVar.o(e2);
        }
    }
}
