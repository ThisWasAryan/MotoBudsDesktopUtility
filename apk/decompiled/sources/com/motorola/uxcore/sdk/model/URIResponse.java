package com.motorola.uxcore.sdk.model;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/motorola/uxcore/sdk/model/URIResponse;", "", "uriString", "", "uriType", "(Ljava/lang/String;Ljava/lang/String;)V", "getUriString", "()Ljava/lang/String;", "getUriType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final /* data */ class URIResponse {

    @NotNull
    private final String uriString;

    @NotNull
    private final String uriType;

    public URIResponse(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.uriString = str;
        this.uriType = str2;
    }

    public static /* synthetic */ URIResponse copy$default(URIResponse uRIResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uRIResponse.uriString;
        }
        if ((i & 2) != 0) {
            str2 = uRIResponse.uriType;
        }
        return uRIResponse.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUriString() {
        return this.uriString;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUriType() {
        return this.uriType;
    }

    @NotNull
    public final URIResponse copy(@NotNull String uriString, @NotNull String uriType) {
        uriString.getClass();
        uriType.getClass();
        return new URIResponse(uriString, uriType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof URIResponse)) {
            return false;
        }
        URIResponse uRIResponse = (URIResponse) other;
        return Intrinsics.a(this.uriString, uRIResponse.uriString) && Intrinsics.a(this.uriType, uRIResponse.uriType);
    }

    @NotNull
    public final String getUriString() {
        return this.uriString;
    }

    @NotNull
    public final String getUriType() {
        return this.uriType;
    }

    public int hashCode() {
        return this.uriType.hashCode() + (this.uriString.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("URIResponse(uriString=");
        sb.append(this.uriString);
        sb.append(", uriType=");
        return l.o(sb, this.uriType, ')');
    }
}
