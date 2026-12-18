package com.motorola.metrics.models;

import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001d"}, d2 = {"Lcom/motorola/metrics/models/MetricConfig;", "", "", "project", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "appVersion", "a", "userType", "f", "environment", "b", "platform", "d", "operatingSystem", "c", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class MetricConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String appVersion;

    @NotNull
    private final String deviceModel;

    @NotNull
    private final String deviceOem;

    @Nullable
    private final String deviceSku;

    @NotNull
    private final String environment;

    @NotNull
    private final String operatingSystem;

    @NotNull
    private final String osVersion;

    @NotNull
    private final String platform;

    @NotNull
    private final String project;

    @NotNull
    private final String sdkVersion;

    @NotNull
    private final String userType;

    public MetricConfig(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        String str12 = null;
        if (15 != (i & 15)) {
            PluginExceptionsKt.a(i, 15, MetricConfig$$serializer.INSTANCE.getB());
            throw null;
        }
        this.project = str;
        this.appVersion = str2;
        this.userType = str3;
        this.environment = str4;
        if ((i & 16) == 0) {
            this.platform = "app";
        } else {
            this.platform = str5;
        }
        if ((i & 32) == 0) {
            this.operatingSystem = "Android";
        } else {
            this.operatingSystem = str6;
        }
        if ((i & 64) == 0) {
            String str13 = Build.VERSION.RELEASE;
            str13.getClass();
            this.osVersion = str13;
        } else {
            this.osVersion = str7;
        }
        if ((i & 128) == 0) {
            String str14 = Build.MODEL;
            str14.getClass();
            this.deviceModel = str14;
        } else {
            this.deviceModel = str8;
        }
        if ((i & 256) == 0) {
            String str15 = Build.MANUFACTURER;
            str15.getClass();
            this.deviceOem = str15;
        } else {
            this.deviceOem = str9;
        }
        if ((i & 512) == 0) {
            this.sdkVersion = "01.00.00.41";
        } else {
            this.sdkVersion = str10;
        }
        if ((i & 1024) != 0) {
            this.deviceSku = str11;
        } else {
            try {
                str12 = Build.SKU;
            } catch (Exception unused) {
            }
            this.deviceSku = str12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    public static final void g(MetricConfig metricConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        String str;
        compositeEncoder.t(serialDescriptor, 0, metricConfig.project);
        compositeEncoder.t(serialDescriptor, 1, metricConfig.appVersion);
        compositeEncoder.t(serialDescriptor, 2, metricConfig.userType);
        compositeEncoder.t(serialDescriptor, 3, metricConfig.environment);
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metricConfig.platform, "app")) {
            compositeEncoder.t(serialDescriptor, 4, metricConfig.platform);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metricConfig.operatingSystem, "Android")) {
            compositeEncoder.t(serialDescriptor, 5, metricConfig.operatingSystem);
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 6, metricConfig.osVersion);
        } else {
            String str2 = metricConfig.osVersion;
            String str3 = Build.VERSION.RELEASE;
            str3.getClass();
            if (!Intrinsics.a(str2, str3)) {
                compositeEncoder.t(serialDescriptor, 6, metricConfig.osVersion);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 7, metricConfig.deviceModel);
        } else {
            String str4 = metricConfig.deviceModel;
            String str5 = Build.MODEL;
            str5.getClass();
            if (!Intrinsics.a(str4, str5)) {
                compositeEncoder.t(serialDescriptor, 7, metricConfig.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 8, metricConfig.deviceOem);
        } else {
            String str6 = metricConfig.deviceOem;
            String str7 = Build.MANUFACTURER;
            str7.getClass();
            if (!Intrinsics.a(str6, str7)) {
                compositeEncoder.t(serialDescriptor, 8, metricConfig.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metricConfig.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 9, metricConfig.sdkVersion);
        }
        if (!compositeEncoder.E(serialDescriptor)) {
            String str8 = metricConfig.deviceSku;
            try {
                str = Build.SKU;
            } catch (Exception unused) {
                str = null;
            }
            if (Intrinsics.a(str8, str)) {
                return;
            }
        }
        compositeEncoder.l(serialDescriptor, 10, StringSerializer.a, metricConfig.deviceSku);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProject() {
        return this.project;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricConfig)) {
            return false;
        }
        MetricConfig metricConfig = (MetricConfig) obj;
        return Intrinsics.a(this.project, metricConfig.project) && Intrinsics.a(this.appVersion, metricConfig.appVersion) && Intrinsics.a(this.userType, metricConfig.userType) && Intrinsics.a(this.environment, metricConfig.environment) && Intrinsics.a(this.platform, metricConfig.platform) && Intrinsics.a(this.operatingSystem, metricConfig.operatingSystem) && Intrinsics.a(this.osVersion, metricConfig.osVersion) && Intrinsics.a(this.deviceModel, metricConfig.deviceModel) && Intrinsics.a(this.deviceOem, metricConfig.deviceOem) && Intrinsics.a(this.sdkVersion, metricConfig.sdkVersion) && Intrinsics.a(this.deviceSku, metricConfig.deviceSku);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.environment, l.e(this.userType, l.e(this.appVersion, this.project.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MetricConfig(project=");
        sb.append(this.project);
        sb.append(", appVersion=");
        sb.append(this.appVersion);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(", environment=");
        sb.append(this.environment);
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", operatingSystem=");
        sb.append(this.operatingSystem);
        sb.append(", osVersion=");
        sb.append(this.osVersion);
        sb.append(", deviceModel=");
        sb.append(this.deviceModel);
        sb.append(", deviceOem=");
        sb.append(this.deviceOem);
        sb.append(", sdkVersion=");
        sb.append(this.sdkVersion);
        sb.append(", deviceSku=");
        return l.o(sb, this.deviceSku, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/MetricConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/MetricConfig;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<MetricConfig> serializer() {
            return MetricConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public MetricConfig(String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7 = Build.VERSION.RELEASE;
        str7.getClass();
        String str8 = Build.MODEL;
        str8.getClass();
        String str9 = Build.MANUFACTURER;
        str9.getClass();
        try {
            str6 = Build.SKU;
        } catch (Exception unused) {
            str6 = null;
        }
        str.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        this.project = str;
        this.appVersion = str2;
        this.userType = str3;
        this.environment = str4;
        this.platform = "app";
        this.operatingSystem = str5;
        this.osVersion = str7;
        this.deviceModel = str8;
        this.deviceOem = str9;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = str6;
    }
}
