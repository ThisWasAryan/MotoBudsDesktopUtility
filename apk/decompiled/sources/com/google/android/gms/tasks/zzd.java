package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzd implements zzq {
    public final Executor f;
    public final Continuation g;
    public final zzw h;

    public zzd(Executor executor, Continuation continuation, zzw zzwVar) {
        this.f = executor;
        this.g = continuation;
        this.h = zzwVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(Task task) {
        this.f.execute(new zzc(this, task));
    }
}
