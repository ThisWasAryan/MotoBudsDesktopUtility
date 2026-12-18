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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/motorola/metrics/models/UploadBatchMetrics.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/metrics/models/UploadBatchMetrics;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class UploadBatchMetrics$$serializer implements GeneratedSerializer<UploadBatchMetrics> {

    @NotNull
    public static final UploadBatchMetrics$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UploadBatchMetrics$$serializer uploadBatchMetrics$$serializer = new UploadBatchMetrics$$serializer();
        INSTANCE = uploadBatchMetrics$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.metrics.models.UploadBatchMetrics", uploadBatchMetrics$$serializer, 2);
        pluginGeneratedSerialDescriptor.l("PRC", true);
        pluginGeneratedSerialDescriptor.l("ROW", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private UploadBatchMetrics$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        BatchConfig$$serializer batchConfig$$serializer = BatchConfig$$serializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.a(batchConfig$$serializer), BuiltinSerializersKt.a(batchConfig$$serializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        BatchConfig batchConfig = null;
        BatchConfig batchConfig2 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                batchConfig = (BatchConfig) compositeDecoderC.t(serialDescriptor, 0, BatchConfig$$serializer.INSTANCE, batchConfig);
                i |= 1;
            } else {
                if (iV != 1) {
                    j.e(iV);
                    return null;
                }
                batchConfig2 = (BatchConfig) compositeDecoderC.t(serialDescriptor, 1, BatchConfig$$serializer.INSTANCE, batchConfig2);
                i |= 2;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new UploadBatchMetrics(i, batchConfig, batchConfig2);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        UploadBatchMetrics uploadBatchMetrics = (UploadBatchMetrics) obj;
        uploadBatchMetrics.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        UploadBatchMetrics.c(uploadBatchMetrics, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
