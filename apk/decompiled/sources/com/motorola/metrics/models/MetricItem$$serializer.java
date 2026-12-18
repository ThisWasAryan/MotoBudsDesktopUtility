package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/MetricItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/MetricItem;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class MetricItem$$serializer implements GeneratedSerializer<MetricItem> {

    @NotNull
    public static final MetricItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MetricItem$$serializer metricItem$$serializer = new MetricItem$$serializer();
        INSTANCE = metricItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.MetricItem", metricItem$$serializer, 5);
        pluginGeneratedSerialDescriptor.l("tag", false);
        pluginGeneratedSerialDescriptor.l("event", false);
        pluginGeneratedSerialDescriptor.l("deviceTs", false);
        pluginGeneratedSerialDescriptor.l("tz", false);
        pluginGeneratedSerialDescriptor.l("version", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private MetricItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{stringSerializer, JsonObjectSerializer.a, longSerializer, longSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        String strR = null;
        JsonObject jsonObject = null;
        String strR2 = null;
        long jI = 0;
        long jI2 = 0;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                strR = compositeDecoderC.r(serialDescriptor, 0);
                i |= 1;
            } else if (iV == 1) {
                jsonObject = (JsonObject) compositeDecoderC.n(serialDescriptor, 1, JsonObjectSerializer.a, jsonObject);
                i |= 2;
            } else if (iV == 2) {
                jI = compositeDecoderC.i(serialDescriptor, 2);
                i |= 4;
            } else if (iV == 3) {
                jI2 = compositeDecoderC.i(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iV != 4) {
                    j.e(iV);
                    return null;
                }
                strR2 = compositeDecoderC.r(serialDescriptor, 4);
                i |= 16;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new MetricItem(i, strR, jsonObject, jI, jI2, strR2);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MetricItem metricItem = (MetricItem) obj;
        metricItem.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        MetricItem.a(metricItem, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
