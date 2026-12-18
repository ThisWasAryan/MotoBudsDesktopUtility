package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zJ = false;
        boolean zJ2 = false;
        int iL = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.e(parcel, i, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zJ = SafeParcelReader.j(parcel, i);
                    break;
                case 3:
                    zJ2 = SafeParcelReader.j(parcel, i);
                    break;
                case 4:
                    iArrD = SafeParcelReader.d(parcel, i);
                    break;
                case 5:
                    iL = SafeParcelReader.l(parcel, i);
                    break;
                case 6:
                    iArrD2 = SafeParcelReader.d(parcel, i);
                    break;
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zJ, zJ2, iArrD, iL, iArrD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
