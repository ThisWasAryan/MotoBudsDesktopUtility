package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new zay();
    public final int f;
    public final int g;
    public final int h;
    public final Scope[] i;

    public zax(int i, int i2, int i3, Scope[] scopeArr) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        SafeParcelWriter.i(parcel, 1, 4);
        parcel.writeInt(this.f);
        SafeParcelWriter.i(parcel, 2, 4);
        parcel.writeInt(this.g);
        SafeParcelWriter.i(parcel, 3, 4);
        parcel.writeInt(this.h);
        SafeParcelWriter.e(parcel, 4, this.i, i);
        SafeParcelWriter.h(parcel, iG);
    }
}
