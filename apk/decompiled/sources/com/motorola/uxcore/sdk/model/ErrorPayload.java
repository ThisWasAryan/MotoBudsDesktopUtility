package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.MotoAISDKUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/motorola/uxcore/sdk/model/ErrorPayload;", "", "errorMessage", "Lcom/motorola/uxcore/sdk/model/MotoAIErrorMessage;", "errorCode", "Lcom/motorola/uxcore/sdk/MotoAISDKUtil$ErrorCode;", "(Lcom/motorola/uxcore/sdk/model/MotoAIErrorMessage;Lcom/motorola/uxcore/sdk/MotoAISDKUtil$ErrorCode;)V", "getErrorCode", "()Lcom/motorola/uxcore/sdk/MotoAISDKUtil$ErrorCode;", "getErrorMessage", "()Lcom/motorola/uxcore/sdk/model/MotoAIErrorMessage;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ErrorPayload {

    @Nullable
    private final MotoAISDKUtil.ErrorCode errorCode;

    @NotNull
    private final MotoAIErrorMessage errorMessage;

    public ErrorPayload(@NotNull MotoAIErrorMessage motoAIErrorMessage, @Nullable MotoAISDKUtil.ErrorCode errorCode) {
        motoAIErrorMessage.getClass();
        this.errorMessage = motoAIErrorMessage;
        this.errorCode = errorCode;
    }

    public static /* synthetic */ ErrorPayload copy$default(ErrorPayload errorPayload, MotoAIErrorMessage motoAIErrorMessage, MotoAISDKUtil.ErrorCode errorCode, int i, Object obj) {
        if ((i & 1) != 0) {
            motoAIErrorMessage = errorPayload.errorMessage;
        }
        if ((i & 2) != 0) {
            errorCode = errorPayload.errorCode;
        }
        return errorPayload.copy(motoAIErrorMessage, errorCode);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MotoAIErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MotoAISDKUtil.ErrorCode getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final ErrorPayload copy(@NotNull MotoAIErrorMessage errorMessage, @Nullable MotoAISDKUtil.ErrorCode errorCode) {
        errorMessage.getClass();
        return new ErrorPayload(errorMessage, errorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorPayload)) {
            return false;
        }
        ErrorPayload errorPayload = (ErrorPayload) other;
        return this.errorMessage == errorPayload.errorMessage && this.errorCode == errorPayload.errorCode;
    }

    @Nullable
    public final MotoAISDKUtil.ErrorCode getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final MotoAIErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iHashCode = this.errorMessage.hashCode() * 31;
        MotoAISDKUtil.ErrorCode errorCode = this.errorCode;
        return iHashCode + (errorCode == null ? 0 : errorCode.hashCode());
    }

    @NotNull
    public String toString() {
        return "ErrorPayload(errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ')';
    }

    public /* synthetic */ ErrorPayload(MotoAIErrorMessage motoAIErrorMessage, MotoAISDKUtil.ErrorCode errorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(motoAIErrorMessage, (i & 2) != 0 ? null : errorCode);
    }
}
