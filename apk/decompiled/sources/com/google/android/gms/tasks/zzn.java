package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzn implements zzq {
    public final Executor f;
    public final Object g = new Object();
    public final OnSuccessListener h;

    public zzn(Executor executor, OnSuccessListener onSuccessListener) {
        this.f = executor;
        this.h = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(Task task) {
        if (task.m()) {
            synchronized (this.g) {
                try {
                    if (this.h == null) {
                        return;
                    }
                    this.f.execute(new zzm(this, task));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
