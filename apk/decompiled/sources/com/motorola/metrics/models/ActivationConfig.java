package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0015\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006¨\u0006 "}, d2 = {"Lcom/motorola/metrics/models/ActivationConfig;", "", "", "project", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "IOTSerialNumber", "f", "IOTModelID", "e", "", "deviceTs", "J", "b", "()J", "timeZone", "j", "extras", "d", "appVersion", "a", "userType", "k", "platform", "h", "operatingSystem", "g", "environment", "c", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ActivationConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String IOTModelID;

    @NotNull
    private final String IOTSerialNumber;

    @NotNull
    private final String appVersion;
    private final long deviceTs;

    @NotNull
    private final String environment;

    @NotNull
    private final String extras;

    @NotNull
    private final String operatingSystem;

    @NotNull
    private final String platform;

    @NotNull
    private final String project;
    private final long timeZone;

    @NotNull
    private final String userType;

    public /* synthetic */ ActivationConfig(int i, String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (1279 != (i & 1279)) {
            PluginExceptionsKt.a(i, 1279, ActivationConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.project = str;
        this.IOTSerialNumber = str2;
        this.IOTModelID = str3;
        this.deviceTs = j;
        this.timeZone = j2;
        this.extras = str4;
        this.appVersion = str5;
        this.userType = str6;
        if ((i & 256) == 0) {
            this.platform = "app";
        } else {
            this.platform = str7;
        }
        if ((i & 512) == 0) {
            this.operatingSystem = "Android";
        } else {
            this.operatingSystem = str8;
        }
        this.environment = str9;
    }

    public static final /* synthetic */ void l(ActivationConfig activationConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, activationConfig.project);
        compositeEncoder.t(serialDescriptor, 1, activationConfig.IOTSerialNumber);
        compositeEncoder.t(serialDescriptor, 2, activationConfig.IOTModelID);
        compositeEncoder.D(serialDescriptor, 3, activationConfig.deviceTs);
        compositeEncoder.D(serialDescriptor, 4, activationConfig.timeZone);
        compositeEncoder.t(serialDescriptor, 5, activationConfig.extras);
        compositeEncoder.t(serialDescriptor, 6, activationConfig.appVersion);
        compositeEncoder.t(serialDescriptor, 7, activationConfig.userType);
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(activationConfig.platform, "app")) {
            compositeEncoder.t(serialDescriptor, 8, activationConfig.platform);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(activationConfig.operatingSystem, "Android")) {
            compositeEncoder.t(serialDescriptor, 9, activationConfig.operatingSystem);
        }
        compositeEncoder.t(serialDescriptor, 10, activationConfig.environment);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getDeviceTs() {
        return this.deviceTs;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIOTModelID() {
        return this.IOTModelID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivationConfig)) {
            return false;
        }
        ActivationConfig activationConfig = (ActivationConfig) obj;
        return Intrinsics.a(this.project, activationConfig.project) && Intrinsics.a(this.IOTSerialNumber, activationConfig.IOTSerialNumber) && Intrinsics.a(this.IOTModelID, activationConfig.IOTModelID) && this.deviceTs == activationConfig.deviceTs && this.timeZone == activationConfig.timeZone && Intrinsics.a(this.extras, activationConfig.extras) && Intrinsics.a(this.appVersion, activationConfig.appVersion) && Intrinsics.a(this.userType, activationConfig.userType) && Intrinsics.a(this.platform, activationConfig.platform) && Intrinsics.a(this.operatingSystem, activationConfig.operatingSystem) && Intrinsics.a(this.environment, activationConfig.environment);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIOTSerialNumber() {
        return this.IOTSerialNumber;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final int hashCode() {
        return this.environment.hashCode() + l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.appVersion, l.e(this.extras, l.b(l.b(l.e(this.IOTModelID, l.e(this.IOTSerialNumber, this.project.hashCode() * 31, 31), 31), 31, this.deviceTs), 31, this.timeZone), 31), 31), 31), 31), 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getProject() {
        return this.project;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getTimeZone() {
        return this.timeZone;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivationConfig(project=");
        sb.append(this.project);
        sb.append(", IOTSerialNumber=");
        sb.append(this.IOTSerialNumber);
        sb.append(", IOTModelID=");
        sb.append(this.IOTModelID);
        sb.append(", deviceTs=");
        sb.append(this.deviceTs);
        sb.append(", timeZone=");
        sb.append(this.timeZone);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(", appVersion=");
        sb.append(this.appVersion);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", operatingSystem=");
        sb.append(this.operatingSystem);
        sb.append(", environment=");
        return l.o(sb, this.environment, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/ActivationConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/ActivationConfig;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<ActivationConfig> serializer() {
            return ActivationConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ActivationConfig(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, String str7, String str8) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str7.getClass();
        this.project = str;
        this.IOTSerialNumber = str2;
        this.IOTModelID = str3;
        this.deviceTs = j;
        this.timeZone = j2;
        this.extras = str4;
        this.appVersion = str5;
        this.userType = str6;
        this.platform = "app";
        this.operatingSystem = str7;
        this.environment = str8;
    }
}
