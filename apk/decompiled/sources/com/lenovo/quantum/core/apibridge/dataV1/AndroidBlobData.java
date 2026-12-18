package com.lenovo.quantum.core.apibridge.dataV1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.BlobDataInterface;
import defpackage.e3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0080\b\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidBlobData;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/BlobDataInterface;", "Landroid/os/Parcelable;", "mime", "", "data", "", "<init>", "(Ljava/lang/String;[B)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getMime", "()Ljava/lang/String;", "getData", "()[B", "equals", "", "other", "", "hashCode", "", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "copy", "toString", "CREATOR", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AndroidBlobData implements BlobDataInterface, Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final byte[] data;

    @NotNull
    private final String mime;

    /* JADX WARN: Illegal instructions before constructor call */
    public AndroidBlobData(@NotNull Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        string = string == null ? "" : string;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        this(string, bArrCreateByteArray == null ? new byte[0] : bArrCreateByteArray);
    }

    public static /* synthetic */ AndroidBlobData copy$default(AndroidBlobData androidBlobData, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = androidBlobData.mime;
        }
        if ((i & 2) != 0) {
            bArr = androidBlobData.data;
        }
        return androidBlobData.copy(str, bArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    public final AndroidBlobData copy(@NotNull String mime, @NotNull byte[] data) {
        mime.getClass();
        data.getClass();
        return new AndroidBlobData(mime, data);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        other.getClass();
        AndroidBlobData androidBlobData = (AndroidBlobData) other;
        if (Intrinsics.a(getMime(), androidBlobData.getMime())) {
            return Arrays.equals(getData(), androidBlobData.getData());
        }
        return false;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.BlobDataInterface
    @NotNull
    public byte[] getData() {
        return this.data;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.BlobDataInterface
    @NotNull
    public String getMime() {
        return this.mime;
    }

    public int hashCode() {
        return Arrays.hashCode(getData()) + (getMime().hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return e3.m("AndroidBlobData(mime=", this.mime, ", data=", Arrays.toString(this.data), ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(getMime());
        parcel.writeByteArray(getData());
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.core.apibridge.dataV1.AndroidBlobData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidBlobData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidBlobData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidBlobData;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<AndroidBlobData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidBlobData createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            return new AndroidBlobData(parcel);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidBlobData[] newArray(int size) {
            return new AndroidBlobData[size];
        }
    }

    public AndroidBlobData(@NotNull String str, @NotNull byte[] bArr) {
        str.getClass();
        bArr.getClass();
        this.mime = str;
        this.data = bArr;
    }
}
