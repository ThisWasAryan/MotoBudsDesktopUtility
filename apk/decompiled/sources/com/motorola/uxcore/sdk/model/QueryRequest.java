package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.google.gson.annotations.SerializedName;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/motorola/uxcore/sdk/model/QueryRequest;", "", "clientType", "", "capability", "", "sessionId", "userQuery", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCapability", "()Ljava/util/List;", "getClientType", "()Ljava/lang/String;", "getSessionId", "setSessionId", "(Ljava/lang/String;)V", "getUserQuery", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class QueryRequest {

    @SerializedName("capability")
    @Nullable
    private final List<String> capability;

    @SerializedName("clientType")
    @Nullable
    private final String clientType;

    @SerializedName("sessionId")
    @Nullable
    private String sessionId;

    @SerializedName("userQuery")
    @NotNull
    private final String userQuery;

    public /* synthetic */ QueryRequest(String str, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryRequest copy$default(QueryRequest queryRequest, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queryRequest.clientType;
        }
        if ((i & 2) != 0) {
            list = queryRequest.capability;
        }
        if ((i & 4) != 0) {
            str2 = queryRequest.sessionId;
        }
        if ((i & 8) != 0) {
            str3 = queryRequest.userQuery;
        }
        return queryRequest.copy(str, list, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientType() {
        return this.clientType;
    }

    @Nullable
    public final List<String> component2() {
        return this.capability;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserQuery() {
        return this.userQuery;
    }

    @NotNull
    public final QueryRequest copy(@Nullable String clientType, @Nullable List<String> capability, @Nullable String sessionId, @NotNull String userQuery) {
        userQuery.getClass();
        return new QueryRequest(clientType, capability, sessionId, userQuery);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryRequest)) {
            return false;
        }
        QueryRequest queryRequest = (QueryRequest) other;
        return Intrinsics.a(this.clientType, queryRequest.clientType) && Intrinsics.a(this.capability, queryRequest.capability) && Intrinsics.a(this.sessionId, queryRequest.sessionId) && Intrinsics.a(this.userQuery, queryRequest.userQuery);
    }

    @Nullable
    public final List<String> getCapability() {
        return this.capability;
    }

    @Nullable
    public final String getClientType() {
        return this.clientType;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getUserQuery() {
        return this.userQuery;
    }

    public int hashCode() {
        String str = this.clientType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.capability;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.sessionId;
        return this.userQuery.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setSessionId(@Nullable String str) {
        this.sessionId = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("QueryRequest(clientType=");
        sb.append(this.clientType);
        sb.append(", capability=");
        sb.append(this.capability);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", userQuery=");
        return l.o(sb, this.userQuery, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QueryRequest(@Nullable String str, @NotNull String str2) {
        this(str, null, null, str2, 6, null);
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QueryRequest(@Nullable String str, @Nullable List<String> list, @NotNull String str2) {
        this(str, list, null, str2, 4, null);
        str2.getClass();
    }

    @JvmOverloads
    public QueryRequest(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @NotNull String str3) {
        str3.getClass();
        this.clientType = str;
        this.capability = list;
        this.sessionId = str2;
        this.userQuery = str3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public QueryRequest(@NotNull String str) {
        this(null, null, null, str, 7, null);
        str.getClass();
    }
}
