package com.motorola.bluetooth.services.compat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioContentMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<AudioContentMetadataCompat> CREATOR = new Parcelable.Creator<AudioContentMetadataCompat>() { // from class: com.motorola.bluetooth.services.compat.AudioContentMetadataCompat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioContentMetadataCompat createFromParcel(Parcel parcel) {
            return new AudioContentMetadataCompat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioContentMetadataCompat[] newArray(int i) {
            return new AudioContentMetadataCompat[i];
        }
    };
    private final String language;
    private final String programInfo;
    private final byte[] rawLtv;

    public AudioContentMetadataCompat(Parcel parcel) {
        this.programInfo = parcel.readString();
        this.language = parcel.readString();
        this.rawLtv = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioContentMetadataCompat)) {
            return false;
        }
        AudioContentMetadataCompat audioContentMetadataCompat = (AudioContentMetadataCompat) obj;
        return Objects.equals(this.programInfo, audioContentMetadataCompat.programInfo) && Objects.equals(this.language, audioContentMetadataCompat.language) && Arrays.equals(this.rawLtv, audioContentMetadataCompat.rawLtv);
    }

    public String getLanguage() {
        return this.language;
    }

    public String getProgramInfo() {
        return this.programInfo;
    }

    public byte[] getRawLtv() {
        return this.rawLtv;
    }

    public int hashCode() {
        return Objects.hash(this.programInfo, this.language, Integer.valueOf(Arrays.hashCode(this.rawLtv)));
    }

    public String toString() {
        return "AudioContentMetadataCompat{programInfo=" + this.programInfo + ", language=" + this.language + ", rawLtv=" + Arrays.toString(this.rawLtv) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.programInfo);
        parcel.writeString(this.language);
        parcel.writeByteArray(this.rawLtv);
    }

    public AudioContentMetadataCompat(String str, String str2, byte[] bArr) {
        this.programInfo = str;
        this.language = str2;
        this.rawLtv = bArr;
    }
}
