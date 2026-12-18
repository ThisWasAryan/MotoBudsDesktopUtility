package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zae implements Parcelable.Creator<GoogleSignInOptions> {
    @Override // android.os.Parcelable.Creator
    public final GoogleSignInOptions createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int i = 0;
        ArrayList arrayListH = null;
        int iL = 0;
        boolean zJ = false;
        boolean zJ2 = false;
        boolean zJ3 = false;
        ArrayList arrayListH2 = null;
        Account account = null;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        while (parcel.dataPosition() < iP) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    iL = SafeParcelReader.l(parcel, i2);
                    break;
                case 2:
                    arrayListH2 = SafeParcelReader.h(parcel, i2, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.e(parcel, i2, Account.CREATOR);
                    break;
                case 4:
                    zJ = SafeParcelReader.j(parcel, i2);
                    break;
                case 5:
                    zJ2 = SafeParcelReader.j(parcel, i2);
                    break;
                case 6:
                    zJ3 = SafeParcelReader.j(parcel, i2);
                    break;
                case 7:
                    strF = SafeParcelReader.f(parcel, i2);
                    break;
                case '\b':
                    strF2 = SafeParcelReader.f(parcel, i2);
                    break;
                case '\t':
                    arrayListH = SafeParcelReader.h(parcel, i2, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case '\n':
                    strF3 = SafeParcelReader.f(parcel, i2);
                    break;
                default:
                    SafeParcelReader.o(parcel, i2);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        HashMap map = new HashMap();
        if (arrayListH != null) {
            int size = arrayListH.size();
            while (i < size) {
                Object obj = arrayListH.get(i);
                i++;
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) obj;
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.g), googleSignInOptionsExtensionParcelable);
            }
        }
        return new GoogleSignInOptions(iL, arrayListH2, account, zJ, zJ2, zJ3, strF, strF2, map, strF3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptions[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
