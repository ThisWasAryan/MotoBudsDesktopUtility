package com.motorola.motobuds.audioshare;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import defpackage.l;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Parcelize
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareBudBeacon;", "Landroid/os/Parcelable;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AudioShareBudBeacon implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AudioShareBudBeacon> CREATOR = new Creator();
    public final BTDeviceDetails f;
    public final Byte g;
    public final byte[] h;
    public final boolean i;
    public final Pair j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Creator implements Parcelable.Creator<AudioShareBudBeacon> {
        @Override // android.os.Parcelable.Creator
        public final AudioShareBudBeacon createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AudioShareBudBeacon(BTDeviceDetails.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Byte.valueOf(parcel.readByte()), parcel.createByteArray(), parcel.readInt() != 0, (Pair) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final AudioShareBudBeacon[] newArray(int i) {
            return new AudioShareBudBeacon[i];
        }
    }

    public AudioShareBudBeacon(BTDeviceDetails bTDeviceDetails, Byte b, byte[] bArr, boolean z, Pair pair) {
        bTDeviceDetails.getClass();
        bArr.getClass();
        pair.getClass();
        this.f = bTDeviceDetails;
        this.g = b;
        this.h = bArr;
        this.i = z;
        this.j = pair;
    }

    public static AudioShareBudBeacon a(AudioShareBudBeacon audioShareBudBeacon, BTDeviceDetails bTDeviceDetails, byte[] bArr, Pair pair, int i) {
        if ((i & 1) != 0) {
            bTDeviceDetails = audioShareBudBeacon.f;
        }
        BTDeviceDetails bTDeviceDetails2 = bTDeviceDetails;
        Byte b = audioShareBudBeacon.g;
        if ((i & 4) != 0) {
            bArr = audioShareBudBeacon.h;
        }
        byte[] bArr2 = bArr;
        boolean z = (i & 8) != 0 ? audioShareBudBeacon.i : true;
        if ((i & 16) != 0) {
            pair = audioShareBudBeacon.j;
        }
        Pair pair2 = pair;
        bTDeviceDetails2.getClass();
        bArr2.getClass();
        pair2.getClass();
        return new AudioShareBudBeacon(bTDeviceDetails2, b, bArr2, z, pair2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioShareBudBeacon)) {
            return false;
        }
        AudioShareBudBeacon audioShareBudBeacon = (AudioShareBudBeacon) obj;
        return Intrinsics.a(this.f, audioShareBudBeacon.f) && Intrinsics.a(this.g, audioShareBudBeacon.g) && Intrinsics.a(this.h, audioShareBudBeacon.h) && this.i == audioShareBudBeacon.i && Intrinsics.a(this.j, audioShareBudBeacon.j);
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        Byte b = this.g;
        return this.j.hashCode() + l.c((Arrays.hashCode(this.h) + ((iHashCode + (b == null ? 0 : b.hashCode())) * 31)) * 31, 31, this.i);
    }

    public final String toString() {
        Set set = Utils.a;
        String strF = Utils.F(this.h);
        Pair pair = this.j;
        return "AudioShareBudBeacon(deviceDetails=" + this.f + ", capability=" + this.g + ", data=" + strF + ", isConnecting=" + this.i + ", originalBeacon=(" + pair.f + ", " + Utils.F((byte[]) pair.g) + "))";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.f.writeToParcel(parcel, i);
        Byte b = this.g;
        if (b == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeByte(b.byteValue());
        }
        parcel.writeByteArray(this.h);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeSerializable(this.j);
    }
}
