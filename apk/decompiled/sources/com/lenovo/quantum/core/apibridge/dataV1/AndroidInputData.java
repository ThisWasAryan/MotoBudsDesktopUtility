package com.lenovo.quantum.core.apibridge.dataV1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000bH\u0014J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÂ\u0003J?\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u001aHÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidInputData;", "Lcom/lenovo/quantum/core/apibridge/dataV1/LargeParcelableBase;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputDataInterface;", "command", "", "sessionId", "jobId", "", "data", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "parcel", "Landroid/os/Parcel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;Landroid/os/Parcel;)V", "getCommand", "()Ljava/lang/String;", "getSessionId", "getJobId", "()J", "getData", "()Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidDataContainer;", "lastDeserializedInputData", "serialize", "", "dest", "flags", "", "serializeNullPayload", "deserialize", "src", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AndroidInputData extends LargeParcelableBase implements InputDataInterface {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long NEW_JOB_ID = -1;

    @NotNull
    private final String command;

    @Nullable
    private final AndroidDataContainer data;
    private final long jobId;

    @Nullable
    private AndroidInputData lastDeserializedInputData;

    @Nullable
    private final Parcel parcel;

    @NotNull
    private final String sessionId;

    public /* synthetic */ AndroidInputData(String str, String str2, long j, AndroidDataContainer androidDataContainer, Parcel parcel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? -1L : j, (i & 8) != 0 ? null : androidDataContainer, (i & 16) != 0 ? null : parcel);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final Parcel getParcel() {
        return this.parcel;
    }

    public static /* synthetic */ AndroidInputData copy$default(AndroidInputData androidInputData, String str, String str2, long j, AndroidDataContainer androidDataContainer, Parcel parcel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = androidInputData.command;
        }
        if ((i & 2) != 0) {
            str2 = androidInputData.sessionId;
        }
        if ((i & 4) != 0) {
            j = androidInputData.jobId;
        }
        if ((i & 8) != 0) {
            androidDataContainer = androidInputData.data;
        }
        if ((i & 16) != 0) {
            parcel = androidInputData.parcel;
        }
        long j2 = j;
        return androidInputData.copy(str, str2, j2, androidDataContainer, parcel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommand() {
        return this.command;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getJobId() {
        return this.jobId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AndroidDataContainer getData() {
        return this.data;
    }

    @NotNull
    public final AndroidInputData copy(@NotNull String command, @NotNull String sessionId, long jobId, @Nullable AndroidDataContainer data, @Nullable Parcel parcel) {
        command.getClass();
        sessionId.getClass();
        return new AndroidInputData(command, sessionId, jobId, data, parcel);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void deserialize(@NotNull Parcel src) {
        src.getClass();
        String string = src.readString();
        if (string == null) {
            string = "";
        }
        String string2 = src.readString();
        this.lastDeserializedInputData = new AndroidInputData(string, string2 != null ? string2 : "", src.readLong(), (AndroidDataContainer) src.readParcelable(AndroidDataContainer.class.getClassLoader(), AndroidDataContainer.class), null, 16, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidInputData)) {
            return false;
        }
        AndroidInputData androidInputData = (AndroidInputData) other;
        return Intrinsics.a(this.command, androidInputData.command) && Intrinsics.a(this.sessionId, androidInputData.sessionId) && this.jobId == androidInputData.jobId && Intrinsics.a(this.data, androidInputData.data) && Intrinsics.a(this.parcel, androidInputData.parcel);
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @NotNull
    public String getCommand() {
        return this.command;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    public long getJobId() {
        return this.jobId;
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @NotNull
    public String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iB = l.b(l.e(this.sessionId, this.command.hashCode() * 31, 31), 31, this.jobId);
        AndroidDataContainer androidDataContainer = this.data;
        int iHashCode = (iB + (androidDataContainer == null ? 0 : androidDataContainer.hashCode())) * 31;
        Parcel parcel = this.parcel;
        return iHashCode + (parcel != null ? parcel.hashCode() : 0);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void serialize(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(getCommand());
        dest.writeString(getSessionId());
        dest.writeLong(getJobId());
        dest.writeParcelable(getData(), flags);
    }

    @Override // com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase
    public void serializeNullPayload(@NotNull Parcel dest) {
        dest.getClass();
        dest.writeString("");
        dest.writeString("");
        dest.writeLong(-1L);
        dest.writeParcelable(null, 0);
    }

    @NotNull
    public String toString() {
        String str = this.command;
        String str2 = this.sessionId;
        long j = this.jobId;
        AndroidDataContainer androidDataContainer = this.data;
        Parcel parcel = this.parcel;
        StringBuilder sbT = l.t("AndroidInputData(command=", str, ", sessionId=", str2, ", jobId=");
        sbT.append(j);
        sbT.append(", data=");
        sbT.append(androidDataContainer);
        sbT.append(", parcel=");
        sbT.append(parcel);
        sbT.append(")");
        return sbT.toString();
    }

    /* JADX INFO: renamed from: com.lenovo.quantum.core.apibridge.dataV1.AndroidInputData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidInputData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidInputData;", "<init>", "()V", "NEW_JOB_ID", "", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lenovo/quantum/core/apibridge/dataV1/AndroidInputData;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<AndroidInputData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidInputData createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            AndroidInputData androidInputData = new AndroidInputData("", null, 0L, null, parcel, 14, null).lastDeserializedInputData;
            androidInputData.getClass();
            return androidInputData;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AndroidInputData[] newArray(int size) {
            return new AndroidInputData[size];
        }
    }

    @Override // com.lenovo.quantum.sdk.apibridge.dataV1.InputDataInterface
    @Nullable
    public AndroidDataContainer getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidInputData(@NotNull String str, @NotNull String str2, long j, @Nullable AndroidDataContainer androidDataContainer, @Nullable Parcel parcel) {
        super(parcel);
        str.getClass();
        str2.getClass();
        this.command = str;
        this.sessionId = str2;
        this.jobId = j;
        this.data = androidDataContainer;
        this.parcel = parcel;
    }
}
