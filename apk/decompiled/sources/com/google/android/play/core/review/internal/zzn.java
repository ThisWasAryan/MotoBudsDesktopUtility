package com.google.android.play.core.review.internal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzn extends zzj {
    public final /* synthetic */ zzt g;

    public zzn(zzt zztVar) {
        this.g = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzt zztVar = this.g;
        if (zztVar.m != null) {
            zztVar.b.a("Unbind from service.", new Object[0]);
            zztVar.a.unbindService(zztVar.l);
            zztVar.g = false;
            zztVar.m = null;
            zztVar.l = null;
        }
        zztVar.d();
    }
}
