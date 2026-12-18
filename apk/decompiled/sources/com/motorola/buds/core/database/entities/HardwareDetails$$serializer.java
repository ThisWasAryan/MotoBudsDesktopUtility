package com.motorola.buds.core.database.entities;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/buds/core/database/entities/HardwareDetails.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/buds/core/database/entities/HardwareDetails;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class HardwareDetails$$serializer implements GeneratedSerializer<HardwareDetails> {
    public static final HardwareDetails$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        HardwareDetails$$serializer hardwareDetails$$serializer = new HardwareDetails$$serializer();
        a = hardwareDetails$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.buds.core.database.entities.HardwareDetails", hardwareDetails$$serializer, 10);
        pluginGeneratedSerialDescriptor.l("leftHardwareInfo", true);
        pluginGeneratedSerialDescriptor.l("rightHardwareInfo", true);
        pluginGeneratedSerialDescriptor.l("leftSerialNum", true);
        pluginGeneratedSerialDescriptor.l("rightSerialNum", true);
        pluginGeneratedSerialDescriptor.l("modelId", true);
        pluginGeneratedSerialDescriptor.l("caseSerialNum", true);
        pluginGeneratedSerialDescriptor.l("fwVersion", true);
        pluginGeneratedSerialDescriptor.l("hwVersion", true);
        pluginGeneratedSerialDescriptor.l("colorId", true);
        pluginGeneratedSerialDescriptor.l("budsColour", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(stringSerializer), BuiltinSerializersKt.a(IntSerializer.a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Integer num = null;
        boolean z = true;
        String str = null;
        int i = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 0, StringSerializer.a, str2);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str3);
                    i |= 2;
                    break;
                case 2:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 2, StringSerializer.a, str4);
                    i |= 4;
                    break;
                case 3:
                    str5 = (String) compositeDecoderC.t(serialDescriptor, 3, StringSerializer.a, str5);
                    i |= 8;
                    break;
                case 4:
                    str6 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str6);
                    i |= 16;
                    break;
                case 5:
                    str7 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str7);
                    i |= 32;
                    break;
                case 6:
                    str8 = (String) compositeDecoderC.t(serialDescriptor, 6, StringSerializer.a, str8);
                    i |= 64;
                    break;
                case 7:
                    str9 = (String) compositeDecoderC.t(serialDescriptor, 7, StringSerializer.a, str9);
                    i |= 128;
                    break;
                case 8:
                    str = (String) compositeDecoderC.t(serialDescriptor, 8, StringSerializer.a, str);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) compositeDecoderC.t(serialDescriptor, 9, IntSerializer.a, num);
                    i |= 512;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new HardwareDetails(i, str2, str3, str4, str5, str6, str7, str8, str9, str, num);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        HardwareDetails hardwareDetails = (HardwareDetails) obj;
        hardwareDetails.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        HardwareDetails.g(hardwareDetails, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }
}
