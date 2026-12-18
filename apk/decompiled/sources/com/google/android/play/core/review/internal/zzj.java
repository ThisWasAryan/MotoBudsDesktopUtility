package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzj implements Runnable {
    public final TaskCompletionSource f;

    public zzj() {
        this.f = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            TaskCompletionSource taskCompletionSource = this.f;
            if (taskCompletionSource != null) {
                taskCompletionSource.c(e);
            }
        }
    }

    public zzj(TaskCompletionSource taskCompletionSource) {
        this.f = taskCompletionSource;
    }
}
