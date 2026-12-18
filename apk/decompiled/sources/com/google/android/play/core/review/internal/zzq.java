package com.google.android.play.core.review.internal;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzq extends zzj {
    public final /* synthetic */ zzs g;

    public zzq(zzs zzsVar) {
        this.g = zzsVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzt zztVar = this.g.a;
        zztVar.b.a("unlinkToDeath", new Object[0]);
        zztVar.m.asBinder().unlinkToDeath(zztVar.j, 0);
        zztVar.m = null;
        zztVar.g = false;
    }
}
