package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        boolean zJ = false;
        String strF = null;
        IBinder iBinderK = null;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                strF = SafeParcelReader.f(parcel, i);
            } else if (c == 2) {
                iBinderK = SafeParcelReader.k(parcel, i);
            } else if (c == 3) {
                zJ = SafeParcelReader.j(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.o(parcel, i);
            } else {
                zJ2 = SafeParcelReader.j(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zzs(strF, iBinderK, zJ, zJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzs[i];
    }
}
