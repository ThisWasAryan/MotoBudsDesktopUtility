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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u0007\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0002%$R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/motorola/metrics/models/AuthRequestV2;", "", "", "deviceId", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "project", "getProject", "appVersion", "getAppVersion", "userType", "getUserType", "platform", "getPlatform", "operatingSystem", "getOperatingSystem", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "motoDeviceId", "getMotoDeviceId", "", "tokenTs", "J", "getTokenTs", "()J", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class AuthRequestV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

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

    public /* synthetic */ AuthRequestV2(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, long j) {
        if (4111 != (i & 4111)) {
            PluginExceptionsKt.a(i, 4111, AuthRequestV2$$serializer.INSTANCE.getB());
            throw null;
        }
        this.deviceId = str;
        this.project = str2;
        this.appVersion = str3;
        this.userType = str4;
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
            Utils.c();
            this.osVersion = Build.VERSION.RELEASE;
        } else {
            this.osVersion = str7;
        }
        if ((i & 128) == 0) {
            String str13 = Build.MODEL;
            str13.getClass();
            this.deviceModel = str13;
        } else {
            this.deviceModel = str8;
        }
        if ((i & 256) == 0) {
            String str14 = Build.MANUFACTURER;
            str14.getClass();
            this.deviceOem = str14;
        } else {
            this.deviceOem = str9;
        }
        if ((i & 512) == 0) {
            this.sdkVersion = "01.00.00.41";
        } else {
            this.sdkVersion = str10;
        }
        if ((i & 1024) == 0) {
            this.deviceSku = Utils.f();
        } else {
            this.deviceSku = str11;
        }
        if ((i & 2048) == 0) {
            this.motoDeviceId = null;
        } else {
            this.motoDeviceId = str12;
        }
        this.tokenTs = j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    public static final /* synthetic */ void a(AuthRequestV2 authRequestV2, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, authRequestV2.deviceId);
        compositeEncoder.t(serialDescriptor, 1, authRequestV2.project);
        compositeEncoder.t(serialDescriptor, 2, authRequestV2.appVersion);
        compositeEncoder.t(serialDescriptor, 3, authRequestV2.userType);
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(authRequestV2.platform, "app")) {
            compositeEncoder.t(serialDescriptor, 4, authRequestV2.platform);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(authRequestV2.operatingSystem, "Android")) {
            compositeEncoder.t(serialDescriptor, 5, authRequestV2.operatingSystem);
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 6, authRequestV2.osVersion);
        } else {
            String str = authRequestV2.osVersion;
            Utils.c();
            if (!Intrinsics.a(str, Build.VERSION.RELEASE)) {
                compositeEncoder.t(serialDescriptor, 6, authRequestV2.osVersion);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 7, authRequestV2.deviceModel);
        } else {
            String str2 = authRequestV2.deviceModel;
            String str3 = Build.MODEL;
            str3.getClass();
            if (!Intrinsics.a(str2, str3)) {
                compositeEncoder.t(serialDescriptor, 7, authRequestV2.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 8, authRequestV2.deviceOem);
        } else {
            String str4 = authRequestV2.deviceOem;
            String str5 = Build.MANUFACTURER;
            str5.getClass();
            if (!Intrinsics.a(str4, str5)) {
                compositeEncoder.t(serialDescriptor, 8, authRequestV2.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(authRequestV2.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 9, authRequestV2.sdkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(authRequestV2.deviceSku, Utils.f())) {
            compositeEncoder.l(serialDescriptor, 10, StringSerializer.a, authRequestV2.deviceSku);
        }
        if (compositeEncoder.E(serialDescriptor) || authRequestV2.motoDeviceId != null) {
            compositeEncoder.l(serialDescriptor, 11, StringSerializer.a, authRequestV2.motoDeviceId);
        }
        compositeEncoder.D(serialDescriptor, 12, authRequestV2.tokenTs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthRequestV2)) {
            return false;
        }
        AuthRequestV2 authRequestV2 = (AuthRequestV2) obj;
        return Intrinsics.a(this.deviceId, authRequestV2.deviceId) && Intrinsics.a(this.project, authRequestV2.project) && Intrinsics.a(this.appVersion, authRequestV2.appVersion) && Intrinsics.a(this.userType, authRequestV2.userType) && Intrinsics.a(this.platform, authRequestV2.platform) && Intrinsics.a(this.operatingSystem, authRequestV2.operatingSystem) && Intrinsics.a(this.osVersion, authRequestV2.osVersion) && Intrinsics.a(this.deviceModel, authRequestV2.deviceModel) && Intrinsics.a(this.deviceOem, authRequestV2.deviceOem) && Intrinsics.a(this.sdkVersion, authRequestV2.sdkVersion) && Intrinsics.a(this.deviceSku, authRequestV2.deviceSku) && Intrinsics.a(this.motoDeviceId, authRequestV2.motoDeviceId) && this.tokenTs == authRequestV2.tokenTs;
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.appVersion, l.e(this.project, this.deviceId.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.motoDeviceId;
        return Long.hashCode(this.tokenTs) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AuthRequestV2(deviceId=" + this.deviceId + ", project=" + this.project + ", appVersion=" + this.appVersion + ", userType=" + this.userType + ", platform=" + this.platform + ", operatingSystem=" + this.operatingSystem + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", deviceOem=" + this.deviceOem + ", sdkVersion=" + this.sdkVersion + ", deviceSku=" + this.deviceSku + ", motoDeviceId=" + this.motoDeviceId + ", tokenTs=" + this.tokenTs + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/AuthRequestV2$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/AuthRequestV2;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<AuthRequestV2> serializer() {
            return AuthRequestV2$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public AuthRequestV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
        Utils.c();
        String str8 = Build.VERSION.RELEASE;
        String str9 = Build.MODEL;
        str9.getClass();
        String str10 = Build.MANUFACTURER;
        str10.getClass();
        String strF = Utils.f();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str8.getClass();
        this.deviceId = str;
        this.project = str2;
        this.appVersion = str3;
        this.userType = str4;
        this.platform = str5;
        this.operatingSystem = str6;
        this.osVersion = str8;
        this.deviceModel = str9;
        this.deviceOem = str10;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = strF;
        this.motoDeviceId = str7;
        this.tokenTs = j;
    }
}
