package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zat;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class SignInClientImpl extends GmsClient<zaf> implements com.google.android.gms.signin.zae {
    public final ClientSettings A;
    public final Bundle B;
    public final Integer C;
    public final boolean z;

    public SignInClientImpl(Context context, Looper looper, ClientSettings clientSettings, Bundle bundle, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 44, clientSettings, connectionCallbacks, onConnectionFailedListener, 0);
        this.z = true;
        this.A = clientSettings;
        this.B = bundle;
        this.C = clientSettings.h;
    }

    @Override // com.google.android.gms.signin.zae
    public final void j(zac zacVar) {
        GoogleSignInAccount googleSignInAccountE;
        try {
            Account account = this.A.a;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            if ("<<default account>>".equals(account.name)) {
                Context context = this.c;
                ReentrantLock reentrantLock = Storage.c;
                Preconditions.f(context);
                ReentrantLock reentrantLock2 = Storage.c;
                reentrantLock2.lock();
                try {
                    if (Storage.d == null) {
                        Storage.d = new Storage(context.getApplicationContext());
                    }
                    Storage storage = Storage.d;
                    reentrantLock2.unlock();
                    String strA = storage.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        StringBuilder sb = new StringBuilder(20 + String.valueOf(strA).length());
                        sb.append("googleSignInAccount:");
                        sb.append(strA);
                        String strA2 = storage.a(sb.toString());
                        if (strA2 != null) {
                            try {
                                googleSignInAccountE = GoogleSignInAccount.e(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountE = null;
                            }
                        }
                    }
                    googleSignInAccountE = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountE = null;
            }
            Integer num = this.C;
            Preconditions.f(num);
            zat zatVar = new zat(2, account, num.intValue(), googleSignInAccountE);
            zaf zafVar = (zaf) u();
            zai zaiVar = new zai(1, zatVar);
            Parcel parcelC = zafVar.c();
            int i = com.google.android.gms.internal.base.zac.a;
            parcelC.writeInt(1);
            zaiVar.writeToParcel(parcelC, 0);
            com.google.android.gms.internal.base.zac.b(parcelC, zacVar);
            Parcel parcelObtain = Parcel.obtain();
            try {
                zafVar.k.transact(12, parcelC, parcelObtain, 0);
                parcelObtain.readException();
            } finally {
                parcelC.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zacVar.p0(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int l() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean o() {
        return this.z;
    }

    @Override // com.google.android.gms.signin.zae
    public final void p() {
        g(new BaseGmsClient.LegacyClientCallbackAdapter(this));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final IInterface q(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Bundle t() {
        ClientSettings clientSettings = this.A;
        boolean zEquals = this.c.getPackageName().equals(clientSettings.e);
        Bundle bundle = this.B;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", clientSettings.e);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String v() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String w() {
        return "com.google.android.gms.signin.service.START";
    }
}
