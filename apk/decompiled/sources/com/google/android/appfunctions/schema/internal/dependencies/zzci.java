package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzci implements zzcs {
    public final zzce a;
    public final zzdc b;
    public final boolean c;
    public final zzaj d;

    public zzci(zzdc zzdcVar, zzaj zzajVar, zzce zzceVar) {
        this.b = zzdcVar;
        this.c = zzajVar.a(zzceVar);
        this.d = zzajVar;
        this.a = zzceVar;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final int a(zzc zzcVar) {
        zzdc zzdcVar = this.b;
        int iE = zzdcVar.e(zzdcVar.a(zzcVar));
        if (this.c) {
            zzcu zzcuVar = this.d.b(zzcVar).a;
            if (zzcuVar.g > 0) {
                zzan.e(zzcuVar.b(0));
                throw null;
            }
            Iterator it = zzcuVar.c().iterator();
            if (it.hasNext()) {
                zzan.e((Map.Entry) it.next());
                throw null;
            }
        }
        return iE;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final void b(Object obj) {
        this.b.b(obj);
        this.d.c(obj);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final void c(Object obj, zzad zzadVar) {
        Iterator itB = this.d.b(obj).b();
        if (itB.hasNext()) {
            ((zzam) ((Map.Entry) itB.next()).getKey()).f();
            throw null;
        }
        zzdc zzdcVar = this.b;
        zzdcVar.d(zzdcVar.a(obj), zzadVar);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final boolean d(zzax zzaxVar, zzax zzaxVar2) {
        zzdc zzdcVar = this.b;
        if (!zzdcVar.a(zzaxVar).equals(zzdcVar.a(zzaxVar2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        zzaj zzajVar = this.d;
        return zzajVar.b(zzaxVar).equals(zzajVar.b(zzaxVar2));
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final int e(zzax zzaxVar) {
        this.b.a(zzaxVar).getClass();
        if (this.c) {
            return 26870523 + this.d.b(zzaxVar).a.hashCode();
        }
        return 506991;
    }
}
