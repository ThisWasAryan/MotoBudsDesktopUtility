package com.motorola.bluetooth.services.compat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastChannelCompat implements Parcelable {
    public static final Parcelable.Creator<BroadcastChannelCompat> CREATOR = new Parcelable.Creator<BroadcastChannelCompat>() { // from class: com.motorola.bluetooth.services.compat.BroadcastChannelCompat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastChannelCompat createFromParcel(Parcel parcel) {
            return new BroadcastChannelCompat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastChannelCompat[] newArray(int i) {
            return new BroadcastChannelCompat[i];
        }
    };
    private final int channelIndex;
    private final AudioCodecConfigMetadataCompat codecConfig;
    private final boolean selectedByAssistant;

    public BroadcastChannelCompat(Parcel parcel) {
        this.channelIndex = parcel.readInt();
        this.selectedByAssistant = parcel.readInt() != 0;
        this.codecConfig = (AudioCodecConfigMetadataCompat) parcel.readParcelable(AudioCodecConfigMetadataCompat.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BroadcastChannelCompat)) {
            return false;
        }
        BroadcastChannelCompat broadcastChannelCompat = (BroadcastChannelCompat) obj;
        return this.channelIndex == broadcastChannelCompat.channelIndex && this.selectedByAssistant == broadcastChannelCompat.selectedByAssistant && Objects.equals(this.codecConfig, broadcastChannelCompat.codecConfig);
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public AudioCodecConfigMetadataCompat getCodecConfig() {
        return this.codecConfig;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.channelIndex), Boolean.valueOf(this.selectedByAssistant), this.codecConfig);
    }

    public boolean isSelectedByAssistant() {
        return this.selectedByAssistant;
    }

    public String toString() {
        return "BroadcastChannelCompat{channelIndex=" + this.channelIndex + ", selectedByAssistant=" + this.selectedByAssistant + ", codecConfig=" + this.codecConfig + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.channelIndex);
        parcel.writeInt(this.selectedByAssistant ? 1 : 0);
        parcel.writeParcelable(this.codecConfig, i);
    }

    public BroadcastChannelCompat(int i, boolean z, AudioCodecConfigMetadataCompat audioCodecConfigMetadataCompat) {
        this.channelIndex = i;
        this.selectedByAssistant = z;
        this.codecConfig = audioCodecConfigMetadataCompat;
    }
}
