package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/motorola/motobuds/features/AccentColorConfig;", "", "light", "", "dark", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLight", "()Ljava/lang/String;", "getDark", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class AccentColorConfig {
    public static final int $stable = 0;

    @SerializedName("dark")
    @NotNull
    private final String dark;

    @SerializedName("light")
    @NotNull
    private final String light;

    public AccentColorConfig(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.light = str;
        this.dark = str2;
    }

    public static /* synthetic */ AccentColorConfig copy$default(AccentColorConfig accentColorConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accentColorConfig.light;
        }
        if ((i & 2) != 0) {
            str2 = accentColorConfig.dark;
        }
        return accentColorConfig.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLight() {
        return this.light;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDark() {
        return this.dark;
    }

    @NotNull
    public final AccentColorConfig copy(@NotNull String light, @NotNull String dark) {
        light.getClass();
        dark.getClass();
        return new AccentColorConfig(light, dark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccentColorConfig)) {
            return false;
        }
        AccentColorConfig accentColorConfig = (AccentColorConfig) other;
        return Intrinsics.a(this.light, accentColorConfig.light) && Intrinsics.a(this.dark, accentColorConfig.dark);
    }

    @NotNull
    public final String getDark() {
        return this.dark;
    }

    @NotNull
    public final String getLight() {
        return this.light;
    }

    public int hashCode() {
        return this.dark.hashCode() + (this.light.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return e3.m("AccentColorConfig(light=", this.light, ", dark=", this.dark, ")");
    }
}
