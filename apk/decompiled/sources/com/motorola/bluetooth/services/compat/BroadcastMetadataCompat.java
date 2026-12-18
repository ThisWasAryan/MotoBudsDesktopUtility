package com.motorola.bluetooth.services.compat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<BroadcastMetadataCompat> CREATOR = new Parcelable.Creator<BroadcastMetadataCompat>() { // from class: com.motorola.bluetooth.services.compat.BroadcastMetadataCompat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastMetadataCompat createFromParcel(Parcel parcel) {
            return new BroadcastMetadataCompat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastMetadataCompat[] newArray(int i) {
            return new BroadcastMetadataCompat[i];
        }
    };
    private final int advertisingSid;
    private final int audioConfigQualityBits;
    private final byte[] broadcastCode;
    private final int broadcastId;
    private final String broadcastName;
    private final boolean encrypted;
    private final int paSyncInterval;
    private final int presentationDelayUs;
    private final boolean publicBroadcast;
    private final AudioContentMetadataCompat publicBroadcastMetadata;
    private final int rssi;
    private final int sourceAddressType;
    private final String sourceMac;
    private final ArrayList<BroadcastSubgroupCompat> subgroups;

    public BroadcastMetadataCompat(Parcel parcel) {
        this.sourceAddressType = parcel.readInt();
        this.sourceMac = parcel.readString();
        this.advertisingSid = parcel.readInt();
        this.broadcastId = parcel.readInt();
        this.paSyncInterval = parcel.readInt();
        this.encrypted = parcel.readInt() != 0;
        this.publicBroadcast = parcel.readInt() != 0;
        this.broadcastName = parcel.readString();
        this.broadcastCode = parcel.createByteArray();
        this.presentationDelayUs = parcel.readInt();
        this.audioConfigQualityBits = parcel.readInt();
        this.rssi = parcel.readInt();
        this.publicBroadcastMetadata = (AudioContentMetadataCompat) parcel.readParcelable(AudioContentMetadataCompat.class.getClassLoader());
        this.subgroups = parcel.createTypedArrayList(BroadcastSubgroupCompat.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BroadcastMetadataCompat)) {
            return false;
        }
        BroadcastMetadataCompat broadcastMetadataCompat = (BroadcastMetadataCompat) obj;
        return this.sourceAddressType == broadcastMetadataCompat.sourceAddressType && Objects.equals(this.sourceMac, broadcastMetadataCompat.sourceMac) && this.advertisingSid == broadcastMetadataCompat.advertisingSid && this.broadcastId == broadcastMetadataCompat.broadcastId && this.paSyncInterval == broadcastMetadataCompat.paSyncInterval && this.encrypted == broadcastMetadataCompat.encrypted && this.publicBroadcast == broadcastMetadataCompat.publicBroadcast && Objects.equals(this.broadcastName, broadcastMetadataCompat.broadcastName) && Arrays.equals(this.broadcastCode, broadcastMetadataCompat.broadcastCode) && this.presentationDelayUs == broadcastMetadataCompat.presentationDelayUs && this.audioConfigQualityBits == broadcastMetadataCompat.audioConfigQualityBits && this.rssi == broadcastMetadataCompat.rssi && Objects.equals(this.publicBroadcastMetadata, broadcastMetadataCompat.publicBroadcastMetadata) && Objects.equals(this.subgroups, broadcastMetadataCompat.subgroups);
    }

    public int getAdvertisingSid() {
        return this.advertisingSid;
    }

    public int getAudioConfigQualityBits() {
        return this.audioConfigQualityBits;
    }

    public byte[] getBroadcastCode() {
        return this.broadcastCode;
    }

    public int getBroadcastId() {
        return this.broadcastId;
    }

    public String getBroadcastName() {
        return this.broadcastName;
    }

    public int getPaSyncInterval() {
        return this.paSyncInterval;
    }

    public int getPresentationDelayUs() {
        return this.presentationDelayUs;
    }

    public AudioContentMetadataCompat getPublicBroadcastMetadata() {
        return this.publicBroadcastMetadata;
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getSourceAddressType() {
        return this.sourceAddressType;
    }

    public String getSourceMac() {
        return this.sourceMac;
    }

    public List<BroadcastSubgroupCompat> getSubgroups() {
        return this.subgroups;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.sourceAddressType), this.sourceMac, Integer.valueOf(this.advertisingSid), Integer.valueOf(this.broadcastId), Integer.valueOf(this.paSyncInterval), Boolean.valueOf(this.encrypted), Boolean.valueOf(this.publicBroadcast), this.broadcastName, Integer.valueOf(Arrays.hashCode(this.broadcastCode)), Integer.valueOf(this.presentationDelayUs), Integer.valueOf(this.audioConfigQualityBits), Integer.valueOf(this.rssi), this.publicBroadcastMetadata, this.subgroups);
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public boolean isPublicBroadcast() {
        return this.publicBroadcast;
    }

    public String toString() {
        return "BroadcastMetadataCompat{sourceAddressType=" + this.sourceAddressType + ", sourceMac=" + this.sourceMac + ", advertisingSid=" + this.advertisingSid + ", broadcastId=" + this.broadcastId + ", paSyncInterval=" + this.paSyncInterval + ", encrypted=" + this.encrypted + ", publicBroadcast=" + this.publicBroadcast + ", broadcastName=" + this.broadcastName + ", broadcastCode=" + Arrays.toString(this.broadcastCode) + ", presentationDelayUs=" + this.presentationDelayUs + ", audioConfigQualityBits=" + this.audioConfigQualityBits + ", rssi=" + this.rssi + ", publicBroadcastMetadata=" + this.publicBroadcastMetadata + ", subgroups=" + this.subgroups + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.sourceAddressType);
        parcel.writeString(this.sourceMac);
        parcel.writeInt(this.advertisingSid);
        parcel.writeInt(this.broadcastId);
        parcel.writeInt(this.paSyncInterval);
        parcel.writeInt(this.encrypted ? 1 : 0);
        parcel.writeInt(this.publicBroadcast ? 1 : 0);
        parcel.writeString(this.broadcastName);
        parcel.writeByteArray(this.broadcastCode);
        parcel.writeInt(this.presentationDelayUs);
        parcel.writeInt(this.audioConfigQualityBits);
        parcel.writeInt(this.rssi);
        parcel.writeParcelable(this.publicBroadcastMetadata, i);
        parcel.writeTypedList(this.subgroups);
    }

    public BroadcastMetadataCompat(int i, String str, int i2, int i3, int i4, boolean z, boolean z2, String str2, byte[] bArr, int i5, int i6, int i7, AudioContentMetadataCompat audioContentMetadataCompat, ArrayList<BroadcastSubgroupCompat> arrayList) {
        this.sourceAddressType = i;
        this.sourceMac = str;
        this.advertisingSid = i2;
        this.broadcastId = 16777215 & i3;
        this.paSyncInterval = i4;
        this.encrypted = z;
        this.publicBroadcast = z2;
        this.broadcastName = str2;
        this.broadcastCode = bArr;
        this.presentationDelayUs = i5;
        this.audioConfigQualityBits = i6;
        this.rssi = i7;
        this.publicBroadcastMetadata = audioContentMetadataCompat;
        this.subgroups = arrayList == null ? new ArrayList<>() : arrayList;
    }
}
