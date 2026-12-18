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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/BatchConfig.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/BatchConfig;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class BatchConfig$$serializer implements GeneratedSerializer<BatchConfig> {

    @NotNull
    public static final BatchConfig$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        BatchConfig$$serializer batchConfig$$serializer = new BatchConfig$$serializer();
        INSTANCE = batchConfig$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.BatchConfig", batchConfig$$serializer, 3);
        pluginGeneratedSerialDescriptor.l("size", true);
        pluginGeneratedSerialDescriptor.l("limit", true);
        pluginGeneratedSerialDescriptor.l("waitTime", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private BatchConfig$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(longSerializer), BuiltinSerializersKt.a(IntSerializer.a), BuiltinSerializersKt.a(longSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        Long l = null;
        Integer num = null;
        Long l2 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                l = (Long) compositeDecoderC.t(serialDescriptor, 0, LongSerializer.a, l);
                i |= 1;
            } else if (iV == 1) {
                num = (Integer) compositeDecoderC.t(serialDescriptor, 1, IntSerializer.a, num);
                i |= 2;
            } else {
                if (iV != 2) {
                    j.e(iV);
                    return null;
                }
                l2 = (Long) compositeDecoderC.t(serialDescriptor, 2, LongSerializer.a, l2);
                i |= 4;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new BatchConfig(i, l, num, l2);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        BatchConfig batchConfig = (BatchConfig) obj;
        batchConfig.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        BatchConfig.d(batchConfig, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
