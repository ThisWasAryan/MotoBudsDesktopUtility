package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zabn implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ zabq g;

    public zabn(zabq zabqVar, int i) {
        this.g = zabqVar;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.i(this.f);
    }
}
