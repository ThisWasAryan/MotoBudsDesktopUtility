package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006 "}, d2 = {"Lcom/motorola/motobuds/features/VariationOverride;", "", "conditions", "Lcom/motorola/motobuds/features/OverrideConditions;", "rowMarketName", "", "prcMarketName", "defaultColorId", "isVisibleInSupportedList", "", "<init>", "(Lcom/motorola/motobuds/features/OverrideConditions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getConditions", "()Lcom/motorola/motobuds/features/OverrideConditions;", "getRowMarketName", "()Ljava/lang/String;", "getPrcMarketName", "getDefaultColorId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/motorola/motobuds/features/OverrideConditions;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/motorola/motobuds/features/VariationOverride;", "equals", "other", "hashCode", "", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class VariationOverride {
    public static final int $stable = 0;

    @SerializedName("conditions")
    @NotNull
    private final OverrideConditions conditions;

    @SerializedName("default_color_id")
    @Nullable
    private final String defaultColorId;

    @SerializedName("is_visible_in_supported_list")
    @Nullable
    private final Boolean isVisibleInSupportedList;

    @SerializedName("prc_market_name")
    @Nullable
    private final String prcMarketName;

    @SerializedName("row_market_name")
    @Nullable
    private final String rowMarketName;

    public /* synthetic */ VariationOverride(OverrideConditions overrideConditions, String str, String str2, String str3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(overrideConditions, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool);
    }

    public static /* synthetic */ VariationOverride copy$default(VariationOverride variationOverride, OverrideConditions overrideConditions, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            overrideConditions = variationOverride.conditions;
        }
        if ((i & 2) != 0) {
            str = variationOverride.rowMarketName;
        }
        if ((i & 4) != 0) {
            str2 = variationOverride.prcMarketName;
        }
        if ((i & 8) != 0) {
            str3 = variationOverride.defaultColorId;
        }
        if ((i & 16) != 0) {
            bool = variationOverride.isVisibleInSupportedList;
        }
        Boolean bool2 = bool;
        String str4 = str2;
        return variationOverride.copy(overrideConditions, str, str4, str3, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OverrideConditions getConditions() {
        return this.conditions;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRowMarketName() {
        return this.rowMarketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrcMarketName() {
        return this.prcMarketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultColorId() {
        return this.defaultColorId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsVisibleInSupportedList() {
        return this.isVisibleInSupportedList;
    }

    @NotNull
    public final VariationOverride copy(@NotNull OverrideConditions conditions, @Nullable String rowMarketName, @Nullable String prcMarketName, @Nullable String defaultColorId, @Nullable Boolean isVisibleInSupportedList) {
        conditions.getClass();
        return new VariationOverride(conditions, rowMarketName, prcMarketName, defaultColorId, isVisibleInSupportedList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariationOverride)) {
            return false;
        }
        VariationOverride variationOverride = (VariationOverride) other;
        return Intrinsics.a(this.conditions, variationOverride.conditions) && Intrinsics.a(this.rowMarketName, variationOverride.rowMarketName) && Intrinsics.a(this.prcMarketName, variationOverride.prcMarketName) && Intrinsics.a(this.defaultColorId, variationOverride.defaultColorId) && Intrinsics.a(this.isVisibleInSupportedList, variationOverride.isVisibleInSupportedList);
    }

    @NotNull
    public final OverrideConditions getConditions() {
        return this.conditions;
    }

    @Nullable
    public final String getDefaultColorId() {
        return this.defaultColorId;
    }

    @Nullable
    public final String getPrcMarketName() {
        return this.prcMarketName;
    }

    @Nullable
    public final String getRowMarketName() {
        return this.rowMarketName;
    }

    public int hashCode() {
        int iHashCode = this.conditions.hashCode() * 31;
        String str = this.rowMarketName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prcMarketName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultColorId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isVisibleInSupportedList;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isVisibleInSupportedList() {
        return this.isVisibleInSupportedList;
    }

    @NotNull
    public String toString() {
        OverrideConditions overrideConditions = this.conditions;
        String str = this.rowMarketName;
        String str2 = this.prcMarketName;
        String str3 = this.defaultColorId;
        Boolean bool = this.isVisibleInSupportedList;
        StringBuilder sb = new StringBuilder("VariationOverride(conditions=");
        sb.append(overrideConditions);
        sb.append(", rowMarketName=");
        sb.append(str);
        sb.append(", prcMarketName=");
        wa.o(sb, str2, ", defaultColorId=", str3, ", isVisibleInSupportedList=");
        sb.append(bool);
        sb.append(")");
        return sb.toString();
    }

    public VariationOverride(@NotNull OverrideConditions overrideConditions, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
        overrideConditions.getClass();
        this.conditions = overrideConditions;
        this.rowMarketName = str;
        this.prcMarketName = str2;
        this.defaultColorId = str3;
        this.isVisibleInSupportedList = bool;
    }
}
