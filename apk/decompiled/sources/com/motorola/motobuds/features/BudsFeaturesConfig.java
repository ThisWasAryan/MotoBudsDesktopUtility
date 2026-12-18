package com.motorola.motobuds.features;

import androidx.annotation.Keep;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/motorola/motobuds/features/BudsFeaturesConfig;", "", "version", "", "features", "", "", "devices", "", "Lcom/motorola/motobuds/features/DeviceVariation;", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/Map;", "getDevices", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BudsFeaturesConfig {
    public static final int $stable = 8;

    @SerializedName("devices")
    @NotNull
    private final List<DeviceVariation> devices;

    @SerializedName("features")
    @NotNull
    private final Map<Integer, String> features;

    @SerializedName("version")
    @NotNull
    private final String version;

    public BudsFeaturesConfig(@NotNull String str, @NotNull Map<Integer, String> map, @NotNull List<DeviceVariation> list) {
        str.getClass();
        map.getClass();
        list.getClass();
        this.version = str;
        this.features = map;
        this.devices = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BudsFeaturesConfig copy$default(BudsFeaturesConfig budsFeaturesConfig, String str, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = budsFeaturesConfig.version;
        }
        if ((i & 2) != 0) {
            map = budsFeaturesConfig.features;
        }
        if ((i & 4) != 0) {
            list = budsFeaturesConfig.devices;
        }
        return budsFeaturesConfig.copy(str, map, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final Map<Integer, String> component2() {
        return this.features;
    }

    @NotNull
    public final List<DeviceVariation> component3() {
        return this.devices;
    }

    @NotNull
    public final BudsFeaturesConfig copy(@NotNull String version, @NotNull Map<Integer, String> features, @NotNull List<DeviceVariation> devices) {
        version.getClass();
        features.getClass();
        devices.getClass();
        return new BudsFeaturesConfig(version, features, devices);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudsFeaturesConfig)) {
            return false;
        }
        BudsFeaturesConfig budsFeaturesConfig = (BudsFeaturesConfig) other;
        return Intrinsics.a(this.version, budsFeaturesConfig.version) && Intrinsics.a(this.features, budsFeaturesConfig.features) && Intrinsics.a(this.devices, budsFeaturesConfig.devices);
    }

    @NotNull
    public final List<DeviceVariation> getDevices() {
        return this.devices;
    }

    @NotNull
    public final Map<Integer, String> getFeatures() {
        return this.features;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.devices.hashCode() + ((this.features.hashCode() + (this.version.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "BudsFeaturesConfig(version=" + this.version + ", features=" + this.features + ", devices=" + this.devices + ")";
    }
}
