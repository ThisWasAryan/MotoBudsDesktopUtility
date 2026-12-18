package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zabo implements Runnable {
    public final /* synthetic */ zabp f;

    public zabo(zabp zabpVar) {
        this.f = zabpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Api.Client client = this.f.a.l;
        client.d(client.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
