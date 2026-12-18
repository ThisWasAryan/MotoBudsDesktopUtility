package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\r\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\r¢\u0006\u0004\b\"\u0010#J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010-J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00106J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0013HÆ\u0003J\t\u0010N\u001a\u00020\u0013HÆ\u0003J\t\u0010O\u001a\u00020\u0013HÆ\u0003J\t\u0010P\u001a\u00020\u0013HÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\rHÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\rHÆ\u0003J\u0017\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eHÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\rHÆ\u0003J°\u0002\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00132\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\r2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\r2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010VJ\u0014\u0010W\u001a\u00020\u00132\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Y\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010Z\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0016\u0010\u0015\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u00109R\u0016\u0010\u0016\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00109R\u0016\u0010\u0017\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00109R\u0016\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u00109R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u00100¨\u0006["}, d2 = {"Lcom/motorola/motobuds/features/DeviceVariation;", "", "modelId", "", "internalName", "transportType", "hexModelId", "rowMarketName", "dolbyTuningName", "prcMarketName", "deviceType", "", "uuids", "", "featureListParent", "featureList", "gestures", "Lcom/motorola/motobuds/features/GestureConfig;", "soundByBose", "", "defaultColorId", "isNpsRequired", "isMutualExclusionRequired", "isHiResCodecCheckRequired", "isVisibleInSupportedList", "customAtCommands", "Lcom/motorola/motobuds/features/CustomAtCommand;", "firmware", "Lcom/motorola/motobuds/features/FirmwareConfig;", "vdlAccentColors", "", "Lcom/motorola/motobuds/features/AccentColorConfig;", "overrides", "Lcom/motorola/motobuds/features/VariationOverride;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/motorola/motobuds/features/GestureConfig;Ljava/lang/Boolean;Ljava/lang/String;ZZZZLjava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)V", "getModelId", "()Ljava/lang/String;", "getInternalName", "getTransportType", "getHexModelId", "getRowMarketName", "getDolbyTuningName", "getPrcMarketName", "getDeviceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUuids", "()Ljava/util/List;", "getFeatureListParent", "getFeatureList", "getGestures", "()Lcom/motorola/motobuds/features/GestureConfig;", "getSoundByBose", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDefaultColorId", "()Z", "getCustomAtCommands", "getFirmware", "getVdlAccentColors", "()Ljava/util/Map;", "getOverrides", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/motorola/motobuds/features/GestureConfig;Ljava/lang/Boolean;Ljava/lang/String;ZZZZLjava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)Lcom/motorola/motobuds/features/DeviceVariation;", "equals", "other", "hashCode", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class DeviceVariation {
    public static final int $stable = 8;

    @SerializedName("custom_at_commands")
    @Nullable
    private final List<CustomAtCommand> customAtCommands;

    @SerializedName("default_color_id")
    @Nullable
    private final String defaultColorId;

    @SerializedName("device_type")
    @Nullable
    private final Integer deviceType;

    @SerializedName("dolby_tuning_name")
    @Nullable
    private final String dolbyTuningName;

    @SerializedName("feature_list")
    @Nullable
    private final List<Integer> featureList;

    @SerializedName("feature_list_parent")
    @Nullable
    private final String featureListParent;

    @SerializedName("firmware")
    @Nullable
    private final List<FirmwareConfig> firmware;

    @SerializedName("gestures")
    @Nullable
    private final GestureConfig gestures;

    @SerializedName("hex_model_id")
    @Nullable
    private final String hexModelId;

    @SerializedName("internal_name")
    @NotNull
    private final String internalName;

    @SerializedName("is_hi_res_codec_check_required")
    private final boolean isHiResCodecCheckRequired;

    @SerializedName("is_mutual_exclusion_required")
    private final boolean isMutualExclusionRequired;

    @SerializedName("is_nps_required")
    private final boolean isNpsRequired;

    @SerializedName("is_visible_in_supported_list")
    private final boolean isVisibleInSupportedList;

    @SerializedName("model_id")
    @NotNull
    private final String modelId;

    @SerializedName("overrides")
    @Nullable
    private final List<VariationOverride> overrides;

    @SerializedName("prc_market_name")
    @Nullable
    private final String prcMarketName;

    @SerializedName("row_market_name")
    @NotNull
    private final String rowMarketName;

    @SerializedName("sound_by_bose")
    @Nullable
    private final Boolean soundByBose;

    @SerializedName("transport_type")
    @Nullable
    private final String transportType;

    @SerializedName("uuids")
    @NotNull
    private final List<String> uuids;

    @SerializedName("vdl_accent_color")
    @Nullable
    private final Map<String, AccentColorConfig> vdlAccentColors;

    public /* synthetic */ DeviceVariation(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, List list, String str8, List list2, GestureConfig gestureConfig, Boolean bool, String str9, boolean z, boolean z2, boolean z3, boolean z4, List list3, List list4, Map map, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, num, list, str8, list2, gestureConfig, bool, str9, z, z2, z3, (i & 131072) != 0 ? true : z4, list3, list4, (i & 1048576) != 0 ? null : map, (i & 2097152) != 0 ? null : list5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceVariation copy$default(DeviceVariation deviceVariation, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, List list, String str8, List list2, GestureConfig gestureConfig, Boolean bool, String str9, boolean z, boolean z2, boolean z3, boolean z4, List list3, List list4, Map map, List list5, int i, Object obj) {
        List list6;
        Map map2;
        String str10 = (i & 1) != 0 ? deviceVariation.modelId : str;
        String str11 = (i & 2) != 0 ? deviceVariation.internalName : str2;
        String str12 = (i & 4) != 0 ? deviceVariation.transportType : str3;
        String str13 = (i & 8) != 0 ? deviceVariation.hexModelId : str4;
        String str14 = (i & 16) != 0 ? deviceVariation.rowMarketName : str5;
        String str15 = (i & 32) != 0 ? deviceVariation.dolbyTuningName : str6;
        String str16 = (i & 64) != 0 ? deviceVariation.prcMarketName : str7;
        Integer num2 = (i & 128) != 0 ? deviceVariation.deviceType : num;
        List list7 = (i & 256) != 0 ? deviceVariation.uuids : list;
        String str17 = (i & 512) != 0 ? deviceVariation.featureListParent : str8;
        List list8 = (i & 1024) != 0 ? deviceVariation.featureList : list2;
        GestureConfig gestureConfig2 = (i & 2048) != 0 ? deviceVariation.gestures : gestureConfig;
        Boolean bool2 = (i & 4096) != 0 ? deviceVariation.soundByBose : bool;
        String str18 = (i & 8192) != 0 ? deviceVariation.defaultColorId : str9;
        String str19 = str10;
        boolean z5 = (i & 16384) != 0 ? deviceVariation.isNpsRequired : z;
        boolean z6 = (i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) != 0 ? deviceVariation.isMutualExclusionRequired : z2;
        boolean z7 = (i & 65536) != 0 ? deviceVariation.isHiResCodecCheckRequired : z3;
        boolean z8 = (i & 131072) != 0 ? deviceVariation.isVisibleInSupportedList : z4;
        List list9 = (i & 262144) != 0 ? deviceVariation.customAtCommands : list3;
        List list10 = (i & 524288) != 0 ? deviceVariation.firmware : list4;
        Map map3 = (i & 1048576) != 0 ? deviceVariation.vdlAccentColors : map;
        if ((i & 2097152) != 0) {
            map2 = map3;
            list6 = deviceVariation.overrides;
        } else {
            list6 = list5;
            map2 = map3;
        }
        return deviceVariation.copy(str19, str11, str12, str13, str14, str15, str16, num2, list7, str17, list8, gestureConfig2, bool2, str18, z5, z6, z7, z8, list9, list10, map2, list6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFeatureListParent() {
        return this.featureListParent;
    }

    @Nullable
    public final List<Integer> component11() {
        return this.featureList;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GestureConfig getGestures() {
        return this.gestures;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getSoundByBose() {
        return this.soundByBose;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDefaultColorId() {
        return this.defaultColorId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsNpsRequired() {
        return this.isNpsRequired;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsMutualExclusionRequired() {
        return this.isMutualExclusionRequired;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsHiResCodecCheckRequired() {
        return this.isHiResCodecCheckRequired;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsVisibleInSupportedList() {
        return this.isVisibleInSupportedList;
    }

    @Nullable
    public final List<CustomAtCommand> component19() {
        return this.customAtCommands;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInternalName() {
        return this.internalName;
    }

    @Nullable
    public final List<FirmwareConfig> component20() {
        return this.firmware;
    }

    @Nullable
    public final Map<String, AccentColorConfig> component21() {
        return this.vdlAccentColors;
    }

    @Nullable
    public final List<VariationOverride> component22() {
        return this.overrides;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransportType() {
        return this.transportType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHexModelId() {
        return this.hexModelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRowMarketName() {
        return this.rowMarketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDolbyTuningName() {
        return this.dolbyTuningName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrcMarketName() {
        return this.prcMarketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final List<String> component9() {
        return this.uuids;
    }

    @NotNull
    public final DeviceVariation copy(@NotNull String modelId, @NotNull String internalName, @Nullable String transportType, @Nullable String hexModelId, @NotNull String rowMarketName, @Nullable String dolbyTuningName, @Nullable String prcMarketName, @Nullable Integer deviceType, @NotNull List<String> uuids, @Nullable String featureListParent, @Nullable List<Integer> featureList, @Nullable GestureConfig gestures, @Nullable Boolean soundByBose, @Nullable String defaultColorId, boolean isNpsRequired, boolean isMutualExclusionRequired, boolean isHiResCodecCheckRequired, boolean isVisibleInSupportedList, @Nullable List<CustomAtCommand> customAtCommands, @Nullable List<FirmwareConfig> firmware, @Nullable Map<String, AccentColorConfig> vdlAccentColors, @Nullable List<VariationOverride> overrides) {
        modelId.getClass();
        internalName.getClass();
        rowMarketName.getClass();
        uuids.getClass();
        return new DeviceVariation(modelId, internalName, transportType, hexModelId, rowMarketName, dolbyTuningName, prcMarketName, deviceType, uuids, featureListParent, featureList, gestures, soundByBose, defaultColorId, isNpsRequired, isMutualExclusionRequired, isHiResCodecCheckRequired, isVisibleInSupportedList, customAtCommands, firmware, vdlAccentColors, overrides);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceVariation)) {
            return false;
        }
        DeviceVariation deviceVariation = (DeviceVariation) other;
        return Intrinsics.a(this.modelId, deviceVariation.modelId) && Intrinsics.a(this.internalName, deviceVariation.internalName) && Intrinsics.a(this.transportType, deviceVariation.transportType) && Intrinsics.a(this.hexModelId, deviceVariation.hexModelId) && Intrinsics.a(this.rowMarketName, deviceVariation.rowMarketName) && Intrinsics.a(this.dolbyTuningName, deviceVariation.dolbyTuningName) && Intrinsics.a(this.prcMarketName, deviceVariation.prcMarketName) && Intrinsics.a(this.deviceType, deviceVariation.deviceType) && Intrinsics.a(this.uuids, deviceVariation.uuids) && Intrinsics.a(this.featureListParent, deviceVariation.featureListParent) && Intrinsics.a(this.featureList, deviceVariation.featureList) && Intrinsics.a(this.gestures, deviceVariation.gestures) && Intrinsics.a(this.soundByBose, deviceVariation.soundByBose) && Intrinsics.a(this.defaultColorId, deviceVariation.defaultColorId) && this.isNpsRequired == deviceVariation.isNpsRequired && this.isMutualExclusionRequired == deviceVariation.isMutualExclusionRequired && this.isHiResCodecCheckRequired == deviceVariation.isHiResCodecCheckRequired && this.isVisibleInSupportedList == deviceVariation.isVisibleInSupportedList && Intrinsics.a(this.customAtCommands, deviceVariation.customAtCommands) && Intrinsics.a(this.firmware, deviceVariation.firmware) && Intrinsics.a(this.vdlAccentColors, deviceVariation.vdlAccentColors) && Intrinsics.a(this.overrides, deviceVariation.overrides);
    }

    @Nullable
    public final List<CustomAtCommand> getCustomAtCommands() {
        return this.customAtCommands;
    }

    @Nullable
    public final String getDefaultColorId() {
        return this.defaultColorId;
    }

    @Nullable
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDolbyTuningName() {
        return this.dolbyTuningName;
    }

    @Nullable
    public final List<Integer> getFeatureList() {
        return this.featureList;
    }

    @Nullable
    public final String getFeatureListParent() {
        return this.featureListParent;
    }

    @Nullable
    public final List<FirmwareConfig> getFirmware() {
        return this.firmware;
    }

    @Nullable
    public final GestureConfig getGestures() {
        return this.gestures;
    }

    @Nullable
    public final String getHexModelId() {
        return this.hexModelId;
    }

    @NotNull
    public final String getInternalName() {
        return this.internalName;
    }

    @NotNull
    public final String getModelId() {
        return this.modelId;
    }

    @Nullable
    public final List<VariationOverride> getOverrides() {
        return this.overrides;
    }

    @Nullable
    public final String getPrcMarketName() {
        return this.prcMarketName;
    }

    @NotNull
    public final String getRowMarketName() {
        return this.rowMarketName;
    }

    @Nullable
    public final Boolean getSoundByBose() {
        return this.soundByBose;
    }

    @Nullable
    public final String getTransportType() {
        return this.transportType;
    }

    @NotNull
    public final List<String> getUuids() {
        return this.uuids;
    }

    @Nullable
    public final Map<String, AccentColorConfig> getVdlAccentColors() {
        return this.vdlAccentColors;
    }

    public int hashCode() {
        int iE = l.e(this.internalName, this.modelId.hashCode() * 31, 31);
        String str = this.transportType;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hexModelId;
        int iE2 = l.e(this.rowMarketName, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.dolbyTuningName;
        int iHashCode2 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.prcMarketName;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.deviceType;
        int iF = l.f(this.uuids, (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str5 = this.featureListParent;
        int iHashCode4 = (iF + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Integer> list = this.featureList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        GestureConfig gestureConfig = this.gestures;
        int iHashCode6 = (iHashCode5 + (gestureConfig == null ? 0 : gestureConfig.hashCode())) * 31;
        Boolean bool = this.soundByBose;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.defaultColorId;
        int iC = l.c(l.c(l.c(l.c((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.isNpsRequired), 31, this.isMutualExclusionRequired), 31, this.isHiResCodecCheckRequired), 31, this.isVisibleInSupportedList);
        List<CustomAtCommand> list2 = this.customAtCommands;
        int iHashCode8 = (iC + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<FirmwareConfig> list3 = this.firmware;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Map<String, AccentColorConfig> map = this.vdlAccentColors;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        List<VariationOverride> list4 = this.overrides;
        return iHashCode10 + (list4 != null ? list4.hashCode() : 0);
    }

    public final boolean isHiResCodecCheckRequired() {
        return this.isHiResCodecCheckRequired;
    }

    public final boolean isMutualExclusionRequired() {
        return this.isMutualExclusionRequired;
    }

    public final boolean isNpsRequired() {
        return this.isNpsRequired;
    }

    public final boolean isVisibleInSupportedList() {
        return this.isVisibleInSupportedList;
    }

    @NotNull
    public String toString() {
        String str = this.modelId;
        String str2 = this.internalName;
        String str3 = this.transportType;
        String str4 = this.hexModelId;
        String str5 = this.rowMarketName;
        String str6 = this.dolbyTuningName;
        String str7 = this.prcMarketName;
        Integer num = this.deviceType;
        List<String> list = this.uuids;
        String str8 = this.featureListParent;
        List<Integer> list2 = this.featureList;
        GestureConfig gestureConfig = this.gestures;
        Boolean bool = this.soundByBose;
        String str9 = this.defaultColorId;
        boolean z = this.isNpsRequired;
        boolean z2 = this.isMutualExclusionRequired;
        boolean z3 = this.isHiResCodecCheckRequired;
        boolean z4 = this.isVisibleInSupportedList;
        List<CustomAtCommand> list3 = this.customAtCommands;
        List<FirmwareConfig> list4 = this.firmware;
        Map<String, AccentColorConfig> map = this.vdlAccentColors;
        List<VariationOverride> list5 = this.overrides;
        StringBuilder sbT = l.t("DeviceVariation(modelId=", str, ", internalName=", str2, ", transportType=");
        wa.o(sbT, str3, ", hexModelId=", str4, ", rowMarketName=");
        wa.o(sbT, str5, ", dolbyTuningName=", str6, ", prcMarketName=");
        sbT.append(str7);
        sbT.append(", deviceType=");
        sbT.append(num);
        sbT.append(", uuids=");
        sbT.append(list);
        sbT.append(", featureListParent=");
        sbT.append(str8);
        sbT.append(", featureList=");
        sbT.append(list2);
        sbT.append(", gestures=");
        sbT.append(gestureConfig);
        sbT.append(", soundByBose=");
        sbT.append(bool);
        sbT.append(", defaultColorId=");
        sbT.append(str9);
        sbT.append(", isNpsRequired=");
        e3.C(sbT, z, ", isMutualExclusionRequired=", z2, ", isHiResCodecCheckRequired=");
        e3.C(sbT, z3, ", isVisibleInSupportedList=", z4, ", customAtCommands=");
        sbT.append(list3);
        sbT.append(", firmware=");
        sbT.append(list4);
        sbT.append(", vdlAccentColors=");
        sbT.append(map);
        sbT.append(", overrides=");
        sbT.append(list5);
        sbT.append(")");
        return sbT.toString();
    }

    public DeviceVariation(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable Integer num, @NotNull List<String> list, @Nullable String str8, @Nullable List<Integer> list2, @Nullable GestureConfig gestureConfig, @Nullable Boolean bool, @Nullable String str9, boolean z, boolean z2, boolean z3, boolean z4, @Nullable List<CustomAtCommand> list3, @Nullable List<FirmwareConfig> list4, @Nullable Map<String, AccentColorConfig> map, @Nullable List<VariationOverride> list5) {
        str.getClass();
        str2.getClass();
        str5.getClass();
        list.getClass();
        this.modelId = str;
        this.internalName = str2;
        this.transportType = str3;
        this.hexModelId = str4;
        this.rowMarketName = str5;
        this.dolbyTuningName = str6;
        this.prcMarketName = str7;
        this.deviceType = num;
        this.uuids = list;
        this.featureListParent = str8;
        this.featureList = list2;
        this.gestures = gestureConfig;
        this.soundByBose = bool;
        this.defaultColorId = str9;
        this.isNpsRequired = z;
        this.isMutualExclusionRequired = z2;
        this.isHiResCodecCheckRequired = z3;
        this.isVisibleInSupportedList = z4;
        this.customAtCommands = list3;
        this.firmware = list4;
        this.vdlAccentColors = map;
        this.overrides = list5;
    }
}
