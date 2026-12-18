package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zabt implements Runnable {
    public final /* synthetic */ ConnectionResult f;
    public final /* synthetic */ zabu g;

    public zabt(zabu zabuVar, ConnectionResult connectionResult) {
        this.g = zabuVar;
        this.f = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAccountAccessor iAccountAccessor;
        zabu zabuVar = this.g;
        Api.Client client = zabuVar.a;
        zabq zabqVar = (zabq) zabuVar.f.j.get(zabuVar.b);
        if (zabqVar == null) {
            return;
        }
        ConnectionResult connectionResult = this.f;
        if (!connectionResult.e()) {
            zabqVar.p(connectionResult, null);
            return;
        }
        zabuVar.e = true;
        if (client.o()) {
            if (!zabuVar.e || (iAccountAccessor = zabuVar.c) == null) {
                return;
            }
            client.c(iAccountAccessor, zabuVar.d);
            return;
        }
        try {
            client.c(null, client.b());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            client.d("Failed to get service from broker.");
            zabqVar.p(new ConnectionResult(10), null);
        }
    }
}
