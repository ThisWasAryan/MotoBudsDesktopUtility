package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, d2 = {"Lcom/motorola/motobuds/features/CommandMetadata;", "", "associatedFeature", "", "systemFeatureFlag", "", "phoneModel", "minSdk", "requiredMetadataKey", "iotServiceMetaData", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getAssociatedFeature", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSystemFeatureFlag", "()Ljava/lang/String;", "getPhoneModel", "getMinSdk", "getRequiredMetadataKey", "getIotServiceMetaData", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/motorola/motobuds/features/CommandMetadata;", "equals", "", "other", "hashCode", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class CommandMetadata {
    public static final int $stable = 0;

    @SerializedName("associated_feature")
    @Nullable
    private final Integer associatedFeature;

    @SerializedName("iot_service_meta_data")
    @Nullable
    private final String iotServiceMetaData;

    @SerializedName("min_sdk")
    @Nullable
    private final Integer minSdk;

    @SerializedName("phone_model")
    @Nullable
    private final String phoneModel;

    @SerializedName("required_metadata_key")
    @Nullable
    private final String requiredMetadataKey;

    @SerializedName("system_feature_flag")
    @Nullable
    private final String systemFeatureFlag;

    public CommandMetadata(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable String str3, @Nullable String str4) {
        this.associatedFeature = num;
        this.systemFeatureFlag = str;
        this.phoneModel = str2;
        this.minSdk = num2;
        this.requiredMetadataKey = str3;
        this.iotServiceMetaData = str4;
    }

    public static /* synthetic */ CommandMetadata copy$default(CommandMetadata commandMetadata, Integer num, String str, String str2, Integer num2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = commandMetadata.associatedFeature;
        }
        if ((i & 2) != 0) {
            str = commandMetadata.systemFeatureFlag;
        }
        if ((i & 4) != 0) {
            str2 = commandMetadata.phoneModel;
        }
        if ((i & 8) != 0) {
            num2 = commandMetadata.minSdk;
        }
        if ((i & 16) != 0) {
            str3 = commandMetadata.requiredMetadataKey;
        }
        if ((i & 32) != 0) {
            str4 = commandMetadata.iotServiceMetaData;
        }
        String str5 = str3;
        String str6 = str4;
        return commandMetadata.copy(num, str, str2, num2, str5, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAssociatedFeature() {
        return this.associatedFeature;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSystemFeatureFlag() {
        return this.systemFeatureFlag;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoneModel() {
        return this.phoneModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMinSdk() {
        return this.minSdk;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequiredMetadataKey() {
        return this.requiredMetadataKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIotServiceMetaData() {
        return this.iotServiceMetaData;
    }

    @NotNull
    public final CommandMetadata copy(@Nullable Integer associatedFeature, @Nullable String systemFeatureFlag, @Nullable String phoneModel, @Nullable Integer minSdk, @Nullable String requiredMetadataKey, @Nullable String iotServiceMetaData) {
        return new CommandMetadata(associatedFeature, systemFeatureFlag, phoneModel, minSdk, requiredMetadataKey, iotServiceMetaData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommandMetadata)) {
            return false;
        }
        CommandMetadata commandMetadata = (CommandMetadata) other;
        return Intrinsics.a(this.associatedFeature, commandMetadata.associatedFeature) && Intrinsics.a(this.systemFeatureFlag, commandMetadata.systemFeatureFlag) && Intrinsics.a(this.phoneModel, commandMetadata.phoneModel) && Intrinsics.a(this.minSdk, commandMetadata.minSdk) && Intrinsics.a(this.requiredMetadataKey, commandMetadata.requiredMetadataKey) && Intrinsics.a(this.iotServiceMetaData, commandMetadata.iotServiceMetaData);
    }

    @Nullable
    public final Integer getAssociatedFeature() {
        return this.associatedFeature;
    }

    @Nullable
    public final String getIotServiceMetaData() {
        return this.iotServiceMetaData;
    }

    @Nullable
    public final Integer getMinSdk() {
        return this.minSdk;
    }

    @Nullable
    public final String getPhoneModel() {
        return this.phoneModel;
    }

    @Nullable
    public final String getRequiredMetadataKey() {
        return this.requiredMetadataKey;
    }

    @Nullable
    public final String getSystemFeatureFlag() {
        return this.systemFeatureFlag;
    }

    public int hashCode() {
        Integer num = this.associatedFeature;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.systemFeatureFlag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phoneModel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.minSdk;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.requiredMetadataKey;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iotServiceMetaData;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommandMetadata(associatedFeature=" + this.associatedFeature + ", systemFeatureFlag=" + this.systemFeatureFlag + ", phoneModel=" + this.phoneModel + ", minSdk=" + this.minSdk + ", requiredMetadataKey=" + this.requiredMetadataKey + ", iotServiceMetaData=" + this.iotServiceMetaData + ")";
    }
}
