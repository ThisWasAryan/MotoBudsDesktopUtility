package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zah implements Parcelable.Creator<WebImage> {
    @Override // android.os.Parcelable.Creator
    public final WebImage createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        Uri uri = null;
        int iL3 = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c == 2) {
                uri = (Uri) SafeParcelReader.e(parcel, i, Uri.CREATOR);
            } else if (c == 3) {
                iL3 = SafeParcelReader.l(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.o(parcel, i);
            } else {
                iL2 = SafeParcelReader.l(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new WebImage(iL, uri, iL3, iL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WebImage[] newArray(int i) {
        return new WebImage[i];
    }
}
