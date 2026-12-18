package com.motorola.otalib.main.checkUpdate;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.main.PublicUtilityMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 N2\u00020\u0001:\u0002NOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B¿\u0002\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b\u0002\u0010*R\u001c\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0007\u0010+\u0012\u0004\b,\u0010\u0003R\u001c\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\b\u0010+\u0012\u0004\b-\u0010\u0003R\u001c\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\n\u0010.\u0012\u0004\b/\u0010\u0003R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000b\u0010+\u0012\u0004\b0\u0010\u0003R\u001c\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010+\u0012\u0004\b1\u0010\u0003R\u001c\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\r\u0010+\u0012\u0004\b2\u0010\u0003R\u001c\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000e\u0010+\u0012\u0004\b3\u0010\u0003R\u001c\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u0010+\u0012\u0004\b4\u0010\u0003R\u001c\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0010\u0010+\u0012\u0004\b5\u0010\u0003R\u001c\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010+\u0012\u0004\b6\u0010\u0003R\u001c\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u00107\u0012\u0004\b8\u0010\u0003R\u001c\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00107\u0012\u0004\b9\u0010\u0003R\u001c\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0015\u00107\u0012\u0004\b:\u0010\u0003R\u001c\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0016\u00107\u0012\u0004\b;\u0010\u0003R\u001c\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0017\u00107\u0012\u0004\b<\u0010\u0003R\u001c\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0018\u00107\u0012\u0004\b=\u0010\u0003R\u001c\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u0010>\u0012\u0004\b?\u0010\u0003R\u001c\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001a\u0010.\u0012\u0004\b@\u0010\u0003R\u001c\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001b\u0010+\u0012\u0004\bA\u0010\u0003R\u001c\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001c\u0010+\u0012\u0004\bB\u0010\u0003R\u001c\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001d\u0010+\u0012\u0004\bC\u0010\u0003R\u001c\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001e\u0010+\u0012\u0004\bD\u0010\u0003R\u001c\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001f\u0010+\u0012\u0004\bE\u0010\u0003R\u001c\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b \u0010+\u0012\u0004\bF\u0010\u0003R\u001c\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b!\u0010+\u0012\u0004\bG\u0010\u0003R\u001c\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\"\u0010+\u0012\u0004\bH\u0010\u0003R\u001c\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b#\u0010+\u0012\u0004\bI\u0010\u0003R\u001c\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b$\u0010+\u0012\u0004\bJ\u0010\u0003R\u001c\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b%\u0010+\u0012\u0004\bK\u0010\u0003R\u001c\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b&\u0010+\u0012\u0004\bL\u0010\u0003R\u001c\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b'\u0010+\u0012\u0004\bM\u0010\u0003¨\u0006P"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "", "<init>", "()V", "", "seen0", "", "primaryKey", "accsSerialNumber", "", "sourceVersion", "sourceSha1", "internalName", "manufacturer", "colorId", "modelId", "product", "contextKey", "", "isPRCDevice", "isProductionDevice", "forceDownload", "forceInstall", "allowOnRoaming", "allowOverMeteredNetwork", "downloadSpeedInMBPS", "assetVersion", "mccmnc", "mccmnc2", "imei", "imei2", "triggeredBy", "carrier", "provisionedTime", "apkPackageName", "apkVersion", "otaLibVersion", "mobileModel", "userLanguage", "deviceClass", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Ljava/lang/String;", "getPrimaryKey$annotations", "getAccsSerialNumber$annotations", "J", "getSourceVersion$annotations", "getSourceSha1$annotations", "getInternalName$annotations", "getManufacturer$annotations", "getColorId$annotations", "getModelId$annotations", "getProduct$annotations", "getContextKey$annotations", "Z", "isPRCDevice$annotations", "isProductionDevice$annotations", "getForceDownload$annotations", "getForceInstall$annotations", "getAllowOnRoaming$annotations", "getAllowOverMeteredNetwork$annotations", "I", "getDownloadSpeedInMBPS$annotations", "getAssetVersion$annotations", "getMccmnc$annotations", "getMccmnc2$annotations", "getImei$annotations", "getImei2$annotations", "getTriggeredBy$annotations", "getCarrier$annotations", "getProvisionedTime$annotations", "getApkPackageName$annotations", "getApkVersion$annotations", "getOtaLibVersion$annotations", "getMobileModel$annotations", "getUserLanguage$annotations", "getDeviceClass$annotations", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final class CheckRequestObj {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private String accsSerialNumber;
    private boolean allowOnRoaming;
    private boolean allowOverMeteredNetwork;

    @NotNull
    private String apkPackageName;

    @NotNull
    private String apkVersion;
    private long assetVersion;

    @NotNull
    private String carrier;

    @NotNull
    private String colorId;

    @NotNull
    private String contextKey;

    @NotNull
    private String deviceClass;
    private int downloadSpeedInMBPS;
    private boolean forceDownload;
    private boolean forceInstall;

    @NotNull
    private String imei;

    @NotNull
    private String imei2;

    @NotNull
    private String internalName;
    private boolean isPRCDevice;
    private boolean isProductionDevice;

    @NotNull
    private String manufacturer;

    @NotNull
    private String mccmnc;

    @NotNull
    private String mccmnc2;

    @NotNull
    private String mobileModel;

    @NotNull
    private String modelId;

    @NotNull
    private String otaLibVersion;

    @NotNull
    private String primaryKey;

    @NotNull
    private String product;

    @NotNull
    private String provisionedTime;

    @Nullable
    private String sourceSha1;
    private long sourceVersion;

    @NotNull
    private String triggeredBy;

    @NotNull
    private String userLanguage;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        @NotNull
        public final KSerializer<CheckRequestObj> serializer() {
            return CheckRequestObj$$serializer.a;
        }
    }

    public /* synthetic */ CheckRequestObj(int i, String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, long j2, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.primaryKey = "";
        } else {
            this.primaryKey = str;
        }
        if ((i & 2) == 0) {
            this.accsSerialNumber = "";
        } else {
            this.accsSerialNumber = str2;
        }
        if ((i & 4) == 0) {
            this.sourceVersion = 0L;
        } else {
            this.sourceVersion = j;
        }
        if ((i & 8) == 0) {
            this.sourceSha1 = null;
        } else {
            this.sourceSha1 = str3;
        }
        if ((i & 16) == 0) {
            this.internalName = "";
        } else {
            this.internalName = str4;
        }
        if ((i & 32) == 0) {
            this.manufacturer = "Motorola";
        } else {
            this.manufacturer = str5;
        }
        if ((i & 64) == 0) {
            this.colorId = "";
        } else {
            this.colorId = str6;
        }
        if ((i & 128) == 0) {
            this.modelId = "";
        } else {
            this.modelId = str7;
        }
        if ((i & 256) == 0) {
            this.product = "";
        } else {
            this.product = str8;
        }
        if ((i & 512) == 0) {
            this.contextKey = "";
        } else {
            this.contextKey = str9;
        }
        if ((i & 1024) == 0) {
            this.isPRCDevice = false;
        } else {
            this.isPRCDevice = z;
        }
        this.isProductionDevice = (i & 2048) == 0 ? true : z2;
        if ((i & 4096) == 0) {
            this.forceDownload = false;
        } else {
            this.forceDownload = z3;
        }
        if ((i & 8192) == 0) {
            this.forceInstall = false;
        } else {
            this.forceInstall = z4;
        }
        if ((i & 16384) == 0) {
            this.allowOnRoaming = false;
        } else {
            this.allowOnRoaming = z5;
        }
        if ((32768 & i) == 0) {
            this.allowOverMeteredNetwork = false;
        } else {
            this.allowOverMeteredNetwork = z6;
        }
        if ((65536 & i) == 0) {
            this.downloadSpeedInMBPS = 0;
        } else {
            this.downloadSpeedInMBPS = i2;
        }
        if ((131072 & i) == 0) {
            this.assetVersion = 0L;
        } else {
            this.assetVersion = j2;
        }
        if ((262144 & i) == 0) {
            this.mccmnc = "";
        } else {
            this.mccmnc = str10;
        }
        if ((524288 & i) == 0) {
            this.mccmnc2 = "";
        } else {
            this.mccmnc2 = str11;
        }
        if ((1048576 & i) == 0) {
            this.imei = "";
        } else {
            this.imei = str12;
        }
        if ((2097152 & i) == 0) {
            this.imei2 = "";
        } else {
            this.imei2 = str13;
        }
        this.triggeredBy = (4194304 & i) == 0 ? "user" : str14;
        this.carrier = (8388608 & i) == 0 ? "0" : str15;
        if ((16777216 & i) == 0) {
            this.provisionedTime = "";
        } else {
            this.provisionedTime = str16;
        }
        if ((33554432 & i) == 0) {
            this.apkPackageName = "";
        } else {
            this.apkPackageName = str17;
        }
        if ((67108864 & i) == 0) {
            this.apkVersion = "";
        } else {
            this.apkVersion = str18;
        }
        this.otaLibVersion = (134217728 & i) == 0 ? "1.03.035" : str19;
        if ((268435456 & i) == 0) {
            this.mobileModel = "";
        } else {
            this.mobileModel = str20;
        }
        if ((536870912 & i) == 0) {
            this.userLanguage = "";
        } else {
            this.userLanguage = str21;
        }
        this.deviceClass = (i & 1073741824) == 0 ? "phone" : str22;
    }

    public static final /* synthetic */ void d0(CheckRequestObj checkRequestObj, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.primaryKey, "")) {
            compositeEncoder.t(serialDescriptor, 0, checkRequestObj.primaryKey);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.accsSerialNumber, "")) {
            compositeEncoder.t(serialDescriptor, 1, checkRequestObj.accsSerialNumber);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.sourceVersion != 0) {
            compositeEncoder.D(serialDescriptor, 2, checkRequestObj.sourceVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.sourceSha1 != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, checkRequestObj.sourceSha1);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.internalName, "")) {
            compositeEncoder.t(serialDescriptor, 4, checkRequestObj.internalName);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.manufacturer, "Motorola")) {
            compositeEncoder.t(serialDescriptor, 5, checkRequestObj.manufacturer);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.colorId, "")) {
            compositeEncoder.t(serialDescriptor, 6, checkRequestObj.colorId);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.modelId, "")) {
            compositeEncoder.t(serialDescriptor, 7, checkRequestObj.modelId);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.product, "")) {
            compositeEncoder.t(serialDescriptor, 8, checkRequestObj.product);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.contextKey, "")) {
            compositeEncoder.t(serialDescriptor, 9, checkRequestObj.contextKey);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.isPRCDevice) {
            compositeEncoder.s(serialDescriptor, 10, checkRequestObj.isPRCDevice);
        }
        if (compositeEncoder.E(serialDescriptor) || !checkRequestObj.isProductionDevice) {
            compositeEncoder.s(serialDescriptor, 11, checkRequestObj.isProductionDevice);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.forceDownload) {
            compositeEncoder.s(serialDescriptor, 12, checkRequestObj.forceDownload);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.forceInstall) {
            compositeEncoder.s(serialDescriptor, 13, checkRequestObj.forceInstall);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.allowOnRoaming) {
            compositeEncoder.s(serialDescriptor, 14, checkRequestObj.allowOnRoaming);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.allowOverMeteredNetwork) {
            compositeEncoder.s(serialDescriptor, 15, checkRequestObj.allowOverMeteredNetwork);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.downloadSpeedInMBPS != 0) {
            compositeEncoder.n(16, checkRequestObj.downloadSpeedInMBPS, serialDescriptor);
        }
        if (compositeEncoder.E(serialDescriptor) || checkRequestObj.assetVersion != 0) {
            compositeEncoder.D(serialDescriptor, 17, checkRequestObj.assetVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.mccmnc, "")) {
            compositeEncoder.t(serialDescriptor, 18, checkRequestObj.mccmnc);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.mccmnc2, "")) {
            compositeEncoder.t(serialDescriptor, 19, checkRequestObj.mccmnc2);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.imei, "")) {
            compositeEncoder.t(serialDescriptor, 20, checkRequestObj.imei);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.imei2, "")) {
            compositeEncoder.t(serialDescriptor, 21, checkRequestObj.imei2);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.triggeredBy, "user")) {
            compositeEncoder.t(serialDescriptor, 22, checkRequestObj.triggeredBy);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.carrier, "0")) {
            compositeEncoder.t(serialDescriptor, 23, checkRequestObj.carrier);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.provisionedTime, "")) {
            compositeEncoder.t(serialDescriptor, 24, checkRequestObj.provisionedTime);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.apkPackageName, "")) {
            compositeEncoder.t(serialDescriptor, 25, checkRequestObj.apkPackageName);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.apkVersion, "")) {
            compositeEncoder.t(serialDescriptor, 26, checkRequestObj.apkVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.otaLibVersion, "1.03.035")) {
            compositeEncoder.t(serialDescriptor, 27, checkRequestObj.otaLibVersion);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.mobileModel, "")) {
            compositeEncoder.t(serialDescriptor, 28, checkRequestObj.mobileModel);
        }
        if (compositeEncoder.E(serialDescriptor) || !Intrinsics.a(checkRequestObj.userLanguage, "")) {
            compositeEncoder.t(serialDescriptor, 29, checkRequestObj.userLanguage);
        }
        if (!compositeEncoder.E(serialDescriptor) && Intrinsics.a(checkRequestObj.deviceClass, "phone")) {
            return;
        }
        compositeEncoder.t(serialDescriptor, 30, checkRequestObj.deviceClass);
    }

    public final String A() {
        long j = this.sourceVersion;
        if (j > 0) {
            return String.valueOf(j);
        }
        String str = this.sourceSha1;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getSourceSha1() {
        return this.sourceSha1;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final long getSourceVersion() {
        return this.sourceVersion;
    }

    public final String D() {
        String str = this.triggeredBy;
        return StringsKt.B(str) ? "polling" : str;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getUserLanguage() {
        return this.userLanguage;
    }

    public final boolean F() {
        return (StringsKt.B(this.accsSerialNumber) || StringsKt.B(this.contextKey) || StringsKt.B(A()) || StringsKt.B(this.modelId)) ? false : true;
    }

    public final void G(String str) {
        str.getClass();
        this.accsSerialNumber = str;
    }

    public final void H() {
        this.allowOnRoaming = true;
    }

    public final void I() {
        this.allowOverMeteredNetwork = true;
    }

    public final void J(String str) {
        this.apkPackageName = str;
    }

    public final void K(String str) {
        this.apkVersion = str;
    }

    public final void L(long j) {
        this.assetVersion = j;
    }

    public final void M(String str) {
        str.getClass();
        String string = StringsKt.f0(str).toString();
        if (string.length() == 0) {
            string = "0";
        }
        this.carrier = string;
    }

    public final void N(String str) {
        str.getClass();
        this.colorId = str;
    }

    public final void O(String str) {
        this.contextKey = str;
    }

    public final void P() {
        this.forceDownload = true;
    }

    public final void Q() {
        this.forceInstall = false;
    }

    public final void R(String str) {
        str.getClass();
        this.internalName = str;
    }

    public final void S() {
        String string = StringsKt.f0("Motorola").toString();
        this.manufacturer = string.length() != 0 ? string : "Motorola";
    }

    public final void T(String str) {
        this.mobileModel = str;
    }

    public final void U(String str) {
        str.getClass();
        this.modelId = str;
    }

    public final void V(boolean z) {
        this.isPRCDevice = z;
    }

    public final void W() {
        this.product = "TWS";
    }

    public final void X(boolean z) {
        this.isProductionDevice = z;
    }

    public final void Y(String str) {
        str.getClass();
        this.provisionedTime = str;
    }

    public final void Z(String str) {
        this.sourceSha1 = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccsSerialNumber() {
        return this.accsSerialNumber;
    }

    public final void a0(long j) {
        this.sourceVersion = j;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAllowOnRoaming() {
        return this.allowOnRoaming;
    }

    public final void b0(PublicUtilityMethods.TRIGGER_BY trigger_by) {
        if (trigger_by == null) {
            trigger_by = PublicUtilityMethods.TRIGGER_BY.polling;
        }
        this.triggeredBy = trigger_by.name();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAllowOverMeteredNetwork() {
        return this.allowOverMeteredNetwork;
    }

    public final void c0(String str) {
        this.userLanguage = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getApkPackageName() {
        return this.apkPackageName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getApkVersion() {
        return this.apkVersion;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getAssetVersion() {
        return this.assetVersion;
    }

    public final String g() {
        String string = StringsKt.f0(this.carrier).toString();
        return string.length() == 0 ? "0" : string;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getColorId() {
        return this.colorId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getContextKey() {
        return this.contextKey;
    }

    public final String j() {
        String string = StringsKt.f0(this.deviceClass).toString();
        return string.length() == 0 ? "phone" : string;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getForceDownload() {
        return this.forceDownload;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getForceInstall() {
        return this.forceInstall;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getImei2() {
        return this.imei2;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getInternalName() {
        return this.internalName;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsPRCDevice() {
        return this.isPRCDevice;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsProductionDevice() {
        return this.isProductionDevice;
    }

    public final String r() {
        String string = StringsKt.f0(this.manufacturer).toString();
        return string.length() == 0 ? "Motorola" : string;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getMccmnc() {
        return this.mccmnc;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getMccmnc2() {
        return this.mccmnc2;
    }

    public final String toString() {
        try {
            return Json.d.b(INSTANCE.serializer(), this);
        } catch (Exception unused) {
            return "{}";
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getMobileModel() {
        return this.mobileModel;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getOtaLibVersion() {
        return this.otaLibVersion;
    }

    public final String x() {
        if (!StringsKt.B(this.contextKey) && !StringsKt.B(this.accsSerialNumber)) {
            this.primaryKey = PublicUtilityMethods.a(this.contextKey + this.accsSerialNumber);
        }
        return this.primaryKey;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getProvisionedTime() {
        return this.provisionedTime;
    }

    public CheckRequestObj() {
        this.primaryKey = "";
        this.accsSerialNumber = "";
        this.internalName = "";
        this.manufacturer = "Motorola";
        this.colorId = "";
        this.modelId = "";
        this.product = "";
        this.contextKey = "";
        this.isProductionDevice = true;
        this.mccmnc = "";
        this.mccmnc2 = "";
        this.imei = "";
        this.imei2 = "";
        this.triggeredBy = "user";
        this.carrier = "0";
        this.provisionedTime = "";
        this.apkPackageName = "";
        this.apkVersion = "";
        this.otaLibVersion = "1.03.035";
        this.mobileModel = "";
        this.userLanguage = "";
        this.deviceClass = "phone";
    }
}
