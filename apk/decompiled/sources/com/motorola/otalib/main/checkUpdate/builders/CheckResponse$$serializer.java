package com.motorola.otalib.main.checkUpdate.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/main/checkUpdate/builders/CheckResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/main/checkUpdate/builders/CheckResponse;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class CheckResponse$$serializer implements GeneratedSerializer<CheckResponse> {
    public static final CheckResponse$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CheckResponse$$serializer checkResponse$$serializer = new CheckResponse$$serializer();
        a = checkResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.main.checkUpdate.builders.CheckResponse", checkResponse$$serializer, 9);
        pluginGeneratedSerialDescriptor.l("proceed", true);
        pluginGeneratedSerialDescriptor.l("trackingId", true);
        pluginGeneratedSerialDescriptor.l("contextKey", true);
        pluginGeneratedSerialDescriptor.l("contentTimestamp", true);
        pluginGeneratedSerialDescriptor.l("pollAfterSeconds", true);
        pluginGeneratedSerialDescriptor.l("smartUpdateBitmap", true);
        pluginGeneratedSerialDescriptor.l("contentResources", true);
        pluginGeneratedSerialDescriptor.l("content", true);
        pluginGeneratedSerialDescriptor.l("uploadFailureLogs", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = CheckResponse.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a((KSerializer) lazyArr[6].getValue());
        KSerializer kSerializerA4 = BuiltinSerializersKt.a(JsonObjectSerializer.a);
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{booleanSerializer, kSerializerA, kSerializerA2, longSerializer, longSerializer, IntSerializer.a, kSerializerA3, kSerializerA4, booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Lazy[] lazyArr = CheckResponse.$childSerializers;
        Object obj = null;
        JsonObject jsonObject = null;
        String str = null;
        String str2 = null;
        long jI = 0;
        long jI2 = 0;
        int i = 0;
        boolean zQ = false;
        int iM = 0;
        boolean zQ2 = false;
        boolean z = true;
        List list = null;
        while (z) {
            int iV = compositeDecoderC.v(serialDescriptor);
            switch (iV) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    zQ = compositeDecoderC.q(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) compositeDecoderC.t(serialDescriptor, 1, StringSerializer.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) compositeDecoderC.t(serialDescriptor, 2, StringSerializer.a, str2);
                    i |= 4;
                    break;
                case 3:
                    jI = compositeDecoderC.i(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    jI2 = compositeDecoderC.i(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iM = compositeDecoderC.m(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    list = (List) compositeDecoderC.t(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list);
                    i |= 64;
                    break;
                case 7:
                    jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 7, JsonObjectSerializer.a, jsonObject);
                    i |= 128;
                    break;
                case 8:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 8);
                    i |= 256;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new CheckResponse(i, zQ, str, str2, jI, jI2, iM, list, jsonObject, zQ2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        CheckResponse checkResponse = (CheckResponse) obj;
        checkResponse.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        CheckResponse.i(checkResponse, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
