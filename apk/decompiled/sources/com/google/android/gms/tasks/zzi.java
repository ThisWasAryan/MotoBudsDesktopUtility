package com.google.android.gms.tasks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzi implements Runnable {
    public final /* synthetic */ Task f;
    public final /* synthetic */ zzj g;

    public zzi(zzj zzjVar, Task task) {
        this.g = zzjVar;
        this.f = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.g) {
            try {
                OnCompleteListener onCompleteListener = this.g.h;
                if (onCompleteListener != null) {
                    onCompleteListener.e(this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
