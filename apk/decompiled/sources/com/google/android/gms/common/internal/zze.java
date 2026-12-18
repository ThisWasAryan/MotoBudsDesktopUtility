package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zze implements ServiceConnection {
    public final int a;
    public final /* synthetic */ BaseGmsClient b;

    public zze(BaseGmsClient baseGmsClient, int i) {
        this.b = baseGmsClient;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        BaseGmsClient baseGmsClient = this.b;
        if (iBinder == null) {
            synchronized (baseGmsClient.f) {
                i = baseGmsClient.m;
            }
            if (i == 3) {
                baseGmsClient.t = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            Handler handler = baseGmsClient.e;
            handler.sendMessage(handler.obtainMessage(i2, baseGmsClient.v.get(), 16));
            return;
        }
        synchronized (baseGmsClient.g) {
            try {
                BaseGmsClient baseGmsClient2 = this.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                baseGmsClient2.h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzad(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        BaseGmsClient baseGmsClient3 = this.b;
        int i3 = this.a;
        zzg zzgVar = new zzg(baseGmsClient3, 0);
        Handler handler2 = baseGmsClient3.e;
        handler2.sendMessage(handler2.obtainMessage(7, i3, -1, zzgVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        BaseGmsClient baseGmsClient;
        synchronized (this.b.g) {
            baseGmsClient = this.b;
            baseGmsClient.h = null;
        }
        int i = this.a;
        Handler handler = baseGmsClient.e;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
