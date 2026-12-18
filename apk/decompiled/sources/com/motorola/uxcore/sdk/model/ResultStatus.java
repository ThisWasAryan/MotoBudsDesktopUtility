package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/motorola/uxcore/sdk/model/ResultStatus;", "", "requestId", "Lkotlin/Pair;", "", "", "sessionID", "promptEvent", "(Lkotlin/Pair;Ljava/lang/String;Ljava/lang/String;)V", "getPromptEvent", "()Ljava/lang/String;", "setPromptEvent", "(Ljava/lang/String;)V", "getRequestId", "()Lkotlin/Pair;", "getSessionID", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ResultStatus {

    @Nullable
    private String promptEvent;

    @NotNull
    private final Pair<Long, String> requestId;

    @NotNull
    private final String sessionID;

    public ResultStatus(@NotNull Pair<Long, String> pair, @NotNull String str, @Nullable String str2) {
        pair.getClass();
        str.getClass();
        this.requestId = pair;
        this.sessionID = str;
        this.promptEvent = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResultStatus copy$default(ResultStatus resultStatus, Pair pair, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            pair = resultStatus.requestId;
        }
        if ((i & 2) != 0) {
            str = resultStatus.sessionID;
        }
        if ((i & 4) != 0) {
            str2 = resultStatus.promptEvent;
        }
        return resultStatus.copy(pair, str, str2);
    }

    @NotNull
    public final Pair<Long, String> component1() {
        return this.requestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionID() {
        return this.sessionID;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPromptEvent() {
        return this.promptEvent;
    }

    @NotNull
    public final ResultStatus copy(@NotNull Pair<Long, String> requestId, @NotNull String sessionID, @Nullable String promptEvent) {
        requestId.getClass();
        sessionID.getClass();
        return new ResultStatus(requestId, sessionID, promptEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultStatus)) {
            return false;
        }
        ResultStatus resultStatus = (ResultStatus) other;
        return Intrinsics.a(this.requestId, resultStatus.requestId) && Intrinsics.a(this.sessionID, resultStatus.sessionID) && Intrinsics.a(this.promptEvent, resultStatus.promptEvent);
    }

    @Nullable
    public final String getPromptEvent() {
        return this.promptEvent;
    }

    @NotNull
    public final Pair<Long, String> getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getSessionID() {
        return this.sessionID;
    }

    public int hashCode() {
        int iE = l.e(this.sessionID, this.requestId.hashCode() * 31, 31);
        String str = this.promptEvent;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final void setPromptEvent(@Nullable String str) {
        this.promptEvent = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ResultStatus(requestId=");
        sb.append(this.requestId);
        sb.append(", sessionID=");
        sb.append(this.sessionID);
        sb.append(", promptEvent=");
        return l.o(sb, this.promptEvent, ')');
    }
}
