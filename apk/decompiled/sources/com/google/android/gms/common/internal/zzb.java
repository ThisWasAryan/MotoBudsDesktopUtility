package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import defpackage.wa;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzb extends com.google.android.gms.internal.common.zzi {
    public final /* synthetic */ BaseGmsClient a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper);
        this.a = baseGmsClient;
        Looper.getMainLooper();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        int i = this.a.v.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if (i3 == 2 || i3 == 1 || i3 == 7) {
                zzc zzcVar = (zzc) message.obj;
                zzcVar.getClass();
                zzcVar.b();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !this.a.e()) {
            zzc zzcVar2 = (zzc) message.obj;
            zzcVar2.getClass();
            zzcVar2.b();
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            BaseGmsClient baseGmsClient = this.a;
            baseGmsClient.s = new ConnectionResult(message.arg2);
            if (!baseGmsClient.t && !TextUtils.isEmpty(baseGmsClient.v()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(baseGmsClient.v());
                    BaseGmsClient baseGmsClient2 = this.a;
                    if (!baseGmsClient2.t) {
                        baseGmsClient2.z(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            BaseGmsClient baseGmsClient3 = this.a;
            ConnectionResult connectionResult = baseGmsClient3.s;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8);
            }
            baseGmsClient3.i.a(connectionResult);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            BaseGmsClient baseGmsClient4 = this.a;
            ConnectionResult connectionResult2 = baseGmsClient4.s;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8);
            }
            baseGmsClient4.i.a(connectionResult2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            this.a.i.a(new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            this.a.z(5, null);
            BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks = this.a.n;
            if (baseConnectionCallbacks != null) {
                baseConnectionCallbacks.c(message.arg2);
            }
            System.currentTimeMillis();
            BaseGmsClient.y(this.a, 5, 1, null);
            return;
        }
        if (i4 == 2 && !this.a.i()) {
            zzc zzcVar3 = (zzc) message.obj;
            zzcVar3.getClass();
            zzcVar3.b();
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", wa.e(i5, "Don't know how to handle message: "), new Exception());
            return;
        }
        zzc zzcVar4 = (zzc) message.obj;
        synchronized (zzcVar4) {
            try {
                bool = zzcVar4.a;
                if (zzcVar4.b) {
                    Log.w("GmsClient", "Callback proxy " + zzcVar4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            zzcVar4.a();
        }
        synchronized (zzcVar4) {
            zzcVar4.b = true;
        }
        zzcVar4.b();
    }
}
