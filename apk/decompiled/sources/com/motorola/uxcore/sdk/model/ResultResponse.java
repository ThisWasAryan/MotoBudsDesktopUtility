package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006!"}, d2 = {"Lcom/motorola/uxcore/sdk/model/ResultResponse;", "", "sessionId", "", "jobId", "", "resultType", "result", "resultStatus", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJobId", "()J", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", "getResultStatus", "setResultStatus", "getResultType", "setResultType", "getSessionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ResultResponse {
    private final long jobId;

    @NotNull
    private String result;

    @NotNull
    private String resultStatus;

    @NotNull
    private String resultType;

    @NotNull
    private final String sessionId;

    public ResultResponse(@NotNull String str, long j, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.sessionId = str;
        this.jobId = j;
        this.resultType = str2;
        this.result = str3;
        this.resultStatus = str4;
    }

    public static /* synthetic */ ResultResponse copy$default(ResultResponse resultResponse, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resultResponse.sessionId;
        }
        if ((i & 2) != 0) {
            j = resultResponse.jobId;
        }
        if ((i & 4) != 0) {
            str2 = resultResponse.resultType;
        }
        if ((i & 8) != 0) {
            str3 = resultResponse.result;
        }
        if ((i & 16) != 0) {
            str4 = resultResponse.resultStatus;
        }
        String str5 = str4;
        String str6 = str2;
        return resultResponse.copy(str, j, str6, str3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getJobId() {
        return this.jobId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultType() {
        return this.resultType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResultStatus() {
        return this.resultStatus;
    }

    @NotNull
    public final ResultResponse copy(@NotNull String sessionId, long jobId, @NotNull String resultType, @NotNull String result, @NotNull String resultStatus) {
        sessionId.getClass();
        resultType.getClass();
        result.getClass();
        resultStatus.getClass();
        return new ResultResponse(sessionId, jobId, resultType, result, resultStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultResponse)) {
            return false;
        }
        ResultResponse resultResponse = (ResultResponse) other;
        return Intrinsics.a(this.sessionId, resultResponse.sessionId) && this.jobId == resultResponse.jobId && Intrinsics.a(this.resultType, resultResponse.resultType) && Intrinsics.a(this.result, resultResponse.result) && Intrinsics.a(this.resultStatus, resultResponse.resultStatus);
    }

    public final long getJobId() {
        return this.jobId;
    }

    @NotNull
    public final String getResult() {
        return this.result;
    }

    @NotNull
    public final String getResultStatus() {
        return this.resultStatus;
    }

    @NotNull
    public final String getResultType() {
        return this.resultType;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.resultStatus.hashCode() + l.e(this.result, l.e(this.resultType, l.b(this.sessionId.hashCode() * 31, 31, this.jobId), 31), 31);
    }

    public final void setResult(@NotNull String str) {
        str.getClass();
        this.result = str;
    }

    public final void setResultStatus(@NotNull String str) {
        str.getClass();
        this.resultStatus = str;
    }

    public final void setResultType(@NotNull String str) {
        str.getClass();
        this.resultType = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ResultResponse(sessionId=");
        sb.append(this.sessionId);
        sb.append(", jobId=");
        sb.append(this.jobId);
        sb.append(", resultType=");
        sb.append(this.resultType);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", resultStatus=");
        return l.o(sb, this.resultStatus, ')');
    }
}
