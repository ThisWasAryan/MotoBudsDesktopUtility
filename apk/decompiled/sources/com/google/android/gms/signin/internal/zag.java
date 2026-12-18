package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class
public final class zag extends AbstractSafeParcelable implements Result {
    public static final Parcelable.Creator<zag> CREATOR = new zah();
    public final List f;
    public final String g;

    public zag(String str, ArrayList arrayList) {
        this.f = arrayList;
        this.g = str;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.g != null ? Status.j : Status.k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        List<String> list = this.f;
        if (list != null) {
            int iG2 = SafeParcelWriter.g(parcel, 1);
            parcel.writeStringList(list);
            SafeParcelWriter.h(parcel, iG2);
        }
        SafeParcelWriter.d(parcel, 2, this.g);
        SafeParcelWriter.h(parcel, iG);
    }
}
