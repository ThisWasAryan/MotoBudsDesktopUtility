package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();
    public final boolean f;
    public final String g;
    public final int h;
    public final int i;

    public zzq(int i, int i2, String str, boolean z) {
        int i3;
        int i4;
        this.f = z;
        this.g = str;
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i5 = 0;
        while (true) {
            i3 = 1;
            if (i5 >= 6) {
                i4 = 1;
                break;
            }
            i4 = iArr[i5];
            int i6 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i6 == i) {
                break;
            } else {
                i5++;
            }
        }
        this.h = i4 - 1;
        int[] iArr2 = {1, 2, 3};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            if (i9 == i2) {
                i3 = i8;
                break;
            }
        }
        this.i = i3 - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        SafeParcelWriter.i(parcel, 1, 4);
        parcel.writeInt(this.f ? 1 : 0);
        SafeParcelWriter.d(parcel, 2, this.g);
        SafeParcelWriter.i(parcel, 3, 4);
        parcel.writeInt(this.h);
        SafeParcelWriter.i(parcel, 4, 4);
        parcel.writeInt(this.i);
        SafeParcelWriter.h(parcel, iG);
    }
}
