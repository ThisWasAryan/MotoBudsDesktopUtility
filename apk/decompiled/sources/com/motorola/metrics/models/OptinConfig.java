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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006¨\u0006$"}, d2 = {"Lcom/motorola/metrics/models/OptinConfig;", "", "", "project", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "appVersion", "a", "userType", "m", "environment", "d", "optin", "i", "emailAddress", "c", "IOTSerialNumber", "g", "IOTModelID", "f", "", "deviceTs", "J", "b", "()J", "timeZone", "l", "extras", "e", "platform", "j", "operatingSystem", "h", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class OptinConfig {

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
    private final String emailAddress;

    @NotNull
    private final String environment;

    @Nullable
    private final String extras;

    @NotNull
    private final String operatingSystem;

    @NotNull
    private final String optin;

    @NotNull
    private final String platform;

    @NotNull
    private final String project;
    private final long timeZone;

    @NotNull
    private final String userType;

    public /* synthetic */ OptinConfig(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, long j2, String str9, String str10, String str11) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.a(i, 1023, OptinConfig$$serializer.INSTANCE.getB());
            throw null;
        }
        this.project = str;
        this.appVersion = str2;
        this.userType = str3;
        this.environment = str4;
        this.optin = str5;
        this.emailAddress = str6;
        this.IOTSerialNumber = str7;
        this.IOTModelID = str8;
        this.deviceTs = j;
        this.timeZone = j2;
        if ((i & 1024) == 0) {
            this.extras = null;
        } else {
            this.extras = str9;
        }
        this.platform = (i & 2048) == 0 ? "app" : str10;
        this.operatingSystem = (i & 4096) == 0 ? "Android" : str11;
    }

    public static final /* synthetic */ void n(OptinConfig optinConfig, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, optinConfig.project);
        compositeEncoder.t(serialDescriptor, 1, optinConfig.appVersion);
        compositeEncoder.t(serialDescriptor, 2, optinConfig.userType);
        compositeEncoder.t(serialDescriptor, 3, optinConfig.environment);
        compositeEncoder.t(serialDescriptor, 4, optinConfig.optin);
        compositeEncoder.t(serialDescriptor, 5, optinConfig.emailAddress);
        compositeEncoder.t(serialDescriptor, 6, optinConfig.IOTSerialNumber);
        compositeEncoder.t(serialDescriptor, 7, optinConfig.IOTModelID);
        compositeEncoder.D(serialDescriptor, 8, optinConfig.deviceTs);
        compositeEncoder.D(serialDescriptor, 9, optinConfig.timeZone);
        if (compositeEncoder.E(serialDescriptor) || optinConfig.extras != null) {
            compositeEncoder.l(serialDescriptor, 10, StringSerializer.a, optinConfig.extras);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(optinConfig.platform, "app")) {
            compositeEncoder.t(serialDescriptor, 11, optinConfig.platform);
        }
        if (!compositeEncoder.E(serialDescriptor) && Intrinsics.a(optinConfig.operatingSystem, "Android")) {
            return;
        }
        compositeEncoder.t(serialDescriptor, 12, optinConfig.operatingSystem);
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
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExtras() {
        return this.extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptinConfig)) {
            return false;
        }
        OptinConfig optinConfig = (OptinConfig) obj;
        return Intrinsics.a(this.project, optinConfig.project) && Intrinsics.a(this.appVersion, optinConfig.appVersion) && Intrinsics.a(this.userType, optinConfig.userType) && Intrinsics.a(this.environment, optinConfig.environment) && Intrinsics.a(this.optin, optinConfig.optin) && Intrinsics.a(this.emailAddress, optinConfig.emailAddress) && Intrinsics.a(this.IOTSerialNumber, optinConfig.IOTSerialNumber) && Intrinsics.a(this.IOTModelID, optinConfig.IOTModelID) && this.deviceTs == optinConfig.deviceTs && this.timeZone == optinConfig.timeZone && Intrinsics.a(this.extras, optinConfig.extras) && Intrinsics.a(this.platform, optinConfig.platform) && Intrinsics.a(this.operatingSystem, optinConfig.operatingSystem);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIOTModelID() {
        return this.IOTModelID;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getIOTSerialNumber() {
        return this.IOTSerialNumber;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final int hashCode() {
        int iB = l.b(l.b(l.e(this.IOTModelID, l.e(this.IOTSerialNumber, l.e(this.emailAddress, l.e(this.optin, l.e(this.environment, l.e(this.userType, l.e(this.appVersion, this.project.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.deviceTs), 31, this.timeZone);
        String str = this.extras;
        return this.operatingSystem.hashCode() + l.e(this.platform, (iB + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getOptin() {
        return this.optin;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getProject() {
        return this.project;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getTimeZone() {
        return this.timeZone;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OptinConfig(project=");
        sb.append(this.project);
        sb.append(", appVersion=");
        sb.append(this.appVersion);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(", environment=");
        sb.append(this.environment);
        sb.append(", optin=");
        sb.append(this.optin);
        sb.append(", emailAddress=");
        sb.append(this.emailAddress);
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
        sb.append(", platform=");
        sb.append(this.platform);
        sb.append(", operatingSystem=");
        return l.o(sb, this.operatingSystem, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OptinConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/OptinConfig;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<OptinConfig> serializer() {
            return OptinConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public OptinConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, long j2, String str9, String str10) {
        str.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str10.getClass();
        this.project = str;
        this.appVersion = str2;
        this.userType = str3;
        this.environment = str4;
        this.optin = str5;
        this.emailAddress = str6;
        this.IOTSerialNumber = str7;
        this.IOTModelID = str8;
        this.deviceTs = j;
        this.timeZone = j2;
        this.extras = str9;
        this.platform = "app";
        this.operatingSystem = str10;
    }
}
