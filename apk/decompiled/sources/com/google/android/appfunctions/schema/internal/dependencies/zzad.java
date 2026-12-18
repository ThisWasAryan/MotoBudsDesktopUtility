package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzad implements zzdt {
    public final zzac a;

    public zzad(zzac zzacVar) {
        byte[] bArr = zzbi.a;
        this.a = zzacVar;
        zzacVar.a = this;
    }

    public final void a(int i, List list) {
        boolean z = list instanceof zzbq;
        zzac zzacVar = this.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                zzacVar.k(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzbq zzbqVar = (zzbq) list;
        while (i2 < list.size()) {
            Object objF = zzbqVar.f();
            if (objF instanceof String) {
                zzacVar.k(i, (String) objF);
            } else {
                zzacVar.l(i, (zzt) objF);
            }
            i2++;
        }
    }

    public final void b(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.l(i, (zzt) list.get(i2));
        }
    }

    public final void c(int i, int i2) {
        this.a.g(i, i2);
    }

    public final void d(long j, int i) {
        this.a.h(j, i);
    }

    public final void e(long j, int i) {
        this.a.i(j, i);
    }

    public final void f(int i, float f) {
        this.a.g(i, Float.floatToRawIntBits(f));
    }

    public final void g(double d, int i) {
        this.a.i(Double.doubleToRawLongBits(d), i);
    }

    public final void h(int i, int i2) {
        this.a.e(i, i2);
    }

    public final void i(long j, int i) {
        this.a.h(j, i);
    }

    public final void j(int i, int i2) {
        this.a.e(i, i2);
    }

    public final void k(long j, int i) {
        this.a.i(j, i);
    }

    public final void l(int i, int i2) {
        this.a.g(i, i2);
    }

    public final void m(int i, boolean z) {
        this.a.j(i, z);
    }

    public final void n(int i, zzt zztVar) {
        this.a.l(i, zztVar);
    }

    public final void o(int i, int i2) {
        this.a.f(i, i2);
    }

    public final void p(int i, int i2) {
        zzac zzacVar = this.a;
        zzacVar.f(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void q(long j, int i) {
        zzac zzacVar = this.a;
        zzacVar.h((j >> 63) ^ (j + j), i);
    }

    public final void r(int i, Object obj, zzcs zzcsVar) {
        zzc zzcVar = (zzc) obj;
        zzac zzacVar = this.a;
        zzacVar.d(i, 2);
        zzacVar.o(zzcVar.e(zzcsVar));
        zzcsVar.c(zzcVar, this);
    }

    public final void s(int i, Object obj, zzcs zzcsVar) {
        zzac zzacVar = this.a;
        zzacVar.d(i, 3);
        zzcsVar.c((zzc) obj, this);
        zzacVar.d(i, 4);
    }
}
