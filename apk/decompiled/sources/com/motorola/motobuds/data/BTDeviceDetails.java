package com.motorola.motobuds.data;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Utils;
import defpackage.l;
import defpackage.wa;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Parcelize
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/data/BTDeviceDetails;", "Landroid/os/Parcelable;", "Landroid/bluetooth/BluetoothDevice;", "device", "", "name", "macAddress", "modelId", "colorId", "Lcom/motorola/motobuds/data/BTDeviceState;", "state", "<init>", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/motorola/motobuds/data/BTDeviceState;)V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BTDeviceDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BTDeviceDetails> CREATOR = new Creator();
    public final BluetoothDevice f;
    public String g;
    public final String h;
    public String i;
    public String j;
    public BTDeviceState k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Creator implements Parcelable.Creator<BTDeviceDetails> {
        @Override // android.os.Parcelable.Creator
        public final BTDeviceDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BTDeviceDetails((BluetoothDevice) parcel.readParcelable(BTDeviceDetails.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), BTDeviceState.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final BTDeviceDetails[] newArray(int i) {
            return new BTDeviceDetails[i];
        }
    }

    public BTDeviceDetails(BluetoothDevice bluetoothDevice, String str, String str2, String str3, String str4, BTDeviceState bTDeviceState) {
        bluetoothDevice.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        bTDeviceState.getClass();
        this.f = bluetoothDevice;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = bTDeviceState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BTDeviceDetails)) {
            return false;
        }
        BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) obj;
        return Intrinsics.a(this.f, bTDeviceDetails.f) && Intrinsics.a(this.g, bTDeviceDetails.g) && Intrinsics.a(this.h, bTDeviceDetails.h) && Intrinsics.a(this.i, bTDeviceDetails.i) && Intrinsics.a(this.j, bTDeviceDetails.j) && this.k == bTDeviceDetails.k;
    }

    public final int hashCode() {
        return this.k.hashCode() + l.e(this.j, l.e(this.i, l.e(this.h, l.e(this.g, this.f.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        Set set = Utils.a;
        String strB = Utils.B(this.h);
        String str = this.g;
        String str2 = this.i;
        String str3 = this.j;
        BTDeviceState bTDeviceState = this.k;
        StringBuilder sbT = l.t("BTDeviceDetails(name=", str, ", macAddress=", strB, ", modelId=");
        wa.o(sbT, str2, ", colorId=", str3, ", state=");
        sbT.append(bTDeviceState);
        sbT.append(")");
        return sbT.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.f, i);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k.name());
    }

    public /* synthetic */ BTDeviceDetails(BluetoothDevice bluetoothDevice, String str, String str2, String str3, String str4, BTDeviceState bTDeviceState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothDevice, str, str2, str3, str4, (i & 32) != 0 ? BTDeviceState.g : bTDeviceState);
    }
}
