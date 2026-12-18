package com.motorola.bluetooth.services.compat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioCodecConfigMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<AudioCodecConfigMetadataCompat> CREATOR = new Parcelable.Creator<AudioCodecConfigMetadataCompat>() { // from class: com.motorola.bluetooth.services.compat.AudioCodecConfigMetadataCompat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioCodecConfigMetadataCompat createFromParcel(Parcel parcel) {
            return new AudioCodecConfigMetadataCompat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioCodecConfigMetadataCompat[] newArray(int i) {
            return new AudioCodecConfigMetadataCompat[i];
        }
    };
    private final long audioLocation;
    private final int frameDurationBits;
    private final int octetsPerFrame;
    private final byte[] rawLtv;
    private final int sampleRateBits;

    public AudioCodecConfigMetadataCompat(Parcel parcel) {
        this.audioLocation = parcel.readLong();
        this.sampleRateBits = parcel.readInt();
        this.frameDurationBits = parcel.readInt();
        this.octetsPerFrame = parcel.readInt();
        this.rawLtv = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioCodecConfigMetadataCompat)) {
            return false;
        }
        AudioCodecConfigMetadataCompat audioCodecConfigMetadataCompat = (AudioCodecConfigMetadataCompat) obj;
        return this.audioLocation == audioCodecConfigMetadataCompat.audioLocation && this.sampleRateBits == audioCodecConfigMetadataCompat.sampleRateBits && this.frameDurationBits == audioCodecConfigMetadataCompat.frameDurationBits && this.octetsPerFrame == audioCodecConfigMetadataCompat.octetsPerFrame && Arrays.equals(this.rawLtv, audioCodecConfigMetadataCompat.rawLtv);
    }

    public long getAudioLocation() {
        return this.audioLocation;
    }

    public int getFrameDurationBits() {
        return this.frameDurationBits;
    }

    public int getOctetsPerFrame() {
        return this.octetsPerFrame;
    }

    public byte[] getRawLtv() {
        return this.rawLtv;
    }

    public int getSampleRateBits() {
        return this.sampleRateBits;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.audioLocation), Integer.valueOf(this.sampleRateBits), Integer.valueOf(this.frameDurationBits), Integer.valueOf(this.octetsPerFrame), Integer.valueOf(Arrays.hashCode(this.rawLtv)));
    }

    public String toString() {
        return "AudioCodecConfigMetadataCompat{audioLocation=" + this.audioLocation + ", sampleRateBits=" + this.sampleRateBits + ", frameDurationBits=" + this.frameDurationBits + ", octetsPerFrame=" + this.octetsPerFrame + ", rawLtv=" + Arrays.toString(this.rawLtv) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.audioLocation);
        parcel.writeInt(this.sampleRateBits);
        parcel.writeInt(this.frameDurationBits);
        parcel.writeInt(this.octetsPerFrame);
        parcel.writeByteArray(this.rawLtv);
    }

    public AudioCodecConfigMetadataCompat(long j, int i, int i2, int i3, byte[] bArr) {
        this.audioLocation = j;
        this.sampleRateBits = i;
        this.frameDurationBits = i2;
        this.octetsPerFrame = i3;
        this.rawLtv = bArr;
    }
}
