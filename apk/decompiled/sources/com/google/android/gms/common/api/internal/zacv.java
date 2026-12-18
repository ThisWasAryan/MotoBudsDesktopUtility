package com.google.android.gms.common.api.internal;

import android.os.Parcel;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zacv extends TaskApiCall {
    public final /* synthetic */ TaskApiCall.Builder c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zacv(TaskApiCall.Builder builder, Feature[] featureArr, boolean z) {
        super(featureArr, z);
        this.c = builder;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final void a(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) {
        TelemetryData telemetryData = this.c.a.a;
        com.google.android.gms.common.internal.service.zai zaiVar = (com.google.android.gms.common.internal.service.zai) ((com.google.android.gms.common.internal.service.zap) anyClient).u();
        Parcel parcelC = zaiVar.c();
        int i = com.google.android.gms.internal.base.zac.a;
        if (telemetryData == null) {
            parcelC.writeInt(0);
        } else {
            parcelC.writeInt(1);
            telemetryData.writeToParcel(parcelC, 0);
        }
        try {
            zaiVar.k.transact(1, parcelC, null, 1);
            parcelC.recycle();
            taskCompletionSource.b(null);
        } catch (Throwable th) {
            parcelC.recycle();
            throw th;
        }
    }
}
