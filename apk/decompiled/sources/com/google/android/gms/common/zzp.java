package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzp implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        boolean zJ = false;
        boolean zJ2 = false;
        boolean zJ3 = false;
        boolean zJ4 = false;
        String strF = null;
        IBinder iBinderK = null;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 2:
                    zJ = SafeParcelReader.j(parcel, i);
                    break;
                case 3:
                    zJ2 = SafeParcelReader.j(parcel, i);
                    break;
                case 4:
                    iBinderK = SafeParcelReader.k(parcel, i);
                    break;
                case 5:
                    zJ3 = SafeParcelReader.j(parcel, i);
                    break;
                case 6:
                    zJ4 = SafeParcelReader.j(parcel, i);
                    break;
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zzo(strF, zJ, zJ2, iBinderK, zJ3, zJ4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzo[i];
    }
}
