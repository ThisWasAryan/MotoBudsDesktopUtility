package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new AnonymousClass1();
    public final MaxInputValidator f;
    public final MaxInputValidator g;
    public final int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimeModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Parcelable.Creator<TimeModel> {
        @Override // android.os.Parcelable.Creator
        public final TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final TimeModel[] newArray(int i) {
            return new TimeModel[i];
        }
    }

    public TimeModel(int i, int i2, int i3, int i4) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.h = i4;
        this.l = i >= 12 ? 1 : 0;
        this.f = new MaxInputValidator(59);
        this.g = new MaxInputValidator(i4 == 1 ? 23 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final int b() {
        int i = this.i;
        if (this.h == 1) {
            return i % 24;
        }
        if (i % 12 == 0) {
            return 12;
        }
        return this.l == 1 ? i - 12 : i;
    }

    public final void c(int i) {
        if (this.h == 1) {
            this.i = i;
        } else {
            this.i = (i % 12) + (this.l != 1 ? 0 : 12);
        }
    }

    public final void d(int i) {
        if (i != this.l) {
            this.l = i;
            int i2 = this.i;
            if (i2 < 12 && i == 1) {
                this.i = i2 + 12;
            } else {
                if (i2 < 12 || i != 0) {
                    return;
                }
                this.i = i2 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.i == timeModel.i && this.j == timeModel.j && this.h == timeModel.h && this.k == timeModel.k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j), Integer.valueOf(this.k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.h);
    }
}
