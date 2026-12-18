package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\tHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006!"}, d2 = {"Lcom/motorola/motobuds/features/FirmwareConfig;", "", "assetPath", "", "isAssetAvailable", "", "firmwareNotesKeyName", "channelIds", "", "", "colourIds", "cachePath", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getAssetPath", "()Ljava/lang/String;", "()Z", "getFirmwareNotesKeyName", "getChannelIds", "()Ljava/util/List;", "getColourIds", "getCachePath", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class FirmwareConfig {
    public static final int $stable = 8;

    @SerializedName("assetPath")
    @NotNull
    private final String assetPath;

    @SerializedName("cachePath")
    @Nullable
    private final String cachePath;

    @SerializedName("channelIds")
    @Nullable
    private final List<Integer> channelIds;

    @SerializedName("colourIds")
    @Nullable
    private final List<Integer> colourIds;

    @SerializedName("firmwareNotesKeyName")
    @NotNull
    private final String firmwareNotesKeyName;

    @SerializedName("isAssetAvailable")
    private final boolean isAssetAvailable;

    public FirmwareConfig(@NotNull String str, boolean z, @NotNull String str2, @Nullable List<Integer> list, @Nullable List<Integer> list2, @Nullable String str3) {
        str.getClass();
        str2.getClass();
        this.assetPath = str;
        this.isAssetAvailable = z;
        this.firmwareNotesKeyName = str2;
        this.channelIds = list;
        this.colourIds = list2;
        this.cachePath = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FirmwareConfig copy$default(FirmwareConfig firmwareConfig, String str, boolean z, String str2, List list, List list2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = firmwareConfig.assetPath;
        }
        if ((i & 2) != 0) {
            z = firmwareConfig.isAssetAvailable;
        }
        if ((i & 4) != 0) {
            str2 = firmwareConfig.firmwareNotesKeyName;
        }
        if ((i & 8) != 0) {
            list = firmwareConfig.channelIds;
        }
        if ((i & 16) != 0) {
            list2 = firmwareConfig.colourIds;
        }
        if ((i & 32) != 0) {
            str3 = firmwareConfig.cachePath;
        }
        List list3 = list2;
        String str4 = str3;
        return firmwareConfig.copy(str, z, str2, list, list3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetPath() {
        return this.assetPath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAssetAvailable() {
        return this.isAssetAvailable;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirmwareNotesKeyName() {
        return this.firmwareNotesKeyName;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.channelIds;
    }

    @Nullable
    public final List<Integer> component5() {
        return this.colourIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCachePath() {
        return this.cachePath;
    }

    @NotNull
    public final FirmwareConfig copy(@NotNull String assetPath, boolean isAssetAvailable, @NotNull String firmwareNotesKeyName, @Nullable List<Integer> channelIds, @Nullable List<Integer> colourIds, @Nullable String cachePath) {
        assetPath.getClass();
        firmwareNotesKeyName.getClass();
        return new FirmwareConfig(assetPath, isAssetAvailable, firmwareNotesKeyName, channelIds, colourIds, cachePath);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwareConfig)) {
            return false;
        }
        FirmwareConfig firmwareConfig = (FirmwareConfig) other;
        return Intrinsics.a(this.assetPath, firmwareConfig.assetPath) && this.isAssetAvailable == firmwareConfig.isAssetAvailable && Intrinsics.a(this.firmwareNotesKeyName, firmwareConfig.firmwareNotesKeyName) && Intrinsics.a(this.channelIds, firmwareConfig.channelIds) && Intrinsics.a(this.colourIds, firmwareConfig.colourIds) && Intrinsics.a(this.cachePath, firmwareConfig.cachePath);
    }

    @NotNull
    public final String getAssetPath() {
        return this.assetPath;
    }

    @Nullable
    public final String getCachePath() {
        return this.cachePath;
    }

    @Nullable
    public final List<Integer> getChannelIds() {
        return this.channelIds;
    }

    @Nullable
    public final List<Integer> getColourIds() {
        return this.colourIds;
    }

    @NotNull
    public final String getFirmwareNotesKeyName() {
        return this.firmwareNotesKeyName;
    }

    public int hashCode() {
        int iE = l.e(this.firmwareNotesKeyName, l.c(this.assetPath.hashCode() * 31, 31, this.isAssetAvailable), 31);
        List<Integer> list = this.channelIds;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.colourIds;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.cachePath;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isAssetAvailable() {
        return this.isAssetAvailable;
    }

    @NotNull
    public String toString() {
        return "FirmwareConfig(assetPath=" + this.assetPath + ", isAssetAvailable=" + this.isAssetAvailable + ", firmwareNotesKeyName=" + this.firmwareNotesKeyName + ", channelIds=" + this.channelIds + ", colourIds=" + this.colourIds + ", cachePath=" + this.cachePath + ")";
    }
}
