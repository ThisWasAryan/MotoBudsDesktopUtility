package com.lenovo.quantum.core.apibridge.dataV1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\nH\u0014J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\nH\u0014J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÂ\u0003J5\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0017HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidOutputData;", "Lcom/lenovo/quantum/core/apibridge/dataV1/LargeParcelableBase;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/OutputDataInterface;", "jobId", "", "status", "", "data", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "parcel", "Landroid/os/Parcel;", "<init>", "(JLjava/lang/String;Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;Landroid/os/Parcel;)V", "getJobId", "()J", "getStatus", "()Ljava/lang/String;", "getData", "()Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "lastDeserializedOutputData", "serialize", "", "flags", "", "serializeNullPayload", "dest", "deserialize", "src", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AndroidOutputData extends LargeParcelableBase implements OutputDataInterface {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final AndroidDataContainer data;
    private final long jobId;

    @Nullable
    private AndroidOutputData lastDeserializedOutputData;

    @Nullable
    private final Parcel parcel;

    @NotNull
    private final String status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidOutputData(long j, @NotNull String str, @Nullable AndroidDataContainer androidDataContainer, @Nullable Parcel parcel) {
        super(parcel);
        str.getClass();
        this.jobId = j;
        this.status = str;
        this.data = androidDataContainer;
        this.parcel = parcel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Parcel getParcel() {
        return this.parcel;
    }

    public static /* synthetic */ AndroidOutputData copy$default(AndroidOutputData androidOutputData, long j, String str, AndroidDataContainer androidDataContainer, Parcel parcel, int i, Object obj) {
        if ((i & 1) != 0) {
            j = androidOutputData.jobId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = androidOutputData.status;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            androidDataContainer = androidOutputData.data;
        }
        AndroidDataContainer androidDataContainer2 = androidDataContainer;
        if ((i & 8) != 0) {
            parcel = androidOutputData.parcel;
        }
        return androidOutputData.copy(j2, str2, androidDataContainer2, parcel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getJobId() {
        return this.jobId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AndroidDataContainer getData() {
        return this.data;
    }

    @NotNull
    public final AndroidOutputData copy(long jobId, @NotNull String status, @Nullable AndroidDataContainer data, @Nullable Parcel parcel) {
        status.getClass();
        return new AndroidOutputData(jobId, status, data, parcel);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void deserialize(@NotNull Parcel src) {
        src.getClass();
        long j = src.readLong();
        String string = src.readString();
        if (string == null) {
            string = "";
        }
        this.lastDeserializedOutputData = new AndroidOutputData(j, string, (AndroidDataContainer) src.readParcelable(AndroidDataContainer.class.getClassLoader(), AndroidDataContainer.class), null, 8, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidOutputData)) {
            return false;
        }
        AndroidOutputData androidOutputData = (AndroidOutputData) other;
        return this.jobId == androidOutputData.jobId && Intrinsics.a(this.status, androidOutputData.status) && Intrinsics.a(this.data, androidOutputData.data) && Intrinsics.a(this.parcel, androidOutputData.parcel);
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    public long getJobId() {
        return this.jobId;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    @NotNull
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iE = l.e(this.status, Long.hashCode(this.jobId) * 31, 31);
        AndroidDataContainer androidDataContainer = this.data;
        int iHashCode = (iE + (androidDataContainer == null ? 0 : androidDataContainer.hashCode())) * 31;
        Parcel parcel = this.parcel;
        return iHashCode + (parcel != null ? parcel.hashCode() : 0);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void serialize(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeLong(getJobId());
        parcel.writeString(getStatus());
        parcel.writeParcelable(getData(), flags);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void serializeNullPayload(@NotNull Parcel dest) {
        dest.getClass();
        dest.writeLong(-1L);
        dest.writeString("");
        dest.writeParcelable(null, 0);
    }

    @NotNull
    public String toString() {
        return "AndroidOutputData(jobId=" + this.jobId + ", status=" + this.status + ", data=" + this.data + ", parcel=" + this.parcel + ")";
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.core.apibridge.dataV1.AndroidOutputData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidOutputData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidOutputData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidOutputData;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<AndroidOutputData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidOutputData createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            AndroidOutputData androidOutputData = new AndroidOutputData(-1L, "", null, parcel, 4, null).lastDeserializedOutputData;
            androidOutputData.getClass();
            return androidOutputData;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidOutputData[] newArray(int size) {
            return new AndroidOutputData[size];
        }
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.OutputDataInterface
    @Nullable
    public AndroidDataContainer getData() {
        return this.data;
    }

    public /* synthetic */ AndroidOutputData(long j, String str, AndroidDataContainer androidDataContainer, Parcel parcel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : androidDataContainer, (i & 8) != 0 ? null : parcel);
    }
}
