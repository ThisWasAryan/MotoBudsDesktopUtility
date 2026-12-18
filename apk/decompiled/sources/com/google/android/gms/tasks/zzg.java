package com.google.android.gms.tasks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzg implements Runnable {
    public final /* synthetic */ zzh f;

    public zzg(zzh zzhVar) {
        this.f = zzhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f.g) {
            try {
                OnCanceledListener onCanceledListener = this.f.h;
                if (onCanceledListener != null) {
                    onCanceledListener.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
