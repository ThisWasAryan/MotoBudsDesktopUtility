package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import defpackage.j;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class GmsClient<T extends IInterface> extends BaseGmsClient<T> implements Api.Client, zaj {
    public final Set x;
    public final Account y;

    /* JADX WARN: Illegal instructions before constructor call */
    public GmsClient(Context context, Looper looper, int i, ClientSettings clientSettings, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, int i2) {
        synchronized (GmsClientSupervisor.a) {
            try {
                if (GmsClientSupervisor.b == null) {
                    GmsClientSupervisor.b = new zzs(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzs zzsVar = GmsClientSupervisor.b;
        Object obj = GoogleApiAvailability.c;
        Preconditions.f(connectionCallbacks);
        Preconditions.f(onConnectionFailedListener);
        super(context, looper, zzsVar, i, new zah(connectionCallbacks), new zai(onConnectionFailedListener), clientSettings.f);
        this.y = clientSettings.a;
        Set set = clientSettings.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                j.m("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.x = set;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Set b() {
        return o() ? this.x : Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Account r() {
        return this.y;
    }
}
