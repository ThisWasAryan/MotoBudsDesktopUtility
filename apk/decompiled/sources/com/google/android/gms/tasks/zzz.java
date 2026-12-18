package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzz implements Runnable {
    public final /* synthetic */ zzw f;
    public final /* synthetic */ Callable g;

    public zzz(zzw zzwVar, Callable callable) {
        this.f = zzwVar;
        this.g = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzw zzwVar = this.f;
        try {
            zzwVar.p(this.g.call());
        } catch (Exception e) {
            zzwVar.o(e);
        } catch (Throwable th) {
            zzwVar.o(new RuntimeException(th));
        }
    }
}
