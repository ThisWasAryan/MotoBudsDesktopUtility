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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/firmware/FirmwareAssetPaths.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareAssetPaths;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class FirmwareAssetPaths$$serializer implements GeneratedSerializer<FirmwareAssetPaths> {
    public static final FirmwareAssetPaths$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FirmwareAssetPaths$$serializer firmwareAssetPaths$$serializer = new FirmwareAssetPaths$$serializer();
        a = firmwareAssetPaths$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.firmware.FirmwareAssetPaths", firmwareAssetPaths$$serializer, 8);
        pluginGeneratedSerialDescriptor.l("modelId", false);
        pluginGeneratedSerialDescriptor.l("name", false);
        pluginGeneratedSerialDescriptor.l("assetPath", false);
        pluginGeneratedSerialDescriptor.l("cachePath", false);
        pluginGeneratedSerialDescriptor.l("colourIds", true);
        pluginGeneratedSerialDescriptor.l("channelIds", true);
        pluginGeneratedSerialDescriptor.l("isAssetAvailable", false);
        pluginGeneratedSerialDescriptor.l("firmwareNotesKeyName", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = FirmwareAssetPaths.i;
        KSerializer kSerializerA = BuiltinSerializersKt.a((KSerializer) lazyArr[4].getValue());
        KSerializer kSerializerA2 = BuiltinSerializersKt.a((KSerializer) lazyArr[5].getValue());
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, stringSerializer, kSerializerA, kSerializerA2, BooleanSerializer.a, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = FirmwareAssetPaths.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zQ = false;
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        List list = null;
        List list2 = null;
        String strR5 = null;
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
                    list = (List) compositeDecoderC.t(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) compositeDecoderC.t(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    zQ = compositeDecoderC.q(serialDescriptor, 6);
                    i |= 64;
                    continue;
                case 7:
                    strR5 = compositeDecoderC.r(serialDescriptor, 7);
                    i |= 128;
                    continue;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new FirmwareAssetPaths(i, strR, strR2, strR3, strR4, list, list2, zQ, strR5);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        FirmwareAssetPaths firmwareAssetPaths = (FirmwareAssetPaths) obj;
        firmwareAssetPaths.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        Lazy[] lazyArr = FirmwareAssetPaths.i;
        String str = firmwareAssetPaths.a;
        List list = firmwareAssetPaths.f;
        List list2 = firmwareAssetPaths.e;
        compositeEncoderC.t(serialDescriptor, 0, str);
        compositeEncoderC.t(serialDescriptor, 1, firmwareAssetPaths.b);
        compositeEncoderC.t(serialDescriptor, 2, firmwareAssetPaths.c);
        compositeEncoderC.t(serialDescriptor, 3, firmwareAssetPaths.d);
        if (compositeEncoderC.E(serialDescriptor) || list2 != null) {
            compositeEncoderC.l(serialDescriptor, 4, (SerializationStrategy) lazyArr[4].getValue(), list2);
        }
        if (compositeEncoderC.E(serialDescriptor) || list != null) {
            compositeEncoderC.l(serialDescriptor, 5, (SerializationStrategy) lazyArr[5].getValue(), list);
        }
        compositeEncoderC.s(serialDescriptor, 6, firmwareAssetPaths.g);
        compositeEncoderC.t(serialDescriptor, 7, firmwareAssetPaths.h);
        compositeEncoderC.b(serialDescriptor);
    }
}
