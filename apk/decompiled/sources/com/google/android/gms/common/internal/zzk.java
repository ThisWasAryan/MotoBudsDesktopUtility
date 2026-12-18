package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new zzl();
    public Bundle f;
    public Feature[] g;
    public int h;
    public ConnectionTelemetryConfiguration i;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        SafeParcelWriter.a(parcel, 1, this.f);
        SafeParcelWriter.e(parcel, 2, this.g, i);
        int i2 = this.h;
        SafeParcelWriter.i(parcel, 3, 4);
        parcel.writeInt(i2);
        SafeParcelWriter.c(parcel, 4, this.i, i);
        SafeParcelWriter.h(parcel, iG);
    }
}
