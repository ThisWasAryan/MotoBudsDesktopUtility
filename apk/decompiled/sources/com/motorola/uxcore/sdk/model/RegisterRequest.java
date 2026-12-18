package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/motorola/uxcore/sdk/model/RegisterRequest;", "", "clientType", "", "capability", "", "(Ljava/lang/String;Ljava/util/List;)V", "getCapability", "()Ljava/util/List;", "getClientType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class RegisterRequest {

    @NotNull
    private final List<String> capability;

    @NotNull
    private final String clientType;

    public RegisterRequest(@NotNull String str, @NotNull List<String> list) {
        str.getClass();
        list.getClass();
        this.clientType = str;
        this.capability = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerRequest.clientType;
        }
        if ((i & 2) != 0) {
            list = registerRequest.capability;
        }
        return registerRequest.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientType() {
        return this.clientType;
    }

    @NotNull
    public final List<String> component2() {
        return this.capability;
    }

    @NotNull
    public final RegisterRequest copy(@NotNull String clientType, @NotNull List<String> capability) {
        clientType.getClass();
        capability.getClass();
        return new RegisterRequest(clientType, capability);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) other;
        return Intrinsics.a(this.clientType, registerRequest.clientType) && Intrinsics.a(this.capability, registerRequest.capability);
    }

    @NotNull
    public final List<String> getCapability() {
        return this.capability;
    }

    @NotNull
    public final String getClientType() {
        return this.clientType;
    }

    public int hashCode() {
        return this.capability.hashCode() + (this.clientType.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "RegisterRequest(clientType=" + this.clientType + ", capability=" + this.capability + ')';
    }
}
