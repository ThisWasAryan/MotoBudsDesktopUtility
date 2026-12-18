package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.j;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/MetricsPayload.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/MetricsPayload;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class MetricsPayload$$serializer implements GeneratedSerializer<MetricsPayload> {

    @NotNull
    public static final MetricsPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MetricsPayload$$serializer metricsPayload$$serializer = new MetricsPayload$$serializer();
        INSTANCE = metricsPayload$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.MetricsPayload", metricsPayload$$serializer, 16);
        pluginGeneratedSerialDescriptor.l("deviceId", false);
        pluginGeneratedSerialDescriptor.l("metrics", false);
        pluginGeneratedSerialDescriptor.l("lastUpdateDate", false);
        pluginGeneratedSerialDescriptor.l("requestId", false);
        pluginGeneratedSerialDescriptor.l("requestType", false);
        pluginGeneratedSerialDescriptor.l("project", false);
        pluginGeneratedSerialDescriptor.l("appVersion", false);
        pluginGeneratedSerialDescriptor.l("userType", false);
        pluginGeneratedSerialDescriptor.l("platform", false);
        pluginGeneratedSerialDescriptor.l("operatingSystem", false);
        pluginGeneratedSerialDescriptor.l("osVersion", false);
        pluginGeneratedSerialDescriptor.l("deviceModel", true);
        pluginGeneratedSerialDescriptor.l("deviceOem", true);
        pluginGeneratedSerialDescriptor.l("sdkVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceSku", true);
        pluginGeneratedSerialDescriptor.l("motoDeviceId", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MetricsPayload$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = MetricsPayload.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, lazyArr[1].getValue(), stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = MetricsPayload.$childSerializers;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String strR = null;
        List list = null;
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
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    list = (List) compositeDecoderC.n(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    strR2 = compositeDecoderC.r(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strR3 = compositeDecoderC.r(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR4 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strR5 = compositeDecoderC.r(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strR6 = compositeDecoderC.r(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strR7 = compositeDecoderC.r(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    strR8 = compositeDecoderC.r(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    strR9 = compositeDecoderC.r(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    strR10 = compositeDecoderC.r(serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    strR11 = compositeDecoderC.r(serialDescriptor, 11);
                    i |= 2048;
                    break;
                case 12:
                    strR12 = compositeDecoderC.r(serialDescriptor, 12);
                    i |= 4096;
                    break;
                case 13:
                    strR13 = compositeDecoderC.r(serialDescriptor, 13);
                    i |= 8192;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 14, StringSerializer.a, str2);
                    i |= 16384;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    str = (String) compositeDecoderC.t(serialDescriptor, 15, StringSerializer.a, str);
                    i |= LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new MetricsPayload(i, strR, list, strR2, strR3, strR4, strR5, strR6, strR7, strR8, strR9, strR10, strR11, strR12, strR13, str2, str);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MetricsPayload metricsPayload = (MetricsPayload) obj;
        metricsPayload.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        MetricsPayload.b(metricsPayload, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
