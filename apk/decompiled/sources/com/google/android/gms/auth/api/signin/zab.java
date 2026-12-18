package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zab implements Parcelable.Creator<GoogleSignInAccount> {
    @Override // android.os.Parcelable.Creator
    public final GoogleSignInAccount createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        Uri uri = null;
        String strF5 = null;
        String strF6 = null;
        ArrayList arrayListH = null;
        String strF7 = null;
        String strF8 = null;
        long jM = 0;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iL = SafeParcelReader.l(parcel, i);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, i);
                    break;
                case 4:
                    strF3 = SafeParcelReader.f(parcel, i);
                    break;
                case 5:
                    strF4 = SafeParcelReader.f(parcel, i);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.e(parcel, i, Uri.CREATOR);
                    break;
                case 7:
                    strF5 = SafeParcelReader.f(parcel, i);
                    break;
                case '\b':
                    jM = SafeParcelReader.m(parcel, i);
                    break;
                case '\t':
                    strF6 = SafeParcelReader.f(parcel, i);
                    break;
                case '\n':
                    arrayListH = SafeParcelReader.h(parcel, i, Scope.CREATOR);
                    break;
                case 11:
                    strF7 = SafeParcelReader.f(parcel, i);
                    break;
                case '\f':
                    strF8 = SafeParcelReader.f(parcel, i);
                    break;
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new GoogleSignInAccount(iL, strF, strF2, strF3, strF4, uri, strF5, jM, strF6, arrayListH, strF7, strF8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInAccount[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
