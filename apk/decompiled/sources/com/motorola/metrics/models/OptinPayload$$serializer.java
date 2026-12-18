package com.motorola.metrics.models;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/OptinPayload.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/OptinPayload;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class OptinPayload$$serializer implements GeneratedSerializer<OptinPayload> {

    @NotNull
    public static final OptinPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        OptinPayload$$serializer optinPayload$$serializer = new OptinPayload$$serializer();
        INSTANCE = optinPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.OptinPayload", optinPayload$$serializer, 20);
        pluginGeneratedSerialDescriptor.l("deviceId", false);
        pluginGeneratedSerialDescriptor.l("project", false);
        pluginGeneratedSerialDescriptor.l("optin", false);
        pluginGeneratedSerialDescriptor.l("emailAddress", false);
        pluginGeneratedSerialDescriptor.l("IOTSerialNumber", false);
        pluginGeneratedSerialDescriptor.l("IOTModelID", false);
        pluginGeneratedSerialDescriptor.l("deviceTs", false);
        pluginGeneratedSerialDescriptor.l("timeZone", false);
        pluginGeneratedSerialDescriptor.l("extras", false);
        pluginGeneratedSerialDescriptor.l("appVersion", false);
        pluginGeneratedSerialDescriptor.l("userType", false);
        pluginGeneratedSerialDescriptor.l("platform", false);
        pluginGeneratedSerialDescriptor.l("operatingSystem", false);
        pluginGeneratedSerialDescriptor.l("osVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceModel", true);
        pluginGeneratedSerialDescriptor.l("deviceOem", true);
        pluginGeneratedSerialDescriptor.l("sdkVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceSku", true);
        pluginGeneratedSerialDescriptor.l("motoDeviceId", true);
        pluginGeneratedSerialDescriptor.l("tokenTs", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private OptinPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, longSerializer, longSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, kSerializerA, kSerializerA2, longSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Object obj = null;
        String str = null;
        String strR = null;
        String strR2 = null;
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
        long jI = 0;
        long jI2 = 0;
        long jI3 = 0;
        int i2 = 0;
        boolean z = true;
        String str2 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i2 |= 1;
                    obj = null;
                    break;
                case 1:
                    strR2 = compositeDecoderC.r(serialDescriptor, 1);
                    i2 |= 2;
                    obj = null;
                    break;
                case 2:
                    strR3 = compositeDecoderC.r(serialDescriptor, 2);
                    i2 |= 4;
                    obj = null;
                    break;
                case 3:
                    strR4 = compositeDecoderC.r(serialDescriptor, 3);
                    i2 |= 8;
                    obj = null;
                    break;
                case 4:
                    strR5 = compositeDecoderC.r(serialDescriptor, 4);
                    i2 |= 16;
                    obj = null;
                    break;
                case 5:
                    strR6 = compositeDecoderC.r(serialDescriptor, 5);
                    i2 |= 32;
                    obj = null;
                    break;
                case 6:
                    jI = compositeDecoderC.i(serialDescriptor, 6);
                    i2 |= 64;
                    obj = null;
                    break;
                case 7:
                    jI2 = compositeDecoderC.i(serialDescriptor, 7);
                    i2 |= 128;
                    obj = null;
                    break;
                case 8:
                    strR7 = compositeDecoderC.r(serialDescriptor, 8);
                    i2 |= 256;
                    obj = null;
                    break;
                case 9:
                    strR8 = compositeDecoderC.r(serialDescriptor, 9);
                    i2 |= 512;
                    obj = null;
                    break;
                case 10:
                    strR9 = compositeDecoderC.r(serialDescriptor, 10);
                    i2 |= 1024;
                    obj = null;
                    break;
                case 11:
                    strR10 = compositeDecoderC.r(serialDescriptor, 11);
                    i2 |= 2048;
                    obj = null;
                    break;
                case 12:
                    strR11 = compositeDecoderC.r(serialDescriptor, 12);
                    i2 |= 4096;
                    obj = null;
                    break;
                case 13:
                    strR12 = compositeDecoderC.r(serialDescriptor, 13);
                    i2 |= 8192;
                    obj = null;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    strR13 = compositeDecoderC.r(serialDescriptor, 14);
                    i2 |= 16384;
                    obj = null;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    strR14 = compositeDecoderC.r(serialDescriptor, 15);
                    i = LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    i2 |= i;
                    obj = null;
                    break;
                case 16:
                    strR15 = compositeDecoderC.r(serialDescriptor, 16);
                    i = 65536;
                    i2 |= i;
                    obj = null;
                    break;
                case 17:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 17, StringSerializer.a, str2);
                    i = 131072;
                    i2 |= i;
                    obj = null;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    str = (String) compositeDecoderC.t(serialDescriptor, 18, StringSerializer.a, str);
                    i = 262144;
                    i2 |= i;
                    obj = null;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    jI3 = compositeDecoderC.i(serialDescriptor, 19);
                    i2 |= 524288;
                    obj = null;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new OptinPayload(i2, strR, strR2, strR3, strR4, strR5, strR6, jI, jI2, strR7, strR8, strR9, strR10, strR11, strR12, strR13, strR14, strR15, str2, str, jI3);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        OptinPayload optinPayload = (OptinPayload) obj;
        optinPayload.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        OptinPayload.a(optinPayload, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
