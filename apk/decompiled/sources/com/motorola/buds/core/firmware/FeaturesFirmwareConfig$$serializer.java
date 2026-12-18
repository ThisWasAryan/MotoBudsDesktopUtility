package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/firmware/FeaturesFirmwareConfig.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/firmware/FeaturesFirmwareConfig;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class FeaturesFirmwareConfig$$serializer implements GeneratedSerializer<FeaturesFirmwareConfig> {
    public static final FeaturesFirmwareConfig$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FeaturesFirmwareConfig$$serializer featuresFirmwareConfig$$serializer = new FeaturesFirmwareConfig$$serializer();
        a = featuresFirmwareConfig$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.firmware.FeaturesFirmwareConfig", featuresFirmwareConfig$$serializer, 6);
        pluginGeneratedSerialDescriptor.l("assetPath", false);
        pluginGeneratedSerialDescriptor.l("isAssetAvailable", false);
        pluginGeneratedSerialDescriptor.l("firmwareNotesKeyName", false);
        pluginGeneratedSerialDescriptor.l("channelIds", true);
        pluginGeneratedSerialDescriptor.l("colourIds", true);
        pluginGeneratedSerialDescriptor.l("cachePath", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = FeaturesFirmwareConfig.g;
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, BooleanSerializer.a, stringSerializer, BuiltinSerializersKt.a((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.a((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.a(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = FeaturesFirmwareConfig.g;
        boolean z = true;
        int i = 0;
        boolean zQ = false;
        String strR = null;
        String strR2 = null;
        List list = null;
        List list2 = null;
        String str = null;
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
                    zQ = compositeDecoderC.q(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strR2 = compositeDecoderC.r(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) compositeDecoderC.t(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) compositeDecoderC.t(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list2);
                    i |= 16;
                    break;
                case 5:
                    str = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str);
                    i |= 32;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new FeaturesFirmwareConfig(i, strR, zQ, strR2, list, list2, str);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        FeaturesFirmwareConfig featuresFirmwareConfig = (FeaturesFirmwareConfig) obj;
        featuresFirmwareConfig.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = FeaturesFirmwareConfig.g;
        String str = featuresFirmwareConfig.a;
        String str2 = featuresFirmwareConfig.f;
        List list = featuresFirmwareConfig.e;
        List list2 = featuresFirmwareConfig.d;
        compositeEncoderC.t(serialDescriptor, 0, str);
        compositeEncoderC.s(serialDescriptor, 1, featuresFirmwareConfig.b);
        compositeEncoderC.t(serialDescriptor, 2, featuresFirmwareConfig.c);
        if (compositeEncoderC.E(serialDescriptor) || list2 != null) {
            compositeEncoderC.l(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), list2);
        }
        if (compositeEncoderC.E(serialDescriptor) || list != null) {
            compositeEncoderC.l(serialDescriptor, 4, (SerializationStrategy) lazyArr[4].getValue(), list);
        }
        if (compositeEncoderC.E(serialDescriptor) || str2 != null) {
            compositeEncoderC.l(serialDescriptor, 5, StringSerializer.a, str2);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
