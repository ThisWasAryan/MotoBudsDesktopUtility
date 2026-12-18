package com.lenovo.quantum.core.apibridge.dataV1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.DataContainerInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0016HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006#"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "Landroid/os/Parcelable;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/DataContainerInterface;", "text", "", "binary", "", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidBlobData;", "uri", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getText", "()Ljava/lang/String;", "getBinary", "()Ljava/util/List;", "getUri", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AndroidDataContainer implements Parcelable, DataContainerInterface {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final List<AndroidBlobData> binary;

    @Nullable
    private final String text;

    @Nullable
    private final List<String> uri;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidDataContainer(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.createTypedArrayList(AndroidBlobData.INSTANCE), parcel.createStringArrayList());
        parcel.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndroidDataContainer copy$default(AndroidDataContainer androidDataContainer, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = androidDataContainer.text;
        }
        if ((i & 2) != 0) {
            list = androidDataContainer.binary;
        }
        if ((i & 4) != 0) {
            list2 = androidDataContainer.uri;
        }
        return androidDataContainer.copy(str, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final List<AndroidBlobData> component2() {
        return this.binary;
    }

    @Nullable
    public final List<String> component3() {
        return this.uri;
    }

    @NotNull
    public final AndroidDataContainer copy(@Nullable String text, @Nullable List<AndroidBlobData> binary, @Nullable List<String> uri) {
        return new AndroidDataContainer(text, binary, uri);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidDataContainer)) {
            return false;
        }
        AndroidDataContainer androidDataContainer = (AndroidDataContainer) other;
        return Intrinsics.a(this.text, androidDataContainer.text) && Intrinsics.a(this.binary, androidDataContainer.binary) && Intrinsics.a(this.uri, androidDataContainer.uri);
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.DataContainerInterface
    @Nullable
    public List<AndroidBlobData> getBinary() {
        return this.binary;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.DataContainerInterface
    @Nullable
    public String getText() {
        return this.text;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.DataContainerInterface
    @Nullable
    public List<String> getUri() {
        return this.uri;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AndroidBlobData> list = this.binary;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.uri;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AndroidDataContainer(text=" + this.text + ", binary=" + this.binary + ", uri=" + this.uri + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(getText());
        parcel.writeTypedList(getBinary());
        parcel.writeStringList(getUri());
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.core.apibridge.dataV1.AndroidDataContainer$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<AndroidDataContainer> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidDataContainer createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            return new AndroidDataContainer(parcel);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidDataContainer[] newArray(int size) {
            return new AndroidDataContainer[size];
        }
    }

    public AndroidDataContainer(@Nullable String str, @Nullable List<AndroidBlobData> list, @Nullable List<String> list2) {
        this.text = str;
        this.binary = list;
        this.uri = list2;
    }

    public /* synthetic */ AndroidDataContainer(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2);
    }

    public AndroidDataContainer() {
        this(null, null, null, 7, null);
    }
}
