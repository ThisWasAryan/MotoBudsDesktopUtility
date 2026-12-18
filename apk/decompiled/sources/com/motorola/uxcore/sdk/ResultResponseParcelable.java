package com.motorola.uxcore.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0015\u001a\u00020\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0017H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/motorola/uxcore/sdk/ResultResponseParcelable;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "sessionId", "", "jobId", "", "resultType", "result", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getJobId", "()J", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "getResultType", "setResultType", "getSessionId", "asString", "describeContents", "", "writeToParcel", "", "flags", "CREATOR", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ResultResponseParcelable implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final long jobId;

    @NotNull
    private String result;

    @NotNull
    private String resultType;

    @NotNull
    private final String sessionId;

    /* JADX INFO: renamed from: com.motorola.uxcore.sdk.ResultResponseParcelable$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/motorola/uxcore/sdk/ResultResponseParcelable$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/motorola/uxcore/sdk/ResultResponseParcelable;", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<ResultResponseParcelable> {
        @Override // android.os.Parcelable.Creator
        public final ResultResponseParcelable createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ResultResponseParcelable(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ResultResponseParcelable[] newArray(int i) {
            return new ResultResponseParcelable[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ResultResponseParcelable(@NotNull Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        String str = string == null ? "" : string;
        long j = parcel.readLong();
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this(str, j, str2, string3 == null ? "" : string3);
    }

    @NotNull
    public final String asString() {
        return "sessionId: " + this.sessionId + ", jobId: " + this.jobId + ", resultType: " + this.resultType + ", result: " + this.result;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getJobId() {
        return this.jobId;
    }

    @NotNull
    public final String getResult() {
        return this.result;
    }

    @NotNull
    public final String getResultType() {
        return this.resultType;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setResult(@NotNull String str) {
        str.getClass();
        this.result = str;
    }

    public final void setResultType(@NotNull String str) {
        str.getClass();
        this.resultType = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(this.sessionId);
        parcel.writeLong(this.jobId);
        parcel.writeString(this.resultType);
        parcel.writeString(this.result);
    }

    public ResultResponseParcelable(@NotNull String str, long j, @NotNull String str2, @NotNull String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.sessionId = str;
        this.jobId = j;
        this.resultType = str2;
        this.result = str3;
    }
}
