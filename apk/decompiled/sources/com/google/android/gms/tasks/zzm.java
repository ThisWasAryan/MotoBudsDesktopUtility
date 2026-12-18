package com.google.android.gms.tasks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzm implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzn g;

    public zzm(zzn zznVar, Task task) {
        this.g = zznVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.g) {
            try {
                OnSuccessListener onSuccessListener = this.g.h;
                if (onSuccessListener != null) {
                    onSuccessListener.d(this.f.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
