package com.motorola.metrics.models;

import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import com.motorola.metrics.common.Utils;
import defpackage.l;
import defpackage.v5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\b\u0081\b\u0018\u0000 )2\u00020\u0001:\u0002*)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006¨\u0006+"}, d2 = {"Lcom/motorola/metrics/models/MetricsPayload;", "", "", "deviceId", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "", "Lcom/motorola/metrics/models/MetricItem;", "metrics", "Ljava/util/List;", "getMetrics", "()Ljava/util/List;", "lastUpdateDate", "getLastUpdateDate", "requestId", "getRequestId", "requestType", "getRequestType", "project", "getProject", "appVersion", "getAppVersion", "userType", "getUserType", "platform", "getPlatform", "operatingSystem", "getOperatingSystem", "osVersion", "getOsVersion", "deviceModel", "getDeviceModel", "deviceOem", "getDeviceOem", "sdkVersion", "getSdkVersion", "deviceSku", "getDeviceSku", "motoDeviceId", "getMotoDeviceId", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class MetricsPayload {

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
    private final String lastUpdateDate;

    @NotNull
    private final List<MetricItem> metrics;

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
    private final String requestId;

    @NotNull
    private final String requestType;

    @NotNull
    private final String sdkVersion;

    @NotNull
    private final String userType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.a(LazyThreadSafetyMode.f, new v5(28)), null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    public /* synthetic */ MetricsPayload(int i, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String str16;
        String str17;
        if (2047 != (i & 2047)) {
            PluginExceptionsKt.a(i, 2047, MetricsPayload$$serializer.INSTANCE.getB());
            throw null;
        }
        this.deviceId = str;
        this.metrics = list;
        this.lastUpdateDate = str2;
        this.requestId = str3;
        this.requestType = str4;
        this.project = str5;
        this.appVersion = str6;
        this.userType = str7;
        this.platform = str8;
        this.operatingSystem = str9;
        this.osVersion = str10;
        if ((i & 2048) == 0) {
            str16 = Build.MODEL;
            str16.getClass();
        } else {
            str16 = str11;
        }
        this.deviceModel = str16;
        if ((i & 4096) == 0) {
            str17 = Build.MANUFACTURER;
            str17.getClass();
        } else {
            str17 = str12;
        }
        this.deviceOem = str17;
        this.sdkVersion = (i & 8192) == 0 ? "01.00.00.41" : str13;
        this.deviceSku = (i & 16384) == 0 ? Utils.f() : str14;
        if ((i & LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE) == 0) {
            this.motoDeviceId = null;
        } else {
            this.motoDeviceId = str15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0063  */
    public static final /* synthetic */ void b(MetricsPayload metricsPayload, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        compositeEncoder.t(serialDescriptor, 0, metricsPayload.deviceId);
        compositeEncoder.y(serialDescriptor, 1, (SerializationStrategy) lazyArr[1].getValue(), metricsPayload.metrics);
        compositeEncoder.t(serialDescriptor, 2, metricsPayload.lastUpdateDate);
        compositeEncoder.t(serialDescriptor, 3, metricsPayload.requestId);
        compositeEncoder.t(serialDescriptor, 4, metricsPayload.requestType);
        compositeEncoder.t(serialDescriptor, 5, metricsPayload.project);
        compositeEncoder.t(serialDescriptor, 6, metricsPayload.appVersion);
        compositeEncoder.t(serialDescriptor, 7, metricsPayload.userType);
        compositeEncoder.t(serialDescriptor, 8, metricsPayload.platform);
        compositeEncoder.t(serialDescriptor, 9, metricsPayload.operatingSystem);
        compositeEncoder.t(serialDescriptor, 10, metricsPayload.osVersion);
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 11, metricsPayload.deviceModel);
        } else {
            String str = metricsPayload.deviceModel;
            String str2 = Build.MODEL;
            str2.getClass();
            if (!Intrinsics.a(str, str2)) {
                compositeEncoder.t(serialDescriptor, 11, metricsPayload.deviceModel);
            }
        }
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.t(serialDescriptor, 12, metricsPayload.deviceOem);
        } else {
            String str3 = metricsPayload.deviceOem;
            String str4 = Build.MANUFACTURER;
            str4.getClass();
            if (!Intrinsics.a(str3, str4)) {
                compositeEncoder.t(serialDescriptor, 12, metricsPayload.deviceOem);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metricsPayload.sdkVersion, "01.00.00.41")) {
            compositeEncoder.t(serialDescriptor, 13, metricsPayload.sdkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(metricsPayload.deviceSku, Utils.f())) {
            compositeEncoder.l(serialDescriptor, 14, StringSerializer.a, metricsPayload.deviceSku);
        }
        if (!compositeEncoder.E(serialDescriptor) && metricsPayload.motoDeviceId == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 15, StringSerializer.a, metricsPayload.motoDeviceId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricsPayload)) {
            return false;
        }
        MetricsPayload metricsPayload = (MetricsPayload) obj;
        return Intrinsics.a(this.deviceId, metricsPayload.deviceId) && Intrinsics.a(this.metrics, metricsPayload.metrics) && Intrinsics.a(this.lastUpdateDate, metricsPayload.lastUpdateDate) && Intrinsics.a(this.requestId, metricsPayload.requestId) && Intrinsics.a(this.requestType, metricsPayload.requestType) && Intrinsics.a(this.project, metricsPayload.project) && Intrinsics.a(this.appVersion, metricsPayload.appVersion) && Intrinsics.a(this.userType, metricsPayload.userType) && Intrinsics.a(this.platform, metricsPayload.platform) && Intrinsics.a(this.operatingSystem, metricsPayload.operatingSystem) && Intrinsics.a(this.osVersion, metricsPayload.osVersion) && Intrinsics.a(this.deviceModel, metricsPayload.deviceModel) && Intrinsics.a(this.deviceOem, metricsPayload.deviceOem) && Intrinsics.a(this.sdkVersion, metricsPayload.sdkVersion) && Intrinsics.a(this.deviceSku, metricsPayload.deviceSku) && Intrinsics.a(this.motoDeviceId, metricsPayload.motoDeviceId);
    }

    public final int hashCode() {
        int iE = l.e(this.sdkVersion, l.e(this.deviceOem, l.e(this.deviceModel, l.e(this.osVersion, l.e(this.operatingSystem, l.e(this.platform, l.e(this.userType, l.e(this.appVersion, l.e(this.project, l.e(this.requestType, l.e(this.requestId, l.e(this.lastUpdateDate, l.f(this.metrics, this.deviceId.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.deviceSku;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.motoDeviceId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MetricsPayload(deviceId=");
        sb.append(this.deviceId);
        sb.append(", metrics=");
        sb.append(this.metrics);
        sb.append(", lastUpdateDate=");
        sb.append(this.lastUpdateDate);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(", requestType=");
        sb.append(this.requestType);
        sb.append(", project=");
        sb.append(this.project);
        sb.append(", appVersion=");
        sb.append(this.appVersion);
        sb.append(", userType=");
        sb.append(this.userType);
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
        sb.append(this.deviceSku);
        sb.append(", motoDeviceId=");
        return l.o(sb, this.motoDeviceId, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/MetricsPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/MetricsPayload;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<MetricsPayload> serializer() {
            return MetricsPayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public MetricsPayload(String str, ArrayList arrayList, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        String str11 = Build.VERSION.RELEASE;
        String str12 = Build.MODEL;
        str12.getClass();
        String str13 = Build.MANUFACTURER;
        str13.getClass();
        String strF = Utils.f();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str11.getClass();
        this.deviceId = str;
        this.metrics = arrayList;
        this.lastUpdateDate = str2;
        this.requestId = str3;
        this.requestType = str4;
        this.project = str5;
        this.appVersion = str6;
        this.userType = str7;
        this.platform = str8;
        this.operatingSystem = str9;
        this.osVersion = str11;
        this.deviceModel = str12;
        this.deviceOem = str13;
        this.sdkVersion = "01.00.00.41";
        this.deviceSku = strF;
        this.motoDeviceId = str10;
    }
}
