package com.google.android.gms.common.internal;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzz extends com.google.android.gms.internal.common.zzb implements zzaa {
    public static final /* synthetic */ int k = 0;

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            IObjectWrapper iObjectWrapperB = b();
            parcel2.writeNoException();
            com.google.android.gms.internal.common.zzc.c(parcel2, iObjectWrapperB);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int iF = f();
        parcel2.writeNoException();
        parcel2.writeInt(iF);
        return true;
    }
}
