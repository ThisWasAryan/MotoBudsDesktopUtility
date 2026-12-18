package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzw;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zacr implements Runnable {
    public final /* synthetic */ com.google.android.gms.signin.internal.zak f;
    public final /* synthetic */ zact g;

    public zacr(zact zactVar, com.google.android.gms.signin.internal.zak zakVar) {
        this.g = zactVar;
        this.f = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAccountAccessor zzwVar;
        Api.AbstractClientBuilder abstractClientBuilder = zact.r;
        com.google.android.gms.signin.internal.zak zakVar = this.f;
        ConnectionResult connectionResult = zakVar.g;
        boolean zE = connectionResult.e();
        zact zactVar = this.g;
        if (zE) {
            com.google.android.gms.common.internal.zav zavVar = zakVar.h;
            Preconditions.f(zavVar);
            ConnectionResult connectionResult2 = zavVar.h;
            if (!connectionResult2.e()) {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult2)), new Exception());
                ((zabu) zactVar.q).b(connectionResult2);
                zactVar.p.a();
                return;
            }
            zacs zacsVar = zactVar.q;
            IBinder iBinder = zavVar.g;
            if (iBinder == null) {
                zzwVar = null;
            } else {
                int i = IAccountAccessor.Stub.k;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                zzwVar = iInterfaceQueryLocalInterface instanceof IAccountAccessor ? (IAccountAccessor) iInterfaceQueryLocalInterface : new zzw(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }
            Set set = zactVar.n;
            zabu zabuVar = (zabu) zacsVar;
            zabuVar.getClass();
            if (zzwVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                zabuVar.b(new ConnectionResult(4));
            } else {
                zabuVar.c = zzwVar;
                zabuVar.d = set;
                if (zabuVar.e) {
                    zabuVar.a.c(zzwVar, set);
                }
            }
        } else {
            ((zabu) zactVar.q).b(connectionResult);
        }
        zactVar.p.a();
    }
}
