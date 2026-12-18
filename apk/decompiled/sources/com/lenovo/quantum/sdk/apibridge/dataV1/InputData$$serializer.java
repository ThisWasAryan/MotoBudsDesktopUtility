package com.lenovo.quantum.sdk.apibridge.dataV1;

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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/lenovo/quantum/sdk/apibridge/dataV1/InputData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/lenovo/quantum/sdk/apibridge/dataV1/InputData;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class InputData$$serializer implements GeneratedSerializer<InputData> {

    @NotNull
    public static final InputData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InputData$$serializer inputData$$serializer = new InputData$$serializer();
        INSTANCE = inputData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.lenovo.quantum.sdk.apibridge.dataV1.InputData", inputData$$serializer, 4);
        pluginGeneratedSerialDescriptor.l("command", false);
        pluginGeneratedSerialDescriptor.l("sessionId", true);
        pluginGeneratedSerialDescriptor.l("jobId", true);
        pluginGeneratedSerialDescriptor.l("data", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InputData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?> kSerializerA = BuiltinSerializersKt.a(DataContainer$$serializer.INSTANCE);
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, stringSerializer, LongSerializer.a, kSerializerA};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    @NotNull
    public final InputData deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        String strR = null;
        String strR2 = null;
        DataContainer dataContainer = null;
        long jI = 0;
        boolean z = true;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            if (iV == -1) {
                z = false;
            } else if (iV == 0) {
                strR = compositeDecoderC.r(serialDescriptor, 0);
                i |= 1;
            } else if (iV == 1) {
                strR2 = compositeDecoderC.r(serialDescriptor, 1);
                i |= 2;
            } else if (iV == 2) {
                jI = compositeDecoderC.i(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iV != 3) {
                    j.e(iV);
                    return null;
                }
                dataContainer = (DataContainer) compositeDecoderC.t(serialDescriptor, 3, DataContainer$$serializer.INSTANCE, dataContainer);
                i |= 8;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new InputData(i, strR, strR2, jI, dataContainer, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    @NotNull
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(@NotNull Encoder encoder, @NotNull InputData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        InputData.write$Self$sdk_release(value, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    @NotNull
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
