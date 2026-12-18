package com.google.android.gms.common.internal.service;

import android.os.Parcel;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zac extends zaf {
    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final void c(Api.AnyClient anyClient) {
        zal zalVar = (zal) ((zah) anyClient).u();
        zad zadVar = new zad(this);
        Parcel parcelC = zalVar.c();
        com.google.android.gms.internal.base.zac.b(parcelC, zadVar);
        try {
            zalVar.k.transact(1, parcelC, null, 1);
        } finally {
            parcelC.recycle();
        }
    }
}
