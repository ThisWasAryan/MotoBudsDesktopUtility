package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzk extends zzl {
    public int f = 0;
    public final int g;
    public final /* synthetic */ zzt h;

    public zzk(zzt zztVar) {
        this.h = zztVar;
        this.g = zztVar.c();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.g;
    }
}
