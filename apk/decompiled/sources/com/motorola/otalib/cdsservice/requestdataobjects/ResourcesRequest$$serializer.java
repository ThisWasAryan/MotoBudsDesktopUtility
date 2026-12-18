package com.motorola.otalib.cdsservice.requestdataobjects;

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
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/motorola/otalib/cdsservice/requestdataobjects/ResourcesRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/motorola/otalib/cdsservice/requestdataobjects/ResourcesRequest;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Deprecated
public final /* synthetic */ class ResourcesRequest$$serializer implements GeneratedSerializer<ResourcesRequest> {
    public static final ResourcesRequest$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        ResourcesRequest$$serializer resourcesRequest$$serializer = new ResourcesRequest$$serializer();
        a = resourcesRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.motorola.otalib.cdsservice.requestdataobjects.ResourcesRequest", resourcesRequest$$serializer, 8);
        pluginGeneratedSerialDescriptor.l("id", false);
        pluginGeneratedSerialDescriptor.l("contentTimestamp", false);
        pluginGeneratedSerialDescriptor.l("deviceInfo", false);
        pluginGeneratedSerialDescriptor.l("extraInfo", false);
        pluginGeneratedSerialDescriptor.l("identityInfo", false);
        pluginGeneratedSerialDescriptor.l("idType", false);
        pluginGeneratedSerialDescriptor.l("reportingTags", false);
        pluginGeneratedSerialDescriptor.l("reason", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.a;
        KSerializer kSerializerA = BuiltinSerializersKt.a(jsonObjectSerializer);
        KSerializer kSerializerA2 = BuiltinSerializersKt.a(jsonObjectSerializer);
        KSerializer kSerializerA3 = BuiltinSerializersKt.a(jsonObjectSerializer);
        StringSerializer stringSerializer = StringSerializer.a;
        return new KSerializer[]{stringSerializer, LongSerializer.a, kSerializerA, kSerializerA2, kSerializerA3, stringSerializer, stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderC = decoder.c(serialDescriptor);
        int i = 0;
        String strR = null;
        JsonObject jsonObject = null;
        JsonObject jsonObject2 = null;
        JsonObject jsonObject3 = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        long jI = 0;
        boolean z = true;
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
                    jI = compositeDecoderC.i(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    jsonObject = (JsonObject) compositeDecoderC.t(serialDescriptor, 2, JsonObjectSerializer.a, jsonObject);
                    i |= 4;
                    break;
                case 3:
                    jsonObject2 = (JsonObject) compositeDecoderC.t(serialDescriptor, 3, JsonObjectSerializer.a, jsonObject2);
                    i |= 8;
                    break;
                case 4:
                    jsonObject3 = (JsonObject) compositeDecoderC.t(serialDescriptor, 4, JsonObjectSerializer.a, jsonObject3);
                    i |= 16;
                    break;
                case 5:
                    strR2 = compositeDecoderC.r(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strR3 = compositeDecoderC.r(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strR4 = compositeDecoderC.r(serialDescriptor, 7);
                    i |= 128;
                    break;
                default:
                    j.e(iV);
                    return null;
            }
        }
        compositeDecoderC.b(serialDescriptor);
        return new ResourcesRequest(i, strR, jI, jsonObject, jsonObject2, jsonObject3, strR2, strR3, strR4, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getB() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        ResourcesRequest resourcesRequest = (ResourcesRequest) obj;
        resourcesRequest.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderC = encoder.c(serialDescriptor);
        ResourcesRequest.a(resourcesRequest, compositeEncoderC, serialDescriptor);
        compositeEncoderC.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return PluginHelperInterfacesKt.a;
    }
}
