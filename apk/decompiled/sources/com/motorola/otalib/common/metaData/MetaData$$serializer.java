package com.motorola.otalib.common.metaData;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/common/metaData/MetaData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/common/metaData/MetaData;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class MetaData$$serializer implements GeneratedSerializer<MetaData> {
    public static final MetaData$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MetaData$$serializer metaData$$serializer = new MetaData$$serializer();
        a = metaData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.common.metaData.MetaData", metaData$$serializer, 72);
        pluginGeneratedSerialDescriptor.l("metaVersion", true);
        pluginGeneratedSerialDescriptor.l("version", true);
        pluginGeneratedSerialDescriptor.l("minVersion", true);
        pluginGeneratedSerialDescriptor.l("forced", true);
        pluginGeneratedSerialDescriptor.l("releaseNotes", true);
        pluginGeneratedSerialDescriptor.l("downloadOptionsNotes", true);
        pluginGeneratedSerialDescriptor.l("size", true);
        pluginGeneratedSerialDescriptor.l("md5_checksum", true);
        pluginGeneratedSerialDescriptor.l("extraSpace", true);
        pluginGeneratedSerialDescriptor.l("annoy", true);
        pluginGeneratedSerialDescriptor.l("installReminder", true);
        pluginGeneratedSerialDescriptor.l("wifionly", true);
        pluginGeneratedSerialDescriptor.l("fingerprint", true);
        pluginGeneratedSerialDescriptor.l("installTime", true);
        pluginGeneratedSerialDescriptor.l("serviceControlEnabled", true);
        pluginGeneratedSerialDescriptor.l("serviceTimeoutSeconds", true);
        pluginGeneratedSerialDescriptor.l("continueOnServiceError", true);
        pluginGeneratedSerialDescriptor.l("upgradeNotification", true);
        pluginGeneratedSerialDescriptor.l("preInstallNotes", true);
        pluginGeneratedSerialDescriptor.l("postInstallNotes", true);
        pluginGeneratedSerialDescriptor.l("postInstallFailureMessage", true);
        pluginGeneratedSerialDescriptor.l("reportingTag", true);
        pluginGeneratedSerialDescriptor.l("trackingId", true);
        pluginGeneratedSerialDescriptor.l("updateReqTriggeredBy", true);
        pluginGeneratedSerialDescriptor.l("showPreDownloadDialog", true);
        pluginGeneratedSerialDescriptor.l("showDownloadOptions", true);
        pluginGeneratedSerialDescriptor.l("preDownloadNotificationExpiryMins", true);
        pluginGeneratedSerialDescriptor.l("preInstallNotificationExpiryMins", true);
        pluginGeneratedSerialDescriptor.l("uiWorkflowControl", true);
        pluginGeneratedSerialDescriptor.l("optionalUpdateDeferCount", true);
        pluginGeneratedSerialDescriptor.l("criticalUpdateDeferCount", true);
        pluginGeneratedSerialDescriptor.l("maxUpdateFailCount", true);
        pluginGeneratedSerialDescriptor.l("minBatteryRequiredForInstall", true);
        pluginGeneratedSerialDescriptor.l("bypassPreDownloadDialog", true);
        pluginGeneratedSerialDescriptor.l("showDownloadProgress", true);
        pluginGeneratedSerialDescriptor.l("showPreInstallScreen", true);
        pluginGeneratedSerialDescriptor.l("showPostInstallScreen", true);
        pluginGeneratedSerialDescriptor.l("incrementalVersion", true);
        pluginGeneratedSerialDescriptor.l("forceDownloadTime", true);
        pluginGeneratedSerialDescriptor.l("forceInstallTime", true);
        pluginGeneratedSerialDescriptor.l("forceUpgradeTime", true);
        pluginGeneratedSerialDescriptor.l("forceOnCellular", true);
        pluginGeneratedSerialDescriptor.l("wifiUrl", true);
        pluginGeneratedSerialDescriptor.l("cellularUrl", true);
        pluginGeneratedSerialDescriptor.l("downloadStartTime", true);
        pluginGeneratedSerialDescriptor.l("downloadEndTime", true);
        pluginGeneratedSerialDescriptor.l("extraSpaceCache", true);
        pluginGeneratedSerialDescriptor.l("optionalUpdateCancelReminderDays", true);
        pluginGeneratedSerialDescriptor.l("reserveSpaceInMb", true);
        pluginGeneratedSerialDescriptor.l("displayVersion", true);
        pluginGeneratedSerialDescriptor.l("sourceSha1", true);
        pluginGeneratedSerialDescriptor.l("targetSha1", true);
        pluginGeneratedSerialDescriptor.l("packageType", true);
        pluginGeneratedSerialDescriptor.l("oemConfigUpdate", true);
        pluginGeneratedSerialDescriptor.l("updateType", true);
        pluginGeneratedSerialDescriptor.l("abMaxChunkSize", true);
        pluginGeneratedSerialDescriptor.l("actualTargetBlurVersion", true);
        pluginGeneratedSerialDescriptor.l("severityType", true);
        pluginGeneratedSerialDescriptor.l("criticalUpdateReminder", true);
        pluginGeneratedSerialDescriptor.l("abInstallType", true);
        pluginGeneratedSerialDescriptor.l("freeSpaceForDefaultAb", true);
        pluginGeneratedSerialDescriptor.l("OSreleaseLink", true);
        pluginGeneratedSerialDescriptor.l("targetOSVersion", true);
        pluginGeneratedSerialDescriptor.l("preDownloadInstructions", true);
        pluginGeneratedSerialDescriptor.l("preInstallInstructions", true);
        pluginGeneratedSerialDescriptor.l("sourceBuildTimestamp", true);
        pluginGeneratedSerialDescriptor.l("criticalUpdateExtraWaitPeriod", true);
        pluginGeneratedSerialDescriptor.l("criticalUpdateExtraWaitCount", true);
        pluginGeneratedSerialDescriptor.l("featureEnableBitmap", true);
        pluginGeneratedSerialDescriptor.l("USERDATA_REQUIRED_FOR_UPDATE", true);
        pluginGeneratedSerialDescriptor.l("daysToCancelUpdate", true);
        pluginGeneratedSerialDescriptor.l("downloadUrl", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA4 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA5 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA6 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA7 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA8 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA9 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA10 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA11 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA12 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA13 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA14 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA15 = BuiltinSerializersKt.a(JsonObjectSerializer.a);
        KSerializer kSerializerA16 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA17 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA18 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA19 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA20 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA21 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA22 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA23 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA24 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA25 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA26 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA27 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA28 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA29 = BuiltinSerializersKt.a(stringSerializer);
        LongSerializer longSerializer = LongSerializer.a;
        IntSerializer intSerializer = IntSerializer.a;
        DoubleSerializer doubleSerializer = DoubleSerializer.a;
        return new KSerializer[]{kSerializerA, stringSerializer, stringSerializer, stringSerializer, kSerializerA2, kSerializerA3, stringSerializer, kSerializerA4, longSerializer, kSerializerA5, kSerializerA6, stringSerializer, kSerializerA7, stringSerializer, stringSerializer, stringSerializer, stringSerializer, kSerializerA8, kSerializerA9, kSerializerA10, kSerializerA11, kSerializerA12, kSerializerA13, kSerializerA14, stringSerializer, stringSerializer, intSerializer, intSerializer, kSerializerA15, intSerializer, intSerializer, intSerializer, intSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, intSerializer, doubleSerializer, doubleSerializer, intSerializer, stringSerializer, kSerializerA16, kSerializerA17, intSerializer, intSerializer, longSerializer, intSerializer, longSerializer, kSerializerA18, kSerializerA19, kSerializerA20, kSerializerA21, stringSerializer, kSerializerA22, longSerializer, kSerializerA23, intSerializer, intSerializer, kSerializerA24, longSerializer, kSerializerA25, kSerializerA26, kSerializerA27, kSerializerA28, longSerializer, longSerializer, intSerializer, intSerializer, longSerializer, intSerializer, kSerializerA29};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        String str;
        int i2;
        String str2;
        int i3;
        int i4;
        int i5;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        long jI = 0;
        long jI2 = 0;
        long jI3 = 0;
        long jI4 = 0;
        long jI5 = 0;
        long jI6 = 0;
        long jI7 = 0;
        long jI8 = 0;
        double dY = 0.0d;
        double dY2 = 0.0d;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        int i6 = 0;
        int i7 = 0;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String strR = null;
        boolean z = true;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String str15 = null;
        String strR5 = null;
        String str16 = null;
        String strR6 = null;
        String strR7 = null;
        String strR8 = null;
        String strR9 = null;
        String str17 = null;
        String str18 = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        int i8 = 0;
        String str22 = null;
        String strR10 = null;
        String strR11 = null;
        int iM = 0;
        int iM2 = 0;
        String str23 = null;
        int iM3 = 0;
        int iM4 = 0;
        int iM5 = 0;
        int iM6 = 0;
        String strR12 = null;
        String strR13 = null;
        String strR14 = null;
        String strR15 = null;
        int iM7 = 0;
        int iM8 = 0;
        String strR16 = null;
        String str24 = null;
        String str25 = null;
        int iM9 = 0;
        int iM10 = 0;
        int iM11 = 0;
        String str26 = null;
        String str27 = null;
        String str28 = null;
        JsonObject jsonObject = null;
        String strR17 = null;
        String str29 = null;
        String str30 = null;
        int iM12 = 0;
        int iM13 = 0;
        int iM14 = 0;
        int iM15 = 0;
        int iM16 = 0;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    String str31 = str22;
                    str3 = str3;
                    str4 = str4;
                    str18 = str18;
                    str6 = str6;
                    str22 = str31;
                    i8 = i8;
                    z = false;
                    str5 = str5;
                    str15 = str15;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 0:
                    String str32 = str22;
                    i = i8 | 1;
                    str18 = str18;
                    str16 = str16;
                    str6 = str6;
                    str15 = (String) compositeDecoderC.t(serialDescriptor, 0, StringSerializer.a, str15);
                    str22 = str32;
                    str3 = str3;
                    i8 = i;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 1:
                    String str33 = str22;
                    str4 = str4;
                    strR3 = compositeDecoderC.r(serialDescriptor, 1);
                    str18 = str18;
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str33;
                    i8 |= 2;
                    str4 = str4;
                    break;
                case 2:
                    String str34 = str22;
                    i = i8 | 4;
                    strR4 = compositeDecoderC.r(serialDescriptor, 2);
                    str18 = str18;
                    str6 = str6;
                    str3 = str3;
                    str22 = str34;
                    i8 = i;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 3:
                    String str35 = str18;
                    int i9 = i8;
                    str = str22;
                    strR = compositeDecoderC.r(serialDescriptor, 3);
                    i2 = i9 | 8;
                    str18 = str35;
                    str6 = str6;
                    str22 = str;
                    i8 = i2;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 4:
                    int i10 = i8;
                    str2 = str22;
                    i3 = i10 | 16;
                    str16 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str16);
                    str18 = str18;
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str2;
                    i8 = i3;
                    str4 = str4;
                    break;
                case 5:
                    int i11 = i8;
                    str2 = str22;
                    i3 = i11 | 32;
                    str17 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str17);
                    str18 = str18;
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str2;
                    i8 = i3;
                    str4 = str4;
                    break;
                case 6:
                    int i12 = i8;
                    str = str22;
                    strR2 = compositeDecoderC.r(serialDescriptor, 6);
                    i2 = i12 | 64;
                    str6 = str6;
                    str22 = str;
                    i8 = i2;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 7:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    int i13 = i8;
                    str2 = str22;
                    str6 = str6;
                    i3 = i13 | 128;
                    str18 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str18);
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str2;
                    i8 = i3;
                    str4 = str4;
                    break;
                case 8:
                    int i14 = i8;
                    str = str22;
                    jI = compositeDecoderC.i(serialDescriptor, 8);
                    i2 = i14 | 256;
                    str6 = str6;
                    str22 = str;
                    i8 = i2;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 9:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    int i15 = i8;
                    str2 = str22;
                    str6 = str6;
                    i3 = i15 | 512;
                    str19 = (String) compositeDecoderC.t(serialDescriptor, 9, StringSerializer.a, str19);
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str2;
                    i8 = i3;
                    str4 = str4;
                    break;
                case 10:
                    str3 = str3;
                    str4 = str4;
                    int i16 = i8;
                    str = str22;
                    i2 = i16 | 1024;
                    str20 = (String) compositeDecoderC.t(serialDescriptor, 10, StringSerializer.a, str20);
                    str6 = str6;
                    str5 = str5;
                    str22 = str;
                    i8 = i2;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 11:
                    int i17 = i8;
                    str = str22;
                    strR5 = compositeDecoderC.r(serialDescriptor, 11);
                    i2 = i17 | 2048;
                    str6 = str6;
                    str22 = str;
                    i8 = i2;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 12:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    int i18 = i8;
                    str2 = str22;
                    str6 = str6;
                    i3 = i18 | 4096;
                    str21 = (String) compositeDecoderC.t(serialDescriptor, 12, StringSerializer.a, str21);
                    str6 = str6;
                    str5 = str5;
                    str3 = str3;
                    str22 = str2;
                    i8 = i3;
                    str4 = str4;
                    break;
                case 13:
                    strR6 = compositeDecoderC.r(serialDescriptor, 13);
                    i4 = i8 | 8192;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    strR7 = compositeDecoderC.r(serialDescriptor, 14);
                    i4 = i8 | 16384;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    strR8 = compositeDecoderC.r(serialDescriptor, 15);
                    i4 = i8 | LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 16:
                    strR9 = compositeDecoderC.r(serialDescriptor, 16);
                    i4 = i8 | 65536;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 17:
                    i5 = i8 | 131072;
                    str22 = (String) compositeDecoderC.t(serialDescriptor, 17, StringSerializer.a, str22);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    i5 = i8 | 262144;
                    str23 = (String) compositeDecoderC.t(serialDescriptor, 18, StringSerializer.a, str23);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    i5 = i8 | 524288;
                    str24 = (String) compositeDecoderC.t(serialDescriptor, 19, StringSerializer.a, str24);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 20:
                    i5 = i8 | 1048576;
                    str25 = (String) compositeDecoderC.t(serialDescriptor, 20, StringSerializer.a, str25);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    i5 = i8 | 2097152;
                    str26 = (String) compositeDecoderC.t(serialDescriptor, 21, StringSerializer.a, str26);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    i5 = i8 | 4194304;
                    str27 = (String) compositeDecoderC.t(serialDescriptor, 22, StringSerializer.a, str27);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    i5 = i8 | 8388608;
                    str28 = (String) compositeDecoderC.t(serialDescriptor, 23, StringSerializer.a, str28);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 24:
                    strR10 = compositeDecoderC.r(serialDescriptor, 24);
                    i4 = i8 | 16777216;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 25:
                    strR11 = compositeDecoderC.r(serialDescriptor, 25);
                    i4 = i8 | 33554432;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 26:
                    iM = compositeDecoderC.m(serialDescriptor, 26);
                    i4 = i8 | 67108864;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    iM2 = compositeDecoderC.m(serialDescriptor, 27);
                    i4 = i8 | 134217728;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 28:
                    i5 = i8 | 268435456;
                    jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 28, JsonObjectSerializer.a, jsonObject);
                    i8 = i5;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 29:
                    iM3 = compositeDecoderC.m(serialDescriptor, 29);
                    i4 = i8 | 536870912;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 30:
                    iM4 = compositeDecoderC.m(serialDescriptor, 30);
                    i4 = i8 | 1073741824;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iM5 = compositeDecoderC.m(serialDescriptor, 31);
                    i4 = i8 | Integer.MIN_VALUE;
                    i8 = i4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 32:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    iM6 = compositeDecoderC.m(serialDescriptor, 32);
                    i6 |= 1;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 33:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    strR12 = compositeDecoderC.r(serialDescriptor, 33);
                    i6 |= 2;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 34:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    strR13 = compositeDecoderC.r(serialDescriptor, 34);
                    i6 |= 4;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    strR14 = compositeDecoderC.r(serialDescriptor, 35);
                    i6 |= 8;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    strR15 = compositeDecoderC.r(serialDescriptor, 36);
                    i6 |= 16;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    iM7 = compositeDecoderC.m(serialDescriptor, 37);
                    i6 |= 32;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 38:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    i6 |= 64;
                    dY = compositeDecoderC.y(serialDescriptor, 38);
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    i6 |= 128;
                    dY2 = compositeDecoderC.y(serialDescriptor, 39);
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    iM8 = compositeDecoderC.m(serialDescriptor, 40);
                    i6 |= 256;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    strR16 = compositeDecoderC.r(serialDescriptor, 41);
                    i6 |= 512;
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 42:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    i6 |= 1024;
                    str29 = (String) compositeDecoderC.t(serialDescriptor, 42, StringSerializer.a, str29);
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 43:
                    str3 = str3;
                    str4 = str4;
                    str5 = str5;
                    i6 |= 2048;
                    str30 = (String) compositeDecoderC.t(serialDescriptor, 43, StringSerializer.a, str30);
                    str5 = str5;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    iM9 = compositeDecoderC.m(serialDescriptor, 44);
                    i6 |= 4096;
                    str4 = str4;
                    str3 = str3;
                    str4 = str4;
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    iM10 = compositeDecoderC.m(serialDescriptor, 45);
                    i6 |= 8192;
                    str4 = str4;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 46:
                    jI2 = compositeDecoderC.i(serialDescriptor, 46);
                    i6 |= 16384;
                    str4 = str4;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 47:
                    iM11 = compositeDecoderC.m(serialDescriptor, 47);
                    i6 |= LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    str4 = str4;
                    str3 = str3;
                    str4 = str4;
                    break;
                case WindowInsetsSides.e /* 48 */:
                    jI3 = compositeDecoderC.i(serialDescriptor, 48);
                    i6 |= 65536;
                    str4 = str4;
                    str3 = str3;
                    str4 = str4;
                    break;
                case 49:
                    str3 = str3;
                    i6 |= 131072;
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 49, StringSerializer.a, str4);
                    str3 = str3;
                    str4 = str4;
                    break;
                case 50:
                    str4 = str4;
                    str11 = (String) compositeDecoderC.t(serialDescriptor, 50, StringSerializer.a, str11);
                    i6 |= 262144;
                    str4 = str4;
                    break;
                case 51:
                    str4 = str4;
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 51, StringSerializer.a, str3);
                    i6 |= 524288;
                    str4 = str4;
                    break;
                case 52:
                    str4 = str4;
                    str6 = (String) compositeDecoderC.t(serialDescriptor, 52, StringSerializer.a, str6);
                    i6 |= 1048576;
                    str4 = str4;
                    break;
                case 53:
                    str4 = str4;
                    strR17 = compositeDecoderC.r(serialDescriptor, 53);
                    i6 |= 2097152;
                    str4 = str4;
                    break;
                case 54:
                    str4 = str4;
                    str13 = (String) compositeDecoderC.t(serialDescriptor, 54, StringSerializer.a, str13);
                    i6 |= 4194304;
                    str4 = str4;
                    break;
                case 55:
                    str4 = str4;
                    jI4 = compositeDecoderC.i(serialDescriptor, 55);
                    i6 |= 8388608;
                    str4 = str4;
                    break;
                case 56:
                    str4 = str4;
                    str14 = (String) compositeDecoderC.t(serialDescriptor, 56, StringSerializer.a, str14);
                    i6 |= 16777216;
                    str4 = str4;
                    break;
                case 57:
                    str4 = str4;
                    iM12 = compositeDecoderC.m(serialDescriptor, 57);
                    i6 |= 33554432;
                    str4 = str4;
                    break;
                case 58:
                    str4 = str4;
                    iM13 = compositeDecoderC.m(serialDescriptor, 58);
                    i6 |= 67108864;
                    str4 = str4;
                    break;
                case 59:
                    str4 = str4;
                    str12 = (String) compositeDecoderC.t(serialDescriptor, 59, StringSerializer.a, str12);
                    i6 |= 134217728;
                    str4 = str4;
                    break;
                case 60:
                    str4 = str4;
                    jI5 = compositeDecoderC.i(serialDescriptor, 60);
                    i6 |= 268435456;
                    str4 = str4;
                    break;
                case 61:
                    str4 = str4;
                    str7 = (String) compositeDecoderC.t(serialDescriptor, 61, StringSerializer.a, str7);
                    i6 |= 536870912;
                    str4 = str4;
                    break;
                case 62:
                    str4 = str4;
                    str8 = (String) compositeDecoderC.t(serialDescriptor, 62, StringSerializer.a, str8);
                    i6 |= 1073741824;
                    str4 = str4;
                    break;
                case 63:
                    str4 = str4;
                    str9 = (String) compositeDecoderC.t(serialDescriptor, 63, StringSerializer.a, str9);
                    i6 |= Integer.MIN_VALUE;
                    str4 = str4;
                    break;
                case 64:
                    str10 = (String) compositeDecoderC.t(serialDescriptor, 64, StringSerializer.a, str10);
                    i7 |= 1;
                    i6 = i6;
                    str4 = str4;
                    break;
                case 65:
                    str4 = str4;
                    i7 |= 2;
                    jI6 = compositeDecoderC.i(serialDescriptor, 65);
                    str4 = str4;
                    break;
                case 66:
                    str4 = str4;
                    i7 |= 4;
                    jI7 = compositeDecoderC.i(serialDescriptor, 66);
                    str4 = str4;
                    break;
                case 67:
                    str4 = str4;
                    iM14 = compositeDecoderC.m(serialDescriptor, 67);
                    i7 |= 8;
                    str4 = str4;
                    break;
                case 68:
                    str4 = str4;
                    iM15 = compositeDecoderC.m(serialDescriptor, 68);
                    i7 |= 16;
                    str4 = str4;
                    break;
                case 69:
                    str4 = str4;
                    i7 |= 32;
                    jI8 = compositeDecoderC.i(serialDescriptor, 69);
                    str4 = str4;
                    break;
                case 70:
                    str4 = str4;
                    iM16 = compositeDecoderC.m(serialDescriptor, 70);
                    i7 |= 64;
                    str4 = str4;
                    break;
                case 71:
                    str5 = (String) compositeDecoderC.t(serialDescriptor, 71, StringSerializer.a, str5);
                    i7 |= 128;
                    i6 = i6;
                    str4 = str4;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        String str36 = str22;
        String str37 = str6;
        String str38 = str18;
        String str39 = str4;
        String str40 = str15;
        String str41 = str16;
        compositeDecoderC.b(serialDescriptor);
        String str42 = str20;
        String str43 = str25;
        String str44 = str30;
        String str45 = str14;
        return new MetaData(i8, i6, i7, str40, strR3, strR4, strR, str41, str17, strR2, str38, jI, str19, str42, strR5, str21, strR6, strR7, strR8, strR9, str36, str23, str24, str43, str26, str27, str28, strR10, strR11, iM, iM2, jsonObject, iM3, iM4, iM5, iM6, strR12, strR13, strR14, strR15, iM7, dY, dY2, iM8, strR16, str29, str44, iM9, iM10, jI2, iM11, jI3, str39, str11, str3, str37, strR17, str13, jI4, str45, iM12, iM13, str12, jI5, str7, str8, str9, str10, jI6, jI7, iM14, iM15, jI8, iM16, str5, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MetaData metaData = (MetaData) obj;
        metaData.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        MetaData.I(metaData, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
