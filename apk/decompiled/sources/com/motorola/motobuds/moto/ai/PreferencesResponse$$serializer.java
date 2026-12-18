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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/motobuds/moto/ai/PreferencesResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/motobuds/moto/ai/PreferencesResponse;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class PreferencesResponse$$serializer implements GeneratedSerializer<PreferencesResponse> {
    public static final PreferencesResponse$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PreferencesResponse$$serializer preferencesResponse$$serializer = new PreferencesResponse$$serializer();
        a = preferencesResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.motobuds.moto.ai.PreferencesResponse", preferencesResponse$$serializer, 2);
        pluginGeneratedSerialDescriptor.l("action", true);
        pluginGeneratedSerialDescriptor.l("prefs", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.a(StringSerializer.a), BuiltinSerializersKt.a(PreferencesData$$serializer.a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        String str = null;
        PreferencesData preferencesData = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                str = (String) compositeDecoderC.t(serialDescriptor, 0, StringSerializer.a, str);
                i |= 1;
            } else {
                if (iV != 1) {
                    j.e(iV);
                    return null;
                }
                preferencesData = (PreferencesData) compositeDecoderC.t(serialDescriptor, 1, PreferencesData$$serializer.a, preferencesData);
                i |= 2;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new PreferencesResponse(i, str, preferencesData);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        PreferencesResponse preferencesResponse = (PreferencesResponse) obj;
        preferencesResponse.getClass();
        PreferencesData preferencesData = preferencesResponse.b;
        String str = preferencesResponse.a;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        if (compositeEncoderC.E(serialDescriptor) || str != null) {
            compositeEncoderC.l(serialDescriptor, 0, StringSerializer.a, str);
        }
        if (compositeEncoderC.E(serialDescriptor) || preferencesData != null) {
            compositeEncoderC.l(serialDescriptor, 1, PreferencesData$$serializer.a, preferencesData);
        }
        compositeEncoderC.b(serialDescriptor);
    }
}
