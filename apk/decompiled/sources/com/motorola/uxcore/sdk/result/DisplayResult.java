package com.motorola.uxcore.sdk.result;

import android.net.Uri;
import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/motorola/uxcore/sdk/result/DisplayResult;", "Lcom/motorola/uxcore/sdk/result/Result;", JsonConstants.KEY_DISPLAY, "", "mediaUri", "Landroid/net/Uri;", "(Ljava/lang/String;Landroid/net/Uri;)V", "getDisplay", "()Ljava/lang/String;", "getMediaUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class DisplayResult extends Result {

    @NotNull
    private final String display;

    @Nullable
    private final Uri mediaUri;

    public DisplayResult(@NotNull String str, @Nullable Uri uri) {
        str.getClass();
        this.display = str;
        this.mediaUri = uri;
    }

    public static /* synthetic */ DisplayResult copy$default(DisplayResult displayResult, String str, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayResult.display;
        }
        if ((i & 2) != 0) {
            uri = displayResult.mediaUri;
        }
        return displayResult.copy(str, uri);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Uri getMediaUri() {
        return this.mediaUri;
    }

    @NotNull
    public final DisplayResult copy(@NotNull String display, @Nullable Uri mediaUri) {
        display.getClass();
        return new DisplayResult(display, mediaUri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayResult)) {
            return false;
        }
        DisplayResult displayResult = (DisplayResult) other;
        return Intrinsics.a(this.display, displayResult.display) && Intrinsics.a(this.mediaUri, displayResult.mediaUri);
    }

    @NotNull
    public final String getDisplay() {
        return this.display;
    }

    @Nullable
    public final Uri getMediaUri() {
        return this.mediaUri;
    }

    public int hashCode() {
        int iHashCode = this.display.hashCode() * 31;
        Uri uri = this.mediaUri;
        return iHashCode + (uri == null ? 0 : uri.hashCode());
    }

    @NotNull
    public String toString() {
        return "DisplayResult(display=" + this.display + ", mediaUri=" + this.mediaUri + ')';
    }

    public /* synthetic */ DisplayResult(String str, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : uri);
    }
}
