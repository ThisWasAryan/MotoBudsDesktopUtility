package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zact extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public static final Api.AbstractClientBuilder r = com.google.android.gms.signin.zad.a;
    public final Context k;
    public final Handler l;
    public final Api.AbstractClientBuilder m;
    public final Set n;
    public final ClientSettings o;
    public com.google.android.gms.signin.zae p;
    public zacs q;

    public zact(Context context, com.google.android.gms.internal.base.zaq zaqVar, ClientSettings clientSettings) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.k = context;
        this.l = zaqVar;
        this.o = clientSettings;
        this.n = clientSettings.b;
        this.m = r;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void c(int i) {
        this.p.a();
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void d() {
        this.p.j(this);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void g(ConnectionResult connectionResult) {
        this.q.b(connectionResult);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void p0(com.google.android.gms.signin.internal.zak zakVar) {
        this.l.post(new zacr(this, zakVar));
    }
}
