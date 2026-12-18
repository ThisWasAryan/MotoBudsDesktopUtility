package com.google.android.gms.tasks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzc implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzd g;

    public zzc(zzd zzdVar, Task task) {
        this.g = zzdVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task task = this.f;
        boolean zK = task.k();
        zzd zzdVar = this.g;
        zzw zzwVar = zzdVar.h;
        if (zK) {
            zzwVar.q();
            return;
        }
        try {
            zzwVar.p(zzdVar.g.c(task));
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
