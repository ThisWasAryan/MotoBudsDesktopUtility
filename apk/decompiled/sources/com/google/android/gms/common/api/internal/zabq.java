package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.j;
import defpackage.wa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zabq<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {
    public final Api.Client l;
    public final ApiKey m;
    public final zaad n;
    public final int q;
    public final zact r;
    public boolean s;
    public final /* synthetic */ GoogleApiManager v;
    public final LinkedList k = new LinkedList();
    public final HashSet o = new HashSet();
    public final HashMap p = new HashMap();
    public final ArrayList t = new ArrayList();
    public ConnectionResult u = null;

    /* JADX WARN: Multi-variable type inference failed */
    public zabq(GoogleApiManager googleApiManager, GoogleApi googleApi) {
        this.v = googleApiManager;
        Looper looper = googleApiManager.n.getLooper();
        ClientSettings.Builder builderA = googleApi.a();
        ClientSettings clientSettings = new ClientSettings(builderA.a, builderA.b, builderA.c, builderA.d);
        Api.AbstractClientBuilder abstractClientBuilder = googleApi.c.a;
        Preconditions.f(abstractClientBuilder);
        Api.Client clientA = abstractClientBuilder.a(googleApi.a, looper, clientSettings, googleApi.d, this, this);
        String str = googleApi.b;
        if (str != null && (clientA instanceof BaseGmsClient)) {
            ((BaseGmsClient) clientA).r = str;
        }
        this.l = clientA;
        this.m = googleApi.e;
        this.n = new zaad();
        this.q = googleApi.f;
        if (!clientA.o()) {
            this.r = null;
            return;
        }
        Context context = googleApiManager.e;
        com.google.android.gms.internal.base.zaq zaqVar = googleApiManager.n;
        ClientSettings.Builder builderA2 = googleApi.a();
        this.r = new zact(context, zaqVar, new ClientSettings(builderA2.a, builderA2.b, builderA2.c, builderA2.d));
    }

    public final void a(ConnectionResult connectionResult) {
        HashSet hashSet = this.o;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        zal zalVar = (zal) it.next();
        if (Objects.a(connectionResult, ConnectionResult.j)) {
            this.l.f();
        }
        zalVar.getClass();
        throw null;
    }

    public final void b(Status status) {
        Preconditions.b(this.v.n);
        e(status, null, false);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void c(int i) {
        Looper looperMyLooper = Looper.myLooper();
        com.google.android.gms.internal.base.zaq zaqVar = this.v.n;
        if (looperMyLooper == zaqVar.getLooper()) {
            i(i);
        } else {
            zaqVar.post(new zabn(this, i));
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void d() {
        Looper looperMyLooper = Looper.myLooper();
        com.google.android.gms.internal.base.zaq zaqVar = this.v.n;
        if (looperMyLooper == zaqVar.getLooper()) {
            h();
        } else {
            zaqVar.post(new zabm(this));
        }
    }

    public final void e(Status status, Exception exc, boolean z) {
        Preconditions.b(this.v.n);
        if ((status == null) == (exc == null)) {
            j.x("Status XOR exception should be null");
            return;
        }
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            zai zaiVar = (zai) it.next();
            if (!z || zaiVar.a == 2) {
                if (status != null) {
                    zaiVar.a(status);
                } else {
                    zaiVar.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void f() {
        LinkedList linkedList = this.k;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zai zaiVar = (zai) arrayList.get(i);
            if (!this.l.i()) {
                return;
            }
            if (k(zaiVar)) {
                linkedList.remove(zaiVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void g(ConnectionResult connectionResult) {
        p(connectionResult, null);
    }

    public final void h() {
        GoogleApiManager googleApiManager = this.v;
        Preconditions.b(googleApiManager.n);
        this.u = null;
        a(ConnectionResult.j);
        com.google.android.gms.internal.base.zaq zaqVar = googleApiManager.n;
        if (this.s) {
            ApiKey apiKey = this.m;
            zaqVar.removeMessages(11, apiKey);
            zaqVar.removeMessages(9, apiKey);
            this.s = false;
        }
        Iterator it = this.p.values().iterator();
        if (it.hasNext()) {
            ((zaci) it.next()).getClass();
            throw null;
        }
        f();
        j();
    }

    public final void i(int i) {
        GoogleApiManager googleApiManager = this.v;
        com.google.android.gms.internal.base.zaq zaqVar = googleApiManager.n;
        Preconditions.b(googleApiManager.n);
        this.u = null;
        this.s = true;
        String strN = this.l.n();
        zaad zaadVar = this.n;
        zaadVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strN != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strN);
        }
        zaadVar.a(true, new Status(20, sb.toString(), null, null));
        ApiKey apiKey = this.m;
        zaqVar.sendMessageDelayed(Message.obtain(zaqVar, 9, apiKey), 5000L);
        zaqVar.sendMessageDelayed(Message.obtain(zaqVar, 11, apiKey), 120000L);
        googleApiManager.g.a.clear();
        Iterator it = this.p.values().iterator();
        if (it.hasNext()) {
            ((zaci) it.next()).getClass();
            throw null;
        }
    }

    public final void j() {
        GoogleApiManager googleApiManager = this.v;
        com.google.android.gms.internal.base.zaq zaqVar = googleApiManager.n;
        ApiKey apiKey = this.m;
        zaqVar.removeMessages(12, apiKey);
        zaqVar.sendMessageDelayed(zaqVar.obtainMessage(12, apiKey), googleApiManager.a);
    }

    public final boolean k(zai zaiVar) {
        Feature feature;
        if (!(zaiVar instanceof zac)) {
            zaad zaadVar = this.n;
            Api.Client client = this.l;
            zaiVar.d(zaadVar, client.o());
            try {
                zaiVar.c(this);
                return true;
            } catch (DeadObjectException unused) {
                c(1);
                client.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        zac zacVar = (zac) zaiVar;
        Feature[] featureArrG = zacVar.g(this);
        if (featureArrG == null || featureArrG.length == 0) {
            feature = null;
            break;
        }
        Feature[] featureArrM = this.l.m();
        if (featureArrM == null) {
            featureArrM = new Feature[0];
        }
        ArrayMap arrayMap = new ArrayMap(featureArrM.length);
        for (Feature feature2 : featureArrM) {
            arrayMap.put(feature2.f, Long.valueOf(feature2.d()));
        }
        int length = featureArrG.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                feature = null;
                break;
            }
            feature = featureArrG[i];
            Long l = (Long) arrayMap.get(feature.f);
            if (l == null || l.longValue() < feature.d()) {
                break;
            }
            i++;
        }
        if (feature == null) {
            zaad zaadVar2 = this.n;
            Api.Client client2 = this.l;
            zaiVar.d(zaadVar2, client2.o());
            try {
                zaiVar.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                c(1);
                client2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.l.getClass().getName();
        String str = feature.f;
        long jD = feature.d();
        StringBuilder sb = new StringBuilder(name.length() + 77 + String.valueOf(str).length());
        wa.o(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jD);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        if (!this.v.o || !zacVar.f(this)) {
            zacVar.b(new UnsupportedApiCallException(feature));
            return true;
        }
        zabs zabsVar = new zabs(this.m, feature);
        int iIndexOf = this.t.indexOf(zabsVar);
        ArrayList arrayList = this.t;
        if (iIndexOf >= 0) {
            zabs zabsVar2 = (zabs) arrayList.get(iIndexOf);
            this.v.n.removeMessages(15, zabsVar2);
            com.google.android.gms.internal.base.zaq zaqVar = this.v.n;
            zaqVar.sendMessageDelayed(Message.obtain(zaqVar, 15, zabsVar2), 5000L);
            return false;
        }
        arrayList.add(zabsVar);
        com.google.android.gms.internal.base.zaq zaqVar2 = this.v.n;
        zaqVar2.sendMessageDelayed(Message.obtain(zaqVar2, 15, zabsVar), 5000L);
        com.google.android.gms.internal.base.zaq zaqVar3 = this.v.n;
        zaqVar3.sendMessageDelayed(Message.obtain(zaqVar3, 16, zabsVar), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (!l(connectionResult)) {
            this.v.b(connectionResult, this.q);
        }
        return false;
    }

    public final boolean l(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.r) {
            try {
                GoogleApiManager googleApiManager = this.v;
                if (googleApiManager.k != null && googleApiManager.l.contains(this.m)) {
                    zaae zaaeVar = this.v.k;
                    int i = this.q;
                    zaaeVar.getClass();
                    new zam(connectionResult, i);
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public final boolean m(boolean z) {
        Preconditions.b(this.v.n);
        Api.Client client = this.l;
        if (client.i() && this.p.size() == 0) {
            zaad zaadVar = this.n;
            if (zaadVar.a.isEmpty() && zaadVar.b.isEmpty()) {
                client.d("Timing out service connection.");
                return true;
            }
            if (z) {
                j();
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    public final void n() {
        GoogleApiManager googleApiManager = this.v;
        Preconditions.b(googleApiManager.n);
        Api.Client client = this.l;
        if (client.i() || client.e()) {
            return;
        }
        try {
            com.google.android.gms.common.internal.zal zalVar = googleApiManager.g;
            Context context = googleApiManager.e;
            SparseIntArray sparseIntArray = zalVar.a;
            Preconditions.f(context);
            Preconditions.f(client);
            int iB = 0;
            if (client.k()) {
                int iL = client.l();
                int i = sparseIntArray.get(iL, -1);
                if (i != -1) {
                    iB = i;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= sparseIntArray.size()) {
                            iB = -1;
                            break;
                        }
                        int iKeyAt = sparseIntArray.keyAt(i2);
                        if (iKeyAt > iL && sparseIntArray.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iB == -1) {
                        iB = zalVar.b.b(context, iL);
                    }
                    sparseIntArray.put(iL, iB);
                }
            }
            if (iB != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iB, null);
                String name = client.getClass().getName();
                String string = connectionResult.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                p(connectionResult, null);
                return;
            }
            zabu zabuVar = new zabu(googleApiManager, client, this.m);
            if (client.o()) {
                zact zactVar = this.r;
                Preconditions.f(zactVar);
                Handler handler = zactVar.l;
                ClientSettings clientSettings = zactVar.o;
                com.google.android.gms.signin.zae zaeVar = zactVar.p;
                if (zaeVar != null) {
                    zaeVar.a();
                }
                clientSettings.h = Integer.valueOf(System.identityHashCode(zactVar));
                zactVar.p = zactVar.m.a(zactVar.k, handler.getLooper(), clientSettings, clientSettings.g, zactVar, zactVar);
                zactVar.q = zabuVar;
                Set set = zactVar.n;
                if (set == null || set.isEmpty()) {
                    handler.post(new zacq(zactVar));
                } else {
                    zactVar.p.p();
                }
            }
            try {
                client.g(zabuVar);
            } catch (SecurityException e) {
                p(new ConnectionResult(10), e);
            }
        } catch (IllegalStateException e2) {
            p(new ConnectionResult(10), e2);
        }
    }

    public final void o(zai zaiVar) {
        Preconditions.b(this.v.n);
        boolean zI = this.l.i();
        LinkedList linkedList = this.k;
        if (zI) {
            if (k(zaiVar)) {
                j();
                return;
            } else {
                linkedList.add(zaiVar);
                return;
            }
        }
        linkedList.add(zaiVar);
        ConnectionResult connectionResult = this.u;
        if (connectionResult == null || !connectionResult.d()) {
            n();
        } else {
            p(this.u, null);
        }
    }

    public final void p(ConnectionResult connectionResult, RuntimeException runtimeException) {
        com.google.android.gms.signin.zae zaeVar;
        Preconditions.b(this.v.n);
        zact zactVar = this.r;
        if (zactVar != null && (zaeVar = zactVar.p) != null) {
            zaeVar.a();
        }
        Preconditions.b(this.v.n);
        this.u = null;
        this.v.g.a.clear();
        a(connectionResult);
        if ((this.l instanceof com.google.android.gms.common.internal.service.zap) && connectionResult.g != 24) {
            GoogleApiManager googleApiManager = this.v;
            googleApiManager.b = true;
            com.google.android.gms.internal.base.zaq zaqVar = googleApiManager.n;
            zaqVar.sendMessageDelayed(zaqVar.obtainMessage(19), 300000L);
        }
        if (connectionResult.g == 4) {
            b(GoogleApiManager.q);
            return;
        }
        if (this.k.isEmpty()) {
            this.u = connectionResult;
            return;
        }
        GoogleApiManager googleApiManager2 = this.v;
        if (runtimeException != null) {
            Preconditions.b(googleApiManager2.n);
            e(null, runtimeException, false);
            return;
        }
        boolean z = googleApiManager2.o;
        ApiKey apiKey = this.m;
        if (!z) {
            b(GoogleApiManager.c(apiKey, connectionResult));
            return;
        }
        e(GoogleApiManager.c(apiKey, connectionResult), null, true);
        if (this.k.isEmpty() || l(connectionResult) || this.v.b(connectionResult, this.q)) {
            return;
        }
        if (connectionResult.g == 18) {
            this.s = true;
        }
        if (!this.s) {
            b(GoogleApiManager.c(this.m, connectionResult));
        } else {
            com.google.android.gms.internal.base.zaq zaqVar2 = this.v.n;
            zaqVar2.sendMessageDelayed(Message.obtain(zaqVar2, 9, this.m), 5000L);
        }
    }

    public final void q() {
        Preconditions.b(this.v.n);
        Status status = GoogleApiManager.p;
        b(status);
        this.n.a(false, status);
        for (ListenerHolder.ListenerKey listenerKey : (ListenerHolder.ListenerKey[]) this.p.keySet().toArray(new ListenerHolder.ListenerKey[0])) {
            o(new zah(listenerKey, new TaskCompletionSource()));
        }
        a(new ConnectionResult(4));
        Api.Client client = this.l;
        if (client.i()) {
            client.h(new zabp(this));
        }
    }
}
