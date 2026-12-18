package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzk implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzl g;

    public zzk(zzl zzlVar, Task task) {
        this.g = zzlVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.g) {
            try {
                OnFailureListener onFailureListener = this.g.h;
                if (onFailureListener != null) {
                    Exception excH = this.f.h();
                    Preconditions.f(excH);
                    onFailureListener.c(excH);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
