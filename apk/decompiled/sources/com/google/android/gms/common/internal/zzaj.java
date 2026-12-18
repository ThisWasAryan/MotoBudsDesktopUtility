package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        boolean zJ = false;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c == 2) {
                zJ = SafeParcelReader.j(parcel, i);
            } else if (c == 3) {
                zJ2 = SafeParcelReader.j(parcel, i);
            } else if (c == 4) {
                iL2 = SafeParcelReader.l(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.o(parcel, i);
            } else {
                iL3 = SafeParcelReader.l(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new RootTelemetryConfiguration(iL, iL2, iL3, zJ, zJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RootTelemetryConfiguration[i];
    }
}
