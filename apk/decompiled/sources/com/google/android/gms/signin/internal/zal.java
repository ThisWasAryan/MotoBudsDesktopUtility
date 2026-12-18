package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zal implements Parcelable.Creator<zak> {
    @Override // android.os.Parcelable.Creator
    public final zak createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        ConnectionResult connectionResult = null;
        zav zavVar = null;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c == 2) {
                connectionResult = (ConnectionResult) SafeParcelReader.e(parcel, i, ConnectionResult.CREATOR);
            } else if (c != 3) {
                SafeParcelReader.o(parcel, i);
            } else {
                zavVar = (zav) SafeParcelReader.e(parcel, i, zav.CREATOR);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zak(iL, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zak[] newArray(int i) {
        return new zak[i];
    }
}
