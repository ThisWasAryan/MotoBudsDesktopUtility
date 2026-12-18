package com.motorola.bluetooth.services.compat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastSubgroupCompat implements Parcelable {
    public static final Parcelable.Creator<BroadcastSubgroupCompat> CREATOR = new Parcelable.Creator<BroadcastSubgroupCompat>() { // from class: com.motorola.bluetooth.services.compat.BroadcastSubgroupCompat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastSubgroupCompat createFromParcel(Parcel parcel) {
            return new BroadcastSubgroupCompat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastSubgroupCompat[] newArray(int i) {
            return new BroadcastSubgroupCompat[i];
        }
    };
    private final ArrayList<BroadcastChannelCompat> channels;
    private final AudioCodecConfigMetadataCompat codecConfig;
    private final long codecId;
    private final AudioContentMetadataCompat contentMetadata;

    public BroadcastSubgroupCompat(Parcel parcel) {
        this.codecId = parcel.readLong();
        this.codecConfig = (AudioCodecConfigMetadataCompat) parcel.readParcelable(AudioCodecConfigMetadataCompat.class.getClassLoader());
        this.contentMetadata = (AudioContentMetadataCompat) parcel.readParcelable(AudioContentMetadataCompat.class.getClassLoader());
        this.channels = parcel.createTypedArrayList(BroadcastChannelCompat.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BroadcastSubgroupCompat)) {
            return false;
        }
        BroadcastSubgroupCompat broadcastSubgroupCompat = (BroadcastSubgroupCompat) obj;
        return this.codecId == broadcastSubgroupCompat.codecId && Objects.equals(this.codecConfig, broadcastSubgroupCompat.codecConfig) && Objects.equals(this.contentMetadata, broadcastSubgroupCompat.contentMetadata) && Objects.equals(this.channels, broadcastSubgroupCompat.channels);
    }

    public List<BroadcastChannelCompat> getChannels() {
        return this.channels;
    }

    public AudioCodecConfigMetadataCompat getCodecConfig() {
        return this.codecConfig;
    }

    public long getCodecId() {
        return this.codecId;
    }

    public AudioContentMetadataCompat getContentMetadata() {
        return this.contentMetadata;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.codecId), this.codecConfig, this.contentMetadata, this.channels);
    }

    public String toString() {
        return "BroadcastSubgroupCompat{codecId=" + this.codecId + ", codecConfig=" + this.codecConfig + ", contentMetadata=" + this.contentMetadata + ", channels=" + this.channels + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.codecId);
        parcel.writeParcelable(this.codecConfig, i);
        parcel.writeParcelable(this.contentMetadata, i);
        parcel.writeTypedList(this.channels);
    }

    public BroadcastSubgroupCompat(long j, AudioCodecConfigMetadataCompat audioCodecConfigMetadataCompat, AudioContentMetadataCompat audioContentMetadataCompat, ArrayList<BroadcastChannelCompat> arrayList) {
        this.codecId = j;
        this.codecConfig = audioCodecConfigMetadataCompat;
        this.contentMetadata = audioContentMetadataCompat;
        this.channels = arrayList == null ? new ArrayList<>() : arrayList;
    }
}
