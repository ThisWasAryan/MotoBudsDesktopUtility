package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/MetricConfig.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/MetricConfig;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class MetricConfig$$serializer implements GeneratedSerializer<MetricConfig> {

    @NotNull
    public static final MetricConfig$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MetricConfig$$serializer metricConfig$$serializer = new MetricConfig$$serializer();
        INSTANCE = metricConfig$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.MetricConfig", metricConfig$$serializer, 11);
        pluginGeneratedSerialDescriptor.l("project", false);
        pluginGeneratedSerialDescriptor.l("appVersion", false);
        pluginGeneratedSerialDescriptor.l("userType", false);
        pluginGeneratedSerialDescriptor.l("environment", false);
        pluginGeneratedSerialDescriptor.l("platform", true);
        pluginGeneratedSerialDescriptor.l("operatingSystem", true);
        pluginGeneratedSerialDescriptor.l("osVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceModel", true);
        pluginGeneratedSerialDescriptor.l("deviceOem", true);
        pluginGeneratedSerialDescriptor.l("sdkVersion", true);
        pluginGeneratedSerialDescriptor.l("deviceSku", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MetricConfig$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Object obj = null;
        boolean z = true;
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
        int i = 0;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strR = compositeDecoderC.r(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strR2 = compositeDecoderC.r(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strR3 = compositeDecoderC.r(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strR4 = compositeDecoderC.r(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strR5 = compositeDecoderC.r(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strR6 = compositeDecoderC.r(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strR7 = compositeDecoderC.r(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strR8 = compositeDecoderC.r(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    strR9 = compositeDecoderC.r(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    strR10 = compositeDecoderC.r(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    str = (String) compositeDecoderC.t(serialDescriptor, 10, StringSerializer.a, str);
                    i |= 1024;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new MetricConfig(i, strR, strR2, strR3, strR4, strR5, strR6, strR7, strR8, strR9, strR10, str);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MetricConfig metricConfig = (MetricConfig) obj;
        metricConfig.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        MetricConfig.g(metricConfig, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
