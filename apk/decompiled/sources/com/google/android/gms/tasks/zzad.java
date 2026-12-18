package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzad<T> implements zzae<T> {
    public final CountDownLatch f = new CountDownLatch(1);

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void b() {
        this.f.countDown();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void c(Exception exc) {
        this.f.countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void d(Object obj) {
        this.f.countDown();
    }
}
