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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\"\b\u0081\b\u0018\u0000 32\u00020\u0001:\u000243R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u0019\u0010/\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u0017\u00101\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u0010\u0017¨\u00065"}, d2 = {"Lcom/motorola/metrics/models/OptinPayload;", "", "", "deviceId", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "project", "getProject", "optin", "getOptin", "emailAddress", "getEmailAddress", "IOTSerialNumber", "getIOTSerialNumber", "IOTModelID", "getIOTModelID", "", "deviceTs", "J", "getDeviceTs", "()J", "timeZone", "getTimeZone", "extras", "getExtras", "appVersion", "getAppVersion", "userType", "getUserType", "setUserType", "platform", "getPlatform", "operatingSystem", "getOperatingSystem", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "motoDeviceId", "getMotoDeviceId", "tokenTs", "getTokenTs", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class OptinPayload {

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
    private final String emailAddress;

    @NotNull
    private final String extras;

    @Nullable
    private final String motoDeviceId;

    @NotNull
    private final String operatingSystem;

    @NotNull
    private final String optin;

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

    public /* synthetic */ OptinPayload(int i, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, long j3) {
        String str18;
        String str19;
        String str20;
        if (532479 != (i & 532479)) {
            PluginExceptionsKt.a(i, 532479, OptinPayload$$serializer.INSTANCE.getB());
            throw null;
        }
        this.deviceId = str;
        this.project = str2;
        this.optin = str3;
        this.emailAddress = str4;
        this.IOTSerialNumber = str5;
        this.IOTModelID = str6;
        this.deviceTs = j;
        this.timeZone = j2;
        this.extras = str7;
        this.appVersion = str8;
        this.userType = str9;
        this.platform = str10;
        this.operatingSystem = str11;
        if ((i & 8192) == 0) {
            Utils.c();
            str18 = Build.VERSION.RELEASE;
        } else {
            str18 = str12;
        }
        this.osVersion = str18;
        if ((i & 16384) == 0) {
            str19 = Build.MODEL;
            str19.getClass();
        } else {
            str19 = str13;
        }
        this.deviceModel = str19;
        if ((32768 & i) == 0) {
            str20 = Build.MANUFACTURER;
            str20.getClass();
        } else {
            str20 = str14;
        }
        this.deviceOem = str20;
        this.sdkVersion = (65536 & i) == 0 ? "01.00.00.41" : str15;
        this.deviceSku = (131072 & i) == 0 ? Utils.f() : str16;
        this.motoDeviceId = (i & 262144) == 0 ? "" : str17;
        this.tokenTs = j3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0082  */
    /* JADX WARN: Code duplicated, block: B:19:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0067  */
    public static final /* synthetic */ void a(OptinPayload optinPayload, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, optinPayload.deviceId);
        compositeEncoder.t(serialDescriptor, 1, optinPayload.project);
        compositeEncoder.t(serialDescriptor, 2, optinPayload.optin);
        compositeEncoder.t(serialDescriptor, 3, optinPayload.emailAddress);
        compositeEncoder.t(serialDescriptor, 4, optinPayload.IOTSerialNumber);
        compositeEncoder.t(serialDescriptor, 5, optinPayload.IOTModelID);
        compositeEncoder.D(serialDescriptor, 6, optinPayload.deviceTs);
        compositeEncoder.D(serialDescriptor, 7, optinPayload.timeZone);
        compositeEncoder.t(serialDescriptor, 8, optinPayload.extras);
        compositeEncoder.t(serialDescriptor, 9, optinPayload.appVersion);
        compositeEncoder.t(serialDescriptor, 10, optinPayload.userType);
        compositeEncoder.t(serialDescriptor, 11, optinPayload.platform);
        compositeEncoder.t(serialDescriptor, 12, optinPayload.operatingSystem);
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 13, optinPayload.osVersion);
        } else {
            String str = optinPayload.osVersion;
            Utils.c();
            if (!Intrinsics.a(str, Build.VERSION.RELEASE)) {
                compositeEncoder.t(serialDescriptor, 13, optinPayload.osVersion);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 14, optinPayload.deviceModel);
        } else {
            String str2 = optinPayload.deviceModel;
            String str3 = Build.MODEL;
            str3.getClass();
            if (!Intrinsics.a(str2, str3)) {
                compositeEncoder.t(serialDescriptor, 14, optinPayload.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 15, optinPayload.deviceOem);
        } else {
            String str4 = optinPayload.deviceOem;
            String str5 = Build.MANUFACTURER;
            str5.getClass();
            if (!Intrinsics.a(str4, str5)) {
                compositeEncoder.t(serialDescriptor, 15, optinPayload.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(optinPayload.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 16, optinPayload.sdkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(optinPayload.deviceSku, Utils.f())) {
            compositeEncoder.l(serialDescriptor, 17, StringSerializer.a, optinPayload.deviceSku);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(optinPayload.motoDeviceId, "")) {
            compositeEncoder.l(serialDescriptor, 18, StringSerializer.a, optinPayload.motoDeviceId);
        }
        compositeEncoder.D(serialDescriptor, 19, optinPayload.tokenTs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptinPayload)) {
            return false;
        }
        OptinPayload optinPayload = (OptinPayload) obj;
        return Intrinsics.a(this.deviceId, optinPayload.deviceId) && Intrinsics.a(this.project, optinPayload.project) && Intrinsics.a(this.optin, optinPayload.optin) && Intrinsics.a(this.emailAddress, optinPayload.emailAddress) && Intrinsics.a(this.IOTSerialNumber, optinPayload.IOTSerialNumber) && Intrinsics.a(this.IOTModelID, optinPayload.IOTModelID) && this.deviceTs == optinPayload.deviceTs && this.timeZone == optinPayload.timeZone && Intrinsics.a(this.extras, optinPayload.extras) && Intrinsics.a(this.appVersion, optinPayload.appVersion) && Intrinsics.a(this.userType, optinPayload.userType) && Intrinsics.a(this.platform, optinPayload.platform) && Intrinsics.a(this.operatingSystem, optinPayload.operatingSystem) && Intrinsics.a(this.osVersion, optinPayload.osVersion) && Intrinsics.a(this.deviceModel, optinPayload.deviceModel) && Intrinsics.a(this.deviceOem, optinPayload.deviceOem) && Intrinsics.a(this.sdkVersion, optinPayload.sdkVersion) && Intrinsics.a(this.deviceSku, optinPayload.deviceSku) && Intrinsics.a(this.motoDeviceId, optinPayload.motoDeviceId) && this.tokenTs == optinPayload.tokenTs;
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.appVersion, l.e(this.extras, l.b(l.b(l.e(this.IOTModelID, l.e(this.IOTSerialNumber, l.e(this.emailAddress, l.e(this.optin, l.e(this.project, this.deviceId.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.deviceTs), 31, this.timeZone), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.motoDeviceId;
        return Long.hashCode(this.tokenTs) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OptinPayload(deviceId=" + this.deviceId + ", project=" + this.project + ", optin=" + this.optin + ", emailAddress=" + this.emailAddress + ", IOTSerialNumber=" + this.IOTSerialNumber + ", IOTModelID=" + this.IOTModelID + ", deviceTs=" + this.deviceTs + ", timeZone=" + this.timeZone + ", extras=" + this.extras + ", appVersion=" + this.appVersion + ", userType=" + this.userType + ", platform=" + this.platform + ", operatingSystem=" + this.operatingSystem + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", deviceOem=" + this.deviceOem + ", sdkVersion=" + this.sdkVersion + ", deviceSku=" + this.deviceSku + ", motoDeviceId=" + this.motoDeviceId + ", tokenTs=" + this.tokenTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OptinPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/OptinPayload;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<OptinPayload> serializer() {
            return OptinPayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public OptinPayload(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, String str7, String str8, String str9, String str10, String str11, String str12, long j3) {
        Utils.c();
        String str13 = Build.VERSION.RELEASE;
        String str14 = Build.MODEL;
        str14.getClass();
        String str15 = Build.MANUFACTURER;
        str15.getClass();
        String strF = Utils.f();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str13.getClass();
        this.deviceId = str;
        this.project = str2;
        this.optin = str3;
        this.emailAddress = str4;
        this.IOTSerialNumber = str5;
        this.IOTModelID = str6;
        this.deviceTs = j;
        this.timeZone = j2;
        this.extras = str7;
        this.appVersion = str8;
        this.userType = str9;
        this.platform = str10;
        this.operatingSystem = str11;
        this.osVersion = str13;
        this.deviceModel = str14;
        this.deviceOem = str15;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = strF;
        this.motoDeviceId = str12;
        this.tokenTs = j3;
    }
}
