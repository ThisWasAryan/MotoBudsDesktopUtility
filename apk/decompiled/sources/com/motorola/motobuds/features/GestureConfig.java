package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/motorola/motobuds/features/GestureConfig;", "", "variant", "", "types", "", "callControlActions", "callControlSummaries", "", "", "noneSupported", "", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;)V", "getVariant", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTypes", "()Ljava/util/List;", "getCallControlActions", "getCallControlSummaries", "()Ljava/util/Map;", "getNoneSupported", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/motorola/motobuds/features/GestureConfig;", "equals", "other", "hashCode", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GestureConfig {
    public static final int $stable = 8;

    @SerializedName("call_control_actions")
    @Nullable
    private final List<Integer> callControlActions;

    @SerializedName("call_control_summaries")
    @Nullable
    private final Map<String, String> callControlSummaries;

    @SerializedName("none_supported")
    @Nullable
    private final Boolean noneSupported;

    @SerializedName("types")
    @Nullable
    private final List<Integer> types;

    @SerializedName("variant")
    @Nullable
    private final Integer variant;

    public /* synthetic */ GestureConfig(Integer num, List list, List list2, Map map, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, list, list2, (i & 8) != 0 ? null : map, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GestureConfig copy$default(GestureConfig gestureConfig, Integer num, List list, List list2, Map map, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = gestureConfig.variant;
        }
        if ((i & 2) != 0) {
            list = gestureConfig.types;
        }
        if ((i & 4) != 0) {
            list2 = gestureConfig.callControlActions;
        }
        if ((i & 8) != 0) {
            map = gestureConfig.callControlSummaries;
        }
        if ((i & 16) != 0) {
            bool = gestureConfig.noneSupported;
        }
        Boolean bool2 = bool;
        List list3 = list2;
        return gestureConfig.copy(num, list, list3, map, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getVariant() {
        return this.variant;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.types;
    }

    @Nullable
    public final List<Integer> component3() {
        return this.callControlActions;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.callControlSummaries;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getNoneSupported() {
        return this.noneSupported;
    }

    @NotNull
    public final GestureConfig copy(@Nullable Integer variant, @Nullable List<Integer> types, @Nullable List<Integer> callControlActions, @Nullable Map<String, String> callControlSummaries, @Nullable Boolean noneSupported) {
        return new GestureConfig(variant, types, callControlActions, callControlSummaries, noneSupported);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GestureConfig)) {
            return false;
        }
        GestureConfig gestureConfig = (GestureConfig) other;
        return Intrinsics.a(this.variant, gestureConfig.variant) && Intrinsics.a(this.types, gestureConfig.types) && Intrinsics.a(this.callControlActions, gestureConfig.callControlActions) && Intrinsics.a(this.callControlSummaries, gestureConfig.callControlSummaries) && Intrinsics.a(this.noneSupported, gestureConfig.noneSupported);
    }

    @Nullable
    public final List<Integer> getCallControlActions() {
        return this.callControlActions;
    }

    @Nullable
    public final Map<String, String> getCallControlSummaries() {
        return this.callControlSummaries;
    }

    @Nullable
    public final Boolean getNoneSupported() {
        return this.noneSupported;
    }

    @Nullable
    public final List<Integer> getTypes() {
        return this.types;
    }

    @Nullable
    public final Integer getVariant() {
        return this.variant;
    }

    public int hashCode() {
        Integer num = this.variant;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.types;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.callControlActions;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.callControlSummaries;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.noneSupported;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GestureConfig(variant=" + this.variant + ", types=" + this.types + ", callControlActions=" + this.callControlActions + ", callControlSummaries=" + this.callControlSummaries + ", noneSupported=" + this.noneSupported + ")";
    }

    public GestureConfig(@Nullable Integer num, @Nullable List<Integer> list, @Nullable List<Integer> list2, @Nullable Map<String, String> map, @Nullable Boolean bool) {
        this.variant = num;
        this.types = list;
        this.callControlActions = list2;
        this.callControlSummaries = map;
        this.noneSupported = bool;
    }
}
