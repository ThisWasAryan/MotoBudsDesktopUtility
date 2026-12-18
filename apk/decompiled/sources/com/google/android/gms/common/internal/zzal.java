package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzal implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            if (((char) i) != 1) {
                SafeParcelReader.o(parcel, i);
            } else {
                iL = SafeParcelReader.l(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zzak(iL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzak[i];
    }
}
