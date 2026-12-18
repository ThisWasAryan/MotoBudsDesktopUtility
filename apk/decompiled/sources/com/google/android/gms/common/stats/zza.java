package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zza implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        int iL4 = 0;
        boolean zJ = false;
        String strF = null;
        ArrayList<String> arrayList = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        long jM = 0;
        long jM2 = 0;
        long jM3 = 0;
        float f = 0.0f;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iL = SafeParcelReader.l(parcel, i);
                    break;
                case 2:
                    jM = SafeParcelReader.m(parcel, i);
                    break;
                case 3:
                case 7:
                case '\t':
                default:
                    SafeParcelReader.o(parcel, i);
                    break;
                case 4:
                    strF = SafeParcelReader.f(parcel, i);
                    break;
                case 5:
                    iL3 = SafeParcelReader.l(parcel, i);
                    break;
                case 6:
                    int iN = SafeParcelReader.n(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iN != 0) {
                        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                        parcel.setDataPosition(iDataPosition + iN);
                        arrayList = arrayListCreateStringArrayList;
                    } else {
                        arrayList = null;
                    }
                    break;
                case '\b':
                    jM2 = SafeParcelReader.m(parcel, i);
                    break;
                case '\n':
                    strF3 = SafeParcelReader.f(parcel, i);
                    break;
                case 11:
                    iL2 = SafeParcelReader.l(parcel, i);
                    break;
                case '\f':
                    strF2 = SafeParcelReader.f(parcel, i);
                    break;
                case '\r':
                    strF4 = SafeParcelReader.f(parcel, i);
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    iL4 = SafeParcelReader.l(parcel, i);
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    SafeParcelReader.q(parcel, i, 4);
                    f = parcel.readFloat();
                    break;
                case 16:
                    jM3 = SafeParcelReader.m(parcel, i);
                    break;
                case 17:
                    strF5 = SafeParcelReader.f(parcel, i);
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    zJ = SafeParcelReader.j(parcel, i);
                    break;
            }
        }
        SafeParcelReader.i(parcel, iP);
        return new WakeLockEvent(iL, jM, iL2, strF, iL3, arrayList, strF2, jM2, iL4, strF3, strF4, f, jM3, strF5, zJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
