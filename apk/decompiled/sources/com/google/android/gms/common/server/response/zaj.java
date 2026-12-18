package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zaj implements Parcelable.Creator<FastJsonResponse.Field> {
    @Override // android.os.Parcelable.Creator
    public final FastJsonResponse.Field createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        boolean zJ = false;
        int iL3 = 0;
        boolean zJ2 = false;
        int iL4 = 0;
        String strF = null;
        String strF2 = null;
        com.google.android.gms.common.server.converter.zaa zaaVar = null;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iL = SafeParcelReader.l(parcel, i);
                    break;
                case 2:
                    iL2 = SafeParcelReader.l(parcel, i);
                    break;
                case 3:
                    zJ = SafeParcelReader.j(parcel, i);
                    break;
                case 4:
                    iL3 = SafeParcelReader.l(parcel, i);
                    break;
                case 5:
                    zJ2 = SafeParcelReader.j(parcel, i);
                    break;
                case 6:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 7:
                    iL4 = SafeParcelReader.l(parcel, i);
                    break;
                case '\b':
                    strF2 = SafeParcelReader.f(parcel, i);
                    break;
                case '\t':
                    zaaVar = (com.google.android.gms.common.server.converter.zaa) SafeParcelReader.e(parcel, i, com.google.android.gms.common.server.converter.zaa.CREATOR);
                    break;
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new FastJsonResponse.Field(iL, iL2, zJ, iL3, zJ2, strF, iL4, strF2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ FastJsonResponse.Field[] newArray(int i) {
        return new FastJsonResponse.Field[i];
    }
}
