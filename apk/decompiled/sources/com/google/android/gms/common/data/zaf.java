package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zaf implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final DataHolder createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.p(parcel);
        int iL = 0;
        int iL2 = 0;
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleB = null;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                int iN = SafeParcelReader.n(parcel, i);
                int iDataPosition = parcel.dataPosition();
                if (iN == 0) {
                    strArr = null;
                } else {
                    String[] strArrCreateStringArray = parcel.createStringArray();
                    parcel.setDataPosition(iDataPosition + iN);
                    strArr = strArrCreateStringArray;
                }
            } else if (c == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.g(parcel, i, CursorWindow.CREATOR);
            } else if (c == 3) {
                iL2 = SafeParcelReader.l(parcel, i);
            } else if (c == 4) {
                bundleB = SafeParcelReader.b(parcel, i);
            } else if (c != 1000) {
                SafeParcelReader.o(parcel, i);
            } else {
                iL = SafeParcelReader.l(parcel, i);
            }
        }
        SafeParcelReader.i(parcel, iP);
        DataHolder dataHolder = new DataHolder(iL, strArr, cursorWindowArr, iL2, bundleB);
        dataHolder.h = new Bundle();
        int i2 = 0;
        while (true) {
            String[] strArr2 = dataHolder.g;
            if (i2 >= strArr2.length) {
                break;
            }
            dataHolder.h.putInt(strArr2[i2], i2);
            i2++;
        }
        CursorWindow[] cursorWindowArr2 = dataHolder.i;
        dataHolder.l = new int[cursorWindowArr2.length];
        int numRows = 0;
        for (int i3 = 0; i3 < cursorWindowArr2.length; i3++) {
            dataHolder.l[i3] = numRows;
            numRows += cursorWindowArr2[i3].getNumRows() - (numRows - cursorWindowArr2[i3].getStartPosition());
        }
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}
