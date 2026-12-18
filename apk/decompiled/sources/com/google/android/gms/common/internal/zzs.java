package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzs extends GmsClientSupervisor {
    public final HashMap d = new HashMap();
    public final Context e;
    public volatile com.google.android.gms.internal.common.zzi f;
    public final ConnectionTracker g;
    public final long h;
    public final long i;

    public zzs(Context context, Looper looper) {
        zzr zzrVar = new zzr(this);
        this.e = context.getApplicationContext();
        com.google.android.gms.internal.common.zzi zziVar = new com.google.android.gms.internal.common.zzi(looper, zzrVar);
        Looper.getMainLooper();
        this.f = zziVar;
        this.g = ConnectionTracker.a();
        this.h = 5000L;
        this.i = 300000L;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void a(zzo zzoVar, ServiceConnection serviceConnection) {
        Preconditions.g(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.d) {
            try {
                zzp zzpVar = (zzp) this.d.get(zzoVar);
                if (zzpVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(zzoVar.toString()));
                }
                if (!zzpVar.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(zzoVar.toString()));
                }
                zzpVar.a.remove(serviceConnection);
                if (zzpVar.a.isEmpty()) {
                    this.f.sendMessageDelayed(this.f.obtainMessage(0, zzoVar), this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final boolean b(zzo zzoVar, zze zzeVar, String str, Executor executor) {
        boolean z;
        synchronized (this.d) {
            try {
                zzp zzpVar = (zzp) this.d.get(zzoVar);
                if (executor == null) {
                    executor = null;
                }
                if (zzpVar == null) {
                    zzpVar = new zzp(this, zzoVar);
                    zzpVar.a.put(zzeVar, zzeVar);
                    zzpVar.a(str, executor);
                    this.d.put(zzoVar, zzpVar);
                } else {
                    this.f.removeMessages(0, zzoVar);
                    if (zzpVar.a.containsKey(zzeVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(zzoVar.toString()));
                    }
                    zzpVar.a.put(zzeVar, zzeVar);
                    int i = zzpVar.b;
                    if (i == 1) {
                        zzeVar.onServiceConnected(zzpVar.f, zzpVar.d);
                    } else if (i == 2) {
                        zzpVar.a(str, executor);
                    }
                }
                z = zzpVar.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
