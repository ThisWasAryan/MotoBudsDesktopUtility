package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zacq implements Runnable {
    public final /* synthetic */ zact f;

    public zacq(zact zactVar) {
        this.f = zactVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.q.b(new ConnectionResult(4));
    }
}
