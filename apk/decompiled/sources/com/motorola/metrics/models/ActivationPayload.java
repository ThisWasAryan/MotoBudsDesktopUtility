package com.motorola.metrics.models;

import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import com.motorola.metrics.common.Utils;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b&\b\u0081\b\u0018\u0000 /2\u00020\u0001:\u00020/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u0017\u0010-\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b.\u0010\u000f¨\u00061"}, d2 = {"Lcom/motorola/metrics/models/ActivationPayload;", "", "", "project", "Ljava/lang/String;", "getProject", "()Ljava/lang/String;", "IOTSerialNumber", "getIOTSerialNumber", "IOTModelID", "getIOTModelID", "", "deviceTs", "J", "getDeviceTs", "()J", "timeZone", "getTimeZone", "deviceId", "getDeviceId", "setDeviceId", "(Ljava/lang/String;)V", "appVersion", "getAppVersion", "userType", "getUserType", "setUserType", "platform", "getPlatform", "operatingSystem", "getOperatingSystem", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "motoDeviceId", "getMotoDeviceId", "extras", "getExtras", "tokenTs", "getTokenTs", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class ActivationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String IOTModelID;

    @NotNull
    private final String IOTSerialNumber;

    @NotNull
    private final String appVersion;

    @NotNull
    private String deviceId;

    @NotNull
    private final String deviceModel;

    @NotNull
    private final String deviceOem;

    @Nullable
    private final String deviceSku;
    private final long deviceTs;

    @NotNull
    private final String extras;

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
    private final long timeZone;
    private final long tokenTs;

    @NotNull
    private String userType;

    public /* synthetic */ ActivationPayload(int i, String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, long j3) {
        String str16;
        String str17;
        String str18;
        if (197631 != (i & 197631)) {
            PluginExceptionsKt.a(i, 197631, ActivationPayload$$serializer.INSTANCE.getB());
            throw null;
        }
        this.project = str;
        this.IOTSerialNumber = str2;
        this.IOTModelID = str3;
        this.deviceTs = j;
        this.timeZone = j2;
        this.deviceId = str4;
        this.appVersion = str5;
        this.userType = str6;
        this.platform = str7;
        this.operatingSystem = str8;
        if ((i & 1024) == 0) {
            Utils.c();
            str16 = Build.VERSION.RELEASE;
        } else {
            str16 = str9;
        }
        this.osVersion = str16;
        if ((i & 2048) == 0) {
            str17 = Build.MODEL;
            str17.getClass();
        } else {
            str17 = str10;
        }
        this.deviceModel = str17;
        if ((i & 4096) == 0) {
            str18 = Build.MANUFACTURER;
            str18.getClass();
        } else {
            str18 = str11;
        }
        this.deviceOem = str18;
        this.sdkVersion = (i & 8192) == 0 ? "01.00.00.41" : str12;
        this.deviceSku = (i & 16384) == 0 ? Utils.f() : str13;
        if ((i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
            this.motoDeviceId = null;
        } else {
            this.motoDeviceId = str14;
        }
        this.extras = str15;
        this.tokenTs = j3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0052  */
    public static final /* synthetic */ void a(ActivationPayload activationPayload, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, activationPayload.project);
        compositeEncoder.t(serialDescriptor, 1, activationPayload.IOTSerialNumber);
        compositeEncoder.t(serialDescriptor, 2, activationPayload.IOTModelID);
        compositeEncoder.D(serialDescriptor, 3, activationPayload.deviceTs);
        compositeEncoder.D(serialDescriptor, 4, activationPayload.timeZone);
        compositeEncoder.t(serialDescriptor, 5, activationPayload.deviceId);
        compositeEncoder.t(serialDescriptor, 6, activationPayload.appVersion);
        compositeEncoder.t(serialDescriptor, 7, activationPayload.userType);
        compositeEncoder.t(serialDescriptor, 8, activationPayload.platform);
        compositeEncoder.t(serialDescriptor, 9, activationPayload.operatingSystem);
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 10, activationPayload.osVersion);
        } else {
            String str = activationPayload.osVersion;
            Utils.c();
            if (!Intrinsics.a(str, Build.VERSION.RELEASE)) {
                compositeEncoder.t(serialDescriptor, 10, activationPayload.osVersion);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 11, activationPayload.deviceModel);
        } else {
            String str2 = activationPayload.deviceModel;
            String str3 = Build.MODEL;
            str3.getClass();
            if (!Intrinsics.a(str2, str3)) {
                compositeEncoder.t(serialDescriptor, 11, activationPayload.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 12, activationPayload.deviceOem);
        } else {
            String str4 = activationPayload.deviceOem;
            String str5 = Build.MANUFACTURER;
            str5.getClass();
            if (!Intrinsics.a(str4, str5)) {
                compositeEncoder.t(serialDescriptor, 12, activationPayload.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(activationPayload.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 13, activationPayload.sdkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(activationPayload.deviceSku, Utils.f())) {
            compositeEncoder.l(serialDescriptor, 14, StringSerializer.a, activationPayload.deviceSku);
        }
        if (compositeEncoder.E(serialDescriptor) || activationPayload.motoDeviceId != null) {
            compositeEncoder.l(serialDescriptor, 15, StringSerializer.a, activationPayload.motoDeviceId);
        }
        compositeEncoder.t(serialDescriptor, 16, activationPayload.extras);
        compositeEncoder.D(serialDescriptor, 17, activationPayload.tokenTs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivationPayload)) {
            return false;
        }
        ActivationPayload activationPayload = (ActivationPayload) obj;
        return Intrinsics.a(this.project, activationPayload.project) && Intrinsics.a(this.IOTSerialNumber, activationPayload.IOTSerialNumber) && Intrinsics.a(this.IOTModelID, activationPayload.IOTModelID) && this.deviceTs == activationPayload.deviceTs && this.timeZone == activationPayload.timeZone && Intrinsics.a(this.deviceId, activationPayload.deviceId) && Intrinsics.a(this.appVersion, activationPayload.appVersion) && Intrinsics.a(this.userType, activationPayload.userType) && Intrinsics.a(this.platform, activationPayload.platform) && Intrinsics.a(this.operatingSystem, activationPayload.operatingSystem) && Intrinsics.a(this.osVersion, activationPayload.osVersion) && Intrinsics.a(this.deviceModel, activationPayload.deviceModel) && Intrinsics.a(this.deviceOem, activationPayload.deviceOem) && Intrinsics.a(this.sdkVersion, activationPayload.sdkVersion) && Intrinsics.a(this.deviceSku, activationPayload.deviceSku) && Intrinsics.a(this.motoDeviceId, activationPayload.motoDeviceId) && Intrinsics.a(this.extras, activationPayload.extras) && this.tokenTs == activationPayload.tokenTs;
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.appVersion, l.e(this.deviceId, l.b(l.b(l.e(this.IOTModelID, l.e(this.IOTSerialNumber, this.project.hashCode() * 31, 31), 31), 31, this.deviceTs), 31, this.timeZone), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.motoDeviceId;
        return Long.hashCode(this.tokenTs) + l.e(this.extras, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "ActivationPayload(project=" + this.project + ", IOTSerialNumber=" + this.IOTSerialNumber + ", IOTModelID=" + this.IOTModelID + ", deviceTs=" + this.deviceTs + ", timeZone=" + this.timeZone + ", deviceId=" + this.deviceId + ", appVersion=" + this.appVersion + ", userType=" + this.userType + ", platform=" + this.platform + ", operatingSystem=" + this.operatingSystem + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", deviceOem=" + this.deviceOem + ", sdkVersion=" + this.sdkVersion + ", deviceSku=" + this.deviceSku + ", motoDeviceId=" + this.motoDeviceId + ", extras=" + this.extras + ", tokenTs=" + this.tokenTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/ActivationPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/ActivationPayload;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<ActivationPayload> serializer() {
            return ActivationPayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ActivationPayload(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j3) {
        Utils.c();
        String str11 = Build.VERSION.RELEASE;
        String str12 = Build.MODEL;
        str12.getClass();
        String str13 = Build.MANUFACTURER;
        str13.getClass();
        String strF = Utils.f();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str11.getClass();
        str10.getClass();
        this.project = str;
        this.IOTSerialNumber = str2;
        this.IOTModelID = str3;
        this.deviceTs = j;
        this.timeZone = j2;
        this.deviceId = str4;
        this.appVersion = str5;
        this.userType = str6;
        this.platform = str7;
        this.operatingSystem = str8;
        this.osVersion = str11;
        this.deviceModel = str12;
        this.deviceOem = str13;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = strF;
        this.motoDeviceId = str9;
        this.extras = str10;
        this.tokenTs = j3;
    }
}
