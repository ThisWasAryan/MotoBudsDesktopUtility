package com.google.android.appfunctions.schema.internal.dependencies;

import defpackage.j;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzcw implements Iterator {
    public int f;
    public boolean g;
    public Iterator h;
    public final /* synthetic */ zzcy i;

    public /* synthetic */ zzcw(zzcy zzcyVar) {
        Objects.requireNonNull(zzcyVar);
        this.i = zzcyVar;
        this.f = -1;
    }

    public final Iterator a() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f + 1;
        zzcy zzcyVar = this.i;
        if (i >= zzcyVar.g) {
            return !zzcyVar.h.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.g = true;
        int i = this.f + 1;
        this.f = i;
        zzcy zzcyVar = this.i;
        return i < zzcyVar.g ? (zzcv) zzcyVar.f[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            j.m("remove() was called before next()");
            return;
        }
        this.g = false;
        zzcy zzcyVar = this.i;
        zzcyVar.g();
        int i = this.f;
        if (i >= zzcyVar.g) {
            a().remove();
        } else {
            this.f = i - 1;
            zzcyVar.e(i);
        }
    }
}
