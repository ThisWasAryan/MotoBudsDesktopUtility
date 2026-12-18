package com.motorola.metrics.models;

import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.common.Utils;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\r\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0002)(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006R\u0017\u0010$\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/motorola/metrics/models/RegisterConfig;", "", "", "deviceId", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "project", "getProject", "appVersion", "getAppVersion", "environment", "getEnvironment", "userType", "getUserType", "platform", "getPlatform", "operatingSystem", "getOperatingSystem", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "", "last_updated_time", "Ljava/lang/Long;", "getLast_updated_time", "()Ljava/lang/Long;", "motoDeviceId", "getMotoDeviceId", "tokenTs", "J", "getTokenTs", "()J", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class RegisterConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String appVersion;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String deviceModel;

    @NotNull
    private final String deviceOem;

    @Nullable
    private final String deviceSku;

    @NotNull
    private final String environment;

    @Nullable
    private final Long last_updated_time;

    @Nullable
    private final String motoDeviceId;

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
    private final long tokenTs;

    @NotNull
    private final String userType;

    public /* synthetic */ RegisterConfig(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Long l, String str13, long j) {
        if (20511 != (i & 20511)) {
            PluginExceptionsKt.a(i, 20511, RegisterConfig$$serializer.INSTANCE.getB());
            throw null;
        }
        this.deviceId = str;
        this.project = str2;
        this.appVersion = str3;
        this.environment = str4;
        this.userType = str5;
        if ((i & 32) == 0) {
            this.platform = "app";
        } else {
            this.platform = str6;
        }
        if ((i & 64) == 0) {
            this.operatingSystem = "Android";
        } else {
            this.operatingSystem = str7;
        }
        if ((i & 128) == 0) {
            Utils.c();
            this.osVersion = Build.VERSION.RELEASE;
        } else {
            this.osVersion = str8;
        }
        if ((i & 256) == 0) {
            String str14 = Build.MODEL;
            str14.getClass();
            this.deviceModel = str14;
        } else {
            this.deviceModel = str9;
        }
        if ((i & 512) == 0) {
            String str15 = Build.MANUFACTURER;
            str15.getClass();
            this.deviceOem = str15;
        } else {
            this.deviceOem = str10;
        }
        if ((i & 1024) == 0) {
            this.sdkVersion = "01.00.00.41";
        } else {
            this.sdkVersion = str11;
        }
        this.deviceSku = (i & 2048) == 0 ? Utils.f() : str12;
        this.last_updated_time = l;
        if ((i & 8192) == 0) {
            this.motoDeviceId = null;
        } else {
            this.motoDeviceId = str13;
        }
        this.tokenTs = j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    public static final /* synthetic */ void a(RegisterConfig registerConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, registerConfig.deviceId);
        compositeEncoder.t(serialDescriptor, 1, registerConfig.project);
        compositeEncoder.t(serialDescriptor, 2, registerConfig.appVersion);
        compositeEncoder.t(serialDescriptor, 3, registerConfig.environment);
        compositeEncoder.t(serialDescriptor, 4, registerConfig.userType);
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(registerConfig.platform, "app")) {
            compositeEncoder.t(serialDescriptor, 5, registerConfig.platform);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(registerConfig.operatingSystem, "Android")) {
            compositeEncoder.t(serialDescriptor, 6, registerConfig.operatingSystem);
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 7, registerConfig.osVersion);
        } else {
            String str = registerConfig.osVersion;
            Utils.c();
            if (!Intrinsics.a(str, Build.VERSION.RELEASE)) {
                compositeEncoder.t(serialDescriptor, 7, registerConfig.osVersion);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 8, registerConfig.deviceModel);
        } else {
            String str2 = registerConfig.deviceModel;
            String str3 = Build.MODEL;
            str3.getClass();
            if (!Intrinsics.a(str2, str3)) {
                compositeEncoder.t(serialDescriptor, 8, registerConfig.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 9, registerConfig.deviceOem);
        } else {
            String str4 = registerConfig.deviceOem;
            String str5 = Build.MANUFACTURER;
            str5.getClass();
            if (!Intrinsics.a(str4, str5)) {
                compositeEncoder.t(serialDescriptor, 9, registerConfig.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(registerConfig.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 10, registerConfig.sdkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(registerConfig.deviceSku, Utils.f())) {
            compositeEncoder.l(serialDescriptor, 11, StringSerializer.a, registerConfig.deviceSku);
        }
        compositeEncoder.l(serialDescriptor, 12, LongSerializer.a, registerConfig.last_updated_time);
        if (compositeEncoder.E(serialDescriptor) || registerConfig.motoDeviceId != null) {
            compositeEncoder.l(serialDescriptor, 13, StringSerializer.a, registerConfig.motoDeviceId);
        }
        compositeEncoder.D(serialDescriptor, 14, registerConfig.tokenTs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterConfig)) {
            return false;
        }
        RegisterConfig registerConfig = (RegisterConfig) obj;
        return Intrinsics.a(this.deviceId, registerConfig.deviceId) && Intrinsics.a(this.project, registerConfig.project) && Intrinsics.a(this.appVersion, registerConfig.appVersion) && Intrinsics.a(this.environment, registerConfig.environment) && Intrinsics.a(this.userType, registerConfig.userType) && Intrinsics.a(this.platform, registerConfig.platform) && Intrinsics.a(this.operatingSystem, registerConfig.operatingSystem) && Intrinsics.a(this.osVersion, registerConfig.osVersion) && Intrinsics.a(this.deviceModel, registerConfig.deviceModel) && Intrinsics.a(this.deviceOem, registerConfig.deviceOem) && Intrinsics.a(this.sdkVersion, registerConfig.sdkVersion) && Intrinsics.a(this.deviceSku, registerConfig.deviceSku) && Intrinsics.a(this.last_updated_time, registerConfig.last_updated_time) && Intrinsics.a(this.motoDeviceId, registerConfig.motoDeviceId) && this.tokenTs == registerConfig.tokenTs;
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.environment, l.e(this.appVersion, l.e(this.project, this.deviceId.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.last_updated_time;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.motoDeviceId;
        return Long.hashCode(this.tokenTs) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "RegisterConfig(deviceId=" + this.deviceId + ", project=" + this.project + ", appVersion=" + this.appVersion + ", environment=" + this.environment + ", userType=" + this.userType + ", platform=" + this.platform + ", operatingSystem=" + this.operatingSystem + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", deviceOem=" + this.deviceOem + ", sdkVersion=" + this.sdkVersion + ", deviceSku=" + this.deviceSku + ", last_updated_time=" + this.last_updated_time + ", motoDeviceId=" + this.motoDeviceId + ", tokenTs=" + this.tokenTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/RegisterConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/RegisterConfig;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<RegisterConfig> serializer() {
            return RegisterConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public RegisterConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, String str8, long j) {
        Utils.c();
        String str9 = Build.VERSION.RELEASE;
        String str10 = Build.MODEL;
        str10.getClass();
        String str11 = Build.MANUFACTURER;
        str11.getClass();
        String strF = Utils.f();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str9.getClass();
        this.deviceId = str;
        this.project = str2;
        this.appVersion = str3;
        this.environment = str4;
        this.userType = str5;
        this.platform = str6;
        this.operatingSystem = str7;
        this.osVersion = str9;
        this.deviceModel = str10;
        this.deviceOem = str11;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = strF;
        this.last_updated_time = l;
        this.motoDeviceId = str8;
        this.tokenTs = j;
    }
}
