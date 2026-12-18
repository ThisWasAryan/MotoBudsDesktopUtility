package com.google.android.gms.common.internal;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzy extends com.google.android.gms.internal.common.zza implements zzaa {
    @Override // com.google.android.gms.common.internal.zzaa
    public final IObjectWrapper b() {
        Parcel parcelC = c(d(), 1);
        IObjectWrapper iObjectWrapperD = IObjectWrapper.Stub.d(parcelC.readStrongBinder());
        parcelC.recycle();
        return iObjectWrapperD;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int f() {
        Parcel parcelC = c(d(), 2);
        int i = parcelC.readInt();
        parcelC.recycle();
        return i;
    }
}
