package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class zzbp {
    public volatile zzce a;
    public volatile zzt b;

    public final int a() {
        if (this.b != null) {
            return this.b.c();
        }
        if (this.a != null) {
            return this.a.c();
        }
        return 0;
    }

    public final zzt b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = zzt.g;
                } else {
                    this.b = this.a.b();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(zzce zzceVar) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a != null) {
                return;
            }
            try {
                this.a = zzceVar;
                this.b = zzt.g;
            } catch (zzbk unused) {
                this.a = zzceVar;
                this.b = zzt.g;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbp)) {
            return false;
        }
        zzbp zzbpVar = (zzbp) obj;
        zzce zzceVar = this.a;
        zzce zzceVar2 = zzbpVar.a;
        if (zzceVar == null && zzceVar2 == null) {
            return b().equals(zzbpVar.b());
        }
        if (zzceVar != null && zzceVar2 != null) {
            return zzceVar.equals(zzceVar2);
        }
        if (zzceVar != null) {
            zzbpVar.c(zzceVar.a());
            return zzceVar.equals(zzbpVar.a);
        }
        c(zzceVar2.a());
        return this.a.equals(zzceVar2);
    }

    public int hashCode() {
        return 1;
    }
}
