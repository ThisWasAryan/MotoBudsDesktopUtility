package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zau implements Parcelable.Creator<zat> {
    @Override // android.os.Parcelable.Creator
    public final zat createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iL2 = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iL = SafeParcelReader.l(parcel, i);
            } else if (c == 2) {
                account = (Account) SafeParcelReader.e(parcel, i, Account.CREATOR);
            } else if (c == 3) {
                iL2 = SafeParcelReader.l(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.o(parcel, i);
            } else {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.e(parcel, i, GoogleSignInAccount.CREATOR);
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new zat(iL, account, iL2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zat[] newArray(int i) {
        return new zat[i];
    }
}
