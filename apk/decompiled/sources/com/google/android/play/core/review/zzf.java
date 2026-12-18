package com.google.android.play.core.review;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzf extends com.google.android.play.core.review.internal.zzj {
    public final /* synthetic */ TaskCompletionSource g;
    public final /* synthetic */ zzi h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(zzi zziVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.h = zziVar;
        this.g = taskCompletionSource2;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        TaskCompletionSource taskCompletionSource = this.g;
        zzi zziVar = this.h;
        try {
            zziVar.a.m.D5(zziVar.b, zzj.a(), new zzh(zziVar, new com.google.android.play.core.review.internal.zzi("OnRequestInstallCallback"), taskCompletionSource));
        } catch (RemoteException e) {
            com.google.android.play.core.review.internal.zzi zziVar2 = zzi.c;
            Object[] objArr = {zziVar.b};
            zziVar2.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", com.google.android.play.core.review.internal.zzi.b(zziVar2.a, "error requesting in-app review for %s", objArr), e);
            }
            taskCompletionSource.c(new RuntimeException(e));
        }
    }
}
