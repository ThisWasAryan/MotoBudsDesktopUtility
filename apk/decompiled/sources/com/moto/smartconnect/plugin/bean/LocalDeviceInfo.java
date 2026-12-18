package com.moto.smartconnect.plugin.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import defpackage.l;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LocalDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<LocalDeviceInfo> CREATOR = new AnonymousClass1();
    private String id;
    private String name;
    private String sku;
    private int type;

    /* JADX INFO: renamed from: com.moto.smartconnect.plugin.bean.LocalDeviceInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Parcelable.Creator<LocalDeviceInfo> {
        @Override // android.os.Parcelable.Creator
        public final LocalDeviceInfo createFromParcel(Parcel parcel) {
            return new LocalDeviceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final LocalDeviceInfo[] newArray(int i) {
            return new LocalDeviceInfo[i];
        }
    }

    public LocalDeviceInfo(Parcel parcel) {
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.sku = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getSku() {
        return this.sku;
    }

    public int getType() {
        return this.type;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocalDeviceInfo{id='");
        sb.append(this.id);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', type=");
        sb.append(this.type);
        sb.append(", sku='");
        return l.p(sb, this.sku, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeString(this.sku);
    }

    public LocalDeviceInfo() {
    }
}
