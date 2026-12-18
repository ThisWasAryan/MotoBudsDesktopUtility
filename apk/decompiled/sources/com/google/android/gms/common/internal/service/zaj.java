package com.google.android.gms.common.internal.service;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zaj extends com.google.android.gms.internal.base.zab implements zak {
    @Override // com.google.android.gms.internal.base.zab
    public final boolean K5(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        E1(parcel.readInt());
        return true;
    }
}
