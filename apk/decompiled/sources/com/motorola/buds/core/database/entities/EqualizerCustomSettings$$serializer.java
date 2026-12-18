package com.motorola.buds.core.database.entities;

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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/database/entities/EqualizerCustomSettings.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/database/entities/EqualizerCustomSettings;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class EqualizerCustomSettings$$serializer implements GeneratedSerializer<EqualizerCustomSettings> {
    public static final EqualizerCustomSettings$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        EqualizerCustomSettings$$serializer equalizerCustomSettings$$serializer = new EqualizerCustomSettings$$serializer();
        a = equalizerCustomSettings$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.database.entities.EqualizerCustomSettings", equalizerCustomSettings$$serializer, 10);
        pluginGeneratedSerialDescriptor.l("band1", true);
        pluginGeneratedSerialDescriptor.l("band2", true);
        pluginGeneratedSerialDescriptor.l("band3", true);
        pluginGeneratedSerialDescriptor.l("band4", true);
        pluginGeneratedSerialDescriptor.l("band5", true);
        pluginGeneratedSerialDescriptor.l("band6", true);
        pluginGeneratedSerialDescriptor.l("band7", true);
        pluginGeneratedSerialDescriptor.l("band8", true);
        pluginGeneratedSerialDescriptor.l("band9", true);
        pluginGeneratedSerialDescriptor.l("band10", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        FloatSerializer floatSerializer = FloatSerializer.a;
        return new KSerializer[]{floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        float fD = 0.0f;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        float fD4 = 0.0f;
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        float fD7 = 0.0f;
        float fD8 = 0.0f;
        float fD9 = 0.0f;
        float fD10 = 0.0f;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    fD = compositeDecoderC.D(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    fD2 = compositeDecoderC.D(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    fD3 = compositeDecoderC.D(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    fD4 = compositeDecoderC.D(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    fD5 = compositeDecoderC.D(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    fD6 = compositeDecoderC.D(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    fD7 = compositeDecoderC.D(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    fD8 = compositeDecoderC.D(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    fD9 = compositeDecoderC.D(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    fD10 = compositeDecoderC.D(serialDescriptor, 9);
                    i |= 512;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new EqualizerCustomSettings(i, fD, fD2, fD3, fD4, fD5, fD6, fD7, fD8, fD9, fD10);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        EqualizerCustomSettings equalizerCustomSettings = (EqualizerCustomSettings) obj;
        equalizerCustomSettings.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        EqualizerCustomSettings.b(equalizerCustomSettings, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
