package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzac extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
    @Override // com.google.android.gms.internal.common.zzb
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.gms.internal.common.zzc.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.zzc.b(parcel);
            zzd zzdVar = (zzd) this;
            Preconditions.g(zzdVar.k, "onPostInitComplete can be called only once per call to getRemoteService");
            BaseGmsClient baseGmsClient = zzdVar.k;
            int i3 = zzdVar.l;
            baseGmsClient.getClass();
            zzf zzfVar = new zzf(baseGmsClient, i2, strongBinder, bundle);
            Handler handler = baseGmsClient.e;
            handler.sendMessage(handler.obtainMessage(1, i3, -1, zzfVar));
            zzdVar.k = null;
        } else if (i == 2) {
            parcel.readInt();
            com.google.android.gms.internal.common.zzc.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzk zzkVar = (zzk) com.google.android.gms.internal.common.zzc.a(parcel, zzk.CREATOR);
            com.google.android.gms.internal.common.zzc.b(parcel);
            zzd zzdVar2 = (zzd) this;
            BaseGmsClient baseGmsClient2 = zzdVar2.k;
            Preconditions.g(baseGmsClient2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Preconditions.f(zzkVar);
            baseGmsClient2.u = zzkVar;
            Bundle bundle2 = zzkVar.f;
            Preconditions.g(zzdVar2.k, "onPostInitComplete can be called only once per call to getRemoteService");
            BaseGmsClient baseGmsClient3 = zzdVar2.k;
            int i5 = zzdVar2.l;
            baseGmsClient3.getClass();
            zzf zzfVar2 = new zzf(baseGmsClient3, i4, strongBinder2, bundle2);
            Handler handler2 = baseGmsClient3.e;
            handler2.sendMessage(handler2.obtainMessage(1, i5, -1, zzfVar2));
            zzdVar2.k = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
