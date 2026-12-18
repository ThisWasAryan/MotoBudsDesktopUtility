package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzj implements zzq {
    public final Executor f;
    public final Object g = new Object();
    public final OnCompleteListener h;

    public zzj(Executor executor, OnCompleteListener onCompleteListener) {
        this.f = executor;
        this.h = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(Task task) {
        synchronized (this.g) {
            try {
                if (this.h == null) {
                    return;
                }
                this.f.execute(new zzi(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
