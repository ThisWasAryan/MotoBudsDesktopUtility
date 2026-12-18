package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzn implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        int i2 = getServiceRequest.f;
        SafeParcelWriter.i(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = getServiceRequest.g;
        SafeParcelWriter.i(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = getServiceRequest.h;
        SafeParcelWriter.i(parcel, 3, 4);
        parcel.writeInt(i4);
        SafeParcelWriter.d(parcel, 4, getServiceRequest.i);
        SafeParcelWriter.b(parcel, 5, getServiceRequest.j);
        SafeParcelWriter.e(parcel, 6, getServiceRequest.k, i);
        SafeParcelWriter.a(parcel, 7, getServiceRequest.l);
        SafeParcelWriter.c(parcel, 8, getServiceRequest.m, i);
        SafeParcelWriter.e(parcel, 10, getServiceRequest.n, i);
        SafeParcelWriter.e(parcel, 11, getServiceRequest.o, i);
        boolean z = getServiceRequest.p;
        SafeParcelWriter.i(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = getServiceRequest.q;
        SafeParcelWriter.i(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = getServiceRequest.r;
        SafeParcelWriter.i(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        SafeParcelWriter.d(parcel, 15, getServiceRequest.s);
        SafeParcelWriter.h(parcel, iG);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        Bundle bundle = new Bundle();
        Scope[] scopeArr = GetServiceRequest.t;
        String strF = null;
        IBinder iBinderK = null;
        Account account = null;
        String strF2 = null;
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        boolean zJ = false;
        int iL4 = 0;
        boolean zJ2 = false;
        Feature[] featureArr = GetServiceRequest.u;
        Feature[] featureArr2 = featureArr;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iL = SafeParcelReader.l(parcel, i);
                    break;
                case 2:
                    iL2 = SafeParcelReader.l(parcel, i);
                    break;
                case 3:
                    iL3 = SafeParcelReader.l(parcel, i);
                    break;
                case 4:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 5:
                    iBinderK = SafeParcelReader.k(parcel, i);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.g(parcel, i, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.b(parcel, i);
                    break;
                case '\b':
                    account = (Account) SafeParcelReader.e(parcel, i, Account.CREATOR);
                    break;
                case '\t':
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
                case '\n':
                    featureArr = (Feature[]) SafeParcelReader.g(parcel, i, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.g(parcel, i, Feature.CREATOR);
                    break;
                case '\f':
                    zJ = SafeParcelReader.j(parcel, i);
                    break;
                case '\r':
                    iL4 = SafeParcelReader.l(parcel, i);
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    zJ2 = SafeParcelReader.j(parcel, i);
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    strF2 = SafeParcelReader.f(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new GetServiceRequest(iL, iL2, iL3, strF, iBinderK, scopeArr, bundle, account, featureArr, featureArr2, zJ, iL4, zJ2, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
