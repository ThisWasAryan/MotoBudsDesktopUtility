package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zae implements Parcelable.Creator<zac> {
    @Override // android.os.Parcelable.Creator
    public final zac createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        String strF = null;
        int iL2 = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c == 2) {
                strF = SafeParcelReader.f(parcel, i);
            } else if (c != 3) {
                SafeParcelReader.o(parcel, i);
            } else {
                iL2 = SafeParcelReader.l(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zac(strF, iL, iL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zac[] newArray(int i) {
        return new zac[i];
    }
}
