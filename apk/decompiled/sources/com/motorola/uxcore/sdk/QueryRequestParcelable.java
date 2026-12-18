package com.motorola.uxcore.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BE\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0019H\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/motorola/uxcore/sdk/QueryRequestParcelable;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "clientType", "", "capability", "", "requestId", "", "sessionId", "clientPkg", "queryRequest", "(Ljava/lang/String;Ljava/util/List;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCapability", "()Ljava/util/List;", "getClientPkg", "()Ljava/lang/String;", "getClientType", "getQueryRequest", "getRequestId", "()J", "getSessionId", "describeContents", "", "writeToParcel", "", "flags", "CREATOR", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class QueryRequestParcelable implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private final List<String> capability;

    @Nullable
    private final String clientPkg;

    @Nullable
    private final String clientType;

    @Nullable
    private final String queryRequest;
    private final long requestId;

    @Nullable
    private final String sessionId;

    /* JADX INFO: renamed from: com.motorola.uxcore.sdk.QueryRequestParcelable$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/motorola/uxcore/sdk/QueryRequestParcelable$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/motorola/uxcore/sdk/QueryRequestParcelable;", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion implements Parcelable.Creator<QueryRequestParcelable> {
        @Override // android.os.Parcelable.Creator
        public final QueryRequestParcelable createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new QueryRequestParcelable(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final QueryRequestParcelable[] newArray(int i) {
            return new QueryRequestParcelable[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueryRequestParcelable(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.createStringArrayList(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
        parcel.getClass();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final List<String> getCapability() {
        return this.capability;
    }

    @Nullable
    public final String getClientPkg() {
        return this.clientPkg;
    }

    @Nullable
    public final String getClientType() {
        return this.clientType;
    }

    @Nullable
    public final String getQueryRequest() {
        return this.queryRequest;
    }

    public final long getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(this.clientType);
        parcel.writeStringList(this.capability);
        parcel.writeLong(this.requestId);
        parcel.writeString(this.clientPkg);
        parcel.writeString(this.sessionId);
        parcel.writeString(this.queryRequest);
    }

    public QueryRequestParcelable(@Nullable String str, @Nullable List<String> list, long j, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.clientType = str;
        this.capability = list;
        this.requestId = j;
        this.sessionId = str2;
        this.clientPkg = str3;
        this.queryRequest = str4;
    }
}
