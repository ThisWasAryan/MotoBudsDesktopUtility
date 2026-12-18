package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.stats.ConnectionTracker;
import defpackage.e3;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzp implements ServiceConnection {
    public int a = 0;
    public final Messenger b;
    public zzq c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ zzv f;

    public zzp(zzv zzvVar) {
        this.f = zzvVar;
        com.google.android.gms.internal.cloudmessaging.zzf zzfVar = new com.google.android.gms.internal.cloudmessaging.zzf(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.zzm
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    e3.y("Received response to request: ", i, "MessengerIpcClient");
                }
                zzp zzpVar = this.a;
                synchronized (zzpVar) {
                    try {
                        zzs zzsVar = (zzs) zzpVar.e.get(i);
                        if (zzsVar == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                            return true;
                        }
                        zzpVar.e.remove(i);
                        zzpVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            zzsVar.c(new zzt("Not supported by GmsCore", null));
                            return true;
                        }
                        zzsVar.a(data);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        Looper.getMainLooper();
        this.b = new Messenger(zzfVar);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i = this.a;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.a = 4;
            ConnectionTracker.a().b(this.f.a, this);
            zzt zztVar = new zzt(str, securityException);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((zzs) it.next()).c(zztVar);
            }
            this.d.clear();
            int i2 = 0;
            while (true) {
                int size = this.e.size();
                SparseArray sparseArray = this.e;
                if (i2 >= size) {
                    sparseArray.clear();
                    return;
                } else {
                    ((zzs) sparseArray.valueAt(i2)).c(zztVar);
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.a = 3;
                ConnectionTracker.a().b(this.f.a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(zzs zzsVar) throws Throwable {
        final zzp zzpVar;
        Throwable th;
        try {
            try {
                int i = this.a;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            this.d.add(zzsVar);
                            return true;
                        }
                        if (i != 2) {
                            return false;
                        }
                        this.d.add(zzsVar);
                        this.f.b.execute(new zzj(this));
                        return true;
                    }
                    this.d.add(zzsVar);
                    if (this.a == 0) {
                        if (Log.isLoggable("MessengerIpcClient", 2)) {
                            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                        }
                        this.a = 1;
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        try {
                            ConnectionTracker connectionTrackerA = ConnectionTracker.a();
                            Context context = this.f.a;
                            try {
                                try {
                                    zzpVar = this;
                                    try {
                                        try {
                                            if (connectionTrackerA.c(context, context.getClass().getName(), intent, zzpVar, 1, null)) {
                                                zzpVar.f.b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzk
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        zzp zzpVar2 = this.f;
                                                        synchronized (zzpVar2) {
                                                            if (zzpVar2.a == 1) {
                                                                zzpVar2.a("Timed out while binding");
                                                            }
                                                        }
                                                    }
                                                }, 30L, TimeUnit.SECONDS);
                                            } else {
                                                zzpVar.a("Unable to bind to service");
                                            }
                                        } catch (SecurityException e) {
                                            e = e;
                                            zzpVar.b("Unable to bind to service", e);
                                        }
                                        return true;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    zzpVar = this;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                zzpVar = this;
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            zzpVar = this;
                        }
                    } else {
                        zzpVar = this;
                        try {
                            try {
                                throw new IllegalStateException();
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    th = th;
                } catch (Throwable th7) {
                    th = th7;
                    zzpVar = this;
                }
            } catch (Throwable th8) {
                th = th8;
                th = th;
            }
        } catch (Throwable th9) {
            th = th9;
            zzpVar = this;
            th = th;
        }
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzi
            @Override // java.lang.Runnable
            public final void run() {
                zzp zzpVar = this.f;
                IBinder iBinder2 = iBinder;
                synchronized (zzpVar) {
                    if (iBinder2 == null) {
                        zzpVar.a("Null service connection");
                        return;
                    }
                    try {
                        zzpVar.c = new zzq(iBinder2);
                        zzpVar.a = 2;
                        zzpVar.f.b.execute(new zzj(zzpVar));
                    } catch (RemoteException e) {
                        zzpVar.a(e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.f.a("Service disconnected");
            }
        });
    }
}
