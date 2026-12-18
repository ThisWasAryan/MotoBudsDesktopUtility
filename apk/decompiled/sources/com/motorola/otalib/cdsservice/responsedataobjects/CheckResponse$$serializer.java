package com.motorola.otalib.cdsservice.responsedataobjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.PluginHelperInterfacesKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/responsedataobjects/CheckResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/CheckResponse;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class CheckResponse$$serializer implements GeneratedSerializer<CheckResponse> {
    public static final CheckResponse$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CheckResponse$$serializer checkResponse$$serializer = new CheckResponse$$serializer();
        a = checkResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.responsedataobjects.CheckResponse", checkResponse$$serializer, 11);
        pluginGeneratedSerialDescriptor.l("proceed", false);
        pluginGeneratedSerialDescriptor.l("context", false);
        pluginGeneratedSerialDescriptor.l("contextKey", false);
        pluginGeneratedSerialDescriptor.l("contextTimeStamp", false);
        pluginGeneratedSerialDescriptor.l("reportingTags", false);
        pluginGeneratedSerialDescriptor.l("trackingId", false);
        pluginGeneratedSerialDescriptor.l("pollAfterSeconds", false);
        pluginGeneratedSerialDescriptor.l("smartUpdateBitmap", false);
        pluginGeneratedSerialDescriptor.l("content", false);
        pluginGeneratedSerialDescriptor.l("isUploadFailureLogsEnabled", false);
        pluginGeneratedSerialDescriptor.l("mSettings", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a(stringSerializer);
        KSerializer kSerializerA4 = BuiltinSerializersKt.a(stringSerializer);
        JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.a;
        KSerializer kSerializerA5 = BuiltinSerializersKt.a(jsonObjectSerializer);
        KSerializer kSerializerA6 = BuiltinSerializersKt.a(jsonObjectSerializer);
        BooleanSerializer booleanSerializer = BooleanSerializer.a;
        LongSerializer longSerializer = LongSerializer.a;
        return new KSerializer[]{booleanSerializer, kSerializerA, kSerializerA2, longSerializer, kSerializerA3, kSerializerA4, longSerializer, IntSerializer.a, kSerializerA5, booleanSerializer, kSerializerA6};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        Object obj = null;
        JsonObject jsonObject = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        long jI = 0;
        long jI2 = 0;
        int i = 0;
        boolean zQ = false;
        int iM = 0;
        boolean zQ2 = false;
        boolean z = true;
        JsonObject jsonObject2 = null;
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
                    str3 = (String) compositeDecoderC.t(serialDescriptor, 4, StringSerializer.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) compositeDecoderC.t(serialDescriptor, 5, StringSerializer.a, str4);
                    i |= 32;
                    break;
                case 6:
                    jI2 = compositeDecoderC.i(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    iM = compositeDecoderC.m(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    jsonObject2 = (JsonObject) compositeDecoderC.t(serialDescriptor, 8, JsonObjectSerializer.a, jsonObject2);
                    i |= 256;
                    break;
                case 9:
                    zQ2 = compositeDecoderC.q(serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 10, JsonObjectSerializer.a, jsonObject);
                    i |= 1024;
                    break;
                default:
                    j.e(iV);
                    return obj;
            }
            obj = null;
        }
        compositeDecoderC.b(serialDescriptor);
        return new CheckResponse(i, zQ, str, str2, jI, str3, str4, jI2, iM, jsonObject2, zQ2, jsonObject, null);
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
        CheckResponse.f(checkResponse, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
