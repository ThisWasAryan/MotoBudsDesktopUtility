package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzj implements Runnable {
    public final /* synthetic */ zzp f;

    public /* synthetic */ zzj(zzp zzpVar) {
        this.f = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            final zzp zzpVar = this.f;
            synchronized (zzpVar) {
                try {
                    if (zzpVar.a != 2) {
                        return;
                    }
                    if (zzpVar.d.isEmpty()) {
                        zzpVar.c();
                        return;
                    }
                    final zzs zzsVar = (zzs) zzpVar.d.poll();
                    zzpVar.e.put(zzsVar.a, zzsVar);
                    zzpVar.f.b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzn
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzp zzpVar2 = zzpVar;
                            int i = zzsVar.a;
                            synchronized (zzpVar2) {
                                zzs zzsVar2 = (zzs) zzpVar2.e.get(i);
                                if (zzsVar2 != null) {
                                    Log.w("MessengerIpcClient", "Timing out request: " + i);
                                    zzpVar2.e.remove(i);
                                    zzsVar2.c(new zzt("Timed out waiting for response", null));
                                    zzpVar2.c();
                                }
                            }
                        }
                    }, 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(zzsVar)));
                    }
                    zzv zzvVar = zzpVar.f;
                    Messenger messenger = zzpVar.b;
                    int i = zzsVar.c;
                    Context context = zzvVar.a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = zzsVar.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", zzsVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", zzsVar.d);
                    messageObtain.setData(bundle);
                    try {
                        zzq zzqVar = zzpVar.c;
                        Messenger messenger2 = zzqVar.a;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = zzqVar.b;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = zzdVar.f;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        zzpVar.a(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
