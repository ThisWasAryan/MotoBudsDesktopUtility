package com.google.android.play.core.review;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class zzg extends com.google.android.play.core.review.internal.zzg {
    public final com.google.android.play.core.review.internal.zzi k;
    public final TaskCompletionSource l;
    public final /* synthetic */ zzi m;

    public zzg(zzi zziVar, com.google.android.play.core.review.internal.zzi zziVar2, TaskCompletionSource taskCompletionSource) {
        this.m = zziVar;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.k = zziVar2;
        this.l = taskCompletionSource;
    }

    @Override // com.google.android.play.core.review.internal.zzh
    public void x3(Bundle bundle) {
        zzt zztVar = this.m.a;
        if (zztVar != null) {
            zztVar.c(this.l);
        }
        this.k.a("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
