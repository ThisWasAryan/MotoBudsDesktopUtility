package com.motorola.motobuds.moto.ai;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/motobuds/moto/ai/PreferencesData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/motobuds/moto/ai/PreferencesData;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class PreferencesData$$serializer implements GeneratedSerializer<PreferencesData> {
    public static final PreferencesData$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PreferencesData$$serializer preferencesData$$serializer = new PreferencesData$$serializer();
        a = preferencesData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.motobuds.moto.ai.PreferencesData", preferencesData$$serializer, 5);
        pluginGeneratedSerialDescriptor.l("oobeCompleted", true);
        pluginGeneratedSerialDescriptor.l("personalizedContentEnabled", true);
        pluginGeneratedSerialDescriptor.l("synchronizationEnabled", true);
        pluginGeneratedSerialDescriptor.l("dataCollectionEnabled", true);
        pluginGeneratedSerialDescriptor.l("language", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        return new KSerializer[]{BuiltinSerializersKt.a(booleanSerializer), BuiltinSerializersKt.a(booleanSerializer), BuiltinSerializersKt.a(booleanSerializer), BuiltinSerializersKt.a(booleanSerializer), BuiltinSerializersKt.a(StringSerializer.a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        String str = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                bool = (Boolean) compositeDecoderC.t(serialDescriptor, 0, BooleanSerializer.a, bool);
                i |= 1;
            } else if (iV == 1) {
                bool2 = (Boolean) compositeDecoderC.t(serialDescriptor, 1, BooleanSerializer.a, bool2);
                i |= 2;
            } else if (iV == 2) {
                bool3 = (Boolean) compositeDecoderC.t(serialDescriptor, 2, BooleanSerializer.a, bool3);
                i |= 4;
            } else if (iV == 3) {
                bool4 = (Boolean) compositeDecoderC.t(serialDescriptor, 3, BooleanSerializer.a, bool4);
                i |= 8;
            } else {
                if (iV != 4) {
                    j.e(iV);
                    return null;
                }
                str = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str);
                i |= 16;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new PreferencesData(i, bool, bool2, bool3, bool4, str);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        PreferencesData preferencesData = (PreferencesData) obj;
        preferencesData.getClass();
        String str = preferencesData.e;
        Boolean bool = preferencesData.d;
        Boolean bool2 = preferencesData.c;
        Boolean bool3 = preferencesData.b;
        Boolean bool4 = preferencesData.a;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        if (compositeEncoderC.E(serialDescriptor) || bool4 != null) {
            compositeEncoderC.l(serialDescriptor, 0, BooleanSerializer.a, bool4);
        }
        if (compositeEncoderC.E(serialDescriptor) || bool3 != null) {
            compositeEncoderC.l(serialDescriptor, 1, BooleanSerializer.a, bool3);
        }
        if (compositeEncoderC.E(serialDescriptor) || bool2 != null) {
            compositeEncoderC.l(serialDescriptor, 2, BooleanSerializer.a, bool2);
        }
        if (compositeEncoderC.E(serialDescriptor) || bool != null) {
            compositeEncoderC.l(serialDescriptor, 3, BooleanSerializer.a, bool);
        }
        if (compositeEncoderC.E(serialDescriptor) || str != null) {
            compositeEncoderC.l(serialDescriptor, 4, StringSerializer.a, str);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
