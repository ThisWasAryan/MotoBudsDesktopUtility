package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzm extends zzj {
    public final /* synthetic */ zzj g;
    public final /* synthetic */ zzt h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzt zztVar, TaskCompletionSource taskCompletionSource, zzj zzjVar) {
        super(taskCompletionSource);
        this.h = zztVar;
        this.g = zzjVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzt zztVar = this.h;
        zzf zzfVar = zztVar.m;
        zzi zziVar = zztVar.b;
        ArrayList arrayList = zztVar.d;
        zzj zzjVar = this.g;
        int i = 0;
        if (zzfVar != null || zztVar.g) {
            if (!zztVar.g) {
                zzjVar.run();
                return;
            } else {
                zziVar.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zzjVar);
                return;
            }
        }
        zziVar.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(zzjVar);
        zzs zzsVar = new zzs(zztVar);
        zztVar.l = zzsVar;
        zztVar.g = true;
        if (zztVar.a.bindService(zztVar.h, zzsVar, 1)) {
            return;
        }
        zziVar.a("Failed to bind to the service.", new Object[0]);
        zztVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zzu zzuVar = new zzu("Failed to bind to the service.");
            TaskCompletionSource taskCompletionSource = ((zzj) obj).f;
            if (taskCompletionSource != null) {
                taskCompletionSource.c(zzuVar);
            }
        }
        arrayList.clear();
    }
}
