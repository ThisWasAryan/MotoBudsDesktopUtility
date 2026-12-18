package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        Bundle bundleB = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iL = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                bundleB = SafeParcelReader.b(parcel, i);
            } else if (c == 2) {
                featureArr = (Feature[]) SafeParcelReader.g(parcel, i, Feature.CREATOR);
            } else if (c == 3) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.o(parcel, i);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) SafeParcelReader.e(parcel, i, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        SafeParcelReader.i(parcel, iP);
        zzk zzkVar = new zzk();
        zzkVar.f = bundleB;
        zzkVar.g = featureArr;
        zzkVar.h = iL;
        zzkVar.i = connectionTelemetryConfiguration;
        return zzkVar;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzk[i];
    }
}
