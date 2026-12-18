package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zan implements Parcelable.Creator<MethodInvocation> {
    @Override // android.os.Parcelable.Creator
    public final MethodInvocation createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        int iL4 = 0;
        long jM = 0;
        long jM2 = 0;
        String strF = null;
        String strF2 = null;
        int iL5 = -1;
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
                    iL3 = SafeParcelReader.l(parcel, i);
                    break;
                case 4:
                    jM = SafeParcelReader.m(parcel, i);
                    break;
                case 5:
                    jM2 = SafeParcelReader.m(parcel, i);
                    break;
                case 6:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 7:
                    strF2 = SafeParcelReader.f(parcel, i);
                    break;
                case '\b':
                    iL4 = SafeParcelReader.l(parcel, i);
                    break;
                case '\t':
                    iL5 = SafeParcelReader.l(parcel, i);
                    break;
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new MethodInvocation(iL, iL2, iL3, jM, jM2, strF, strF2, iL4, iL5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MethodInvocation[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
