package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzp extends zzj {
    public final /* synthetic */ IBinder g;
    public final /* synthetic */ zzs h;

    public zzp(zzs zzsVar, IBinder iBinder) {
        this.h = zzsVar;
        this.g = iBinder;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzf zzdVar;
        zzt zztVar = this.h.a;
        int i = zze.k;
        IBinder iBinder = this.g;
        if (iBinder == null) {
            zzdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
            zzdVar = iInterfaceQueryLocalInterface instanceof zzf ? (zzf) iInterfaceQueryLocalInterface : new zzd(iBinder);
        }
        zztVar.m = zzdVar;
        zzi zziVar = zztVar.b;
        int i2 = 0;
        zziVar.a("linkToDeath", new Object[0]);
        try {
            zztVar.m.asBinder().linkToDeath(zztVar.j, 0);
        } catch (RemoteException e) {
            Object[] objArr = new Object[0];
            zziVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", zzi.b(zziVar.a, "linkToDeath failed", objArr), e);
            }
        }
        zztVar.g = false;
        ArrayList arrayList = zztVar.d;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        zztVar.d.clear();
    }
}
