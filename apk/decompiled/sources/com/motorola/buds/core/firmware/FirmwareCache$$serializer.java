package com.motorola.buds.core.firmware;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/firmware/FirmwareCache.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareCache;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class FirmwareCache$$serializer implements GeneratedSerializer<FirmwareCache> {
    public static final FirmwareCache$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FirmwareCache$$serializer firmwareCache$$serializer = new FirmwareCache$$serializer();
        a = firmwareCache$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.firmware.FirmwareCache", firmwareCache$$serializer, 2);
        pluginGeneratedSerialDescriptor.l("binPath", false);
        pluginGeneratedSerialDescriptor.l("upgradeJSONPath", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        String strR = null;
        String strR2 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                strR = compositeDecoderC.r(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iV != 1) {
                    j.e(iV);
                    return null;
                }
                strR2 = compositeDecoderC.r(serialDescriptor, 1);
                i |= 2;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new FirmwareCache(strR, i, strR2);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        FirmwareCache firmwareCache = (FirmwareCache) obj;
        firmwareCache.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        compositeEncoderC.t(serialDescriptor, 0, firmwareCache.a);
        compositeEncoderC.t(serialDescriptor, 1, firmwareCache.b);
        compositeEncoderC.b(serialDescriptor);
    }
}
