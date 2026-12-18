package com.motorola.otalib.main.checkUpdate;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/main/checkUpdate/CheckRequestObj.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/main/checkUpdate/CheckRequestObj;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class CheckRequestObj$$serializer implements GeneratedSerializer<CheckRequestObj> {
    public static final CheckRequestObj$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CheckRequestObj$$serializer checkRequestObj$$serializer = new CheckRequestObj$$serializer();
        a = checkRequestObj$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.main.checkUpdate.CheckRequestObj", checkRequestObj$$serializer, 31);
        pluginGeneratedSerialDescriptor.l("primaryKey", true);
        pluginGeneratedSerialDescriptor.l("accsSerialNumber", true);
        pluginGeneratedSerialDescriptor.l("sourceVersion", true);
        pluginGeneratedSerialDescriptor.l("sourceSha1", true);
        pluginGeneratedSerialDescriptor.l("internalName", true);
        pluginGeneratedSerialDescriptor.l("manufacturer", true);
        pluginGeneratedSerialDescriptor.l("colorId", true);
        pluginGeneratedSerialDescriptor.l("modelId", true);
        pluginGeneratedSerialDescriptor.l("product", true);
        pluginGeneratedSerialDescriptor.l("contextKey", true);
        pluginGeneratedSerialDescriptor.l("isPRCDevice", true);
        pluginGeneratedSerialDescriptor.l("isProductionDevice", true);
        pluginGeneratedSerialDescriptor.l("forceDownload", true);
        pluginGeneratedSerialDescriptor.l("forceInstall", true);
        pluginGeneratedSerialDescriptor.l("allowOnRoaming", true);
        pluginGeneratedSerialDescriptor.l("allowOverMeteredNetwork", true);
        pluginGeneratedSerialDescriptor.l("downloadSpeedInMBPS", true);
        pluginGeneratedSerialDescriptor.l("assetVersion", true);
        pluginGeneratedSerialDescriptor.l("mccmnc", true);
        pluginGeneratedSerialDescriptor.l("mccmnc2", true);
        pluginGeneratedSerialDescriptor.l("imei", true);
        pluginGeneratedSerialDescriptor.l("imei2", true);
        pluginGeneratedSerialDescriptor.l("triggeredBy", true);
        pluginGeneratedSerialDescriptor.l("carrier", true);
        pluginGeneratedSerialDescriptor.l("provisionedTime", true);
        pluginGeneratedSerialDescriptor.l("apkPackageName", true);
        pluginGeneratedSerialDescriptor.l("apkVersion", true);
        pluginGeneratedSerialDescriptor.l("otaLibVersion", true);
        pluginGeneratedSerialDescriptor.l("mobileModel", true);
        pluginGeneratedSerialDescriptor.l("userLanguage", true);
        pluginGeneratedSerialDescriptor.l("deviceClass", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        LongSerializer longSerializer = LongSerializer.a;
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, longSerializer, kSerializerA, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, booleanSerializer, IntSerializer.a, longSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i2 = 0;
        boolean zQ = false;
        boolean zQ2 = false;
        boolean zQ3 = false;
        boolean zQ4 = false;
        boolean zQ5 = false;
        boolean zQ6 = false;
        int iM = 0;
        String strR = null;
        String strR2 = null;
        String str = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        String strR6 = null;
        String strR7 = null;
        String strR8 = null;
        String strR9 = null;
        String strR10 = null;
        String strR11 = null;
        String strR12 = null;
        String strR13 = null;
        String strR14 = null;
        String strR15 = null;
        String strR16 = null;
        String strR17 = null;
        String strR18 = null;
        String strR19 = null;
        String strR20 = null;
        String strR21 = null;
        long jI = 0;
        long jI2 = 0;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    strR2 = compositeDecoderC.r(serialDescriptor, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    jI = compositeDecoderC.i(serialDescriptor, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    str = (String) compositeDecoderC.t(serialDescriptor, 3, StringSerializer.a, str);
                    i2 |= 8;
                    continue;
                case 4:
                    strR3 = compositeDecoderC.r(serialDescriptor, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    strR4 = compositeDecoderC.r(serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    strR5 = compositeDecoderC.r(serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    strR6 = compositeDecoderC.r(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    strR7 = compositeDecoderC.r(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    strR8 = compositeDecoderC.r(serialDescriptor, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    zQ = compositeDecoderC.q(serialDescriptor, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 11);
                    i2 |= 2048;
                    continue;
                case 12:
                    zQ3 = compositeDecoderC.q(serialDescriptor, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    zQ4 = compositeDecoderC.q(serialDescriptor, 13);
                    i2 |= 8192;
                    continue;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    zQ5 = compositeDecoderC.q(serialDescriptor, 14);
                    i2 |= 16384;
                    continue;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    zQ6 = compositeDecoderC.q(serialDescriptor, 15);
                    i = LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    break;
                case 16:
                    iM = compositeDecoderC.m(serialDescriptor, 16);
                    i = 65536;
                    break;
                case 17:
                    jI2 = compositeDecoderC.i(serialDescriptor, 17);
                    i = 131072;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    strR9 = compositeDecoderC.r(serialDescriptor, 18);
                    i = 262144;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    strR10 = compositeDecoderC.r(serialDescriptor, 19);
                    i = 524288;
                    break;
                case 20:
                    strR11 = compositeDecoderC.r(serialDescriptor, 20);
                    i = 1048576;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    strR12 = compositeDecoderC.r(serialDescriptor, 21);
                    i = 2097152;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    strR13 = compositeDecoderC.r(serialDescriptor, 22);
                    i = 4194304;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    strR14 = compositeDecoderC.r(serialDescriptor, 23);
                    i = 8388608;
                    break;
                case 24:
                    strR15 = compositeDecoderC.r(serialDescriptor, 24);
                    i = 16777216;
                    break;
                case 25:
                    strR16 = compositeDecoderC.r(serialDescriptor, 25);
                    i = 33554432;
                    break;
                case 26:
                    strR17 = compositeDecoderC.r(serialDescriptor, 26);
                    i = 67108864;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    strR18 = compositeDecoderC.r(serialDescriptor, 27);
                    i = 134217728;
                    break;
                case 28:
                    strR19 = compositeDecoderC.r(serialDescriptor, 28);
                    i = 268435456;
                    break;
                case 29:
                    strR20 = compositeDecoderC.r(serialDescriptor, 29);
                    i = 536870912;
                    break;
                case 30:
                    strR21 = compositeDecoderC.r(serialDescriptor, 30);
                    i = 1073741824;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
            i2 |= i;
        }
        compositeDecoderC.b(serialDescriptor);
        return new CheckRequestObj(i2, strR, strR2, jI, str, strR3, strR4, strR5, strR6, strR7, strR8, zQ, zQ2, zQ3, zQ4, zQ5, zQ6, iM, jI2, strR9, strR10, strR11, strR12, strR13, strR14, strR15, strR16, strR17, strR18, strR19, strR20, strR21, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        CheckRequestObj checkRequestObj = (CheckRequestObj) obj;
        checkRequestObj.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        CheckRequestObj.d0(checkRequestObj, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
